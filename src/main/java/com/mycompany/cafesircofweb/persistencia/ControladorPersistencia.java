
package com.mycompany.cafesircofweb.persistencia;

import com.mycompany.cafesircofweb.logica.Cafe;
import java.util.List;


public class ControladorPersistencia {
    
    CafeJpaController controlpersis =  new CafeJpaController();
    
    public void create (Cafe cafe){
    
       controlpersis.create(cafe);
        
    }
    
    
    public List<Cafe> traerPedido(){
    
        return controlpersis.findCafeEntities();
    
    }
    
    
}
