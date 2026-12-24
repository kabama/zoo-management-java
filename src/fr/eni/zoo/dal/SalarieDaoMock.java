package fr.eni.zoo.dal;

import java.util.ArrayList;
import java.util.List;

import fr.eni.zoo.bo.Salarie;

public class SalarieDaoMock {
	private static final List<Salarie> salaries = new ArrayList<>();
	private static int id = 1;

	public int insert(Salarie salarie) {
		int nouvelId = id++;
		salarie.setId(nouvelId);
		salaries.add(salarie);
		return nouvelId;
	}

	public List<Salarie> findAll() {
		return new ArrayList<>(salaries);
	}

	public Salarie findById(int id) throws DALException {
		for (Salarie salarie : salaries) {
			if (salarie.getId() == id) {
				return salarie;
			}
		}
		throw new DALException("Aucun salarié trouvé avec l'identifiant " + id + ".");
	}

	public void update(Salarie salarie) throws DALException {
		for (Salarie s : salaries) {
			if (s.getId() == salarie.getId()) {
				s.setNom(salarie.getNom());
				s.setPrenom(salarie.getPrenom());
				s.setSalaire(salarie.getSalaire());
				s.setAdresse(salarie.getAdresse());
				return;
			}
		}
		throw new DALException("Mise à jour impossible : aucun salarié avec l'identifiant " + salarie.getId() + ".");
	}

	public void delete(Salarie salarie) throws DALException {
		if (!salaries.remove(salarie)) {
			throw new DALException("Suppression impossible : aucun salarié avec l'identifiant " + salarie.getId() + ".");
		}
	}
}
