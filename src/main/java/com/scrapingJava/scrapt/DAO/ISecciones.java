package com.scrapingJava.scrapt.DAO;

import com.scrapingJava.scrapt.Entity.Secciones;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISecciones extends JpaRepository<Secciones, Integer> {

    boolean existsByUrl(String url);
}
