package com.arquitetura.arquiteturaspring.montadora;

import java.awt.*;

public class HonadaHRV extends Carro{

    //constructor
    public HonadaHRV(Motor motor) {
        super(motor);
        //definindo propriedades
        setModelo("HRV");
        setCor(Color.BLACK);
        setMontadora(Montadora.HONDA);
    }
}
