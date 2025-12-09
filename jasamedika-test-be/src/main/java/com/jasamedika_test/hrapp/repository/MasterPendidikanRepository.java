package com.jasamedika_test.hrapp.repository;

import com.jasamedika_test.hrapp.entity.master.MasterPendidikan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MasterPendidikanRepository extends JpaRepository<MasterPendidikan, UUID> {
    Optional<MasterPendidikan> findByNamaPendidikan(String namaPendidikan);
}
