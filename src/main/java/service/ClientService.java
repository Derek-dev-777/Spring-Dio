package service;

import java.util.Optional;

import model.Client;

public interface ClientService {
	
	Iterable<Client> buscarTodos();
	
	Optional<Client> buscarPorId(Long id);
	
	void inserir(Client client);
	
	void atualizar(Long id, Client client);
	
	void deletar(Long id);
	
}
