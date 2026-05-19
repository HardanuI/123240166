/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.latres.presenter;

import com.pbo.latres.dto.InsertTodoDTO;
import com.pbo.latres.model.TodoRepository;
import com.pbo.latres.model.TodoTask;
/**
 *
 * @author Lenovo
 */
public class TodoPresenter implements TodoContract.Presenter {

    private final TodoContract.View view;
    private final TodoRepository repository;

    public TodoPresenter(TodoContract.View view, TodoRepository repository) {
        this.view = view;
        this.repository = repository;
    }

    @Override
    public void loadTodos() {
        view.showTodos(repository.getAll());
    }

    @Override
    public void onAddClicked() {
        String title = view.getTitleInput();
        String status = view.getStatusInput();

        if (title.isEmpty()) {
            view.showMessage("Task tidak boleh kosong");
            return;
        }

        repository.insert(new InsertTodoDTO(title, status));
        loadTodos();
        view.clearForm();
    }

    @Override
    public void onUpdateClicked() {
        int selectedId = view.getSelectedTodoId();

        if (selectedId == -1) {
            view.showMessage("Pilih data terlebih dahulu");
            return;
        }

        TodoTask task = new TodoTask(
            selectedId,
            view.getTitleInput(),
            view.getStatusInput()
        );

        repository.update(task);
        loadTodos();
        view.clearForm();
    }

    @Override
    public void onDeleteClicked() {
        int selectedId = view.getSelectedTodoId();

        if (selectedId == -1) {
            view.showMessage("Pilih data terlebih dahulu");
            return;
        }

        repository.deleteById(selectedId);
        loadTodos();
        view.clearForm();
    }

    @Override
    public void onClearClicked() {
        view.clearForm();
    }

    @Override
    public void onTableRowSelected() {
        int selectedId = view.getSelectedTodoId();

        if (selectedId == -1) {
            return;
        }

        TodoTask task = repository.getById(selectedId);
        if (task != null) {
            view.setForm(task);
        }
    }
}
