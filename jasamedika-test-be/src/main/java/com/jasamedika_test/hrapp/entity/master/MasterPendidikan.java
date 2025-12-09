package com.jasamedika_test.hrapp.entity.master;

import com.jasamedika_test.hrapp.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "master_pendidikan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MasterPendidikan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nama_pendidikan", nullable = false)
    private String namaPendidikan;
}
