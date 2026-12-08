package es.cesguiro.distributor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StockController {

    private final Map<String, Stock> stock = Map.of(
            "9780134685991", new Stock("9780134685991", 12, 3));

    @GetMapping("/stock/{isbn}")
    public ResponseEntity<Stock> findByIsbn(@PathVariable String isbn) {
        Stock found = stock.get(isbn);
        return found == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(found);
    }
}
