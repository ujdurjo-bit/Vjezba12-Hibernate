package hr.java.vjezba12;

import hr.java.vjezba12.model.Ingredient;
import hr.java.vjezba12.model.Meal;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("meals");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        // Započinjanje transakcije
        tx.begin();

        // Kreiranje novog Meal entiteta
        Meal meal = new Meal();
        meal.setName("Pizza");

        // Kreiranje novih Ingredient entiteta
        Ingredient cheese = new Ingredient();
        cheese.setName("Cheese");
        Ingredient tomatoSauce = new Ingredient();
        tomatoSauce.setName("Tomato Sauce");

        // Dodavanje sastojaka u Meal
        meal.addIngredient(cheese);
        meal.addIngredient(tomatoSauce);

        // Spremanje Meal (što će automatski spremiti i Ingredient zbog CascadeType.ALL)
        em.persist(meal);

        // Commitanje transakcije
        tx.commit();

        System.out.println("Meal i Ingredients spremljeni!");

        List<Meal> books = em.createQuery("SELECT m FROM Meal m", Meal.class).getResultList();

        for(Meal m : books){
            System.out.println("Meal: " + m.getName());
            for(Ingredient i : m.getIngredients()){
                System.out.println("Ingredient: " + i.getName());
            }
        }



        em.close();
        emf.close();
    }
}
