package edu.upc.eetac.dsa.db.orm.dao;
import edu.upc.eetac.dsa.db.orm.dao.IItemDAO;
import edu.upc.eetac.dsa.db.orm.dao.ItemDAOImpl;
import edu.upc.eetac.dsa.db.orm.model.Item;
import org.junit.Test;
import java.util.List;

public class ItemDAOTest {

    @Test
    public void testAddItem() {
        IItemDAO itemDAO = new ItemDAOImpl();

        itemDAO.addItem(1, "Arma", "Espada de Fuego", 500.00);
        System.out.println("Item añadido a la base de datos.");
    }

    @Test
    public void testGetItem() {
        IItemDAO itemDAO = new ItemDAOImpl();

        // Probar búsqueda por ID
        Item item1 = itemDAO.getItem(1);
        if (item1 != null) {
            System.out.println("Recuperado por ID: " + item1.getNombre());
        }

        // Probar búsqueda por clave-valor
        Item item2 = itemDAO.getItem("nombre", "Espada de Fuego");
        if (item2 != null) {
            System.out.println("Recuperado por Nombre: " + item2.getNombre());
        }
    }

    @Test
    public void testUpdateItem() {
        IItemDAO itemDAO = new ItemDAOImpl();

        // Modificamos el item con ID 1 (le cambiamos el nombre y el precio)
        itemDAO.updateItem(1, "Arma", "Espada de Hielo", 600.00);
        System.out.println("Item actualizado.");
    }

    @Test
    public void testGetItems() {
        IItemDAO itemDAO = new ItemDAOImpl();

        // Recuperar toda la lista
        List<Item> listaItems = itemDAO.getItems();
        if (listaItems != null) {
            System.out.println("Total de items recuperados: " + listaItems.size());
        }

        // Recuperar filtrando por tipo
        List<Item> listaArmas = itemDAO.getItemsByType("Arma");
        if (listaArmas != null) {
            System.out.println("Total de armas recuperadas: " + listaArmas.size());
        }
    }

    @Test
    public void testDeleteItem() {
        IItemDAO itemDAO = new ItemDAOImpl();

        // Eliminamos el item con ID 1
        itemDAO.deleteItem(1);
        System.out.println("Item eliminado de la base de datos.");
    }
}