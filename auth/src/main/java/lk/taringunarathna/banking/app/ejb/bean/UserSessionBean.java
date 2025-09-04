package lk.taringunarathna.banking.app.ejb.bean;

import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import lk.taringunarathna.banking.app.core.model.User;
import lk.taringunarathna.banking.app.core.service.UserService;

import java.util.List;

@Stateless
public class UserSessionBean implements UserService {

    @PersistenceContext(unitName = "AppPU")
    private EntityManager em;

    @Override
    public User getUserById(Long id) {
        return em.find(User.class, id);
    }

    @Override
    public User getUserByUsername(String username) {
        return em.createNamedQuery("User.findByUsername", User.class)
                .setParameter("username", username)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    @RolesAllowed({"ADMIN"})
    @Override
    public void addUser(User user) {

        em.persist(user);
        em.flush();
        System.out.println("User " + user.getUsername() + " added");
    }

    @RolesAllowed({"USER","ADMIN"})
    @Override
    public void updateUser(User user) {
        em.merge(user);
    }

    @RolesAllowed({"ADMIN"})
    @DenyAll
    @Override
    public void deleteUser(User user) {
        em.remove(user);
    }

    @Override
    @PermitAll
    public boolean validate(String username, String password) {
        try {
            User user = em.createNamedQuery("User.findByUsernameAndPassword", User.class)
                    .setParameter("username", username)
                    .setParameter("password", password)
                    .getSingleResult();

            return user != null && user.getPassword().equals(password);
        } catch (NoResultException e) {
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            throw new EJBException("Error during user validation", e);
        }
    }

    @Override
    public User getUserByEmail(String email) {
        try {
            return em.createNamedQuery("User.findByEmail", User.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public User getUserByContact(String contact) {
        try {
            return em.createNamedQuery("User.findByContact", User.class)
                    .setParameter("contact", contact)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    public List<User> getAllUsers() {
        return em.createNamedQuery("User.findAll", User.class).getResultList();
    }


}
