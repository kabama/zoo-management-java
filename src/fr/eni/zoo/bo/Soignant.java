package fr.eni.zoo.bo;

public class Soignant extends Salarie {
	private  TypeAnimal specialite;
	
	
	public Soignant() {
		
		
	}
	
	public Soignant(int id, String nom, String prenom,double salaire, Adresse adresse, TypeAnimal specialite) {
		super(id, nom, prenom, salaire, adresse);
		this.specialite = specialite;
	}
	
	// Getters et Setters

	public TypeAnimal getSpecialite() {
		return specialite;
	}

	public void setSpecialite(TypeAnimal specialite) {
		this.specialite = specialite;
	}

	@Override
	public Soignant copie() {
		Soignant copie = new Soignant();
		copierVers(copie);
		copie.specialite = specialite;
		return copie;
	}

	@Override
	public String toString() {
		return "Soignant" + super.toString() + " " + "[specialite=" + specialite + "]";
	}
	
	
	
	
	
	
	
	
	

}
