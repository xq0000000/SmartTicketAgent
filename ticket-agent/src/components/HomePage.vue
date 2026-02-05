<template>
  <div class="homepage">
    <!-- 导航栏 -->
    <nav class="navbar">
      <div class="nav-container">
        <div class="nav-brand">
          <div class="logo-mark">
            <span class="logo-dot"></span>
          </div>
          <span class="brand-text">SmartAgent</span>
        </div>
        <div class="nav-links">
          <a href="#features" class="nav-link">功能</a>
          <button class="btn-text" @click="goToLogin">登录</button>
          <button class="btn-primary" @click="goToRegister">注册</button>
          <button class="theme-toggle" @click="toggleTheme">
            <span v-if="theme === 'light'">🌙</span>
            <span v-else>☀️</span>
          </button>
        </div>
      </div>
    </nav>

    <!-- 英雄区域 -->
    <section class="hero">
      <div class="hero-container">
        <div class="hero-content">
          <h1 class="hero-title">
            智能客服代理
            <span class="gradient-text">重新定义</span>
            客户服务体验
          </h1>
          <p class="hero-description">
            基于先进AI技术的智能客服系统，提供24/7全天候服务，
            让每一次对话都充满智慧与温度。
          </p>
          <div class="hero-actions">
            <button class="btn-hero-primary" @click="goToChat">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"></path>
              </svg>
              立即体验
            </button>
            <button class="btn-hero-secondary" @click="scrollToFeatures">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <circle cx="12" cy="12" r="10"></circle>
                <polygon points="10,8 16,12 10,16 10,8"></polygon>
              </svg>
              了解更多
            </button>
          </div>
        </div>
        <div class="hero-visual">
          <div class="chat-preview">
            <div class="chat-header">
              <div class="chat-dots">
                <span></span>
                <span></span>
                <span></span>
              </div>
              <div class="chat-title">智能客服</div>
            </div>
            <div class="chat-messages">
              <div class="message bot">
                <div class="avatar">🤖</div>
                <div class="bubble">您好！我是智能客服助手，有什么可以帮您的吗？</div>
              </div>
              <div class="message user">
                <div class="bubble">我想了解产品功能</div>
                <div class="avatar">👤</div>
              </div>
              <div class="message bot">
                <div class="avatar">🤖</div>
                <div class="bubble">当然！我来为您详细介绍...</div>
              </div>
            </div>
            <div class="typing-indicator">
              <div class="typing-dots">
                <span></span>
                <span></span>
                <span></span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 特性区域 -->
    <section id="features" class="features">
      <div class="container">
        <div class="section-header">
          <h2 class="section-title">核心特性</h2>
          <p class="section-description">
            强大的AI能力，为您的业务提供全方位支持
          </p>
        </div>
        <div class="features-grid">
          <div class="feature-card">
            <div class="feature-icon">🧠</div>
            <h3 class="feature-title">智能理解</h3>
            <p class="feature-description">
              先进的自然语言处理技术，准确理解用户意图，
              提供精准的回答和建议。
            </p>
          </div>
          <div class="feature-card">
            <div class="feature-icon">⚡</div>
            <h3 class="feature-title">快速响应</h3>
            <p class="feature-description">
              毫秒级响应速度，24/7全天候在线服务，
              让用户随时获得即时帮助。
            </p>
          </div>
          <div class="feature-card">
            <div class="feature-icon">🎯</div>
            <h3 class="feature-title">个性化服务</h3>
            <p class="feature-description">
              基于用户历史和偏好，提供个性化的服务体验，
              让每次对话都更贴心。
            </p>
          </div>
          <div class="feature-card">
            <div class="feature-icon">📊</div>
            <h3 class="feature-title">数据洞察</h3>
            <p class="feature-description">
              深度分析对话数据，提供业务洞察和优化建议，
              持续提升服务质量。
            </p>
          </div>
          <div class="feature-card">
            <div class="feature-icon">🔒</div>
            <h3 class="feature-title">安全可靠</h3>
            <p class="feature-description">
              企业级安全保障，数据加密传输存储，
              确保用户隐私和信息安全。
            </p>
          </div>
          <div class="feature-card">
            <div class="feature-icon">🔧</div>
            <h3 class="feature-title">易于集成</h3>
            <p class="feature-description">
              提供丰富的API接口和SDK，支持多平台集成，
              快速部署到您的业务系统中。
            </p>
          </div>
        </div>
      </div>
    </section>

    <!-- 统计数据 -->
    <section class="stats">
      <div class="container">
        <div class="stats-grid">
          <div class="stat-item">
            <div class="stat-number">99.9%</div>
            <div class="stat-label">服务可用性</div>
          </div>
          <div class="stat-item">
            <div class="stat-number">&lt;100ms</div>
            <div class="stat-label">平均响应时间</div>
          </div>
          <div class="stat-item">
            <div class="stat-number">1M+</div>
            <div class="stat-label">日处理对话</div>
          </div>
          <div class="stat-item">
            <div class="stat-number">95%</div>
            <div class="stat-label">用户满意度</div>
          </div>
        </div>
      </div>
    </section>

    <!-- CTA区域 -->
    <section class="cta">
      <div class="container">
        <div class="cta-content">
          <h2 class="cta-title">准备好开始了吗？</h2>
          <p class="cta-description">
            立即体验智能客服的强大功能，让AI为您的业务赋能
          </p>
          <button class="btn-cta" @click="goToChat">
            开始免费体验
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <line x1="5" y1="12" x2="19" y2="12"></line>
              <polyline points="12,5 19,12 12,19"></polyline>
            </svg>
          </button>
        </div>
      </div>
    </section>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="footer-content">
          <div class="footer-brand">
            <div class="logo">🤖</div>
            <span class="brand-text">SmartAgent</span>
          </div>
          <div class="footer-text">
            © 2024 SmartAgent. 智能客服解决方案提供商
          </div>
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
export default {
  name: 'HomePage',
  data() {
    return {
      theme: document.documentElement.getAttribute('data-theme') || 'light'
    }
  },
  methods: {
    goToChat() {
      this.$router.push('/chat')
    },
    scrollToFeatures() {
      document.getElementById('features').scrollIntoView({ 
        behavior: 'smooth' 
      })
    },
    goToLogin() {
      this.$router.push('/login')
    },
    goToRegister() {
      this.$router.push('/register')
    },
    toggleTheme() {
      const next = this.theme === 'light' ? 'dark' : 'light'
      this.theme = next
      document.documentElement.setAttribute('data-theme', next)
      window.localStorage.setItem('smartagent-theme', next)
    }
  }
}
</script>

