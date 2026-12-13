package com.codingninjas.EVotingSystem.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codingninjas.EVotingSystem.entities.Election;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ElectionRepository extends JpaRepository<Election, Long> {

    Election findByName(String electionName);

    @Query("SELECT e from Election e WHERE e.id=:electionId")
    Election getElectionById(@Param("electionId") Long electionId);
}
