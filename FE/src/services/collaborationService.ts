import { apiRequest } from './api';
import { Collaboration } from '../types';

export const collaborationService = {
  getCollaborations: async (): Promise<Collaboration[]> => {
    return apiRequest<Collaboration[]>('/colleagues/collaborations');
  },
};
