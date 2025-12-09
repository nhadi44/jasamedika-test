CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- ============================
-- MASTER TABLES
-- ============================

CREATE TABLE master_jabatan (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    nama_jabatan VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255)
);

CREATE TABLE master_departemen (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    nama_departemen VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255)
);

CREATE TABLE master_unit_kerja (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    nama_unit_kerja VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255)
);

CREATE TABLE master_pendidikan (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    nama_pendidikan VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255)
);

CREATE TABLE master_jenis_kelamin (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    nama_jenis_kelamin VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255)
);

CREATE TABLE master_status_absen (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    nama_status VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255)
);

-- ============================
-- USER / AKUN PEGAWAI
-- ============================

CREATE TABLE user_account (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    profile VARCHAR(50) NOT NULL,              -- Admin / HRD / Pegawai
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,

    nama_lengkap VARCHAR(255),
    tempat_lahir VARCHAR(255),
    tanggal_lahir BIGINT,
    nik_user VARCHAR(50),

    kd_jabatan UUID,
    kd_departemen UUID,
    kd_unit_kerja UUID,
    kd_jenis_kelamin UUID,
    kd_pendidikan UUID,

    photo VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255),

    CONSTRAINT fk_jabatan FOREIGN KEY (kd_jabatan) REFERENCES master_jabatan(id),
    CONSTRAINT fk_departemen FOREIGN KEY (kd_departemen) REFERENCES master_departemen(id),
    CONSTRAINT fk_unitkerja FOREIGN KEY (kd_unit_kerja) REFERENCES master_unit_kerja(id),
    CONSTRAINT fk_gender FOREIGN KEY (kd_jenis_kelamin) REFERENCES master_jenis_kelamin(id),
    CONSTRAINT fk_pendidikan FOREIGN KEY (kd_pendidikan) REFERENCES master_pendidikan(id)
);

-- ============================
-- PRESENSI
-- ============================

CREATE TABLE presensi (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES user_account(id),
    tgl_absensi BIGINT NOT NULL,              -- epoch seconds
    jam_masuk VARCHAR(20),
    jam_keluar VARCHAR(20),
    kd_status UUID REFERENCES master_status_absen(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255)
);
