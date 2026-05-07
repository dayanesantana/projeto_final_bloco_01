package projeto_final_bloco_01.model;

public abstract class Livro {

	private int id;
	private String titulo;
	private String autor;
	private float preco;
	private int tipo;
	
	
	public Livro(int id, String titulo, String autor, int tipo, float preco) {
		this.id = id;
		this.titulo = titulo;
		this.autor = autor;
		this.preco = preco;
		this.tipo = tipo;
	}


	public int getTipo() {
		return tipo;
	}


	public void setTipo(int tipo) {
		this.tipo = tipo;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getTitulo() {
		return titulo;
	}


	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	public String getAutor() {
		return autor;
	}


	public void setAutor(String autor) {
		this.autor = autor;
	}


	public float getPreco() {
		return preco;
	}


	public void setPreco(float preco) {
		this.preco = preco;
	}
	
	public void visualizar() {

		String tipo = "";

		switch (this.tipo) {
		case 1:
			tipo = "Físico";
			break;
		case 2:
			tipo = "Ebook";
			break;
		}

		System.out.println("\n\n***********************************************************");
		System.out.println("Informações do livro:");
		System.out.println("***********************************************************");
		System.out.println("Código: " + this.id);
		System.out.println("Titulo: " + this.titulo);
		System.out.println("Autor: " + this.autor);
		System.out.println("Tipo: " + tipo);
		System.out.printf("Preço: R$ %.2f%n", this.preco);
	}
}
