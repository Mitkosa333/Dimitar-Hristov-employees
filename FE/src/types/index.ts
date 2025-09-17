export interface Collaboration {
  employeeId1: number;
  employeeId2: number;
  projectId: number;
  daysWorked: number;
}

export interface UploadResponse {
  success: boolean;
  message: string;
  employeeCount: number;
  error?: string;
}

export interface UploadStatus {
  type: 'success' | 'error' | 'info';
  message: string;
}

export interface FileUploadProps {
  onUploadSuccess?: (result: UploadResponse) => void;
  onUploadError?: (error: Error) => void;
}

export interface CollaborationsTableProps {
  refreshTrigger: number;
}
