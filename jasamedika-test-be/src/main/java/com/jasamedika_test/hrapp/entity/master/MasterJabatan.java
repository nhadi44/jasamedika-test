package com.jasamedika_test.hrapp.entity.master;

import com.jasamedika_test.hrapp.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "master_jabatan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MasterJabatan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nama_jabatan", nullable = false)
    private String namaJabatan;
}
