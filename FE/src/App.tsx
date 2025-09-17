import React, { useState } from 'react';
import './App.css';
import { FileUpload, CollaborationsTable } from './components';
import { UploadResponse } from './types';

function App() {
  const [refreshTrigger, setRefreshTrigger] = useState<number>(0);

  const handleUploadSuccess = (result: UploadResponse): void => {
    console.log('Upload successful:', result);
    // Trigger table refresh by incrementing the trigger
    setRefreshTrigger(prev => prev + 1);
  };

  const handleUploadError = (error: Error): void => {
    console.error('Upload error:', error);
  };

  return (
    <div className="App">
      <main className="App-main">
        <FileUpload 
          onUploadSuccess={handleUploadSuccess}
          onUploadError={handleUploadError}
        />
        
        <CollaborationsTable 
          refreshTrigger={refreshTrigger}
        />
      </main>
    </div>
  );
}

export default App;
