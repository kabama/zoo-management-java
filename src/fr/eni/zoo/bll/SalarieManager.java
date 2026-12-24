package fr.eni.zoo.bll;

import java.util.List;

import fr.eni.zoo.bo.Salarie;
import fr.eni.zoo.dal.DALException;
import fr.eni.zoo.dal.SalarieDaoMock;

public class SalarieManager {
	private final SalarieDaoMock dao = new SalarieDaoMock();
	
	public int ajouterSalarie(Salarie salarie) throws BLLException {
		validerSalarie(salarie);
		try {
			return dao.insert(salarie);
		} catch (DALException e) {
			throw new BLLException("Erreur lors de l'insertion du salarié", e);
		}
	}

	private static void validerSalarie(Salarie salarie) throws BLLException {
		StringBuilder erreurs = new StringBuilder();

		if (salarie == null) {
			erreurs.append("Le salarié ne peut pas être nul.");
		} else {
			if (salarie.getNom() == null || salarie.getNom().trim().isEmpty()) {
				ajouterErreur(erreurs, "Le nom du salarié est obligatoire");
			}
			if (salarie.getPrenom() == null || salarie.getPrenom().trim().isEmpty()) {
				ajouterErreur(erreurs, "Le prénom du salarié est obligatoire");
			}
			if (!Double.isFinite(salarie.getSalaire()) || salarie.getSalaire() < 1000) {
				ajouterErreur(erreurs, "Le salaire du salarié doit être un nombre fini supérieur ou égal à 1000");
			}
		}
		if (erreurs.length() > 0) {
			throw new BLLException(erreurs.toString());
		}
	}

	private static void ajouterErreur(StringBuilder erreurs, String message) {
		if (erreurs.length() > 0) {
			erreurs.append(System.lineSeparator());
		}
		erreurs.append(message);
	}


	
	public void supprimerSalarie(Salarie salarie) throws BLLException {
		if (salarie == null || salarie.getId() <= 0) {
			throw new BLLException("Suppression impossible : un identifiant salarié valide est requis.");
		}
		try {
			dao.deleteById(salarie.getId());
		} catch (DALException e) {
			throw new BLLException("Erreur lors de la suppression du salarié", e);
		}
	}
	
	public void majSalarie(Salarie salarie) throws BLLException {
		validerSalarie(salarie);
		if (salarie.getId() <= 0) {
			throw new BLLException("Mise à jour impossible : un identifiant salarié valide est requis.");
		}
		try {
			dao.update(salarie);
		} catch (DALException e) {
			throw new BLLException("Erreur lors de la mise à jour du salarié", e);
		}
	}

	public Salarie rechercherSalarie(int id) throws BLLException {
		try {
			return dao.findById(id);
		} catch (DALException e) {
			throw new BLLException("Aucun salarié trouvé avec l'identifiant " + id + ".", e);
		}
	}

	public List<Salarie> rechercherTousSalaries() {
		return dao.findAll();
	}

	public double getMasseSalariale() {
		double masseSalariale = 0;
		for (Salarie salarie : dao.findAll()) {
			masseSalariale += salarie.getSalaire();
		}
		return masseSalariale;
	}

	public double getMoyenneSalaire() {
		List<Salarie> salaries = dao.findAll();
		if (salaries.isEmpty()) {
			return 0;
		}

		double totalSalaires = 0;
		for (Salarie salarie : salaries) {
			totalSalaires += salarie.getSalaire();
		}
		return totalSalaires / salaries.size();
	}
	
	
	
	
	
	

}