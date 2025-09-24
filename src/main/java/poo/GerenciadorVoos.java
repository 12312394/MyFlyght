package poo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorVoos {
    private final List<Voo> voos = new ArrayList<>();

    public void adicionar(Voo voo) {
        if (voo != null) voos.add(voo);
    }

    public List<Voo> listarTodos() { return voos; }

    public List<Voo> buscarData(LocalDate data) {
        List<Voo> result = new ArrayList<>();
        if (data == null) return result;
        for (Voo v : voos) {
            if (v.getDatahora().toLocalDate().equals(data)) result.add(v);
        }
        return result;
    }
}

