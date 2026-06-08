package com.example.repet.repository;

import com.example.repet.entity.Proprietar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProprietarRepository extends JpaRepository<Proprietar,Long> {
}
