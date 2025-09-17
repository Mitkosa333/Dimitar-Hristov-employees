import React, { useState, ChangeEvent } from 'react';
import './FileUpload.css';
import { FileUploadProps, UploadStatus } from '../../types';
import { employeeService, ApiError } from '../../services';

function FileUpload({ onUploadSuccess, onUploadError }: FileUploadProps) {
  const [file, setFile] = useState<File | null>(null);
  const [uploading, setUploading] = useState<boolean>(false);
  const [uploadStatus, setUploadStatus] = useState<UploadStatus | null>(null);

  const handleFileChange = (event: ChangeEvent<HTMLInputElement>): void => {
    const selectedFile = event.target.files?.[0];
    if (selectedFile && selectedFile.type === 'text/csv') {
      setFile(selectedFile);
      setUploadStatus(null);
    } else {
      setFile(null);
      setUploadStatus({ type: 'error', message: 'Please select a valid CSV file' });
    }
  };

  const handleUpload = async (): Promise<void> => {
    if (!file) {
      setUploadStatus({ type: 'error', message: 'Please select a file first' });
      return;
    }

    setUploading(true);
    setUploadStatus({ type: 'info', message: 'Uploading file...' });

    try {
      const result = await employeeService.uploadCsv(file);

      if (result.success) {
        setUploadStatus({ 
          type: 'success', 
          message: `${result.message}. Uploaded ${result.employeeCount} employees.` 
        });
        setFile(null);
        // Reset file input
        const fileInput = document.getElementById('file-input') as HTMLInputElement;
        if (fileInput) {
          fileInput.value = '';
        }
        
        if (onUploadSuccess) {
          onUploadSuccess(result);
        }
      } else {
        throw new ApiError(result.error || 'Upload failed');
      }
    } catch (error) {
      console.error('Upload error:', error);
      const errorMessage = error instanceof ApiError ? error.message : 'Unknown error';
      setUploadStatus({ 
        type: 'error', 
        message: `Upload failed: ${errorMessage}` 
      });
      
      if (onUploadError && error instanceof Error) {
        onUploadError(error);
      }
    } finally {
      setUploading(false);
    }
  };

  return (
    <div className="file-upload-container">
      <div className="upload-section">
        <div className="file-input-wrapper">
          <input
            id="file-input"
            type="file"
            accept=".csv"
            onChange={handleFileChange}
            disabled={uploading}
            className="file-input"
          />
          <label htmlFor="file-input" className="file-input-label">
            {file ? `${file.name}` : 'Choose CSV File'}
          </label>
        </div>

        <button
          onClick={handleUpload}
          disabled={!file || uploading}
          className={`upload-button ${!file || uploading ? 'disabled' : ''}`}
        >
          {uploading ? 'Uploading...' : 'Upload'}
        </button>
      </div>

      {uploadStatus && (
        <div className={`status-message ${uploadStatus.type}`}>
          {uploadStatus.message}
        </div>
      )}
    </div>
  );
}

export default FileUpload;
