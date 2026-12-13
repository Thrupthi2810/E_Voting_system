package com.codingninjas.EVotingSystem.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.codingninjas.EVotingSystem.entities.Election;
import com.codingninjas.EVotingSystem.entities.Vote;
import org.springframework.transaction.annotation.Transactional;

public interface VoteRepository extends JpaRepository<Vote, Long> {

    @Modifying
    @Transactional
    @Query(value="INSERT INTO vote (user_id, election_id, election_choice_id) " +
            "SELECT :userId, c.election_id, c.id FROM election_choice c WHERE c.id=:electionChoiceId AND c.election_id = :electionId",nativeQuery = true)
    void addVote(@Param("userId") Long userId, @Param("electionId") Long electionId, @Param("electionChoiceId") Long electionChoiceId);

//    @Query(value="SELECT EXISTS FROM vote WHERE userId=:userId AND electionId=:electionId",nativeQuery = true)
//    boolean isVoteGiven(@Param("userId")Long userId, @Param("electionId") Long electionId);

    long countByElectionName(String electionName);

    boolean existsByUserIdAndElectionId(Long userId, Long electionId);
}
