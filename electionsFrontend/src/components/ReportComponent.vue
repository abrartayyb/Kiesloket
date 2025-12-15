<script lang="ts" setup>
import { ref } from 'vue'
import { ReportService } from '@/service/reportService'

type ReportReason =
  | 'SPAM'
  | 'HARASSMENT'
  | 'COPYRIGHT'
  | 'INAPPROPRIATE'
  | 'SELFPROMOTION'
  | 'OTHER'

const props = defineProps<{
  commentId: number
}>()

const emit = defineEmits<{
  (e: 'close'): void
  (e: 'submitted'): void
}>()

const reportService = new ReportService()

const selectedReason = ref<ReportReason | ''>('')
const reportContent = ref('')

const reportReasons: ReportReason[] = [
  'SPAM',
  'HARASSMENT',
  'COPYRIGHT',
  'INAPPROPRIATE',
  'SELFPROMOTION',
  'OTHER',
]

const submitReport = async () => {
  if (!selectedReason.value) return

  const success = await reportService.createReport(props.commentId, {
    reportReason: selectedReason.value,
    reportContent: reportContent.value,
  })

  if (success) {
    emit('submitted')
    emit('close')
  }
}
</script>

<template>
  <div class="report-dialog">
    <div class="dialog-box">
      <h4>Report Comment</h4>

      <label>
        Reason:
        <br>
        <select v-model="selectedReason">
          <option disabled value="">Select a reason</option>
          <option v-for="reason in reportReasons" :key="reason" :value="reason">
            {{ reason }}
          </option>
        </select>
      </label>

      <label>
        <br>
        Additional details (optional):
        <br>
        <textarea v-model="reportContent" maxlength="300" />
      </label>

      <div class="dialog-actions">
        <button class="submitReport" @click="submitReport">Submit</button>
        <button class="submitReport" @click="$emit('close')">Cancel</button>
      </div>
    </div>
  </div>
</template>

<style>
.report-dialog {
  margin-top: 10px;
  animation: fadeIn 0.2s ease-in-out;
}

.dialog-box {
  background: white;
  padding: 10px;
  border-radius: 6px;
}
.submitReport {
  align-self: flex-end;
  padding: 8px;
  margin: 6px;
  background-color: #0058a8;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.2s;
}
</style>
