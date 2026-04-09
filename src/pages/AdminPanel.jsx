import { useState, useEffect } from 'react';
import { Plus, Users } from 'lucide-react';
import { useAuth } from '../context/AuthContext';
import { createFaculty, getAllUsers } from '../services/api';
import '../styles/AdminPanel.css';

export default function AdminPanel() {
    const { currentUser } = useAuth();
    const user = currentUser || JSON.parse(localStorage.getItem('authUser') || '{}');
    const [showFacultyForm, setShowFacultyForm] = useState(false);
    const [faculties, setFaculties] = useState([]);

    const [formData, setFormData] = useState({
        name: '',
        email: '',
        password: '',
        department: ''
    });

    useEffect(() => {
        fetchFaculties();
    }, []);

    const handleCreateFaculty = async (e) => {
        e.preventDefault();

        if (user.role !== 'admin') {
            alert('Only admins can create faculty accounts');
            return;
        }

        try {
            const result = await createFaculty(
                user.email || user.id,
                formData.name,
                formData.email,
                formData.password,
                formData.department
            );
            if (result.success) {
                alert(`Faculty created successfully!\nFaculty ID: ${result.facultyId}`);
                setFormData({
                    name: '',
                    email: '',
                    password: '',
                    department: ''
                });
                setShowFacultyForm(false);
                // Refresh faculty list
                fetchFaculties();
            } else {
                alert('Error: ' + result.message);
            }
        } catch (error) {
            console.error('Error creating faculty:', error);
            const message = error?.response?.data?.message || error?.message || 'Failed to create faculty account';
            alert(message);
        }
    };

    const fetchFaculties = async () => {
        try {
            const data = await getAllUsers();
            const facultyList = data.filter(u => u.role === 'teacher');
            setFaculties(facultyList);
        } catch (error) {
            console.error('Error fetching faculties:', error);
        }
    };

    if (user.role !== 'admin') {
        return (
            <div className="admin-panel">
                <div className="access-denied">
                    <h1>Access Denied</h1>
                    <p>You need admin privileges to access this panel.</p>
                </div>
            </div>
        );
    }

    return (
        <div className="admin-panel">
            <div className="ap-header">
                <div>
                    <h1>Admin Panel</h1>
                    <p>Manage faculty accounts and system users</p>
                </div>
                <button className="btn btn-primary" onClick={() => setShowFacultyForm(true)}>
                    <Plus size={18} /> Create Faculty
                </button>
            </div>

            {showFacultyForm && (
                <div className="form-modal">
                    <div className="form-container">
                        <h2>Create Faculty Account</h2>
                        <form onSubmit={handleCreateFaculty}>
                            <div className="form-group">
                                <label>Faculty Name *</label>
                                <input
                                    type="text"
                                    value={formData.name}
                                    onChange={(e) => setFormData({ ...formData, name: e.target.value })}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Email *</label>
                                <input
                                    type="email"
                                    value={formData.email}
                                    onChange={(e) => setFormData({ ...formData, email: e.target.value })}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Password *</label>
                                <input
                                    type="password"
                                    value={formData.password}
                                    onChange={(e) => setFormData({ ...formData, password: e.target.value })}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Department *</label>
                                <input
                                    type="text"
                                    value={formData.department}
                                    onChange={(e) => setFormData({ ...formData, department: e.target.value })}
                                    placeholder="e.g., Computer Science, Mathematics"
                                    required
                                />
                            </div>
                            <div className="form-actions">
                                <button type="submit" className="btn btn-primary">
                                    Create Faculty
                                </button>
                                <button type="button" className="btn btn-secondary" onClick={() => setShowFacultyForm(false)}>
                                    Cancel
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            )}

            <div className="admin-stats">
                <div className="stat-card">
                    <Users size={24} />
                    <div>
                        <h3>Total Faculties</h3>
                        <p className="stat-value">{faculties.length}</p>
                    </div>
                </div>
            </div>

            <div className="faculties-section">
                <h2>Active Faculties</h2>
                <div className="faculties-grid">
                    {faculties.length > 0 ? (
                        faculties.map(faculty => (
                            <div key={faculty.id} className="faculty-card">
                                <div className="fc-header">
                                    <h3>{faculty.name}</h3>
                                    <span className="faculty-id">{faculty.facultyId}</span>
                                </div>
                                <p className="fc-email">{faculty.email}</p>
                                <p className="fc-dept">Dept: {faculty.department}</p>
                            </div>
                        ))
                    ) : (
                        <div className="no-faculties">
                            <p>No faculty accounts yet. Create one to get started!</p>
                        </div>
                    )}
                </div>
            </div>
        </div>
    );
}
