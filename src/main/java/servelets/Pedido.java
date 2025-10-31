package servelets;

import com.mycompany.cafesircofweb.logica.Cafe;
import com.mycompany.cafesircofweb.logica.Controlador;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet(name = "Pedido", urlPatterns = {"/Pedido"})
public class Pedido extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    Controlador control;

    @Override
    public void init() {

        control = new Controlador();

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

          

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        
        
        String nombreclie = request.getParameter("nombreclie");
        String tipo = request.getParameter("tipo");
        String termino = request.getParameter("termino");
        String cantidad = request.getParameter("cantidad");
        String ubicacionEnvi = request.getParameter("ubicacionEnvi");
        String fechaPedi = request.getParameter("fechaPedi");
        Date fechaConvertida = java.sql.Date.valueOf(fechaPedi);

        // Crear objeto Cafe
        Cafe cafe = new Cafe();
        cafe.setNombreclie(nombreclie);
        cafe.setTipo(tipo);
        cafe.setTermino(termino);
        cafe.setCantidad(cantidad);
        cafe.setUbicacionEnvi(ubicacionEnvi);
        cafe.setFechaPedi(fechaConvertida);

        // Guardar pedido en base o lista
        control.create(cafe);

        // Recuperar todos los pedidos
        List<Cafe> listaPedidos = control.traerPedido();

        // Guardar en sesión
        HttpSession session = request.getSession();
        session.setAttribute("ListaPedidos", listaPedidos);

        
        response.sendRedirect("Factura.jsp");
        
        

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
