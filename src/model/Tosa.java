package model;

import java.time.LocalDate;

public class Tosa extends ServicoAbstrato {
    public Tosa(LocalDate data, TamanhoAnimal tamanhoAnimal) {
        super(data, tamanhoAnimal);
    }

    @Override
    protected double calcularPreco() {
        return switch (tamanhoAnimal) {
            case PEQUENO -> 30.0;
            case MEDIO -> 40.0;
            case GRANDE -> 50.0;
        };
    }

    @Override
    public String getDescricao() {
        return String.format("Tosa [cod=%d, data=%s, animal=%s] - R$ %.2f",
                codigo, data, tamanhoAnimal, getPreco());
    }
}