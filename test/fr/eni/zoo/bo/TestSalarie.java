package fr.eni.zoo.bo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class TestSalarie {

	@Test
	public void testConstructeurParDefautSoignant() {
		Soignant soignant = new Soignant();

		assertNotNull(soignant);
		assertInstanceOf(Salarie.class, soignant);
	}

	@Test
	public void testConstructeurParDefautGardien() {
		Gardien gardien = new Gardien();

		assertNotNull(gardien);
		assertInstanceOf(Salarie.class, gardien);
	}

	@Test
	public void testConstructeurAvecParametresSoignant() {
		Adresse adresse = new Adresse(1, "9", "chemin des bois", "Nantes", "44000");
		Salarie salarie = new Soignant(1, "Dupont", "Daniel", 1800.0, adresse, TypeAnimal.LION);

		assertInstanceOf(Soignant.class, salarie);
		assertEquals(1, salarie.getId());
		assertEquals("Dupont", salarie.getNom());
		assertEquals("Daniel", salarie.getPrenom());
		assertEquals(1800.0, salarie.getSalaire());
		assertEquals(adresse, salarie.getAdresse());
		assertEquals(TypeAnimal.LION, ((Soignant) salarie).getSpecialite());
	}

	@Test
	public void testConstructeurAvecParametresGardien() {
		Adresse adresse = new Adresse(3, "2b", "rue Faraday", "Saint Herblain", "44800");
		Salarie salarie = new Gardien(3, "Dubois", "Sophie", 1600.0, adresse, true);

		assertInstanceOf(Gardien.class, salarie);
		assertEquals(3, salarie.getId());
		assertEquals("Dubois", salarie.getNom());
		assertEquals("Sophie", salarie.getPrenom());
		assertEquals(1600.0, salarie.getSalaire());
		assertEquals(adresse, salarie.getAdresse());
		assertEquals(true, ((Gardien) salarie).isGardienDeNuit());
	}
}
