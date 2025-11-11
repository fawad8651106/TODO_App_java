package com.mycompany.todo_app;

import todoapp.view.TodoAppUI;

public class TODO_App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new TodoAppUI().setVisible(true));
    }
}
