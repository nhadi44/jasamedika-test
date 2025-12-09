-- ============================
-- SEED MASTER DATA
-- ============================

-- Jabatan
INSERT INTO master_jabatan (nama_jabatan, created_at, created_by, updated_at, updated_by) VALUES
('Manager' , CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Supervisor', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Staff', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Admin', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System');

-- Departemen
INSERT INTO master_departemen (nama_departemen, created_at, created_by, updated_at, updated_by) VALUES
('Finance', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('HRD', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('IT', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Produksi', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Marketing', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System');

-- Unit Kerja
INSERT INTO master_unit_kerja (nama_unit_kerja, created_at, created_by, updated_at, updated_by) VALUES
('Head Office', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Branch 1', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Branch 2', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Warehouse', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System');

-- Pendidikan
INSERT INTO master_pendidikan (nama_pendidikan, created_at, created_by, updated_at, updated_by) VALUES
('SMA/SMK', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('D3', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('S1', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('S2', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System');

-- Jenis Kelamin
INSERT INTO master_jenis_kelamin (nama_jenis_kelamin, created_at, created_by, updated_at, updated_by) VALUES
('Laki-laki', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Perempuan', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System');

-- Status Absen
INSERT INTO master_status_absen (nama_status, created_at, created_by, updated_at, updated_by) VALUES
('Hadir', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Sakit', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Izin', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Cuti', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System'),
('Tidak Hadir', CURRENT_TIMESTAMP, 'System', CURRENT_TIMESTAMP, 'System');
