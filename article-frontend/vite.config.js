import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  // 프론트/백엔드 포트번호가 다른것을 해결하기 위해
  server: {
    proxy: {
      '/api': {
        target: 'http://localhost:8081', // 스프링 부트 서버 주소
        changeOrigin: true,
        secure: false,
      }
    }
  }

})
