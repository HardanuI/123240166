/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.latres.presenter;

import com.pbo.latres.model.TodoTask;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface TodoContract {

    /**
     * What the Presenter can ask the View to do.
     */
    interface View {
        String getTitleInput();
        String getStatusInput();
        int getSelectedTodoId();

        void showTodos(List<TodoTask> tasks);
        void showMessage(String message);
        void clearForm();
        void setForm(TodoTask task);
    }

    /**
     * What the View can ask the Presenter to do.
     */
    interface Presenter {
        void onAddClicked();
        void onUpdateClicked();
        void onDeleteClicked();
        void onClearClicked();
        void onTableRowSelected();
        void loadTodos();
    }
}
