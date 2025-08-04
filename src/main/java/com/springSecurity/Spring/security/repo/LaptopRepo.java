package com.springSecurity.Spring.security.repo;

import com.springSecurity.Spring.security.entity.Laptop;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableJpaRepositories
public interface LaptopRepo extends JpaRepository<Laptop,Long> {


    Page<Laptop> findAllByActiveStateEquals(boolean activeState, PageRequest of);

    long countAllByActiveStateEquals(boolean activeState);
}
