
package MisInterfaces;

import java.util.ArrayList;

public interface RegistroInterface<A>{
    
    public void agregar(A c);
    public void eliminar(int codigo);
    public void modificar(A c);
    public A buscar(int codigo);
    public ArrayList<A> listar();
    
}
