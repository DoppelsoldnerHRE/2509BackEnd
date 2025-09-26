package _6.demo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Marca {
    @JsonProperty("codigo")
    private String codigo;
    @JsonProperty("nome")
    private String nomeCompleto;

    public Marca(){}

    public String getNome(){
        return nomeCompleto;
    }
    public void setNomeCompleto(String nomeCompleto){
        this.nomeCompleto=nomeCompleto;
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo){
        this.codigo=codigo;
    }
}
