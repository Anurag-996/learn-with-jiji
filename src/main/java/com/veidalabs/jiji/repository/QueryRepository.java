package com.veidalabs.jiji.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.veidalabs.jiji.entity.Query;

public interface QueryRepository extends JpaRepository<Query, UUID> {
}
