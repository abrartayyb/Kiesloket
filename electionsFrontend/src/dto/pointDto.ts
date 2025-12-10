import type * as Highcharts from 'highcharts'
export interface MunicipalityPoint extends Highcharts.SeriesMapDataOptions {
  biggestParty: string;
  votes: number;
}
