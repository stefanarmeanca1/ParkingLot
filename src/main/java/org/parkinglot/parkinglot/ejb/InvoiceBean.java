package org.parkinglot.parkinglot.ejb;

import jakarta.ejb.Stateful;
import jakarta.enterprise.context.SessionScoped;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Stateful
@SessionScoped
public class InvoiceBean  implements Serializable
{
    Set<Long> userIDs = new HashSet<Long>();

    public Set<Long> getUserIDs() { return userIDs; }
    public void setUserIDs(Set<Long> userIDs) { this.userIDs = userIDs; }
}
