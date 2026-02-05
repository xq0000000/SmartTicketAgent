<template>
  <router-view />
</template>

<script>
export default {
  name: 'App'
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

:root[data-theme='light'] {
  --bg-body: #f6f8fa;
  --bg-surface: #ffffff;
  --bg-subtle: #f6f8fa;
  --border-subtle: #d0d7de;
  --text-primary: #1f2328;
  --text-secondary: #6b7280;
  --accent: #0969da;
  --accent-soft: rgba(9, 105, 218, 0.08);
  --shadow-soft: 0 8px 24px rgba(140, 149, 159, 0.2);
}

:root[data-theme='dark'] {
  --bg-body: #0d1117;
  --bg-surface: #161b22;
  --bg-subtle: #0d1117;
  --border-subtle: #30363d;
  --text-primary: #e6edf3;
  --text-secondary: #8b949e;
  --accent: #58a6ff;
  --accent-soft: rgba(88, 166, 255, 0.16);
  --shadow-soft: 0 8px 24px rgba(1, 4, 9, 0.65);
}

body {
  margin: 0;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'Roboto', 'Oxygen',
    'Ubuntu', 'Cantarell', 'Fira Sans', 'Droid Sans', 'Helvetica Neue',
    sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  background: var(--bg-body);
  color: var(--text-primary);
}

#app {
  min-height: 100vh;
  overflow-x: hidden;
}
</style>
