package fr.eni.zoo.dal;

import java.util.ArrayList;
import java.util.List;

import fr.eni.zoo.bo.Animal;

public class AnimalDaoMock {
	private final List<Animal> animaux = new ArrayList<>();
	private int id = 1;

	public int insert(Animal animal) throws DALException {
		if (animal == null) {
			throw new DALException("Insertion impossible : l'animal ne peut pas être nul.");
		}
		int nouvelId = id++;
		animal.setId(nouvelId);
		animaux.add(animal.copie());
		return nouvelId;
	}
	
	public List<Animal> findAll() {
		List<Animal> resultat = new ArrayList<>();
		for (Animal animal : animaux) {
			resultat.add(animal.copie());
		}
		return resultat;
	}
	
	public Animal findById(int id) throws DALException {
		for (Animal animal : animaux) {
			if (animal.getId() == id) {
				return animal.copie();
			}
		}
		throw new DALException("Aucun animal trouvé avec l'identifiant " + id + ".");
	}
	
	public void update(Animal animal) throws DALException {
		if (animal == null) {
			throw new DALException("Mise à jour impossible : l'animal ne peut pas être nul.");
		}
		for (int i = 0; i < animaux.size(); i++) {
			if (animaux.get(i).getId() == animal.getId()) {
				animaux.set(i, animal.copie());
				return;
			}
		}
		throw new DALException("Mise à jour impossible : aucun animal avec l'identifiant " + animal.getId() + ".");
	}
	
	public void delete(Animal animal) throws DALException {
		if (animal == null) {
			throw new DALException("Suppression impossible : l'animal ne peut pas être nul.");
		}
		deleteById(animal.getId());
	}
	
	public void deleteById(int id) throws DALException {
		boolean supprime = animaux.removeIf(animal -> animal.getId() == id);
		if (!supprime) {
			throw new DALException("Suppression impossible : aucun animal avec l'identifiant " + id + ".");
		}
	}
	
	
}
