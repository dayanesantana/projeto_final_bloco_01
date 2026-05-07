package projeto_final_bloco_01.model;

public class Fisico extends Livro{
		
	private int isbn;

	public Fisico(int id, String titulo, String autor, int tipo, float preco, int isbn) {
		super(id, titulo, autor, tipo, preco);
		this.isbn = isbn;
	}

	public int getIsbn() {
		return isbn;
	}

	public void setIsbn(int isbn) {
		this.isbn = isbn;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("ISBN: " + isbn);
	}
}
