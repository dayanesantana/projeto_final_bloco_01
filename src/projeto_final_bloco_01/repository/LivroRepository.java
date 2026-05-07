package projeto_final_bloco_01.repository;

import projeto_final_bloco_01.model.Livro;

public interface LivroRepository {

	public void listarTodos();
	public void cadastrar(Livro livro);
	public void atualizar(Livro livro);
	public void deletar(int numero);
	public void procurar(int numero);
}
