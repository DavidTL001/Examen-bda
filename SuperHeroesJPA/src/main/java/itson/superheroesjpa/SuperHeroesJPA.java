/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package itson.superheroesjpa;
import dao.ISuperHeroeDAO;
import dao.SuperHeroeDAO;
import entity.*;

/**
 *
 * @author David alejandro mTirado Luna
 */
public class SuperHeroesJPA {

    public static void main(String[] args) {
        ISuperHeroeDAO dao = new SuperHeroeDAO();
      
                SuperHeroe spiderman = new SuperHeroe(
        "BatMan",
                Universo.DC,
                new IdentidadSecreta("Peter Parker", "New York", "Empresario"),
                "Soy La Venganza");
      
        SuperHeroe batman = new SuperHeroe(
                "BatMan",
                Universo.DC,
                new IdentidadSecreta("Bruce Wayne", "Gotham", "Empresario"),
                "Soy La Venganza"
        );
        dao.insertar(batman);
        dao.insertar(spiderman);
        System.out.println("Lista inicial de superheroes:");
        
        
    }
}
