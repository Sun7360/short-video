module.exports = {
  // 开发服务器配置（端口+自动打开）
  devServer: {
    port: 8081, // 替换成你要的端口
    open: true,
    host: '0.0.0.0'
  },
  // 关键：启用运行时编译器，解决模板渲染问题
  runtimeCompiler: true
}