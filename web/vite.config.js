import { defineConfig } from 'vite';
import { caLoaderPlugin } from './src/sandbox/vite-plugin-ca-loader.js';

export default defineConfig({
  // 相对 base：既可在本地根路径预览，也可部署到 GitHub Pages 的 /<repo>/ 子路径
  base: './',
  plugins: [caLoaderPlugin()],
  server: {
    port: 5173,
    open: true
  },
  build: {
    target: 'es2022',
    sourcemap: true,
    rollupOptions: {
      output: {
          manualChunks: {
            lit: ['lit']
          }
      }
    }
  }
});
