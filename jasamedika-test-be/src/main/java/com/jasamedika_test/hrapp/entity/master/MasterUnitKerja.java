package com.jasamedika_test.hrapp.entity.master;

import com.jasamedika_test.hrapp.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "master_unit_kerja")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MasterUnitKerja extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nama_unit_kerja", nullable = false)
    private String namaUnitKerja;
}
