package br.com.devbankcode.dao;

import br.com.devbankcode.model.Cliente;

public class ClienteDAO extends GenericDAO<Cliente>{

    public ClienteDAO() {
        super(Cliente.class);
    }
}
