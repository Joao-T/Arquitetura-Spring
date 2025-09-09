package com.arquitetura.arquiteturaspring;

import com.arquitetura.arquiteturaspring.todos.*;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.sql.Connection;

public class ExemploInjecaoDependencia {
    public static void main(String[] args) throws Exception {

        //Primeiro ter uma conexão com um banco de dados
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUrl("url");
        dataSource.setUsername("user");
        dataSource.setPassword("password");

        //Objeto de conexão
        Connection connection = dataSource.getConnection();

        //Repository
        TodoRepository repository = null; //new SimpleJpaRepository<TodoEntity, Integer>(null, null);
        //Validator
        TodoValidator todoValidator = new TodoValidator(repository);
        //MailSender
        MailSender sender = new MailSender();

        //Service
        TodoService todoService = new TodoService(repository, todoValidator, sender);
    }
}
