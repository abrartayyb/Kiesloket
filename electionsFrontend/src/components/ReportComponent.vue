<script lang="ts" setup>
import { ref } from 'vue'
import { ReportService } from '@/service/reportService'
import { ReportReason } from '@/types/ReportReason'

const props = defineProps<{
  commentId: number
}>()

const emit = defineEmits<{
  (e: 'close'): void
  (e: 'submitted'): void
}>()

const reportService = new ReportService()
const successMessage = ref(false)
const errorMessage = ref('')

const selectedReason = ref<ReportReason | ''>('')
const reportContent = ref('')

const reportReasons = Object.values(ReportReason)

const submitReport = async () => {
  // Reset previous error
  errorMessage.value = ''

  // Validation
  if (!selectedReason.value) {
    errorMessage.value = 'Je moet een reden selecteren.'
    return
  }

  if (reportContent.value.length > 100) {
    errorMessage.value = 'Extra details mogen maximaal 100 tekens bevatten.'
    return
  }

  // Call backend
  const success = await reportService.createReport(props.commentId, {
    reportReason: selectedReason.value,
    reportContent: reportContent.value.trim(),
  })

  if (success) {
    successMessage.value = true

    setTimeout(() => {
      emit('submitted') // optional event to refresh comments
      emit('close')
    }, 1500)
  } else {
    errorMessage.value = 'Er is iets misgegaan bij het versturen van de melding.'
  }
}
</script>

<template>
  <div class="report-dialog">
    <div class="dialog-box">
      <p v-if="successMessage" class="success-message">
        Melding verzonden.
      </p>

      <h4>Meld een comment</h4>


      <label>
        Reden:
        <br>
        <select v-model="selectedReason">
          <option disabled value="">Selecteer een reden</option>
          <option v-for="reason in reportReasons" :key="reason" :value="reason">
            {{ reason }}
          </option>
        </select>
      </label>
      <p v-if="errorMessage" class="error-message">{{ errorMessage }}</p>

      <label>
        <br>
        Extra details (optioneel):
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
.error-message {
  color: red;
  margin-top: 4px;
  font-size: 0.9rem;
}
</style>
