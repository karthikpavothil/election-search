package com.example.votersearch.repository;

import com.example.votersearch.model.Voter;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VoterRepository extends CrudRepository<Voter, Integer> {

    @Query(value = "SELECT * FROM voter_details_new v " +
            "WHERE CAST(v.serialno AS TEXT) LIKE %:q% " +
            "OR LOWER(v.name) LIKE %:qLower% " +
            "OR LOWER(v.housename) LIKE %:qLower% " +
            "ORDER BY v.serialno",
            nativeQuery = true)
    List<Voter> search(@Param("q") String q, @Param("qLower") String qLower);

    List<Voter> findAllByOrderBySerialno();
}
