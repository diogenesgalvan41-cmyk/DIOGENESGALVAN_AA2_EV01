package co.sena.inventario.app;

import co.sena.inventario.dao.ProductDAO;
import co.sena.inventario.model.Product;

import java.math.BigDecimal;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        try {
            // Insertar
            Product p = new Product("P-001", "Taladro", "Taladro percutor 500W", 10, new BigDecimal("125000.00"));
            dao.insert(p);
            System.out.println("Insertado: " + p);

            // Consultar todos
            List<Product> all = dao.findAll();
            System.out.println("Lista completa:");
            all.forEach(System.out::println);

            // Actualizar
            p.setQuantity(8);
            p.setPrice(new BigDecimal("120000.00"));
            dao.update(p);
            System.out.println("Actualizado: " + dao.findById(p.getId()));

            // Eliminar
            dao.delete(p.getId());
            System.out.println("Eliminado id=" + p.getId());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
