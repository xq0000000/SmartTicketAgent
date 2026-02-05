<template>
  <div class="chat-layout">
    <!-- 侧边栏 -->
    <ChatSidebar 
      :conversations="conversations"
      :active-index="currentConversationIndex"
      @switch-conversation="switchConversation"
      @new-chat="newChat"
    />

    <div class="chat-container">
      <div class="chat-header">
        <div class="header-info">
          <div class="header-avatar">🤖</div>
          <div class="header-text">
            <div class="header-title">智能客服助手</div>
            <div class="header-status">
              <span class="status-dot"></span>
              <span>在线</span>
            </div>
          </div>
        </div>
      </div>

      <div class="chat-window" ref="chatWindow">
        <div v-if="messages.length <= 1" class="welcome-screen">
          <div class="welcome-icon">👋</div>
          <div class="welcome-title">欢迎使用智能客服</div>
          <div class="welcome-subtitle">我可以帮助您解答各种问题，请随时提问</div>
        </div>

        <div
            v-for="(msg, index) in messages"
            :key="index"
            class="chat-message"
            :class="msg.role"
        >
          <div class="message-wrapper">
            <div class="avatar" :class="msg.role">
              <span v-if="msg.role === 'user'">👤</span>
              <span v-else>🤖</span>
            </div>
            <div class="message-bubble">
              <div class="message-content">{{ msg.content }}</div>
              <div class="message-time">{{ formatMessageTime() }}</div>
            </div>
          </div>
        </div>

        <div v-if="loading" class="chat-loading">
          <div class="loading-dots">
            <span></span>
            <span></span>
            <span></span>
          </div>
          <div class="loading-text">AI 正在思考中...</div>
        </div>
      </div>

      <div class="chat-input">
        <div class="input-wrapper">
          <input
              v-model="input"
              placeholder="输入消息..."
              @keyup.enter="sendMessage"
              @keydown.enter.prevent="sendMessage"
          />
          <button 
            class="send-btn" 
            @click="sendMessage" 
            :disabled="loading || !input.trim()"
            :class="{ disabled: loading || !input.trim() }"
          >
            <svg v-if="!loading" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <line x1="22" y1="2" x2="11" y2="13"></line>
              <polygon points="22 2 15 22 11 13 2 9 22 2"></polygon>
            </svg>
            <div v-else class="spinner"></div>
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, nextTick, computed } from "vue";
import axios from "axios";
import ChatSidebar from "@/components/ChatSidebar.vue";

