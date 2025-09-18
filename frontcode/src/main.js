import { createApp } from "vue";
import ElementPlus from "element-plus";
import "element-plus/dist/index.css";
import App from "./App.vue";
import router from "./router";
import axios from "axios";
import "./assets/global.css";
const app = createApp(App);

axios.defaults.baseURL = "http://localhost:8080";
app.config.globalProperties.$send = axios;
app.use(router);
app.use(ElementPlus);
app.mount("#app");
