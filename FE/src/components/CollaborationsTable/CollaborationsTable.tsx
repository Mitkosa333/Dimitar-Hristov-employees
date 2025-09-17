import React, { useState, useEffect } from 'react';
import './CollaborationsTable.css';
import { CollaborationsTableProps, Collaboration } from '../../types';
import { collaborationService, ApiError } from '../../services';

function CollaborationsTable({ refreshTrigger }: CollaborationsTableProps) {
  const [collaborations, setCollaborations] = useState<Collaboration[]>([]);
  const [loading, setLoading] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);

  const fetchCollaborations = async (): Promise<void> => {
    setLoading(true);
    setError(null);
    
    try {
      const data = await collaborationService.getCollaborations();
      setCollaborations(data);
    } catch (err) {
      console.error('Error fetching collaborations:', err);
      const errorMessage = err instanceof ApiError ? err.message : 'Unknown error';
      setError(`Failed to load collaborations: ${errorMessage}`);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchCollaborations();
  }, [refreshTrigger]);

  if (loading) {
    return (
      <div className="collaborations-container">
        <div className="loading-spinner">
          <div className="spinner"></div>
          <p>Loading collaborations...</p>
        </div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="collaborations-container">
        <div className="error-message">
          <p>{error}</p>
        </div>
      </div>
    );
  }

  return (
    <div className="collaborations-container">
      {collaborations.length === 0 ? (
        <div className="empty-state">
          <p>No collaborations found. Upload a CSV file to see collaboration data.</p>
        </div>
      ) : (
        <div className="table-wrapper">
          <table className="collaborations-table">
            <thead>
              <tr>
                <th>Employee 1</th>
                <th>Employee 2</th>
                <th>Project ID</th>
                <th>Days Worked</th>
              </tr>
            </thead>
            <tbody>
              {collaborations.map((collaboration, index) => (
                <tr key={`${collaboration.employeeId1}-${collaboration.employeeId2}-${collaboration.projectId}-${index}`}>
                  <td>{collaboration.employeeId1}</td>
                  <td>{collaboration.employeeId2}</td>
                  <td>{collaboration.projectId}</td>
                  <td>{collaboration.daysWorked}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}

export default CollaborationsTable;
