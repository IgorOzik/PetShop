package model;

import java.time.LocalDate;

public class Banho extends ServicoAbstrato {
    private final TamanhoPelo tamanhoPelo;

    public Banho(LocalDate data, TamanhoAnimal tamanhoAnimal, TamanhoPelo tamanhoPelo) {
        super(data, tamanhoAnimal);
        this.tamanhoPelo = tamanhoPelo;
    }

    @Override
    protected double calcularPreco() {
        double base = switch (tamanhoAnimal) {
            case PEQUENO -> 50.0;
            case MEDIO -> 60.0;
            case GRANDE -> 70.0;
        };
        double adicional = switch (tamanhoPelo) {
            case CURTO -> 0.0;
            case MEDIO -> 15.0;
            case LONGO -> 25.0;
        };
        return base + adicional;
    }

    @Override
    public String getDescricao() {
        return String.format("Banho [cod=%d, data=%s, animal=%s, pelo=%s] - R$ %.2f",
                codigo, data, tamanhoAnimal, tamanhoPelo, getPreco());
    }
}