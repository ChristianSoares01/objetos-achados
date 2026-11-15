package com.example.objetosachados.repository;

import com.example.objetosachados.model.ObjetoAchado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ObjetoAchadoRepository extends JpaRepository<ObjetoAchado, Long> {
}