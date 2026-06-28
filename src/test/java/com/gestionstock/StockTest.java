package com.gestionstock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class StockTest {

    private Stock stock;
    private Produit produit;

    @BeforeEach
    void setUp() {
        stock = new Stock();
        produit = new Produit("Clavier", 10, 49.99);
    }

    @Test
    void testAjouterProduit() {
        int tailleAvant = stock.getProduits().size();
        stock.ajouterProduit(produit);
        assertEquals(tailleAvant + 1, stock.getProduits().size());
<<<<<<< Updated upstream
    
=======
>>>>>>> Stashed changes
    }
}