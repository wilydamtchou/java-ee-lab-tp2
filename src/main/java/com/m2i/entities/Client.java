package com.m2i.entities;

public class Client extends User {
    private Integer clientId;
	private String nom;
	private String prenom;
	private String email;
	private String telephone;
	//private Double solde;


	public Client() {
		super();
		clientId = (int) ((int)(Math.random()*10000) +1L);
		//solde = 0.0;
	}

	public Integer getClientId() {
		return clientId;
	}
	public void setClientId(Integer clientId) {
		this.clientId = clientId;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getEmail() {
		return email;
	}

	@Override
	public String toString() {
		return "Client [clientId=" + clientId + ", nom=" + nom + ", prenom=" + prenom + ", email=" + email
				+ ", telephone=" + telephone + ", username=" + username + "]";
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	//public Double getSolde() {
		//return this.solde;
	//}
}
