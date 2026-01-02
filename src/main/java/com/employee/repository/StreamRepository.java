package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.employee.entity.Stream;
import com.employee.dto.GenericDropdownDTO;

public interface StreamRepository extends JpaRepository<Stream, Integer> {

    @Query("SELECT new com.employee.dto.GenericDropdownDTO(s.streamId, s.streamName) " +
           "FROM Stream s WHERE s.isActive = 1")
    List<GenericDropdownDTO> findAllActiveStreams();
}

