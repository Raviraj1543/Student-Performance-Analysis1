import { useEffect, useMemo, useState } from 'react';
import { Search, ArrowUpDown } from 'lucide-react';
import { getStudents } from '../services/api';
import './StudentTable.css';

const avatarColors = [
    '#6366F1', '#8B5CF6', '#EC4899', '#3B82F6',
    '#10B981', '#F59E0B', '#EF4444', '#06B6D4',
];

export default function StudentTable() {
    const [students, setStudents] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState('');
    const [search, setSearch] = useState('');
    const [sortBy, setSortBy] = useState('name');
    const [sortDir, setSortDir] = useState('asc');

    useEffect(() => {
        const fetchStudents = async () => {
            try {
                setLoading(true);
                setError('');

                const data = await getStudents();
                setStudents(data);
            } catch (err) {
                console.error('Error fetching students:', err);
                setError('Unable to load students right now. Please try again.');
            } finally {
                setLoading(false);
            }
        };

        fetchStudents();
    }, []);

    const handleSort = (key) => {
        if (sortBy === key) {
            setSortDir((currentDir) => (currentDir === 'asc' ? 'desc' : 'asc'));
            return;
        }

        setSortBy(key);
        setSortDir('asc');
    };

    const filteredStudents = useMemo(() => {
        let list = [...students];

        if (search) {
            const query = search.toLowerCase();

            list = list.filter((student) =>
                student.name.toLowerCase().includes(query) ||
                student.email.toLowerCase().includes(query) ||
                student.studentId.toLowerCase().includes(query)
            );
        }

        list.sort((a, b) => {
            let valueA = '';
            let valueB = '';

            switch (sortBy) {
                case 'studentId':
                    valueA = a.studentId;
                    valueB = b.studentId;
                    break;
                case 'email':
                    valueA = a.email;
                    valueB = b.email;
                    break;
                case 'grade':
                    valueA = `${a.grade || ''} ${a.section || ''}`.trim();
                    valueB = `${b.grade || ''} ${b.section || ''}`.trim();
                    break;
                case 'rollNo':
                    valueA = a.rollNo || '';
                    valueB = b.rollNo || '';
                    break;
                case 'attendance':
                    valueA = a.attendance;
                    valueB = b.attendance;
                    break;
                case 'name':
                default:
                    valueA = a.name;
                    valueB = b.name;
                    break;
            }

            if (typeof valueA === 'string') {
                return sortDir === 'asc'
                    ? valueA.localeCompare(valueB)
                    : valueB.localeCompare(valueA);
            }

            return sortDir === 'asc' ? valueA - valueB : valueB - valueA;
        });

        return list;
    }, [students, search, sortBy, sortDir]);

    return (
        <div className="student-table-wrapper">
            <div className="student-table-header">
                <h3>Students ({filteredStudents.length})</h3>

                <div className="student-table-search">
                    <Search size={14} />
                    <input
                        placeholder="Search by name, email or student ID..."
                        value={search}
                        onChange={(event) => setSearch(event.target.value)}
                    />
                </div>
            </div>

            <div style={{ overflowX: 'auto' }}>
                {loading && <p style={{ padding: '20px 24px' }}>Loading students...</p>}

                {!loading && error && (
                    <p style={{ padding: '20px 24px', color: '#dc2626' }}>{error}</p>
                )}

                {!loading && !error && filteredStudents.length === 0 && (
                    <p style={{ padding: '20px 24px' }}>No students found.</p>
                )}

                {!loading && !error && filteredStudents.length > 0 && (
                    <table className="student-table">
                        <thead>
                            <tr>
                                <th onClick={() => handleSort('name')}>
                                    Name <ArrowUpDown size={12} />
                                </th>
                                <th onClick={() => handleSort('studentId')}>
                                    Student ID <ArrowUpDown size={12} />
                                </th>
                                <th onClick={() => handleSort('email')}>
                                    Email <ArrowUpDown size={12} />
                                </th>
                                <th onClick={() => handleSort('grade')}>
                                    Grade <ArrowUpDown size={12} />
                                </th>
                                <th onClick={() => handleSort('rollNo')}>
                                    Roll No <ArrowUpDown size={12} />
                                </th>
                                <th onClick={() => handleSort('attendance')}>
                                    Attendance <ArrowUpDown size={12} />
                                </th>
                            </tr>
                        </thead>

                        <tbody>
                            {filteredStudents.map((student, index) => (
                                <tr key={student.id}>
                                    <td>
                                        <span
                                            className="student-table-avatar"
                                            style={{ background: avatarColors[index % avatarColors.length] }}
                                        >
                                            {student.name.charAt(0)}
                                        </span>
                                        <span className="student-table-name">{student.name}</span>
                                    </td>
                                    <td>{student.studentId}</td>
                                    <td>{student.email}</td>
                                    <td>{student.grade} {student.section}</td>
                                    <td>{student.rollNo}</td>
                                    <td>
                                        <strong>{student.attendance}%</strong>
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                )}
            </div>
        </div>
    );
}