export default {
  name: "AIChat",
  components: {ChatSidebar},
  setup() {
    const input = ref("");
    const loading = ref(false);
    const chatWindow = ref(null);
    const clientId = "12345"; // 可以改成动态 ID，比如从 localStorage 获取
    
    // 会话管理
    const conversations = ref([]);
    const currentConversationId = ref(null);
    let conversationIdCounter = 0;

    const scrollToBottom = () => {
      nextTick(() => {
        if (chatWindow.value) {
          chatWindow.value.scrollTop = chatWindow.value.scrollHeight;
        }
      });
    };

    // 创建新会话
    const createNewConversation = () => {
      const newId = `conv_${Date.now()}_${++conversationIdCounter}`;
      const newConversation = {
        id: newId,
        messages: [
          { role: "assistant", content: "你好，我是智能客服，有什么可以帮你的吗？" },
        ],
        createdAt: Date.now(),
        updatedAt: Date.now()
      };
      conversations.value.push(newConversation);
      currentConversationId.value = newId;
      input.value = "";
      scrollToBottom();
      return newId;
    };

    // 初始化第一个会话
    createNewConversation();

    // 当前会话的消息
    const messages = computed(() => {
      const current = conversations.value.find(c => c.id === currentConversationId.value);
      return current ? current.messages : [];
    });

    // 所有会话的消息列表（用于侧边栏显示）
    const allMessages = computed(() => {
      return conversations.value.flatMap(conv => conv.messages);
    });

    // 当前会话索引（用于侧边栏高亮）
    const currentConversationIndex = computed(() => {
      return conversations.value.findIndex(c => c.id === currentConversationId.value);
    });

    const sendMessage = async () => {
      const question = input.value.trim();
      if (!question || loading.value) return;

      // 确保有当前会话
      if (!currentConversationId.value) {
        createNewConversation();
      }

      const currentConv = conversations.value.find(c => c.id === currentConversationId.value);
      if (!currentConv) return;

      currentConv.messages.push({ role: "user", content: question });
      currentConv.updatedAt = Date.now();
      input.value = "";
      loading.value = true;
      scrollToBottom();

      try {
        const res = await axios.post("http://localhost:8100/ticket/ask", {
          question,
          clientId,
        });

        // 根据后端返回结构调整
        const answer =
            res.data?.answer ||
            res.data?.data ||
            res.data?.message ||
            "抱歉，我暂时无法回答这个问题。";

        currentConv.messages.push({ role: "assistant", content: answer });
        currentConv.updatedAt = Date.now();
      } catch (error) {
        console.error("AI 请求错误：", error);
        currentConv.messages.push({
          role: "assistant",
          content: "请求出错，请稍后再试。",
        });
        currentConv.updatedAt = Date.now();
      } finally {
        loading.value = false;
        scrollToBottom();
      }
    };

    const switchConversation = (index) => {
      if (index >= 0 && index < conversations.value.length) {
        currentConversationId.value = conversations.value[index].id;
        input.value = "";
        scrollToBottom();
      }
    };

    const newChat = () => {
      createNewConversation();
    };

    const formatMessageTime = () => {
      const now = new Date();
      return now.toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit' });
    };

    return { 
      input, 
      messages, 
      allMessages,
      conversations,
      loading, 
      chatWindow, 
      currentConversationIndex,
      sendMessage, 
      switchConversation,
      newChat,
      formatMessageTime
    };
  },
};
</script>

<style scoped>
.chat-layout {
  display: flex;
  height: 100vh;
  background: var(--bg-body);
}

.chat-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: var(--bg-surface);
  overflow: hidden;
}

.chat-header {
  padding: 16px 24px;
  border-bottom: 1px solid var(--border-subtle);
  background: var(--bg-surface);
  box-shadow: 0 1px 3px rgba(15, 23, 42, 0.08);
}

.header-info {
  display: flex;
  align-items: center;
}

.header-avatar {
  width: 44px;
  height: 44px;
  border-radius: 12px;
  background: var(--accent);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  margin-right: 12px;
  box-shadow: 0 2px 8px rgba(102, 126, 234, 0.3);
}

.header-text {
  flex: 1;
}

.header-title {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 4px;
}

.header-status {
  display: flex;
  align-items: center;
  font-size: 13px;
  color: var(--text-secondary);
}

.status-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: #10b981;
  margin-right: 6px;
  animation: pulse 2s infinite;
}

@keyframes pulse {
  0%, 100% {
    opacity: 1;
  }
  50% {
    opacity: 0.5;
  }
}

.chat-window {
  flex: 1;
  overflow-y: auto;
  padding: 24px;
  background: var(--bg-subtle);
  position: relative;
}

.chat-window::-webkit-scrollbar {
  width: 8px;
}

.chat-window::-webkit-scrollbar-track {
  background: transparent;
}

.chat-window::-webkit-scrollbar-thumb {
  background: #d1d5db;
  border-radius: 4px;
}

.chat-window::-webkit-scrollbar-thumb:hover {
  background: #9ca3af;
}

.welcome-screen {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  text-align: center;
  padding: 40px;
}

.welcome-icon {
  font-size: 64px;
  margin-bottom: 24px;
  animation: float 3s ease-in-out infinite;
}

@keyframes float {
  0%, 100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-10px);
  }
}

.welcome-title {
  font-size: 24px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: 12px;
}

.welcome-subtitle {
  font-size: 15px;
  color: var(--text-secondary);
  max-width: 400px;
}

