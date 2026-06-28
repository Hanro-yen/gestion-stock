package com.stock;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
public class StockTest {

    private Stock stock;
    private Produit produit1;
    private Produit produit2;

    @Before
    public void setUp() {
        stock = new Stock();
        produit1 = new Produit("Riz", 50, 500.0);
        produit2 = new Produit("Sucre", 20, 300.0);
    }

    @Test
    public void testAjouterProduit() {
        int tailleAvant = stock.getTaille();
        stock.ajouterProduit(produit1);
        assertEquals("La taille doit augmenter de 1",
                     tailleAvant + 1, stock.getTaille());
    }

    @Test
    public void testAjouterPlusieursProduits() {
        stock.ajouterProduit(produit1);
        stock.ajouterProduit(produit2);
        assertEquals("Le stock doit contenir 2 produits", 2, stock.getTaille());
    }

    @Test
    public void testRetirerProduit() {
        stock.ajouterProduit(produit1);
        int tailleAvant = stock.getTaille();
        stock.retirerProduit(produit1);
        assertEquals("La taille doit diminuer de 1",
                     tailleAvant - 1, stock.getTaille());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAjouterProduitNull() {
        stock.ajouterProduit(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRetirerProduitInexistant() {
        stock.retirerProduit(produit1);
    }
}