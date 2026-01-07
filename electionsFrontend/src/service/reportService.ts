import {authenticatedFetch} from "@/service/sessionService.ts";
import {API_CONFIG} from '@/config/api'
import type { NewReportDto } from '@/dto/request/NewReportDto.ts'

export class ReportService {
  /**
   * Create a new report with report reason and content
   */
  async createReport(commentId: number, report: NewReportDto): Promise<boolean> {
    const body = {
      ...report,
      commentId,
    }

    const response = await authenticatedFetch(
      `${API_CONFIG.BACKEND_URL}/api/reports`,
      {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(body),
      },
    )

    return response.ok
  }
}

