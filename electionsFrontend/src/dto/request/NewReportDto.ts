import { ReportReason } from '../../types/ReportReason'

export interface NewReportDto {
    commentId: number;
    reportReason: ReportReason;
    reportContent: string;
  }
