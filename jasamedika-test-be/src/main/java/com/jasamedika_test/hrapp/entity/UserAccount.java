package com.jasamedika_test.hrapp.entity;

import com.jasamedika_test.hrapp.entity.enums.ProfileType;
import com.jasamedika_test.hrapp.entity.master.*;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "user_account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserAccount extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "profile", nullable = false, length = 50)
    private ProfileType profile;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "nama_lengkap")
    private String namaLengkap;

    @Column(name = "tempat_lahir")
    private String tempatLahir;

    @Column(name = "tanggal_lahir")
    private Long tanggalLahir;

    @Column(name = "nik_user", length = 50)
    private String nikUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kd_jabatan")
    private MasterJabatan jabatan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kd_departemen")
    private MasterDepartemen departemen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kd_unit_kerja")
    private MasterUnitKerja unitKerja;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kd_jenis_kelamin")
    private MasterJenisKelamin jenisKelamin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kd_pendidikan")
    private MasterPendidikan pendidikan;

    @Column(name = "photo")
    private String photo;
}
