/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.latres.view;

import com.pbo.latres.model.TodoTask;
import com.pbo.latres.presenter.TodoContract;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class TodoViewAdapter implements TodoContract.View {

    private final TodoView view;

    public TodoViewAdapter(TodoView view) {
        this.view = view;
    }

    @Override
    public String getTitleInput() {
        return view.getTitleInput();
    }

    @Override
    public String getStatusInput() {
        return view.getStatusInput();
    }

    @Override
    public int getSelectedTodoId() {
        return view.getSelectedTodoId();
    }

    @Override
    public void showTodos(List<TodoTask> tasks) {
        view.showTodos(tasks);
    }

    @Override
    public void showMessage(String message) {
        view.showMessage(message);
    }

    @Override
    public void clearForm() {
        view.clearForm();
    }

    @Override
    public void setForm(TodoTask task) {
        view.setForm(task);
    }
}
