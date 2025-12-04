package com.app.gestionale.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.gestionale.models.UtenteModel;

@Repository
public interface UtenteRepository extends JpaRepository<UtenteModel, Long> {}
