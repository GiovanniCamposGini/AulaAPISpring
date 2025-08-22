package br.com.carstore.controller;

import br.com.carstore.model.Car;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/Car")
public class IndexController {
@GetMapping("/")
    public String index() {
        return "<h1>Hello, World!</h1>";
    }

    public ResponseEntity<Car> home() {

    Car car = new Car();
    car.setName("Fusca");
    car.setColor("Amarelo");

    return ResponseEntity.ok(car);
    }

    @PostMapping("/enviar")
    public ResponseEntity<String> criarCarro(@RequestBody Car carro) {
        String nomeRecebido = carro.getName();
        System.out.println("Nome recebido: " + nomeRecebido);

        String corRecebida = carro.getColor();
        System.out.println("Cor recebida: " + corRecebida);



        return ResponseEntity.ok("Carro com o nome:  " + nomeRecebido + " E cor: " + corRecebida);
    }
}
