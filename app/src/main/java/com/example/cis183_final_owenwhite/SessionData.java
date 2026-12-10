package com.example.cis183_final_owenwhite;

public class SessionData {
    private static User selectedUser;
    public static User getSelectedUser() {
        return selectedUser;
    }

    public static void setSelectedUser(User sentUser) {
        SessionData.selectedUser = sentUser;
    }
}