<style scoped>
/* 全局样式 */
.homepage {
  min-height: 100vh;
  background: var(--bg-body);
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px;
}

/* 导航栏 */
.navbar {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  background: color-mix(in srgb, var(--bg-surface) 92%, transparent);
  backdrop-filter: blur(10px);
  border-bottom: 1px solid #e5e7eb;
  z-index: 1000;
  transition: all 0.3s ease;
}

.nav-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 64px;
}

.nav-brand {
  display: flex;
  align-items: center;
  gap: 12px;
  font-weight: 600;
  font-size: 20px;
  color: var(--text-primary);
}

.logo-mark {
  width: 32px;
  height: 32px;
  border-radius: 8px;
  border: 1px solid var(--border-subtle);
  background: var(--bg-surface);
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 1px 2px rgba(15, 23, 42, 0.08);
}

.logo-dot {
  width: 16px;
  height: 16px;
  border-radius: 999px;
  background: var(--accent);
}

.nav-links {
  display: flex;
  align-items: center;
  gap: 32px;
}

.nav-link {
  color: var(--text-secondary);
  text-decoration: none;
  font-weight: 500;
  transition: color 0.2s ease;
}

.nav-link:hover {
  color: var(--accent);
}

.btn-primary {
  background: var(--accent);
  color: #ffffff;
  border: none;
  padding: 10px 20px;
  border-radius: 8px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.btn-primary:hover {
  transform: translateY(-1px);
  box-shadow: var(--shadow-soft);
}

.btn-text {
  background: transparent;
  border: none;
  color: var(--text-secondary);
  font-weight: 500;
  cursor: pointer;
  padding: 8px 4px;
}

.btn-text:hover {
  color: var(--accent);
}

.theme-toggle {
  margin-left: 8px;
  width: 34px;
  height: 34px;
  border-radius: 999px;
  border: 1px solid var(--border-subtle);
  background: var(--bg-surface);
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  font-size: 16px;
}

.theme-toggle:hover {
  background: var(--accent-soft);
}

/* 英雄区域 */
.hero {
  padding: 120px 0 80px;
  background: var(--bg-subtle);
  overflow: hidden;
}

.hero-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px;
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 80px;
  align-items: center;
}

.hero-title {
  font-size: 48px;
  font-weight: 700;
  line-height: 1.2;
  color: var(--text-primary);
  margin-bottom: 24px;
}

.gradient-text {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.hero-description {
  font-size: 18px;
  line-height: 1.7;
  color: var(--text-secondary);
  margin-bottom: 40px;
}

.hero-actions {
  display: flex;
  gap: 16px;
}

.btn-hero-primary {
  background: var(--accent);
  color: #ffffff;
  border: none;
  padding: 14px 28px;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 8px;
  transition: all 0.3s ease;
}

.btn-hero-primary:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-soft);
}

.btn-hero-secondary {
  background: transparent;
  color: var(--accent);
  border: 1px solid var(--border-subtle);
  padding: 12px 26px;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 8px;
  transition: all 0.3s ease;
}

.btn-hero-secondary:hover {
  background: var(--accent-soft);
  color: var(--accent);
  transform: translateY(-2px);
}

