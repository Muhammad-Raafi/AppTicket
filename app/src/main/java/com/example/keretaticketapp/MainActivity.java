package com.example.keretaticketapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.SearchView;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper myDb;
    EditText etNama, etRute, etJadwal, etHarga, etId;
    Button btnAdd, btnUpdate, btnDelete;
    RecyclerView recyclerView;
    TiketAdapter tiketAdapter;
    List<Tiket> tiketList = new ArrayList<>();
    SearchView searchView; // ✅ pakai androidx.appcompat.widget.SearchView

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myDb = new DatabaseHelper(this);

        // ✅ Inisialisasi view
        etNama = findViewById(R.id.etNama);
        etRute = findViewById(R.id.etRute);
        etJadwal = findViewById(R.id.etJadwal);
        etHarga = findViewById(R.id.etHarga);
        etId = findViewById(R.id.etId);

        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        searchView = findViewById(R.id.searchView);

        tiketAdapter = new TiketAdapter(tiketList);
        recyclerView.setAdapter(tiketAdapter);

        addData();
        updateData();
        deleteData();
        loadData();

        // Filter tiket pakai SearchView
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                tiketAdapter.filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                tiketAdapter.filter(newText);
                return false;
            }
        });
    }

    public void addData() {
        btnAdd.setOnClickListener(v -> {
            boolean isInserted = myDb.insertData(
                    etNama.getText().toString(),
                    etRute.getText().toString(),
                    etJadwal.getText().toString(),
                    etHarga.getText().toString()
            );
            Toast.makeText(MainActivity.this,
                    isInserted ? "Data berhasil ditambah" : "Gagal tambah data",
                    Toast.LENGTH_SHORT).show();
            loadData();
        });
    }

    public void updateData() {
        btnUpdate.setOnClickListener(v -> {
            boolean isUpdate = myDb.updateData(
                    etId.getText().toString(),
                    etNama.getText().toString(),
                    etRute.getText().toString(),
                    etJadwal.getText().toString(),
                    etHarga.getText().toString()
            );
            Toast.makeText(MainActivity.this,
                    isUpdate ? "Data berhasil diupdate" : "Gagal update data",
                    Toast.LENGTH_SHORT).show();
            loadData();
        });
    }

    public void deleteData() {
        btnDelete.setOnClickListener(v -> {
            Integer deletedRows = myDb.deleteData(etId.getText().toString());
            Toast.makeText(MainActivity.this,
                    deletedRows > 0 ? "Data dihapus" : "Gagal hapus data",
                    Toast.LENGTH_SHORT).show();
            loadData();
        });
    }

    private void loadData() {
        tiketList.clear();
        Cursor res = myDb.getAllData();
        if (res.getCount() == 0) {
            Toast.makeText(this, "Tidak ada data", Toast.LENGTH_SHORT).show();
            tiketAdapter.notifyDataSetChanged();
            return;
        }
        while (res.moveToNext()) {
            tiketList.add(new Tiket(
                    res.getString(0), // ID
                    res.getString(1), // Nama
                    res.getString(2), // Rute
                    res.getString(3), // Jadwal
                    res.getString(4)  // Harga
            ));
        }
        tiketAdapter.notifyDataSetChanged();
    }
}
