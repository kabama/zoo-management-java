package fr.eni.zoo.dal;

import java.util.ArrayList;
import java.util.List;

import fr.eni.zoo.bo.Salarie;

public class SalarieDaoMock {
	private final List<Salarie> salaries = new ArrayList<>();
	private int id = 1;

	public int insert(Salarie salarie) throws DALException {
		if (salarie == null) {
			throw new DALException("Insertion impossible : le salarié ne peut pas être nul.");
		}
		int nouvelId = id++;
		salarie.setId(nouvelId);
		salaries.add(salarie.copie());
		return nouvelId;
	}

	public List<Salarie> findAll() {
		List<Salarie> resultat = new ArrayList<>();
		for (Salarie salarie : salaries) {
			resultat.add(salarie.copie());
		}
		return resultat;
	}

	public Salarie findById(int id) throws DALException {
		for (Salarie salarie : salaries) {
			if (salarie.getId() == id) {
				return salarie.copie();
			}
		}
		throw new DALException("Aucun salarié trouvé avec l'identifiant " + id + ".");
	}

	public void update(Salarie salarie) throws DALException {
		if (salarie == null) {
			throw new DALException("Mise à jour impossible : le salarié ne peut pas être nul.");
		}
		for (int i = 0; i < salaries.size(); i++) {
			if (salaries.get(i).getId() == salarie.getId()) {
				if (salaries.get(i).getClass() != salarie.getClass()) {
					throw new DALException("Mise à jour impossible : le type du salarié ne peut pas changer.");
				}
				salaries.set(i, salarie.copie());
				return;
			}
		}
		throw new DALException("Mise à jour impossible : aucun salarié avec l'identifiant " + salarie.getId() + ".");
	}

	public void delete(Salarie salarie) throws DALException {
		if (salarie == null) {
			throw new DALException("Suppression impossible : le salarié ne peut pas être nul.");
		}
		deleteById(salarie.getId());
	}

	public void deleteById(int id) throws DALException {
		boolean supprime = salaries.removeIf(salarie -> salarie.getId() == id);
		if (!supprime) {
			throw new DALException("Suppression impossible : aucun salarié avec l'identifiant " + id + ".");
		}
	}
}