.chat-message {
  margin-bottom: 20px;
  animation: fadeIn 0.3s ease-in;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.chat-message.user {
  display: flex;
  justify-content: flex-end;
}

.chat-message.assistant {
  display: flex;
  justify-content: flex-start;
}

.message-wrapper {
  display: flex;
  align-items: flex-end;
  max-width: 75%;
  gap: 12px;
}

.chat-message.user .message-wrapper {
  flex-direction: row-reverse;
}

.avatar {
  width: 40px;
  height: 40px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  flex-shrink: 0;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.avatar.user {
  background: var(--accent);
}

.avatar.assistant {
  background: var(--accent-soft);
}

.message-bubble {
  position: relative;
  padding: 12px 16px;
  border-radius: 16px;
  box-shadow: 0 2px 8px rgba(15, 23, 42, 0.1);
  word-wrap: break-word;
  max-width: 100%;
}

.user .message-bubble {
  background: var(--accent);
  color: #ffffff;
  border-bottom-right-radius: 4px;
}

.assistant .message-bubble {
  background: var(--bg-surface);
  color: var(--text-primary);
  border: 1px solid var(--border-subtle);
  border-bottom-left-radius: 4px;
}

.message-content {
  line-height: 1.6;
  font-size: 15px;
  white-space: pre-wrap;
}

.message-time {
  font-size: 11px;
  margin-top: 6px;
  opacity: 0.7;
}

.user .message-time {
  color: rgba(255, 255, 255, 0.8);
  text-align: right;
}

.assistant .message-time {
  color: var(--text-secondary);
}

.chat-loading {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
  color: var(--text-secondary);
}

.loading-dots {
  display: flex;
  gap: 6px;
  margin-bottom: 12px;
}

.loading-dots span {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: var(--accent);
  animation: bounce 1.4s infinite ease-in-out both;
}

.loading-dots span:nth-child(1) {
  animation-delay: -0.32s;
}

.loading-dots span:nth-child(2) {
  animation-delay: -0.16s;
}

@keyframes bounce {
  0%, 80%, 100% {
    transform: scale(0);
  }
  40% {
    transform: scale(1);
  }
}

.loading-text {
  font-size: 14px;
  color: var(--text-secondary);
}

.chat-input {
  padding: 16px 24px;
  border-top: 1px solid var(--border-subtle);
  background: var(--bg-surface);
}

.input-wrapper {
  display: flex;
  align-items: center;
  gap: 12px;
  background: var(--bg-subtle);
  border: 1px solid var(--border-subtle);
  border-radius: 24px;
  padding: 4px 4px 4px 20px;
  transition: all 0.2s ease;
}

.input-wrapper:focus-within {
  border-color: var(--accent);
  background: var(--bg-surface);
  box-shadow: 0 0 0 3px var(--accent-soft);
}

.input-wrapper input {
  flex: 1;
  border: none;
  outline: none;
  background: transparent;
  font-size: 15px;
  color: var(--text-primary);
  padding: 10px 0;
}

.input-wrapper input::placeholder {
  color: var(--text-secondary);
}

.send-btn {
  width: 40px;
  height: 40px;
  border: none;
  border-radius: 50%;
  background: var(--accent);
  color: #ffffff;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s ease;
  box-shadow: 0 2px 8px rgba(102, 126, 234, 0.3);
  flex-shrink: 0;
}

.send-btn:hover:not(.disabled) {
  transform: scale(1.05);
  box-shadow: var(--shadow-soft);
}

.send-btn:active:not(.disabled) {
  transform: scale(0.95);
}

.send-btn.disabled {
  opacity: 0.5;
  cursor: not-allowed;
  transform: none;
}

.spinner {
  width: 18px;
  height: 18px;
  border: 2px solid rgba(255, 255, 255, 0.3);
  border-top-color: white;
  border-radius: 50%;
  animation: spin 0.8s linear infinite;
}

@keyframes spin {
  to {
    transform: rotate(360deg);
  }
}
</style>