/* 聊天预览 */
.hero-visual {
  display: flex;
  justify-content: center;
  align-items: center;
}

.chat-preview {
  width: 400px;
  background: var(--bg-surface);
  border-radius: 16px;
  box-shadow: var(--shadow-soft);
  overflow: hidden;
  animation: float 6s ease-in-out infinite;
}

@keyframes float {
  0%, 100% { transform: translateY(0px); }
  50% { transform: translateY(-20px); }
}

.chat-header {
  background: var(--bg-body);
  color: var(--text-primary);
  padding: 16px 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.chat-dots {
  display: flex;
  gap: 6px;
}

.chat-dots span {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: var(--border-subtle);
}

.chat-title {
  font-weight: 600;
}

.chat-messages {
  padding: 20px;
  min-height: 200px;
}

.message {
  display: flex;
  margin-bottom: 16px;
  align-items: flex-end;
  gap: 8px;
}

.message.user {
  flex-direction: row-reverse;
}

.message .avatar {
  width: 32px;
  height: 32px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 16px;
  flex-shrink: 0;
}

.message.bot .avatar {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.message.user .avatar {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.message .bubble {
  max-width: 240px;
  padding: 10px 14px;
  border-radius: 12px;
  font-size: 14px;
  line-height: 1.4;
}

.message.bot .bubble {
  background: var(--bg-subtle);
  color: var(--text-primary);
  border-bottom-left-radius: 4px;
}

.message.user .bubble {
  background: var(--accent);
  color: #ffffff;
  border-bottom-right-radius: 4px;
}

.typing-indicator {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 0 20px 20px;
}

.typing-dots {
  display: flex;
  gap: 4px;
}

.typing-dots span {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: var(--accent);
  animation: typing 1.4s infinite ease-in-out;
}

.typing-dots span:nth-child(1) { animation-delay: -0.32s; }
.typing-dots span:nth-child(2) { animation-delay: -0.16s; }

@keyframes typing {
  0%, 80%, 100% { transform: scale(0); }
  40% { transform: scale(1); }
}

/* 特性区域 */
.features {
  padding: 100px 0;
  background: var(--bg-surface);
}

.section-header {
  text-align: center;
  margin-bottom: 80px;
}

.section-title {
  font-size: 36px;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 16px;
}

.section-description {
  font-size: 18px;
  color: var(--text-secondary);
  max-width: 600px;
  margin: 0 auto;
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
  gap: 40px;
}

.feature-card {
  background: var(--bg-surface);
  padding: 40px 32px;
  border-radius: 16px;
  border: 1px solid var(--border-subtle);
  transition: all 0.3s ease;
  text-align: center;
}

.feature-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
  border-color: #667eea;
}

.feature-icon {
  font-size: 48px;
  margin-bottom: 24px;
}

.feature-title {
  font-size: 20px;
  font-weight: 600;
  color: #1f2937;
  margin-bottom: 16px;
}

.feature-description {
  font-size: 15px;
  line-height: 1.6;
  color: var(--text-secondary);
}

/* 统计数据 */
.stats {
  padding: 80px 0;
  background: var(--bg-subtle);
  color: var(--text-primary);
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 40px;
}

.stat-item {
  text-align: center;
}

.stat-number {
  font-size: 48px;
  font-weight: 700;
  margin-bottom: 8px;
}

.stat-label {
  font-size: 16px;
  opacity: 0.9;
}

/* CTA区域 */
.cta {
  padding: 100px 0;
  background: var(--bg-subtle);
}

.cta-content {
  text-align: center;
  max-width: 600px;
  margin: 0 auto;
}

.cta-title {
  font-size: 36px;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 16px;
}

.cta-description {
  font-size: 18px;
  color: var(--text-secondary);
  margin-bottom: 40px;
}

.btn-cta {
  background: var(--accent);
  color: #ffffff;
  border: none;
  padding: 16px 32px;
  border-radius: 12px;
  font-size: 18px;
  font-weight: 600;
  cursor: pointer;
  display: inline-flex;
  align-items: center;
  gap: 8px;
  transition: all 0.3s ease;
}

.btn-cta:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-soft);
}

/* 页脚 */
.footer {
  padding: 40px 0;
  background: #010409;
  color: #e6edf3;
}

.footer-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.footer-brand {
  display: flex;
  align-items: center;
  gap: 12px;
  font-weight: 600;
  font-size: 18px;
}

.footer-text {
  color: #8b949e;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .hero-container {
    grid-template-columns: 1fr;
    gap: 40px;
    text-align: center;
  }
  
  .hero-title {
    font-size: 36px;
  }
  
  .nav-links {
    display: none;
  }
  
  .features-grid {
    grid-template-columns: 1fr;
  }
  
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .footer-content {
    flex-direction: column;
    gap: 16px;
    text-align: center;
  }
}
</style>
