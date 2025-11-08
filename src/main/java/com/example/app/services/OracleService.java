package com.example.app.services;

import com.example.app.db.OracleConnectionFactory;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.io.FileWriter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class OracleService {

    private final OracleConnectionFactory factory;

    public OracleService(OracleConnectionFactory factory) {
        this.factory = factory;
    }

    public String exportarJSON() throws Exception {
        Connection conn = factory.getConnection();

        String sql = "SELECT pkg_moto_json.fn_gerar_json_detalhes_moto(id) AS json FROM moto ORDER BY id";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        StringBuilder jsonArray = new StringBuilder("[");
        boolean first = true;

        // O Oracle, no locale brasileiro, pode gerar números com vírgula decimal
        // (ex: -23,5611). Isso quebraria o JSON. Aqui normalizamos apenas os
        // números (substituímos a vírgula decimal por ponto) sem alterar as
        // vírgulas separadoras de campos.
        Pattern numberCommaPattern = Pattern.compile("(:\\s*)(-?\\d+),(\\d+)");

        while (rs.next()) {
            if (!first) jsonArray.append(",");
            String raw = rs.getString("json");
            if (raw != null) {
                Matcher m = numberCommaPattern.matcher(raw);
                String fixed = m.replaceAll("$1$2.$3");
                jsonArray.append(fixed);
            } else {
                jsonArray.append("null");
            }
            first = false;
        }
        jsonArray.append("]");

        FileWriter fw = new FileWriter("motos.json");
        fw.write(jsonArray.toString());
        fw.close();

        conn.close();
        return "JSON gerado com sucesso!";
    }
}
