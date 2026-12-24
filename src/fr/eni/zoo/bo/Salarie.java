package fr.eni.zoo.bo;

public abstract class Salarie {
	private int id;
	private String nom;
	private String prenom;
	private double salaire;
	
	private Adresse adresse;
	
	
	// Constructeurs
	
	public Salarie() {
		
	}
	
	public Salarie(int id, String nom, String prenom, double salaire, Adresse adresse) {
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.salaire = salaire;
		this.adresse = adresse;
	}

	public abstract Salarie copie();

	protected void copierVers(Salarie cible) {
		cible.id = id;
		cible.nom = nom;
		cible.prenom = prenom;
		cible.salaire = salaire;
		cible.adresse = adresse == null ? null
				: new Adresse(adresse.getId(), adresse.getNumero(), adresse.getRue(), adresse.getVille(),
						adresse.getCodePostal());
	}

	@Override
	public String toString() {
		return "[id=" + id + ", nom=" + nom + ", prenom=" + prenom + ", salaire=" + salaire  + "]";
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public double getSalaire() {
		return salaire;
	}

	public void setSalaire(double salaire) {
		this.salaire = salaire;
	}

	public Adresse getAdresse() {
		return adresse;
	}

	public void setAdresse(Adresse adresse) {
		this.adresse = adresse;
	}

}