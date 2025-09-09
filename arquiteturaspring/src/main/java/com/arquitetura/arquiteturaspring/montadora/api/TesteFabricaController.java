package com.arquitetura.arquiteturaspring.montadora.api;

import com.arquitetura.arquiteturaspring.montadora.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//definindo a url
@RequestMapping("/carros")
public class TesteFabricaController {

    //injeção de  dependências
    @Autowired
    @Turbo
    //@Qualifier("motorTurbo")
    private Motor motor;

    @PostMapping
    public CarroStatus ligarCarro(@RequestBody Chave chave){
        var carro = new HonadaHRV(motor);
        return carro.darIngnicao(chave);
    }
}
