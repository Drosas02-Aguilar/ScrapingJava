package com.scrapingJava.scrapt.Scrape;

import com.scrapingJava.scrapt.Entity.Secciones;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.jsoup.Jsoup;
import org.springframework.stereotype.Component;

@Component
public class MercadoLibreScraper {

    public List<Secciones> scrapear(String busqueda) throws IOException {

        List<Secciones> resultado = new ArrayList<>();

        String url = "https://listado.mercadolibre.com.mx/" + busqueda;


        Document document = Jsoup.connect(url)
                .userAgent("Mozilla/5.0")
                .get();

        Elements items = document.select("li.ui-search-layout__item");

        for (Element item : items) {
            Element tituloElement = item.selectFirst("a.poly-component__title");
            Element precioElement = item.selectFirst("span.andes-money-amount__fraction");
            Element imagenElement = item.selectFirst("img");

            if (tituloElement == null || precioElement == null) {
                continue;
            }

            String titulo = tituloElement.text();
            String link = tituloElement.attr("href").split("\\?")[0];
            String precio = precioElement.text();
            String imagen = imagenElement != null ? imagenElement.attr("src") : "";

            Secciones sec = new Secciones();

            sec.setTitulo(titulo);
            sec.setUrl(link);
            sec.setPrecio(precio);
            sec.setImagen(imagen);

            resultado.add(sec);

            if (resultado.size() == 20) {
                break;
            }
        }

        return resultado;
    }

}
