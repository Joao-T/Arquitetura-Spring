package com.arquitetura.arquiteturaspring;

import com.arquitetura.arquiteturaspring.todos.TodoEntity;
import com.arquitetura.arquiteturaspring.todos.TodoValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;


@Lazy
//Singleton scopo padrão
@Component
@Scope(BeanDefinition.SCOPE_SINGLETON)
//Se usa para fazer requisosões e apos fazer a requisisão ele finaliza
//@Scope(WebApplicationContext.SCOPE_APPLICATION)
//Ira durar enquanto a sessão do usuario durar
//@Scope("session")
//Ira se extender a todos os usuarios
//@Scope("application")
public class BeanGerenciado {

    //Necessário injetar um objeto
    @Autowired
    private TodoValidator validator;

    //Via constructor
    @Autowired
    public BeanGerenciado(TodoValidator validator) {
        this.validator = validator;
    }

    //Injeção de propriedades
    public void utilizar(){
        var todo = new TodoEntity();
        validator.validar(todo);
    }

    //criar o method set
    @Autowired
    public void setValidator(TodoValidator validator){
        this.validator = validator;
    }
}
