package com.example.bean;

import com.example.dto.Cuenta;
import com.example.jersey.ClienteJersey;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import java.util.List;

@ManagedBean
@SessionScoped
public class CuentaBean {

    private String codigo;
    private String nombre;
    private String tipoCuenta;
    private List<Cuenta> cuentas;

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipoCuenta() { return tipoCuenta; }
    public void setTipoCuenta(String tipoCuenta) { this.tipoCuenta = tipoCuenta; }

    public List<Cuenta> getCuentas() { return cuentas; }

    public String insertar() {
        ClienteJersey cliente = new ClienteJersey();
        try {
            Cuenta c = new Cuenta();
            c.setCodigo(codigo);
            c.setNombre(nombre);
            c.setTipoCuenta(tipoCuenta);
            cliente.create(c);
            limpiar();
            listar();
        } finally {
            cliente.close();
        }
        return null;
    }

    public String listar() {
        ClienteJersey cliente = new ClienteJersey();
        try {
            cuentas = cliente.findAll();
        } finally {
            cliente.close();
        }
        return null;
    }

    public String buscar() {
        ClienteJersey cliente = new ClienteJersey();
        try {
            Cuenta c = cliente.find(codigo);
            if (c != null) {
                this.nombre = c.getNombre();
                this.tipoCuenta = c.getTipoCuenta();
            }
        } finally {
            cliente.close();
        }
        return null;
    }

    public String modificar() {
        ClienteJersey cliente = new ClienteJersey();
        try {
            Cuenta c = new Cuenta();
            c.setCodigo(codigo);
            c.setNombre(nombre);
            c.setTipoCuenta(tipoCuenta);
            cliente.edit(codigo, c);
            limpiar();
            listar();
        } finally {
            cliente.close();
        }
        return null;
    }

    public String eliminar() {
        ClienteJersey cliente = new ClienteJersey();
        try {
            cliente.remove(codigo);
            limpiar();
            listar();
        } finally {
            cliente.close();
        }
        return null;
    }

    public String seleccionar(Cuenta c) {
        this.codigo = c.getCodigo();
        this.nombre = c.getNombre();
        this.tipoCuenta = c.getTipoCuenta();
        return null;
    }

    public String eliminarFila(String cod) {
        ClienteJersey cliente = new ClienteJersey();
        try {
            cliente.remove(cod);
            listar();
        } finally {
            cliente.close();
        }
        return null;
    }

    private void limpiar() {
        this.codigo = null;
        this.nombre = null;
        this.tipoCuenta = null;
    }
}
