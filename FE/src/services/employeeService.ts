import { apiRequest } from './api';
import { UploadResponse } from '../types';

export const employeeService = {
  uploadCsv: async (file: File): Promise<UploadResponse> => {
    const formData = new FormData();
    formData.append('file', file);

    return apiRequest<UploadResponse>('/employees/upload-csv', {
      method: 'POST',
      body: formData,
    });
  },
};
