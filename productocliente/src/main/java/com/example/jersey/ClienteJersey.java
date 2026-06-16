package com.example.jersey;

import com.example.dto.Cuenta;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.GenericType;
import javax.ws.rs.core.MediaType;
import java.util.List;

public class ClienteJersey {

    private static final String BASE_URI = System.getenv("REST_BASE_URI") != null ? System.getenv("REST_BASE_URI") : "http://localhost:8082/productorest/api/cuentas";
    private final Client client;
    private final WebTarget target;

    public ClienteJersey(){
        client = ClientBuilder.newClient();
        target = client.target(BASE_URI);
    }

    public List<Cuenta> findAll(){
        return target.request(MediaType.APPLICATION_JSON).get(new GenericType<List<Cuenta>>(){});
    }

    public Cuenta find(String codigo){
        return target.path(codigo).request(MediaType.APPLICATION_JSON).get(Cuenta.class);
    }
    public void create(Cuenta cuenta){
        target.request(MediaType.APPLICATION_JSON).post(Entity.entity(cuenta, MediaType.APPLICATION_JSON));
    }

    public void edit(String codigo, Cuenta cuenta){
        target.path(codigo).request(MediaType.APPLICATION_JSON).put(Entity.entity(cuenta, MediaType.APPLICATION_JSON));
    }

    public void remove(String codigo){
        target.path(codigo).request().delete();
    }
    public String count(){
        return target.path("count").request(MediaType.TEXT_PLAIN).get(String.class);
    }

    public void close(){
        client.close();
    }
}