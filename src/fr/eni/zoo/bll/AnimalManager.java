package fr.eni.zoo.bll;

import java.util.List;

import fr.eni.zoo.bo.Animal;
import fr.eni.zoo.dal.AnimalDaoMock;
import fr.eni.zoo.dal.DALException;

public class AnimalManager {
	private final AnimalDaoMock dao = new AnimalDaoMock();

	public int ajouterAnimal(Animal animal) throws BLLException {
		StringBuilder erreurs = new StringBuilder();

		if (animal == null) {
			erreurs.append("L'animal ne peut pas être nul.");
		} else {
			if (animal.getNom() == null || animal.getNom().trim().isEmpty()) {
				erreurs.append("Le nom de l'animal est obligatoire");
			}
			if (animal.getType() == null) {
				if (erreurs.length() > 0) {
					erreurs.append(System.lineSeparator());
				}
				erreurs.append("Le type de l'animal est obligatoire");
			}
		}

		if (erreurs.length() > 0) {
			throw new BLLException(erreurs.toString());
		}

		try {
			return dao.insert(animal);
		} catch (DALException e) {
			throw new BLLException("Erreur lors de l'insertion de l'animal", e);
		}
	}

	public void supprimerAnimal(Animal animal) throws BLLException {
		if (animal == null || animal.getId() <= 0) {
			throw new BLLException("Suppression impossible : un identifiant animal valide est requis.");
		}
		try {
			dao.deleteById(animal.getId());
		} catch (DALException e) {
			throw new BLLException(e.getMessage(), e);
		}
	}

	public void majAnimal(Animal animal) throws BLLException {
		if (animal == null || animal.getId() <= 0) {
			throw new BLLException("Mise à jour impossible : un identifiant animal valide est requis.");
		}
		try {
			dao.update(animal);
		} catch (DALException e) {
			throw new BLLException(e.getMessage(), e);
		}
	}

	public Animal rechercherAnimal(int id) throws BLLException {
		try {
			return dao.findById(id);
		} catch (DALException e) {
			throw new BLLException("L'animal d'id : " + id + " - n'existe pas", e);
		}
	}

	public List<Animal> rechercherTousAnimaux() {
		return dao.findAll();
	}

	public double getProportionFemelle() {
		List<Animal> animaux = dao.findAll();

		if (animaux.isEmpty()) {
			return 0;
		}

		long nombreFemelles = animaux.stream()
				.filter(Animal::isEstFemelle)
				.count();

		return (double) nombreFemelles * 100 / animaux.size();
	}
}
