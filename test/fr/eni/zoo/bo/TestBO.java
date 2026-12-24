package fr.eni.zoo.bo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class TestBO {

	@Test
	public void testAnimaux() {
		Animal simba = new Animal(1, "Simba", false, TypeAnimal.LION);
		Animal coco = new Animal(2, "Coco", true, TypeAnimal.SINGE);

		assertEquals(1, simba.getId());
		assertEquals("Simba", simba.getNom());
		assertEquals(false, simba.isEstFemelle());
		assertEquals(TypeAnimal.LION, simba.getType());

		assertEquals("Animal [id=2, nom=Coco, estFemelle=true, type=SINGE]", coco.toString());
	}

	@Test
	public void testAdresses() {
		Adresse adresse = new Adresse(1, "9", "chemin des bois", "Nantes", "44000");

		assertEquals(1, adresse.getId());
		assertEquals("9", adresse.getNumero());
		assertEquals("chemin des bois", adresse.getRue());
		assertEquals("Nantes", adresse.getVille());
		assertEquals("44000", adresse.getCodePostal());
	}

	@Test
	public void testPolymorphismeSalaries() {
		Adresse adresse1 = new Adresse(1, "9", "chemin des bois", "Nantes", "44000");
		Adresse adresse2 = new Adresse(2, "1", "rue de la forêt", "Rennes", "35000");

		Salarie soignant = new Soignant(1, "Dupont", "Daniel", 1800, adresse1, TypeAnimal.LION);
		Salarie gardien = new Gardien(3, "Dubois", "Sophie", 1600, adresse2, true);

		List<Salarie> salaries = new ArrayList<>();
		salaries.add(soignant);
		salaries.add(gardien);

		assertInstanceOf(Soignant.class, salaries.get(0));
		assertInstanceOf(Gardien.class, salaries.get(1));
		assertEquals("Soignant[id=1, nom=Dupont, prenom=Daniel, salaire=1800.0] [specialite=LION]",
				salaries.get(0).toString());
		assertEquals("Gardien[id=3, nom=Dubois, prenom=Sophie, salaire=1600.0] [gardienDeNuit=true]",
				salaries.get(1).toString());
	}
}