package com.example.menu;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.*;
import android.widget.EditText;

import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainFragment extends Fragment {

    RecyclerView recyclerView;
    DatabaseHelper db;
    ArrayList<Task> list;
    TaskAdapter adapter;
    SearchView searchView;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_main, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        searchView = view.findViewById(R.id.etSearch);

        db = new DatabaseHelper(getContext());

        loadData();

        // SEARCHVIEW LISTENER
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterList(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return true;
            }
        });

        FloatingActionButton fab = view.findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> showDialog());

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        list = db.getTasks(0);
        adapter = new TaskAdapter(getContext(), list);
        recyclerView.setAdapter(adapter);
    }

    private void filterList(String text) {
        ArrayList<Task> filteredList = new ArrayList<>();

        for (Task task : list) {
            if (task.getTitle().toLowerCase()
                    .contains(text.toLowerCase())) {
                filteredList.add(task);
            }
        }

        adapter = new TaskAdapter(getContext(), filteredList);
        recyclerView.setAdapter(adapter);
    }

    private void showDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Tambah Tugas");

        EditText input = new EditText(getContext());
        builder.setView(input);

        builder.setPositiveButton("Tambah", (dialog, which) -> {
            db.addTask(input.getText().toString());
            loadData();
        });

        builder.setNegativeButton("Batal", null);
        builder.show();
    }
}