package com.jasamedika_test.hrapp.entity.master;

import com.jasamedika_test.hrapp.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "master_jenis_kelamin")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MasterJenisKelamin extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nama_jenis_kelamin", nullable = false, length = 50)
    private String namaJenisKelamin;
}
