/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.pbo.latres;

import com.pbo.latres.infrastructure.DatabaseConnection;
import com.pbo.latres.infrastructure.MySQLTodoRepository;
import com.pbo.latres.model.TodoRepository;
import com.pbo.latres.presenter.TodoContract;
import com.pbo.latres.presenter.TodoPresenter;
import com.pbo.latres.view.TodoView;
import com.pbo.latres.view.TodoViewAdapter;

/**
 *
 * @author farhannivta
 */
public class Latres {

    public static void main(String[] args) {
        // ── Model ─────────────────────────────────────────────────────────
        TodoRepository repository =
            new MySQLTodoRepository(DatabaseConnection.getInstance());

        // ── View ──────────────────────────────────────────────────────────
        TodoView view = new TodoView();

        // ── Adapter: wraps TodoView so it satisfies TodoContract.View ─────
        TodoViewAdapter adapter = new TodoViewAdapter(view);

        // ── Presenter ────────────────────────────────────────────────────
        TodoPresenter presenter = new TodoPresenter(adapter, repository);

        // ── Wire UI events → Presenter ───────────────────────────────────
        view.onAdd(e      -> presenter.onAddClicked());
        view.onUpdate(e   -> presenter.onUpdateClicked());
        view.onDelete(e   -> presenter.onDeleteClicked());
        view.onClear(e    -> presenter.onClearClicked());
        view.onTableSelect(e -> presenter.onTableRowSelected());

        // ── Initial data load ────────────────────────────────────────────
        presenter.loadTodos();
    }
}
