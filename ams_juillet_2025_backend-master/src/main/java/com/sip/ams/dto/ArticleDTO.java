package com.sip.ams.dto;

public class ArticleDTO {
	private int id;
	private String libelle;
	private double price;
	private int idProvider;
	private String image;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public ArticleDTO() {
		super();
	}
	
	public ArticleDTO(int id, String libelle, double price, int idProvider, String image) {
		super();
		this.id = id;
		this.libelle = libelle;
		this.price = price;
		this.idProvider = idProvider;
		this.image = image;
	}
	public String getLibelle() {
		return libelle;
	}
	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getIdProvider() {
		return idProvider;
	}
	public void setIdProvider(int idProvider) {
		this.idProvider = idProvider;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}

}
