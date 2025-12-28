package br.com.estoque.model;

import java.util.Objects;

public class Toner {

	private String nomeToner;
	private String setorImpressora;
	private int quantidade;
	private int mediaEstoque;
	private Integer id;
	
	
	public String getNomeToner() {
		return nomeToner;
	}
	public void setNomeToner(String nomeToner) {
		this.nomeToner = nomeToner;
	}
	public String getSetorImpressora() {
		return setorImpressora;
	}
	public void setSetorImpressora(String setorImpressora) {
		this.setorImpressora = setorImpressora;
	}
	public int getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	public int getMediaEstoque() {
		return mediaEstoque;
	}
	public void setMediaEstoque(int mediaEstoque) {
		this.mediaEstoque = mediaEstoque;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Toner other = (Toner) obj;
		return Objects.equals(id, other.id);
	}
	
	
}
