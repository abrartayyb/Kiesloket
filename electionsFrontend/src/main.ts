import './assets/main.css'
import { createApp } from 'vue'
import App from './App.vue'
import router from './router'

import HighchartsVue from 'highcharts-vue'
// import Highcharts from 'highcharts'
import 'highcharts/modules/map'
import 'highcharts/modules/exporting'
import 'highcharts/modules/accessibility'


const app = createApp(App)
app.use(router)
app.use(HighchartsVue as never, { tagName: "charts"})

app.mount('#app')
