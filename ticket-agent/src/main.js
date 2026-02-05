import { createApp } from 'vue'
import App from './App.vue'
import router from './router'

const THEME_KEY = 'smartagent-theme'

function getInitialTheme() {
  if (typeof window === 'undefined') return 'light'
  const stored = window.localStorage.getItem(THEME_KEY)
  if (stored === 'light' || stored === 'dark') return stored
  const prefersDark = window.matchMedia &&
    window.matchMedia('(prefers-color-scheme: dark)').matches
  return prefersDark ? 'dark' : 'light'
}

function applyTheme(theme) {
  const t = theme === 'dark' ? 'dark' : 'light'
  document.documentElement.setAttribute('data-theme', t)
  window.localStorage.setItem(THEME_KEY, t)
}

const initialTheme = getInitialTheme()
applyTheme(initialTheme)

const app = createApp(App)
app.use(router)
app.mount('#app')
