
package repository;

import java.util.ArrayList;
import model.Mesa;

public class MesaRepository {

    private ArrayList<Mesa> mesas;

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

    public ArrayList<Mesa> listarTodas() {
        return new ArrayList<>(mesas);
    }

    public boolean actualizar(Mesa mesaActualizada) {
        if (mesaActualizada == null) {
            return false;
        }

        for (int i = 0; i < mesas.size(); i++) {
            if (mesas.get(i).getNumero() == mesaActualizada.getNumero()) {
                mesas.set(i, mesaActualizada);
                return true;
            }
        }

        return false;
    }

    public boolean eliminar(int numero) {
        Mesa mesa = buscarPorNumero(numero);

        if (mesa != null) {
            mesas.remove(mesa);
            return true;
        }

        return false;
    }
}


