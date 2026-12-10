
package repository;

import java.util.ArrayList;
import model.Mesa;

public class MesaRepository {

    private ArrayList<Mesa> mesas;

    public MesaRepository() {
        this.mesas = new ArrayList<>();
    }

    public void guardar(Mesa mesa) {
        mesas.add(mesa);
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
        return mesas;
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

