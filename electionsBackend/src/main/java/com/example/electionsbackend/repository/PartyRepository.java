package com.example.electionsbackend.repository;

import com.example.electionsbackend.model.Party;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartyRepository extends JpaRepository<Party, String> {

}
