import axios from 'axios';

const api = axios.create({
    baseURL: import.meta.env.VITE_API_URL || '/api',
});

api.interceptors.response.use(
    (response) => response,
    (error) => {
        console.error('API Error:', error.response?.status, error.message);
        return Promise.reject(error);
    }
);

export const loginUser = async (identifier, password) => {
    const response = await api.post('/auth/login', { identifier, password });
    return response.data;
};

export const signupUser = async (name, email, password, role) => {
    const response = await api.post('/auth/signup', { name, email, password, role });
    return response.data;
};

export const signupStudent = async (name, email, password, department) => {
    const response = await api.post('/auth/signup', {
        name,
        email,
        password,
        role: 'student',
        department,
    });
    return response.data;
};

export const getAllUsers = async () => {
    const response = await api.get('/auth/users');
    return response.data;
};

export const createFaculty = async (adminId, name, email, password, department) => {
    const response = await api.post('/auth/create-faculty', {
        adminId,
        name,
        email,
        password,
        department,
    });
    return response.data;
};

export const getStudents = async () => {
    const response = await api.get('/students');
    return response.data;
};

export const getPendingStudentProfiles = async () => {
    const response = await api.get('/students/pending-profiles');
    return response.data;
};

export const getStudentById = async (id) => {
    const response = await api.get(`/students/${id}`);
    return response.data;
};

export const addStudent = async (student) => {
    const response = await api.post('/students', student);
    return response.data;
};

export const updateStudent = async (id, student) => {
    const response = await api.put(`/students/${id}`, student);
    return response.data;
};

export const deleteStudent = async (id) => {
    const response = await api.delete(`/students/${id}`);
    return response.data;
};

export const analyzeStudent = async (studentId) => {
    const response = await api.get(`/students/analyze/${studentId}`);
    return response.data;
};

export default api;
