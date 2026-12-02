package ma.project.entities;

public  abstract  class Vehicule {
	protected int id;
	protected String immatriculation;
	protected String marque;
	protected double tarifJournalier;
	protected boolean  disponible;
	public abstract double calculerCout(int nbJours);
	public void afficherDetails() {
        System.out.println("id : " + id);
        System.out.println("immatriculation : " + immatriculation);
        System.out.println("Tarif journalier : "
                           + tarifJournalier + " DH");
        System.out.println("marque : "
                + marque);
        System.out.println("disponible:" + disponible);
    }

}

 
