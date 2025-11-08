package com.example.app;

import com.example.app.services.MongoService;
import com.example.app.services.OracleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    private final OracleService oracle;
    private final MongoService mongo;

    public Controller(OracleService oracle, MongoService mongo) {
        this.oracle = oracle;
        this.mongo = mongo;
    }

    @GetMapping("/export-json")
    public String exportar() throws Exception {
        return oracle.exportarJSON();
    }

    @GetMapping("/import-mongo")
    public String importar() throws Exception {
        return mongo.importar();
    }

    @GetMapping("/processar-tudo")
    public String tudo() throws Exception {
        oracle.exportarJSON();
        mongo.importar();
        return "Processo completo executado!";
    }
}
