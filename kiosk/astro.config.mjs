// @ts-check
import node from '@astrojs/node';
import { defineConfig, envField } from 'astro/config';


// https://astro.build/config
export default defineConfig({
  output: 'server',
  adapter: node({
    mode: 'standalone',
  }),
  devToolbar: {
    enabled: false
  },
  security: {
    checkOrigin: false
  },
  env: {
    schema: {
      KITCHEN_HOST: envField.string({ context: 'client', access: 'public', default: 'localhost' }),
      KITCHEN_PORT: envField.string({ context: 'client', access: 'public', default: "8080" }),
    }
  }
});