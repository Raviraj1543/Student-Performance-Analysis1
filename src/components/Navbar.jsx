import { Search, Bell, Settings, UserRoundPlus } from 'lucide-react';
import { useState } from 'react';
import './Navbar.css';

export default function Navbar({ onSearch, searchValue, pendingProfiles = [], role }) {
    const [showNotifications, setShowNotifications] = useState(false);
    const today = new Date().toLocaleDateString('en-US', {
        weekday: 'long', year: 'numeric', month: 'long', day: 'numeric'
    });
    const canSeeIntake = role === 'teacher' || role === 'admin';

    return (
        <header className="navbar">
            <div className="navbar-left">
                <div className="navbar-search">
                    <Search size={16} />
                    <input
                        type="text"
                        placeholder="Search students, subjects..."
                        value={searchValue || ''}
                        onChange={(e) => onSearch?.(e.target.value)}
                    />
                </div>
            </div>

            <div className="navbar-right">
                <span className="navbar-date">{today}</span>
                {canSeeIntake && (
                    <div className="navbar-notification-wrap">
                        <button
                            className="navbar-icon-btn"
                            title="Notifications"
                            onClick={() => setShowNotifications((current) => !current)}
                        >
                            <Bell size={20} />
                            {pendingProfiles.length > 0 && <span className="navbar-badge">{pendingProfiles.length}</span>}
                        </button>
                        {showNotifications && (
                            <div className="navbar-notification-panel">
                                <div className="navbar-notification-header">
                                    <div>
                                        <h4>Student Intake Queue</h4>
                                        <p>{pendingProfiles.length} student profile{pendingProfiles.length === 1 ? '' : 's'} waiting for faculty details</p>
                                    </div>
                                </div>
                                {pendingProfiles.length === 0 ? (
                                    <div className="navbar-notification-empty">
                                        No new student registrations are waiting right now.
                                    </div>
                                ) : (
                                    pendingProfiles.slice(0, 5).map((student) => (
                                        <div key={student.studentId} className="navbar-notification-item">
                                            <div className="navbar-notification-icon">
                                                <UserRoundPlus size={16} />
                                            </div>
                                            <div>
                                                <strong>{student.name}</strong>
                                                <p>{student.studentId} · {student.department || 'Department pending'}</p>
                                            </div>
                                        </div>
                                    ))
                                )}
                            </div>
                        )}
                    </div>
                )}
                <button className="navbar-icon-btn" title="Settings">
                    <Settings size={20} />
                </button>
            </div>
        </header>
    );
}
