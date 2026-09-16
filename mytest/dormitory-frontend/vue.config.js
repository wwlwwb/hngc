module.exports = {
  devServer: {
    port: 8080,
    // 开发代理 - 避免跨域问题（可选，如果后端配置了CORS则不需要）
    proxy: {
      '/dms': {
        target: 'http://localhost:8081',
        changeOrigin: true
      }
    }
  },
  productionSourceMap: false,
  // 构建输出目录
  outputDir: 'dist',
  assetsDir: 'static',
  indexPath: 'index.html'
}
