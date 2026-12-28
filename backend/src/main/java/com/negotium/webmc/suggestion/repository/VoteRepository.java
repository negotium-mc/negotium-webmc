package com.negotium.webmc.suggestion.repository;

import com.negotium.webmc.suggestion.model.Vote;
import com.negotium.webmc.suggestion.model.VoteId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote, VoteId> {
}
