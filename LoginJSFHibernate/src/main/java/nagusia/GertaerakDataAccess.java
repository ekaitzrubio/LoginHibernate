package nagusia;

import eredua.JPAUtil;
import eredua.domeinua.Erabiltzailea;
import eredua.domeinua.LoginGertaera;
import jakarta.persistence.EntityGraph;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GertaerakDataAccess {

    public GertaerakDataAccess() {
    }
    
    public static void main(String[] args) {
        GertaerakDataAccess e = new GertaerakDataAccess();
        System.out.println("Gertaeren sorkuntza:");
        e.createAndStoreErabiltzailea("Ane", "125", "ikaslea");
        e.createAndStoreLoginGertaera("Ane", true, new Date());
        e.createAndStoreLoginGertaera("Ane", false, new Date());
        e.createAndStoreErabiltzailea("Kepa", "126", "ikaslea");
        e.createAndStoreLoginGertaera("Kepa", true, new Date());
        e.createAndStoreLoginGertaera("Kepa", false, new Date());
        
        
        /*
        List<Erabiltzailea> er = e.getErabiltzaileak();
        System.out.println("3.1 => Erabiltzaileak:" + er);
        List<LoginGertaera> lg = e.getLoginGertaerak();
        System.out.println("3.1 => Login Gertaerak: " + lg);

        Erabiltzailea erab = lg.get(0).getErabiltzailea();
        System.out.println("3.2 => " + erab);

        List<LoginGertaera> lg1 = e.getLoginGertaerakv1(erab.getIzena());
        System.out.println("3.3.1 => " + erab.getIzena() + "ren Login Gertaerak: " + lg1);
        List<LoginGertaera> lg2 = e.getLoginGertaerakv2(erab.getIzena());
        System.out.println("3.3.2 => " + erab.getIzena() + "ren Login Gertaerak: " + lg2);
        List<LoginGertaera> lg3 = e.getLoginGertaerakv3(erab.getIzena());
        System.out.println("3.3.3 => " + erab.getIzena() + "ren Login Gertaerak: " + lg3);

        System.out.println("3.4 => " + erab.getGertaerak());

        // 4.1 - Null balioak
        LoginGertaera lgAne = e.createAndStoreLoginGertaera("Ane", true, null);
        System.out.println("4.1 => " + lgAne);

        // 4.2 - Ondoz-ondoko ezabaketa (cascade)
        e.createAndStoreErabiltzailea("Nekane", "127", "ikaslea");
        e.createAndStoreLoginGertaera("Nekane", true, new Date());
        System.out.println("4.2.1 => " + e.getLoginGertaerak());
        boolean res = e.deleteErabiltzailea("Nekane");
        System.out.println("4.2.2 => " + e.getLoginGertaerak());

        // 4.3 - Ondoz-ondoko txertaketa/eguneraketa (cascade)
        erab = e.createAndStoreErabiltzaileaLoginGertaeraBatekin("Peru", "128", "ikaslea", true, new Date());
        System.out.println("4.3.1 => " + e.getErabiltzaileak());
        System.out.println("4.3.2 => " + e.getLoginGertaerak());
        System.out.println("4.3.3 => Erabiltzailea: " + erab + " Bere gertaerak: " + erab.getGertaerak());

        // 4.4 - Desberdintasunak memoria eta datu-basearen artean
        System.out.println("4.4 => Erabiltzailea: " + erab);
        System.out.println("4.4.1 => " + erab.getGertaerak());
        erab = e.getErabiltzailea("Peru");
        System.out.println("4.4.2 => " + erab.getGertaerak());
        */
        
         
        EntityManager em = JPAUtil.getEntityManager();
        LoginGertaera lg5;
        
        /*
        try {
        em.getTransaction().begin();
        System.out.println("5.1 => find(LoginGertaera.class,1L) => ");
        lg5 = em.find(LoginGertaera.class, 1L);
        System.out.println("5.2 => getErabiltzailea().getMota() => ");
        System.out.println(lg5.getErabiltzailea().getMota());
        em.getTransaction().commit();
        } catch (Exception ex) {
        if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
        }
        System.out.println("Errorea: " + ex.getMessage());
        } finally {em.close();}
        */
        
        
    }

    public Erabiltzailea createAndStoreErabiltzailea(String izena, String pasahitza, String mota) {
        EntityManager em = JPAUtil.getEntityManager();
        Erabiltzailea e = new Erabiltzailea();
        try {
            em.getTransaction().begin();
            e.setIzena(izena);
            e.setPasahitza(pasahitza);
            e.setMota(mota);
            em.persist(e);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
        return e;
    }

    public LoginGertaera createAndStoreLoginGertaera(String erabiltzailea, boolean login, Date data) {
        EntityManager em = JPAUtil.getEntityManager();
        LoginGertaera e = new LoginGertaera();
        try {
            em.getTransaction().begin();
            e.setErabiltzailea(em.find(Erabiltzailea.class, erabiltzailea));
            e.setLogin(login);
            e.setData(data);
            em.persist(e);
            em.getTransaction().commit();
        } catch (jakarta.persistence.PersistenceException ex) {
            e = null;
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Errorea: data falta da");
        }finally {
            em.close();
        }
        return e;
    }

    public List<LoginGertaera> getLoginGertaerak() {
        EntityManager em = JPAUtil.getEntityManager();
        List<LoginGertaera> result = new ArrayList<>();
        try {
            em.getTransaction().begin();
            result = em.createQuery("from LoginGertaera", LoginGertaera.class).getResultList();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
        return result;
    }

    public List<Erabiltzailea> getErabiltzaileak() {
        EntityManager em = JPAUtil.getEntityManager();
        List<Erabiltzailea> result = new ArrayList<>();
        try {
            em.getTransaction().begin();
            result = em.createQuery("from Erabiltzailea", Erabiltzailea.class).getResultList();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
        return result;
    }
    
    public List<LoginGertaera> getLoginGertaerakv1(String erabiltzaileaIzena) {
        EntityManager em = JPAUtil.getEntityManager();
        List<LoginGertaera> result = new ArrayList<>();
        try {
            em.getTransaction().begin();
            TypedQuery<LoginGertaera> q = em.createQuery(
                    "select lg from LoginGertaera lg inner join lg.erabiltzailea e where e.izena = :erabiltzaileaIzena",
                    LoginGertaera.class);
            q.setParameter("erabiltzaileaIzena", erabiltzaileaIzena);
            result = q.getResultList();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
        return result;
    }

    public List<LoginGertaera> getLoginGertaerakv2(String erabiltzaileaIzena) {
        EntityManager em = JPAUtil.getEntityManager();
        List<LoginGertaera> result = new ArrayList<>();
        try {
            em.getTransaction().begin();
            TypedQuery<LoginGertaera> q = em.createQuery(
                    "select lg from LoginGertaera lg where lg.erabiltzailea.izena = :erabiltzaileaIzena",
                    LoginGertaera.class);
            q.setParameter("erabiltzaileaIzena", erabiltzaileaIzena);
            result = q.getResultList();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
        return result;
    }

    public List<LoginGertaera> getLoginGertaerakv3(String erabiltzaileaIzena) {
        EntityManager em = JPAUtil.getEntityManager();
        List<LoginGertaera> result = new ArrayList<>();
        try {
            em.getTransaction().begin();
            jakarta.persistence.criteria.CriteriaBuilder cb = em.getCriteriaBuilder();
            jakarta.persistence.criteria.CriteriaQuery<LoginGertaera> query = cb.createQuery(LoginGertaera.class);
            jakarta.persistence.criteria.Root<LoginGertaera> loginGertaera = query.from(LoginGertaera.class);
            jakarta.persistence.criteria.Join<LoginGertaera, Erabiltzailea> erabiltzailea = loginGertaera.join("erabiltzailea");
            query.select(loginGertaera).where(cb.equal(erabiltzailea.get("izena"), erabiltzaileaIzena));
            result = em.createQuery(query).getResultList();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            if (em.isOpen()) {
                em.close();
            }
        }
        return result;
    }
    
    public boolean deleteErabiltzailea(String erabiltzailea) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Erabiltzailea e = em.find(Erabiltzailea.class, erabiltzailea);
            if (e != null) {
                em.remove(e);
            }
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Errorea: " + ex.toString());
            return false;
        } finally {
            if (em.isOpen()) {
                em.close();
            }
        }
    }
    
    public Erabiltzailea createAndStoreErabiltzaileaLoginGertaeraBatekin(
            String izena, String pasahitza, String mota, boolean login, Date data) {
        EntityManager em = JPAUtil.getEntityManager();
        Erabiltzailea e = new Erabiltzailea();
        LoginGertaera lg = new LoginGertaera();
        Set<LoginGertaera> gertaerak = new HashSet<>();
        try {
            em.getTransaction().begin();
            e.setIzena(izena);
            e.setPasahitza(pasahitza);
            e.setMota(mota);
            lg.setErabiltzailea(e);
            lg.setLogin(login);
            lg.setData(data);
            gertaerak.add(lg);
            e.setGertaerak(gertaerak);
            em.persist(e);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Errorea: " + ex.toString());
        } finally {
            if (em.isOpen()) {
                em.close();
            }
        }
        return e;
    }

    public Erabiltzailea getErabiltzailea(String erabiltzaileaIzena) {
        EntityManager em = JPAUtil.getEntityManager();
        Erabiltzailea result = null;
        try {
            em.getTransaction().begin();
            TypedQuery<Erabiltzailea> q = em.createQuery(
                    "select e from Erabiltzailea e where e.izena = :erabiltzaileaIzena",
                    Erabiltzailea.class);
            q.setParameter("erabiltzaileaIzena", erabiltzaileaIzena);
            result = q.getSingleResult();
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Errorea erabiltzailea errekuperatzean: " + ex.getMessage());
        } finally {
            em.close();
        }
        return result;
    }
}