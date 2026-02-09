package com.veidalabs.jiji.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.veidalabs.jiji.entity.Resource;

public interface ResourceRepository extends JpaRepository<Resource, UUID> {
}
