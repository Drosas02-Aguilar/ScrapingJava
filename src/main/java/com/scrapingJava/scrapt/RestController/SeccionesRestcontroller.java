package com.scrapingJava.scrapt.RestController;

import com.scrapingJava.scrapt.Entity.Result;
import com.scrapingJava.scrapt.Entity.Secciones;
import com.scrapingJava.scrapt.Service.SeccionesService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/seccion")
public class SeccionesRestcontroller {

    @Autowired
    private SeccionesService seccionesService;

    @GetMapping
    public ResponseEntity<?> listarSecciones() {

        Result result = new Result();

        List<Secciones> seccion = seccionesService.ListarSecciones();

        try {
            if (seccion.isEmpty()) {
                result.status = 204;
                result.message = "No existen registros";
            } else {
                result.status = 200;
                result.message = "Registros encontrados";
                result.object = seccion;
            }
        } catch (Exception ex) {

            result.status = 500;
            result.message = ex.getLocalizedMessage();
        }
        return ResponseEntity.status(result.status).body(result);
    }
    
    
 @PostMapping("/scrape")
    public ResponseEntity<?> scrapearYguardar(@RequestParam(required = false) String busqueda) {

        Result result = new Result();

        try {
             if (busqueda == null || busqueda.isBlank()) {
        result.status = 400;
        result.message = "El parámetro 'busqueda' es obligatorio";
        return ResponseEntity.badRequest().body(result);
    }else{
            result.status = 200;
            result.message = "Scraping realizado correctamente";
            result.object = seccionesService.scrapearYguardar(busqueda);
             }
        } catch (Exception ex) {
            result.status = 500;
            result.message = ex.getLocalizedMessage();
        }

        return ResponseEntity.status(result.status).body(result);
    }
    

}
