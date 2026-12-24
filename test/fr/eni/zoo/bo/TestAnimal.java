package fr.eni.zoo.bo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class TestAnimal {

	@Test
	public void testConstructeurParDefaut() {
		Animal animal = new Animal();

		assertNotNull(animal);
	}

	@Test
	public void testConstructeurAvecParametres() {
		Animal animal = new Animal(1, "Simba", false, TypeAnimal.LION);

		assertEquals(1, animal.getId());
		assertEquals("Simba", animal.getNom());
		assertEquals(false, animal.isEstFemelle());
		assertEquals(TypeAnimal.LION, animal.getType());
	}
}
