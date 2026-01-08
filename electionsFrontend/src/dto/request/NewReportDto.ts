import { ReportReason } from '../../types/ReportReason'

export interface NewReportDto {
    reportReason: ReportReason;
    reportContent: string;
  }
