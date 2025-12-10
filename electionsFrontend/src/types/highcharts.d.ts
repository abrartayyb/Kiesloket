// src/types/highcharts.d.ts
import 'highcharts';

declare module 'highcharts' {
  interface Options {
    myCustomOption?: Record;
  }
}
