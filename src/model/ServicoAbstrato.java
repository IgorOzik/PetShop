package model;

import java.time.LocalDate;

public abstract class ServicoAbstrato implements Servico {
    private static int proximoCodigo = 1;

    protected final int codigo;
    protected final LocalDate data;
    protected final TamanhoAnimal tamanhoAnimal;

    protected ServicoAbstrato(LocalDate data, TamanhoAnimal tamanhoAnimal) {
        this.codigo = proximoCodigo++;
        this.data = data;
        this.tamanhoAnimal = tamanhoAnimal;
    }

    protected abstract double calcularPreco();

    @Override
    public int getCodigo() { return codigo; }

    @Override
    public LocalDate getData() { return data; }

    @Override
    public double getPreco() { return calcularPreco(); }

    public TamanhoAnimal getTamanhoAnimal() { return tamanhoAnimal; }
}