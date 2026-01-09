package com.scrapingJava.scrapt.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.scrapingJava.scrapt.DAO.ISecciones;
import com.scrapingJava.scrapt.Entity.Secciones;
import com.scrapingJava.scrapt.Scrape.MercadoLibreScraper;
import java.io.IOException;
import java.util.List;

@Service
public class SeccionesService {

    @Autowired
    private ISecciones isecciones;

    @Autowired
    private MercadoLibreScraper scraper;

    public List<Secciones> scrapearYguardar(String busqueda) throws IOException {

        return scraper.scrapear(busqueda).stream()
                .filter(secciones -> !isecciones.existsByUrl(secciones.getUrl()))
                .map(isecciones::save)
                .toList();

    }

    public List<Secciones> ListarSecciones() {

        return isecciones.findAll();

    }

}
