package com.scrapingJava.scrapt.DAO;

import com.scrapingJava.scrapt.Entity.Secciones;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface ISecciones extends JpaRepository<Secciones, Integer> {

    boolean existsByUrl(String url);
    List<Secciones> findByTituloContainingIgnoreCase(String titulo);   
    
        Page<Secciones> findByTituloContainingIgnoreCase(String titulo, Pageable pageable);
}
