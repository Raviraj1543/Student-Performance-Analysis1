import { useState, useEffect } from 'react';
import { Plus, Edit2, Trash2, Eye, Search, UserRoundPlus } from 'lucide-react';
import { addStudent, analyzeStudent, deleteStudent, getPendingStudentProfiles, getStudents, updateStudent } from '../services/api';
import '../styles/FacultyStudentManager.css';

export default function FacultyStudentManager() {
    const [students, setStudents] = useState([]);
    const [pendingProfiles, setPendingProfiles] = useState([]);
    const [showForm, setShowForm] = useState(false);
    const [editingId, setEditingId] = useState(null);
    const [selectedPendingStudentId, setSelectedPendingStudentId] = useState('');
    const [searchQuery, setSearchQuery] = useState('');
    const [selectedStudent, setSelectedStudent] = useState(null);
    const [showAnalysis, setShowAnalysis] = useState(false);
    const user = JSON.parse(localStorage.getItem('authUser') || '{}');

    const [formData, setFormData] = useState({
        name: '',
        email: '',
        studentId: '',
        grade: '',
        section: '',
        rollNo: '',
        department: '',
        attendance: 0
    });

    useEffect(() => {
        fetchStudents();
        fetchPendingProfiles();
    }, []);

    const fetchStudents = async () => {
        try {
            const data = await getStudents();
            setStudents(Array.isArray(data) ? data : []);
        } catch (error) {
            console.error('Error fetching students:', error);
        }
    };

    const fetchPendingProfiles = async () => {
        try {
            const data = await getPendingStudentProfiles();
            setPendingProfiles(Array.isArray(data) ? data : []);
        } catch (error) {
            console.error('Error fetching pending student profiles:', error);
        }
    };

    const resetForm = () => {
        setFormData({
            name: '',
            email: '',
            studentId: '',
            grade: '',
            section: '',
            rollNo: '',
            department: '',
            attendance: 0
        });
        setEditingId(null);
        setSelectedPendingStudentId('');
    };

    const handleAddStudent = async (e) => {
        e.preventDefault();
        try {
            const result = await addStudent({
                ...formData,
                studentId: formData.studentId || undefined,
                facultyId: user.facultyId || user.id,
                attendance: parseInt(formData.attendance, 10)
            });
            if (result?.id) {
                resetForm();
                setShowForm(false);
                fetchStudents();
                fetchPendingProfiles();
                window.dispatchEvent(new Event('student-intake-updated'));
                alert('Student added successfully!');
            }
        } catch (error) {
            console.error('Error adding student:', error);
        }
    };

    const handleUpdateStudent = async (e) => {
        e.preventDefault();
        try {
            const result = await updateStudent(editingId, {
                ...formData,
                facultyId: user.facultyId || user.id,
                attendance: parseInt(formData.attendance, 10)
            });
            if (result?.id) {
                resetForm();
                setShowForm(false);
                fetchStudents();
                alert('Student updated successfully!');
            }
        } catch (error) {
            console.error('Error updating student:', error);
        }
    };

    const handleEditClick = (student) => {
        setEditingId(student.id);
        setFormData({
            name: student.name,
            email: student.email,
            studentId: student.studentId || '',
            grade: student.grade || '',
            section: student.section || '',
            rollNo: student.rollNo || '',
            department: student.department || '',
            attendance: student.attendance || 0
        });
        setShowForm(true);
    };

    const handleDeleteStudent = async (id) => {
        if (window.confirm('Are you sure you want to delete this student?')) {
            try {
                const result = await deleteStudent(id);
                if (result?.success !== false) {
                    fetchStudents();
                    alert('Student deleted successfully!');
                }
            } catch (error) {
                console.error('Error deleting student:', error);
            }
        }
    };

    const handlePendingProfileSelect = (studentId) => {
        const selected = pendingProfiles.find((student) => student.studentId === studentId);
        setSelectedPendingStudentId(studentId);
        if (!selected) {
            return;
        }

        setEditingId(null);
        setFormData({
            name: selected.name,
            email: selected.email,
            studentId: selected.studentId,
            grade: '',
            section: '',
            rollNo: '',
            department: selected.department || '',
            attendance: 0
        });
        setShowForm(true);
    };

    const handleAnalyzeStudent = async (studentId) => {
        try {
            const result = await analyzeStudent(studentId);
            if (result.success) {
                setSelectedStudent(result.data);
                setShowAnalysis(true);
            }
        } catch (error) {
            console.error('Error analyzing student:', error);
        }
    };

    const filteredStudents = students.filter(student =>
        student.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
        student.studentId.toLowerCase().includes(searchQuery.toLowerCase())
    );

    return (
        <div className="faculty-manager">
            <div className="fm-header">
                <div>
                    <h1>Student Management</h1>
                    <p>Manage profiles, complete intake details, and keep student analysis ready for faculty review.</p>
                </div>
                <button className="btn btn-primary" onClick={() => {
                    resetForm();
                    setShowForm(true);
                }}>
                    <Plus size={18} /> Add New Student
                </button>
            </div>

            <div className="intake-banner">
                <div className="intake-banner-copy">
                    <div className="intake-banner-icon">
                        <UserRoundPlus size={20} />
                    </div>
                    <div>
                        <h2>Student intake queue</h2>
                        <p>{pendingProfiles.length} newly registered student{pendingProfiles.length === 1 ? '' : 's'} need faculty profile completion and analysis details.</p>
                    </div>
                </div>
                <div className="intake-banner-actions">
                    <span className="intake-count">{pendingProfiles.length}</span>
                </div>
            </div>

            {pendingProfiles.length > 0 && (
                <div className="pending-students-grid">
                    {pendingProfiles.map((student) => (
                        <button
                            key={student.studentId}
                            className="pending-student-card"
                            onClick={() => handlePendingProfileSelect(student.studentId)}
                        >
                            <div>
                                <strong>{student.name}</strong>
                                <p>{student.studentId}</p>
                            </div>
                            <span>{student.department || 'Department pending'}</span>
                        </button>
                    ))}
                </div>
            )}

            <div className="search-section">
                <Search size={18} />
                <input
                    type="text"
                    placeholder="Search by name or student ID..."
                    value={searchQuery}
                    onChange={(e) => setSearchQuery(e.target.value)}
                    className="search-input"
                />
            </div>

            {showForm && (
                <div className="form-modal">
                    <div className="form-container">
                        <h2>{editingId ? 'Edit Student' : 'Add New Student'}</h2>
                        <form onSubmit={editingId ? handleUpdateStudent : handleAddStudent}>
                            <div className="form-group">
                                <label>Registered Student *</label>
                                <select
                                    value={selectedPendingStudentId}
                                    onChange={(e) => handlePendingProfileSelect(e.target.value)}
                                    disabled={editingId !== null}
                                >
                                    <option value="">Manual entry / existing student</option>
                                    {pendingProfiles.map((student) => (
                                        <option key={student.studentId} value={student.studentId}>
                                            {student.name} - {student.studentId}
                                        </option>
                                    ))}
                                </select>
                            </div>
                            <div className="form-group">
                                <label>Student Name *</label>
                                <input
                                    type="text"
                                    value={formData.name}
                                    onChange={(e) => setFormData({ ...formData, name: e.target.value })}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Student ID</label>
                                <input
                                    type="text"
                                    value={formData.studentId}
                                    onChange={(e) => setFormData({ ...formData, studentId: e.target.value })}
                                    placeholder="STU1-020"
                                    readOnly={Boolean(selectedPendingStudentId)}
                                />
                            </div>
                            <div className="form-group">
                                <label>Email *</label>
                                <input
                                    type="email"
                                    value={formData.email}
                                    onChange={(e) => setFormData({ ...formData, email: e.target.value })}
                                    required
                                    readOnly={Boolean(selectedPendingStudentId)}
                                />
                            </div>
                            <div className="form-group">
                                <label>Department *</label>
                                <input
                                    type="text"
                                    value={formData.department}
                                    onChange={(e) => setFormData({ ...formData, department: e.target.value })}
                                    placeholder="Computer Science"
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Grade</label>
                                <input
                                    type="text"
                                    value={formData.grade}
                                    onChange={(e) => setFormData({ ...formData, grade: e.target.value })}
                                    placeholder="A, B, C, etc."
                                />
                            </div>
                            <div className="form-group">
                                <label>Section</label>
                                <input
                                    type="text"
                                    value={formData.section}
                                    onChange={(e) => setFormData({ ...formData, section: e.target.value })}
                                    placeholder="A, B, C, etc."
                                />
                            </div>
                            <div className="form-group">
                                <label>Roll No</label>
                                <input
                                    type="text"
                                    value={formData.rollNo}
                                    onChange={(e) => setFormData({ ...formData, rollNo: e.target.value })}
                                />
                            </div>
                            <div className="form-group">
                                <label>Attendance (%)</label>
                                <input
                                    type="number"
                                    min="0"
                                    max="100"
                                    value={formData.attendance}
                                    onChange={(e) => setFormData({ ...formData, attendance: e.target.value })}
                                />
                            </div>
                            <div className="form-actions">
                                <button type="submit" className="btn btn-primary">
                                    {editingId ? 'Update Student' : 'Add Student'}
                                </button>
                                <button type="button" className="btn btn-secondary" onClick={() => setShowForm(false)}>
                                    Cancel
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            )}

            {showAnalysis && selectedStudent && (
                <div className="analysis-modal">
                    <div className="analysis-container">
                        <h2>Student Analysis {selectedStudent.studentId ? `- ${selectedStudent.studentId}` : ''}</h2>
                        <div className="analysis-content">
                            <div className="student-info">
                                <p><strong>Name:</strong> {selectedStudent.name}</p>
                                <p><strong>Email:</strong> {selectedStudent.email}</p>
                                <p><strong>Student ID:</strong> {selectedStudent.studentId}</p>
                                <p><strong>Department:</strong> {selectedStudent.department || 'Not set'}</p>
                                <p><strong>Section:</strong> {selectedStudent.section}</p>
                                <p><strong>Roll No:</strong> {selectedStudent.rollNo}</p>
                            </div>
                            <div className="analysis-data">
                                <div className="analysis-card">
                                    <p><strong>Current Grade:</strong> {selectedStudent.grade}</p>
                                    <p><strong>Attendance:</strong> {selectedStudent.attendance}%</p>
                                </div>
                                <div className="analysis-card">
                                    <p><strong>Attendance Status:</strong></p>
                                    <p style={{
                                        color: selectedStudent.attendance >= 75 ? 'green' : 'red',
                                        fontSize: '16px',
                                        fontWeight: 'bold'
                                    }}>
                                        {selectedStudent.attendance >= 75 ? 'Good ✓' : 'Needs Improvement ⚠️'}
                                    </p>
                                </div>
                            </div>
                        </div>
                        <button className="btn btn-secondary" onClick={() => setShowAnalysis(false)}>
                            Close
                        </button>
                    </div>
                </div>
            )}

            <div className="students-table">
                <table>
                    <thead>
                        <tr>
                            <th>Student ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Department</th>
                            <th>Grade</th>
                            <th>Section</th>
                            <th>Attendance</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        {filteredStudents.map(student => (
                            <tr key={student.id}>
                                <td className="student-id">{student.studentId || '-'}</td>
                                <td>{student.name}</td>
                                <td>{student.email}</td>
                                <td>{student.department || '-'}</td>
                                <td>{student.grade || '-'}</td>
                                <td>{student.section || '-'}</td>
                                <td>
                                    <span className={`attendance ${student.attendance >= 75 ? 'good' : 'warning'}`}>
                                        {student.attendance}%
                                    </span>
                                </td>
                                <td className="actions">
                                    <button
                                        className="btn-icon edit"
                                        onClick={() => handleEditClick(student)}
                                        title="Edit"
                                    >
                                        <Edit2 size={16} />
                                    </button>
                                    <button
                                        className="btn-icon analyze"
                                        onClick={() => handleAnalyzeStudent(student.studentId)}
                                        title="Analyze"
                                    >
                                        <Eye size={16} />
                                    </button>
                                    <button
                                        className="btn-icon delete"
                                        onClick={() => handleDeleteStudent(student.id)}
                                        title="Delete"
                                    >
                                        <Trash2 size={16} />
                                    </button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
                {filteredStudents.length === 0 && (
                    <div className="no-students">
                        <p>No students found. Add a student to get started!</p>
                    </div>
                )}
            </div>
        </div>
    );
}
