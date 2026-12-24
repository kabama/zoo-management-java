package fr.eni.zoo.bo;

public class Gardien extends Salarie {
	private boolean gardienDeNuit;
	
	// Constructeurs
	
	public Gardien() {
		
	}
	
	public Gardien(int id, String nom, String prenom, Adresse adresse,double salaire, boolean gardienDeNuit) {
		super(id, nom, prenom, salaire, adresse);
		this.gardienDeNuit = gardienDeNuit;
	}
	
	public Gardien(int id, String nom, String prenom, double salaire, Adresse adresse, boolean gardienDeNuit) {
		this(id, nom, prenom, adresse, salaire, gardienDeNuit);
	}
	
	// Getters et Setters

	public boolean isGardienDeNuit() {
		return gardienDeNuit;
	}

	public void setGardienDeNuit(boolean gardienDeNuit) {
		this.gardienDeNuit = gardienDeNuit;
	}

	@Override
	public Gardien copie() {
		Gardien copie = new Gardien();
		copierVers(copie);
		copie.gardienDeNuit = gardienDeNuit;
		return copie;
	}
	
	@Override
	public String toString() {
		return "Gardien" + super.toString() + " [gardienDeNuit=" + gardienDeNuit + "]";
	}
	
	
	
	

	
	
	
	
	
	

}