package poo;

import java.time.Duration;
import java.time.LocalDateTime;

public class Voo 
{
    private Rota rota;
    private LocalDateTime datahora;
    private Duration duracao;

    public Voo(Rota rota, LocalDateTime datahora, Duration duracao) {
        this.rota = rota;
        this.datahora = datahora;
        this.duracao = duracao;
    }

    public Rota getRota() 
    { 
        return rota; 
    }
    public LocalDateTime getDatahora() 
    { 
        return datahora; 
    }
    public Duration getDuracao() 
    { 
        return duracao; 
    }

    @Override
    public String toString() 
    {
        return String.format("Voo: %s | Saída: %s | Duração: %d min",
                rota, datahora, duracao.toMinutes());
    }
}

