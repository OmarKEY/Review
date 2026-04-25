package cl.app.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "ms-books", url = "http://localhost:8181")
public interface MsBookClient {

    @GetMapping("/api/v1/books")
    public ResponseEntity<String> getSaludo();
}
