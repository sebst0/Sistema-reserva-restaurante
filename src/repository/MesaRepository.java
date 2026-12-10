package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.Mesa;

/** Almacenamiento en memoria de las mesas del restaurante. */
public class MesaRepository {

    private final List<Mesa> mesas;

    public MesaRepository() {
        this.mesas = new ArrayList<>();
    }

    public boolean guardar(Mesa mesa) {
        if (mesa == null || buscarPorNumero(mesa.getNumero()) != null) {
            return false;
        }
        mesas.add(mesa);
        return true;
    }

    public Mesa buscarPorNumero(int numero) {
        for (Mesa mesa : mesas) {
            if (mesa.getNumero() == numero) {
                return mesa;
            }
        }
        return null;
    }

    public List<Mesa> listarTodas() {
        return Collections.unmodifiableList(new ArrayList<>(mesas));
    }

    public boolean eliminar(int numero) {
        Mesa mesa = buscarPorNumero(numero);
        if (mesa == null) {
            return false;
        }
        mesas.remove(mesa);
        return true;
    }

    public int cantidad() {
        return mesas.size();
    }
}
