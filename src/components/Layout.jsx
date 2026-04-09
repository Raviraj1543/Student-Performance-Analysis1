import { useEffect, useState } from 'react';
import { useLocation } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { getPendingStudentProfiles } from '../services/api';
import Sidebar from './Sidebar';
import Navbar from './Navbar';
import './Layout.css';

export default function Layout({ children }) {
    const [search, setSearch] = useState('');
    const [pendingProfiles, setPendingProfiles] = useState([]);
    const { currentUser, role } = useAuth();
    const location = useLocation();
    const userName = currentUser?.name || (role === 'teacher' ? 'Teacher' : 'Student');

    useEffect(() => {
        if (role !== 'teacher' && role !== 'admin') {
            setPendingProfiles([]);
            return;
        }

        let active = true;

        const fetchPendingProfiles = async () => {
            try {
                const data = await getPendingStudentProfiles();
                if (active) {
                    setPendingProfiles(Array.isArray(data) ? data : []);
                }
            } catch (error) {
                if (active) {
                    setPendingProfiles([]);
                }
            }
        };

        fetchPendingProfiles();
        window.addEventListener('student-intake-updated', fetchPendingProfiles);

        return () => {
            active = false;
            window.removeEventListener('student-intake-updated', fetchPendingProfiles);
        };
    }, [role, location.pathname]);

    return (
        <div className="layout">
            <Sidebar role={role} userName={userName} />
            <Navbar onSearch={setSearch} searchValue={search} pendingProfiles={pendingProfiles} role={role} />
            <main className="layout-main">
                {children}
            </main>
        </div>
    );
}
