import { useState } from 'react';
import { useAuth } from '../context/AuthContext';
import './AdminDashboard.css';

export default function AdminDashboard() {
    const { signup } = useAuth();
    const [name, setName] = useState('');
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState('');
    const [success, setSuccess] = useState('');

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError('');
        setSuccess('');
        setLoading(true);

        try {
            const result = await signup(name.trim(), email.trim(), password, 'teacher');
            if (result.success) {
                setSuccess(`Faculty account created successfully! ID: ${result.facultyId}`);
                setName('');
                setEmail('');
                setPassword('');
            } else {
                setError(result.message);
            }
        } catch (err) {
            setError('Unable to create faculty account. Please try again.');
        }

        setLoading(false);
    };

    return (
        <div className="page-content admin-dashboard">
            <div className="admin-banner">
                <h1>Admin Console</h1>
                <p>Only admins can create faculty accounts. Faculty members can then add student details.</p>
            </div>

            <div className="admin-card">
                <h2>Create Faculty Account</h2>
                <p>Enter the faculty member details and click Create.</p>

                {error && <div className="admin-error">{error}</div>}
                {success && <div className="admin-success">{success}</div>}

                <form className="admin-form" onSubmit={handleSubmit}>
                    <label htmlFor="faculty-name">Full Name</label>
                    <input
                        id="faculty-name"
                        type="text"
                        value={name}
                        onChange={(e) => setName(e.target.value)}
                        placeholder="Jane Doe"
                        required
                    />

                    <label htmlFor="faculty-email">Email Address</label>
                    <input
                        id="faculty-email"
                        type="email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        placeholder="faculty@school.edu"
                        required
                    />

                    <label htmlFor="faculty-password">Password</label>
                    <input
                        id="faculty-password"
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        placeholder="Create a secure password"
                        required
                        minLength={6}
                    />

                    <button type="submit" className="admin-create-btn" disabled={loading}>
                        {loading ? 'Creating...' : 'Create Faculty Account'}
                    </button>
                </form>
            </div>
        </div>
    );
}
