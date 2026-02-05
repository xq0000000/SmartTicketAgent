<template>
  <div class="sidebar">
    <div class="sidebar-header">
      <div class="header-content">
        <h3>💬 历史对话</h3>
        <button class="new-chat-btn" @click="$emit('new-chat')" title="新建对话">
          <span class="plus-icon">+</span>
        </button>
      </div>
    </div>
    <div class="sidebar-content">
      <div
          class="sidebar-item"
          :class="{ active: activeIndex === index }"
          v-for="(conv, index) in conversations"
          :key="conv.id"
          @click="selectConversation(index)"
      >
        <div class="item-icon">
          <span>💬</span>
        </div>
        <div class="item-content">
          <div class="item-title">
            <span class="item-role">对话 {{ index + 1 }}</span>
            <span class="item-time">{{ formatTime(conv.updatedAt) }}</span>
          </div>
          <div class="item-preview">{{ getConversationPreview(conv) }}</div>
        </div>
      </div>
      <div v-if="conversations.length === 0" class="empty-state">
        <div class="empty-icon">💭</div>
        <div class="empty-text">暂无历史对话</div>
        <div class="empty-hint">开始新的对话吧</div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "ChatSidebar",
  props: {
    conversations: {
      type: Array,
      default: () => []
    },
    activeIndex: {
      type: Number,
      default: -1
    }
  },
  methods: {
    selectConversation(index) {
      this.$emit("switch-conversation", index);
    },
    getConversationPreview(conv) {
      if (!conv.messages || conv.messages.length === 0) {
        return '新对话';
      }
      // 获取最后一条用户消息或AI消息作为预览
      const lastUserMsg = [...conv.messages].reverse().find(msg => msg.role === 'user');
      const lastMsg = lastUserMsg || conv.messages[conv.messages.length - 1];
      return this.truncateText(lastMsg.content, 30);
    },
    truncateText(text, maxLength) {
      if (!text) return '';
      return text.length > maxLength ? text.slice(0, maxLength) + '...' : text;
    },
    formatTime(timestamp) {
      if (!timestamp) return '';
      const date = new Date(timestamp);
      const now = new Date();
      const diff = now - date;
      const minutes = Math.floor(diff / 60000);
      
      if (minutes < 1) return '刚刚';
      if (minutes < 60) return `${minutes}分钟前`;
      if (minutes < 1440) return `${Math.floor(minutes / 60)}小时前`;
      return date.toLocaleDateString('zh-CN', { month: 'short', day: 'numeric' });
    }
  }
};
</script>

<style scoped>
.sidebar {
  width: 320px;
  height: 100vh;
  display: flex;
  flex-direction: column;
  background: var(--bg-surface);
  border-right: 1px solid var(--border-subtle);
  box-shadow: 2px 0 8px rgba(15, 23, 42, 0.08);
}

.sidebar-header {
  padding: 20px 16px;
  border-bottom: 1px solid var(--border-subtle);
  background: var(--bg-surface);
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-content h3 {
  margin: 0;
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  letter-spacing: -0.5px;
}

.new-chat-btn {
  width: 32px;
  height: 32px;
  border: none;
  border-radius: 8px;
  background: var(--accent);
  color: #ffffff;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s ease;
  box-shadow: 0 2px 4px rgba(102, 126, 234, 0.3);
}

.new-chat-btn:hover {
  transform: scale(1.05);
  box-shadow: var(--shadow-soft);
}

.new-chat-btn:active {
  transform: scale(0.98);
}

.plus-icon {
  font-size: 20px;
  font-weight: 300;
  line-height: 1;
}

.sidebar-content {
  flex: 1;
  overflow-y: auto;
  padding: 8px;
}

.sidebar-content::-webkit-scrollbar {
  width: 6px;
}

.sidebar-content::-webkit-scrollbar-track {
  background: transparent;
}

.sidebar-content::-webkit-scrollbar-thumb {
  background: var(--border-subtle);
  border-radius: 3px;
}

.sidebar-content::-webkit-scrollbar-thumb:hover {
  background: var(--text-secondary);
}

.sidebar-item {
  display: flex;
  align-items: flex-start;
  padding: 12px;
  margin-bottom: 4px;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
  background: transparent;
}

.sidebar-item:hover {
  background: var(--bg-subtle);
}

.sidebar-item.active {
  background: var(--accent-soft);
  border: 1px solid var(--accent);
}

.item-icon {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  background: var(--accent);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 18px;
  flex-shrink: 0;
  margin-right: 12px;
  box-shadow: 0 2px 4px rgba(102, 126, 234, 0.2);
}

.item-content {
  flex: 1;
  min-width: 0;
}

.item-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
}

.item-role {
  font-weight: 600;
  font-size: 14px;
  color: var(--text-primary);
}

.item-time {
  font-size: 11px;
  color: var(--text-secondary);
  white-space: nowrap;
}

.item-preview {
  font-size: 13px;
  color: var(--text-secondary);
  line-height: 1.4;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  line-clamp: 2;
  -webkit-box-orient: vertical;
}

.empty-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 20px;
  text-align: center;
}

.empty-icon {
  font-size: 48px;
  margin-bottom: 16px;
  opacity: 0.5;
}

.empty-text {
  font-size: 16px;
  font-weight: 500;
  color: var(--text-secondary);
  margin-bottom: 8px;
}

.empty-hint {
  font-size: 13px;
  color: var(--text-secondary);
}
</style>
