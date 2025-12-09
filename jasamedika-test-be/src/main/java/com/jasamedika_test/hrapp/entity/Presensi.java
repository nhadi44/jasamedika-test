package com.jasamedika_test.hrapp.entity;

import java.util.UUID;

import com.jasamedika_test.hrapp.entity.master.MasterStatusAbsen;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "presensi")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Presensi extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserAccount user;

    @Column(name = "tgl_absensi", nullable = false)
    private Long tglAbsensi;

    @Column(name = "jam_masuk", length = 20)
    private String jamMasuk;

    @Column(name = "jam_keluar", length = 20)
    private String jamKeluar;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kd_status")
    private MasterStatusAbsen status;
}
