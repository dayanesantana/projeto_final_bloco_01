package projeto_final_bloco_01.controller;

import java.util.ArrayList;
import java.util.List;
import projeto_final_bloco_01.model.Livro;
import projeto_final_bloco_01.repository.LivroRepository;

public class LivroController implements LivroRepository{
	
	private List<Livro> listaLivros = new ArrayList<Livro>();
	int numero = 0;
	

	@Override
	public void listarTodos() {
		for(var livro : listaLivros) {
			livro.visualizar();
		}
	}

	@Override
	public void cadastrar(Livro livro) {
		listaLivros.add(livro);
		System.out.printf("O livro Id %d foi criado com sucesso!%n", livro.getId());
	}

	@Override
	public void atualizar(Livro livro) {
		var buscaLivro = buscarNaCollection(livro.getId());
		if(buscaLivro != null) {
			listaLivros.set(listaLivros.indexOf(buscaLivro), livro);
			System.out.printf("O livro %d foi atualizado com sucesso!%n", livro.getId());
		} else {
			System.out.printf("O livro %d não foi encontrado!%n", numero);
		}
	}

	@Override
	public void deletar(int numero) {
		var livro = buscarNaCollection(numero);
		if(livro != null) {
			if(listaLivros.remove(livro) == true) {
				System.out.printf("O livro id %d foi excluido com sucesso!%n", numero);
			}
		} else {
			System.out.printf("O livro id %d não foi encontrado!%n", numero);
		}
	}

	@Override
	public void procurar(int numero) {
		var livro = buscarNaCollection(numero);
		
		if (livro != null) {
			livro.visualizar();
		} else {
			System.out.printf("O livro id %d não foi encontrado!%n", numero);
		}
	}
	
	public int gerarId() {
		return ++ numero;
	}
	
	public Livro buscarNaCollection(int numero) {
		for(var livro : listaLivros) {
			if(livro.getId() == numero) {
				return livro;
			}
		}return null;
	} 
}

