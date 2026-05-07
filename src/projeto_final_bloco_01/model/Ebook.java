package projeto_final_bloco_01.model;

public class Ebook extends Livro{

	String formato = "ePub";
	public Ebook(int id, String titulo, String autor, int tipo, float preco, String formato) {
		super(id, titulo, autor, tipo, preco);
		this.formato = formato;
	}
	public String getFormato() {
		return formato;
	}
	public void setFormato(String formato) {
		this.formato = formato;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Formato: " + formato);
	}
}
