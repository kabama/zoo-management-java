package fr.eni.zoo.dal;

import java.util.ArrayList;
import java.util.List;

import fr.eni.zoo.bo.Animal;

public class AnimalDaoMock {
	private static final List<Animal> animaux = new ArrayList<>();
	private static int id = 1;

	public int insert(Animal animal) {
		int nouvelId = id++;
		animal.setId(nouvelId);
		animaux.add(animal);
		return nouvelId;
	}
	
	public List<Animal> findAll() {
		return new ArrayList<>(animaux);
	}
	
	public Animal findById(int id) throws DALException {
		for (Animal animal : animaux) {
			if (animal.getId() == id) {
				return animal;
			}
		}
		throw new DALException("Aucun animal trouvé avec l'identifiant " + id + ".");
	}
	
	public void update(Animal animal)  throws DALException {
		for (Animal ani : animaux) {
			
			if (ani.getId() == animal.getId()) {
				ani.setNom(animal.getNom());
				ani.setEstFemelle(animal.isEstFemelle());
				ani.setType(animal.getType());
				return;
			}
		}
		throw new DALException("Mise à jour impossible : aucun animal avec l'identifiant " + animal.getId() + ".");
	}
	
	public void delete(Animal animal)  throws DALException {
		if (!animaux.remove(animal)) {
			throw new DALException("Suppression impossible : aucun animal avec l'identifiant " + animal.getId() + ".");
		}
	}
	
	public void deleteById(int id) {
		animaux.removeIf(animal -> animal.getId() == id);
	}
	
	
}
