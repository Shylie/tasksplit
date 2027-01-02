import { useRef, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../api';
import './Profile.css';

function getStoredUser() {
  try {
    const raw = localStorage.getItem('user') || sessionStorage.getItem('user');
    return raw ? JSON.parse(raw) : null;
  } catch {
    return null;
  }
}

function saveStoredUser(user) {
  const storage = localStorage.getItem('token') ? localStorage : sessionStorage;
  storage.setItem('user', JSON.stringify(user));
}

function getInitials(name) {
  if (!name) return 'U';
  const parts = name.trim().split(/\s+/);
  if (parts.length >= 2) {
    return (parts[0][0] + parts[1][0]).toUpperCase();
  }
  return parts[0].slice(0, 2).toUpperCase();
}

function Profile() {
  const navigate = useNavigate();
  const fileInputRef = useRef(null);
  const storedUser = getStoredUser();

  const [savedUser, setSavedUser] = useState(
    storedUser || {
      username: '',
      email: '',
      role: 'Member',
      tasksCompleted: 0,
      workareas: [],
      avatarUrl: '',
    }
  );

  const [editingInfo, setEditingInfo] = useState(false);
  const [username, setUsername] = useState(storedUser?.username || '');
  const [email, setEmail] = useState(storedUser?.email || '');
  const [infoErrors, setInfoErrors] = useState({});
  const [infoMessage, setInfoMessage] = useState({ type: '', text: '' });
  const [savingInfo, setSavingInfo] = useState(false);

  const [editingPw, setEditingPw] = useState(false);
  const [currentPassword, setCurrentPassword] = useState('');
  const [newPassword, setNewPassword] = useState('');
  const [confirmPassword, setConfirmPassword] = useState('');
  const [showPasswords, setShowPasswords] = useState(false);
  const [pwErrors, setPwErrors] = useState({});
  const [pwMessage, setPwMessage] = useState({ type: '', text: '' });
  const [savingPw, setSavingPw] = useState(false);

  const [confirmDelete, setConfirmDelete] = useState(false);
  const [deleting, setDeleting] = useState(false);
  const [deleteError, setDeleteError] = useState('');

  const handlePhotoChange = (e) => {
    const file = e.target.files?.[0];
    if (!file) return;

    const reader = new FileReader();
    reader.onload = () => {
      const updated = { ...savedUser, avatarUrl: reader.result };
      setSavedUser(updated);
      saveStoredUser(updated);
    };
    reader.readAsDataURL(file);
    e.target.value = '';
  };

  const handleRemovePhoto = () => {
    const updated = { ...savedUser, avatarUrl: '' };
    setSavedUser(updated);
    saveStoredUser(updated);
  };

  const startEditInfo = () => {
    setUsername(savedUser.username || '');
    setEmail(savedUser.email || '');
    setInfoErrors({});
    setInfoMessage({ type: '', text: '' });
    setEditingInfo(true);
  };

  const cancelEditInfo = () => {
    setUsername(savedUser.username || '');
    setEmail(savedUser.email || '');
    setInfoErrors({});
    setInfoMessage({ type: '', text: '' });
    setEditingInfo(false);
  };

  const validateInfo = () => {
    const next = {};
    if (!username.trim()) {
      next.username = 'Username is required';
    }
    if (!email.trim()) {
      next.email = 'Email is required';
    } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
      next.email = 'Enter a valid email';
    }
    setInfoErrors(next);
    return Object.keys(next).length === 0;
  };

  const handleSaveInfo = async (e) => {
    e.preventDefault();
    setInfoMessage({ type: '', text: '' });
    if (!validateInfo()) return;

    setSavingInfo(true);
    try {
      const payload = {
        username: username.trim(),
        email: email.trim(),
      };
      const res = await api.put('/users/me', payload);
      const updated = { ...savedUser, ...(res.data || payload) };
      setSavedUser(updated);
      saveStoredUser(updated);
      setEditingInfo(false);
      setInfoMessage({ type: 'success', text: 'Profile updated.' });
    } catch (err) {
      setInfoMessage({
        type: 'error',
        text: err.response?.data?.message || 'Could not update profile.',
      });
    } finally {
      setSavingInfo(false);
    }
  };

  const startEditPw = () => {
    setCurrentPassword('');
    setNewPassword('');
    setConfirmPassword('');
    setPwErrors({});
    setPwMessage({ type: '', text: '' });
    setEditingPw(true);
  };

  const cancelEditPw = () => {
    setCurrentPassword('');
    setNewPassword('');
    setConfirmPassword('');
    setPwErrors({});
    setPwMessage({ type: '', text: '' });
    setEditingPw(false);
  };

  const validatePassword = () => {
    const next = {};
    if (!currentPassword) {
      next.currentPassword = 'Current password is required';
    }
    if (!newPassword) {
      next.newPassword = 'New password is required';
    } else if (newPassword.length < 6) {
      next.newPassword = 'Must be at least 6 characters';
    }
    if (!confirmPassword) {
      next.confirmPassword = 'Confirm your new password';
    } else if (confirmPassword !== newPassword) {
      next.confirmPassword = 'Passwords do not match';
    }
    setPwErrors(next);
    return Object.keys(next).length === 0;
  };

  const handleUpdatePassword = async (e) => {
    e.preventDefault();
    setPwMessage({ type: '', text: '' });
    if (!validatePassword()) return;

    setSavingPw(true);
    try {
      await api.put('/users/me/password', {
        currentPassword,
        newPassword,
      });
      setCurrentPassword('');
      setNewPassword('');
      setConfirmPassword('');
      setEditingPw(false);
      setPwMessage({ type: 'success', text: 'Password updated.' });
    } catch (err) {
      setPwMessage({
        type: 'error',
        text: err.response?.data?.message || 'Could not update password.',
      });
    } finally {
      setSavingPw(false);
    }
  };

  const clearSession = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    sessionStorage.removeItem('token');
    sessionStorage.removeItem('user');
  };

  const handleLogout = () => {
    clearSession();
    navigate('/login');
  };

  const handleDeleteAccount = async () => {
    setDeleteError('');
    setDeleting(true);
    try {
      await api.delete('/users/me');
      clearSession();
      navigate('/login');
    } catch (err) {
      setDeleteError(
        err.response?.data?.message || 'Could not delete account.'
      );
    } finally {
      setDeleting(false);
    }
  };

  const workareas = savedUser.workareas || [];
  const roleLabel = savedUser.role || 'Member';
  const tasksCompleted = savedUser.tasksCompleted ?? 0;

  return (
    <div className="profile-page">
      <div className="profile-header">
        <h1 className="profile-title">Profile</h1>
        <p className="profile-subtitle">
          View and manage your account settings.
        </p>
      </div>

      <div className="profile-card profile-summary">
        <div className="profile-summary-left">
          <div className="avatar-wrap">
            {savedUser.avatarUrl ? (
              <img
                src={savedUser.avatarUrl}
                alt="Profile"
                className="avatar-img"
              />
            ) : (
              getInitials(savedUser.username)
            )}
          </div>

          <div>
            <div className="profile-name-row">
              <span className="profile-name">
                {savedUser.username || 'Your Account'}
              </span>
              <span className="role-badge">{roleLabel}</span>
            </div>
            {savedUser.email && (
              <div className="profile-email">{savedUser.email}</div>
            )}

            <div className="photo-actions">
              <input
                ref={fileInputRef}
                type="file"
                accept="image/*"
                onChange={handlePhotoChange}
                hidden
              />
              <button
                type="button"
                className="btn-photo"
                onClick={() => fileInputRef.current?.click()}
              >
                {savedUser.avatarUrl ? 'Change photo' : 'Upload photo'}
              </button>
              {savedUser.avatarUrl && (
                <button
                  type="button"
                  className="btn-photo-remove"
                  onClick={handleRemovePhoto}
                >
                  Remove
                </button>
              )}
            </div>
          </div>
        </div>

        <div className="profile-stat">
          <div className="profile-stat-value">{tasksCompleted}</div>
          <div className="profile-stat-label">Tasks completed</div>
        </div>
      </div>

      <div className="profile-card">
        <div className="card-header">
          <h2 className="section-title">Account Information</h2>
          {!editingInfo && (
            <button type="button" className="btn-edit" onClick={startEditInfo}>
              Edit
            </button>
          )}
        </div>

        {infoMessage.text && (
          <div className={`form-message ${infoMessage.type}`}>
            {infoMessage.text}
          </div>
        )}

        {!editingInfo ? (
          <div className="info-grid">
            <div>
              <div className="info-label">Username</div>
              <div className="info-value">{savedUser.username || '—'}</div>
            </div>
            <div>
              <div className="info-label">Email</div>
              <div className="info-value">{savedUser.email || '—'}</div>
            </div>
            <div>
              <div className="info-label">Role</div>
              <div className="info-value">{roleLabel}</div>
            </div>
          </div>
        ) : (
          <form onSubmit={handleSaveInfo} noValidate>
            <div className="form-row">
              <div className="profile-field">
                <label htmlFor="profile-username">Username</label>
                <input
                  id="profile-username"
                  type="text"
                  placeholder="Your username"
                  value={username}
                  onChange={(e) => {
                    setUsername(e.target.value);
                    if (infoErrors.username) {
                      setInfoErrors({ ...infoErrors, username: '' });
                    }
                  }}
                  className={infoErrors.username ? 'input-error' : ''}
                  disabled={savingInfo}
                />
                {infoErrors.username && (
                  <span className="profile-field-error">
                    {infoErrors.username}
                  </span>
                )}
              </div>

              <div className="profile-field">
                <label htmlFor="profile-email">Email</label>
                <input
                  id="profile-email"
                  type="email"
                  placeholder="you@example.com"
                  value={email}
                  onChange={(e) => {
                    setEmail(e.target.value);
                    if (infoErrors.email) {
                      setInfoErrors({ ...infoErrors, email: '' });
                    }
                  }}
                  className={infoErrors.email ? 'input-error' : ''}
                  disabled={savingInfo}
                />
                {infoErrors.email && (
                  <span className="profile-field-error">
                    {infoErrors.email}
                  </span>
                )}
              </div>
            </div>

            <div className="profile-field">
              <label htmlFor="profile-role">Role</label>
              <input id="profile-role" type="text" value={roleLabel} disabled />
            </div>

            <div className="card-actions">
              <button type="submit" className="btn-save" disabled={savingInfo}>
                {savingInfo ? 'Saving...' : 'Save changes'}
              </button>
              <button
                type="button"
                className="btn-cancel"
                onClick={cancelEditInfo}
                disabled={savingInfo}
              >
                Cancel
              </button>
            </div>
          </form>
        )}
      </div>

      <div className="profile-card">
        <div className="card-header">
          <h2 className="section-title">Password</h2>
          {!editingPw && (
            <button type="button" className="btn-edit" onClick={startEditPw}>
              Edit
            </button>
          )}
        </div>

        {pwMessage.text && (
          <div className={`form-message ${pwMessage.type}`}>
            {pwMessage.text}
          </div>
        )}

        {!editingPw ? (
          <div>
            <div className="info-label">Current password</div>
            <div className="info-value">••••••••••</div>
          </div>
        ) : (
          <form onSubmit={handleUpdatePassword} noValidate>
            <div className="profile-field">
              <label htmlFor="current-password">Current password</label>
              <div className="password-wrap">
                <input
                  id="current-password"
                  type={showPasswords ? 'text' : 'password'}
                  placeholder="Enter current password"
                  value={currentPassword}
                  onChange={(e) => {
                    setCurrentPassword(e.target.value);
                    if (pwErrors.currentPassword) {
                      setPwErrors({ ...pwErrors, currentPassword: '' });
                    }
                  }}
                  className={pwErrors.currentPassword ? 'input-error' : ''}
                  disabled={savingPw}
                />
                <button
                  type="button"
                  className="password-show-btn"
                  onClick={() => setShowPasswords(!showPasswords)}
                >
                  {showPasswords ? 'Hide' : 'Show'}
                </button>
              </div>
              {pwErrors.currentPassword && (
                <span className="profile-field-error">
                  {pwErrors.currentPassword}
                </span>
              )}
            </div>

            <div className="form-row">
              <div className="profile-field">
                <label htmlFor="new-password">New password</label>
                <input
                  id="new-password"
                  type={showPasswords ? 'text' : 'password'}
                  placeholder="Enter new password"
                  value={newPassword}
                  onChange={(e) => {
                    setNewPassword(e.target.value);
                    if (pwErrors.newPassword) {
                      setPwErrors({ ...pwErrors, newPassword: '' });
                    }
                  }}
                  className={pwErrors.newPassword ? 'input-error' : ''}
                  disabled={savingPw}
                />
                {pwErrors.newPassword && (
                  <span className="profile-field-error">
                    {pwErrors.newPassword}
                  </span>
                )}
              </div>

              <div className="profile-field">
                <label htmlFor="confirm-password">Confirm new password</label>
                <input
                  id="confirm-password"
                  type={showPasswords ? 'text' : 'password'}
                  placeholder="Re-enter new password"
                  value={confirmPassword}
                  onChange={(e) => {
                    setConfirmPassword(e.target.value);
                    if (pwErrors.confirmPassword) {
                      setPwErrors({ ...pwErrors, confirmPassword: '' });
                    }
                  }}
                  className={pwErrors.confirmPassword ? 'input-error' : ''}
                  disabled={savingPw}
                />
                {pwErrors.confirmPassword && (
                  <span className="profile-field-error">
                    {pwErrors.confirmPassword}
                  </span>
                )}
              </div>
            </div>

            <div className="card-actions">
              <button type="submit" className="btn-save" disabled={savingPw}>
                {savingPw ? 'Updating...' : 'Update password'}
              </button>
              <button
                type="button"
                className="btn-cancel"
                onClick={cancelEditPw}
                disabled={savingPw}
              >
                Cancel
              </button>
            </div>
          </form>
        )}
      </div>

      <div className="profile-card">
        <div className="card-header">
          <h2 className="section-title">Workareas</h2>
        </div>

        {workareas.length === 0 ? (
          <p className="empty-text">You are not in any workareas yet.</p>
        ) : (
          <ul className="workarea-list">
            {workareas.map((wa) => (
              <li key={wa.id || wa.name} className="workarea-item">
                <span className="workarea-name">{wa.name}</span>
                {wa.role && <span className="role-badge">{wa.role}</span>}
              </li>
            ))}
          </ul>
        )}
      </div>

      <div className="profile-card">
        <div className="action-row">
          <div>
            <h3>Log out</h3>
            <p>Sign out of your account on this device.</p>
          </div>
          <button type="button" className="btn-outline" onClick={handleLogout}>
            Log out
          </button>
        </div>

        <div className="action-row">
          <div>
            <h3>Delete account</h3>
            <p>Permanently remove your account and all data.</p>
          </div>
          {!confirmDelete && (
            <button
              type="button"
              className="btn-danger-outline"
              onClick={() => {
                setDeleteError('');
                setConfirmDelete(true);
              }}
            >
              Delete account
            </button>
          )}
        </div>

        {confirmDelete && (
          <div className="delete-confirm">
            <p>Are you sure you want to delete your account? This cannot be undone.</p>
            {deleteError && (
              <div className="form-message error">{deleteError}</div>
            )}
            <div className="card-actions">
              <button
                type="button"
                className="btn-danger"
                onClick={handleDeleteAccount}
                disabled={deleting}
              >
                {deleting ? 'Deleting...' : 'Confirm delete'}
              </button>
              <button
                type="button"
                className="btn-cancel"
                onClick={() => {
                  setConfirmDelete(false);
                  setDeleteError('');
                }}
                disabled={deleting}
              >
                Cancel
              </button>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}

export default Profile;
