package com.codingninjas.EVotingSystem.services;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codingninjas.EVotingSystem.entities.Election;
import com.codingninjas.EVotingSystem.entities.ElectionChoice;
import com.codingninjas.EVotingSystem.entities.User;
import com.codingninjas.EVotingSystem.entities.Vote;
import com.codingninjas.EVotingSystem.repositories.ElectionChoiceRepository;
import com.codingninjas.EVotingSystem.repositories.ElectionRepository;
import com.codingninjas.EVotingSystem.repositories.UserRepository;
import com.codingninjas.EVotingSystem.repositories.VoteRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EVotingService {

    @Autowired
    VoteRepository voteRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    ElectionRepository electionRepository;

    @Autowired
    ElectionChoiceRepository electionChoiceRepository;

    public List<Vote> getAllVotes() {
        return voteRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public List<User> getAllUsers() {
       return userRepository.findAll();
    }

    @Transactional
    public void addVote(Long userId, Long electionId, Long electionChoiceId) {
        if(AlreadyGivenVote(userId, electionId)){
            throw new RuntimeException("You have already given your vote");
        }
        voteRepository.addVote(userId, electionId, electionChoiceId);


    }

    public void addElection(Election election) {
        electionRepository.save(election);
    }

    public boolean AlreadyGivenVote(Long userId, Long electionId) {
        return voteRepository.existsByUserIdAndElectionId(userId, electionId);
    }

    public List<Election> getAllElections() {
        return electionRepository.findAll();
    }

    public void addElectionChoice(ElectionChoice electionChoice) {
        Election election = electionRepository.findById(electionChoice.getElection().getId()).orElseThrow(()->new EntityNotFoundException("Election with given id is not found"));
        electionChoice.setElection(election);
        electionChoiceRepository.save(electionChoice);
    }

    public List<ElectionChoice> getAllElectionChoices() {
        return electionChoiceRepository.findAll();
    }

    public Election findElectionByName(String electionName) {
        return electionRepository.findByName(electionName);
    }

    public long countTotalVotes() {
       return voteRepository.count();
    }

    public long countVotesByElectionName(String electionName) {
        return voteRepository.countByElectionName(electionName);
    }

    public long choicesByElection(Long electionId) {
        return electionChoiceRepository.countByElectionId(electionId);
    }

	public ElectionChoice findElectionWinner(String electionName) {
        Election election = electionRepository.findByName(electionName);
        return electionChoiceRepository.findElectionChoiceWithMaxVotes(election.getId());
	}
}
