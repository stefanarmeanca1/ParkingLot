package org.parkinglot.parkinglot.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.example.parkingLot.entities.User;
import org.example.parkingLot.entities.UserGroup;
import org.parkinglot.parkinglot.common.UserDTO;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class UsersBean
{
    private static final Logger LOG = Logger.getLogger(UsersBean.class.getName());

    @Inject
    PasswordBean passwordBean;

    @PersistenceContext
    EntityManager entitiyManager;

    List<UserDTO> copyUsersToDTO(List<User> users)
    {
        List<UserDTO> userDTOs = new ArrayList<UserDTO>();

       for(User user : users)
       {
           UserDTO userDTO = new UserDTO(user.getId(),
                                      user.getUsername(),
                                      user.getEmail());

           userDTOs.add(userDTO);
       }

       return userDTOs;
    }

    public List<UserDTO> findAllUsers()
    {
        LOG.info("findAllUsers");

        try
        {
            TypedQuery<User> typedQuery = entitiyManager.createQuery("SELECT u FROM User u", User.class);
            List<User> users = typedQuery.getResultList();
            return copyUsersToDTO(users);
        }

        catch(Exception ex)
        {
            throw new EJBException(ex);
        }
    }

    private void assignGroupsToUser(String username, Collection<String> groups)
    {
        LOG.info("assignGroupsToUser");

        for(String group : groups)
        {
            UserGroup userGroup = new UserGroup();
            userGroup.setUsername(username);
            userGroup.setUserGroup(group);

            LOG.info("ID before persist: " + userGroup.getId());

            entitiyManager.persist(userGroup);

            LOG.info("ID after persist: " + userGroup.getId());

        }
    }

    public void createUser(
            String username,
            String email,
            String password,
            Collection<String> groups)
    {
        LOG.info("createUser");

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(passwordBean.convertToSHA256(password));
        entitiyManager.persist(newUser);

        assignGroupsToUser(username, groups);
    }

    public Collection<String> findUsernamesByUserIDs(
            Collection<Long> userIDs)
    {
        List<String> usernames =
                entitiyManager.createQuery("SELECT u.username FROM User u WHERE u.id IN :userIDs", String.class)
                        .setParameter("userIDs", userIDs)
                        .getResultList();

        return usernames;
    }
}
