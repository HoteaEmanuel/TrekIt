package org.hotea.proiectjava.trekit.Models;

import org.hotea.proiectjava.trekit.Repository.UserRepository;

public class Session {
    private static Session instance;
    private User currentUser;
    public static synchronized Session getInstance()
    {
        if(instance==null) instance=new Session();
        return instance;
    }
    public User getCurrentUser(){
        return currentUser;
    }
    // Actualizam userul curent logat
    public void setCurrentUser(User newUser){
        if(currentUser==null){
            this.currentUser=newUser;
        }
    }

}
