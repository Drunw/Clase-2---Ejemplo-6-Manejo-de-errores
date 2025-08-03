package Modelo;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.databind.annotation.JsonAppend;
import lombok.Data;

@Data
public class Usuario {
    @JsonAlias({"full_name", "fullname", "nombre_completo"})
    private String nombre;
    @JsonAlias({"years", "age", "edad"})
    private int edad;
}
