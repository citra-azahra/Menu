package com.example.menu;

import android.os.Bundle;
import android.view.*;

import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SecondFragment extends Fragment {

    RecyclerView recyclerView;
    DatabaseHelper db;
    ArrayList<Task> list;
    TaskAdapter adapter;
    SearchView searchView;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_second, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewDone);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        searchView = view.findViewById(R.id.etSearchDone);

        db = new DatabaseHelper(getContext());

        loadData();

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

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadData();
    }
    private void loadData() {
        list = db.getTasks(1);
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
}