package com.example.service;

import com.example.entity.Cuenta;
import com.example.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("cuentas")
public class CuentaFacadeREST {

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Cuenta> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createNamedQuery("Cuenta.findAll", Cuenta.class).getResultList();
        } finally {
            em.close();
        }
    }

    @GET
    @Path("{codigo}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Cuenta find(@PathParam("codigo") String codigo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Cuenta.class, codigo);
        } finally {
            em.close();
        }
    }

    @GET
    @Path("count")
    @Produces({MediaType.TEXT_PLAIN})
    public String count() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long total = (Long) em.createQuery("SELECT COUNT(c) FROM Cuenta c").getSingleResult();
            return total.toString();
        } finally {
            em.close();
        }
    }

    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public void create(Cuenta cuenta) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(cuenta);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @PUT
    @Path("{codigo}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public void edit(@PathParam("codigo") String codigo, Cuenta cuenta) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            cuenta.setCodigo(codigo);
            em.merge(cuenta);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @DELETE
    @Path("{codigo}")
    public void remove(@PathParam("codigo") String codigo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cuenta c = em.find(Cuenta.class, codigo);
            if (c != null) {
                em.remove(c);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
