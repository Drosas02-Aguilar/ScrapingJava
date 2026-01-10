package com.scrapingJava.scrapt.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.scrapingJava.scrapt.DAO.ISecciones;
import com.scrapingJava.scrapt.Entity.Secciones;
import com.scrapingJava.scrapt.Scrape.MercadoLibreScraper;
import java.io.IOException;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;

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

    public List<Secciones> BuscarporTitulo(String titulo) {

        return isecciones.findByTituloContainingIgnoreCase(titulo);
    }

    public List<Secciones> ListarSecciones() {

        return isecciones.findAll();

    }

    public Page<Secciones> listarPaginado(Pageable pageable) {
        return isecciones.findAll(pageable);
    }

    public Page<Secciones> listarPorTituloPaginado(String titulo, Pageable pageable) {
        return isecciones.findByTituloContainingIgnoreCase(titulo, pageable);
    }

    public List<Secciones> filtrarTitulosLargos() {

        return isecciones.findAll().stream()
                .filter(streams -> streams.getTitulo() != null)
                .filter(streams -> streams.getTitulo().trim().split("\\s+").length > 5)
                .toList();
    }

    public IntSummaryStatistics estadisticasTitulos() {

        return isecciones.findAll().stream()
                .filter(streams -> streams.getTitulo() != null)
                .mapToInt(streams -> streams.getTitulo().length())
                .summaryStatistics();
    }

}
