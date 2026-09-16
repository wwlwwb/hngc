module.exports = {
  root: true,
  env: {
    node: true
  },
  extends: [
    'plugin:vue/essential',
    'eslint:recommended'
  ],
  rules: {
    'vue/multi-word-component-names': 'off',   // 关闭组件名必须多单词的检查
    'no-unused-vars': 'off'                    // 关闭未使用变量的检查
  }
}