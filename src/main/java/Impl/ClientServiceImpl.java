package Impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import model.Client;
import model.Endereco;
import repository.ClientRepository;
import repository.EnderecoRepository;
import service.ClientService;
import service.ViaCepService;

public class ClientServiceImpl implements ClientService {
	
	@Autowired
	private ClientRepository clientRepository;
	
	@Autowired
	private EnderecoRepository enderecoRepository;
	
	@Autowired
	private ViaCepService viaCepService;
	
	@Override
	public Iterable<Client> buscarTodos() {
		return clientRepository.findAll();
	}

	@Override
	public Optional<Client> buscarPorId(Long id) {
		return clientRepository.findById(id);
	}

	@Override
	public void inserir(Client client) {
		String cep = client.getEndereco().getCep();
		Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
				
				Endereco novoEndereco = viaCepService.consultar(cep);
				enderecoRepository.save(novoEndereco);
				return novoEndereco;
		});	
		client.setEndereco(endereco);
		clientRepository.save(client);
		
	}

	@Override
	public void atualizar(Long id, Client client) {
		Optional<Client> clientId = clientRepository.findById(id);
		if (clientId.isPresent()) {
			String cep = client.getEndereco().getCep();
			Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
					
					Endereco novoEndereco = viaCepService.consultar(cep);
					enderecoRepository.save(novoEndereco);
					return novoEndereco;
			});	
			client.setEndereco(endereco);
			clientRepository.save(client);
		}
		
	}

	@Override
	public void deletar(Long id) {
		clientRepository.deleteById(id);
		
	}

}
