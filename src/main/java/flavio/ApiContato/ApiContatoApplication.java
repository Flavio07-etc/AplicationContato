package flavio.ApiContato;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
@RequestMapping("/contatos")
public class ApiContatoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiContatoApplication.class, args);
    }

    @GetMapping
    public String getContato() {
        return "Sucesso: Endpoint GET chamado corretamente.";
    }

    @PostMapping
    public String postContato() {
        return "Sucesso: Endpoint POST chamado corretamente.";
    }

    @PutMapping
    public String putContato() {
        return "Sucesso: Endpoint PUT chamado corretamente.";
    }

    @DeleteMapping
    public String deleteContato() {
        return "Sucesso: Endpoint DELETE chamado corretamente.";
    }
}
