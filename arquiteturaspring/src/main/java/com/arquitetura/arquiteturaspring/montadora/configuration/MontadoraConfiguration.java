package com.arquitetura.arquiteturaspring.montadora.configuration;

import com.arquitetura.arquiteturaspring.montadora.Motor;
import com.arquitetura.arquiteturaspring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

//definindo com essa anotação para que seja uma classe de configuração
@Configuration
public class MontadoraConfiguration {

    //definindo ben
    @Bean(name = "motorApirado")
    @Scope("singleton")
    //a seguinte anotação significa que e o primeiro - bean primary
    public Motor motorApirado(){
        var motor = new Motor();
        //definindo propriedades
        motor.setCavalos(120);
        motor.setCilindros(4);
        motor.setModelo("XPTO-0");
        motor.setLitragem(2.0);
        motor.setTipo(TipoMotor.ASPIRADO);
        return motor;
    }

    //definindo ben
    @Bean(name = "motorEletrico")
    public Motor motorEletrico(){
        var motor = new Motor();
        //definindo propriedades
        motor.setCavalos(110);
        motor.setCilindros(3);
        motor.setModelo("TH-10");
        motor.setLitragem(1.4);
        motor.setTipo(TipoMotor.ELETRICO);
        return motor;
    }

    //definindo ben
    @Bean(name = "motorTurbo")
    @Primary
    public Motor motorTurbo(){
        var motor = new Motor();
        //definindo propriedades
        motor.setCavalos(180);
        motor.setCilindros(4);
        motor.setModelo("XPTO-01");
        motor.setLitragem(1.5);
        motor.setTipo(TipoMotor.TURBO);
        return motor;
    }

}
