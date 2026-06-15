package com.inceli.a18122025vt;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listView;
    ArrayList<Urun> urunListesi;
    ArrayAdapter<String> urunAdapter;
    int seciliIndex=-1;
    Veritabani vt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        vt = new Veritabani(this);
        listView = findViewById(R.id.listView);
        urunListesi=vt.tumUrunler();
        urunAdapter=new ArrayAdapter<>(this,android.R.layout.simple_list_item_1);
        listView.setAdapter(urunAdapter);
        listeyiGuncelle();
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
               seciliIndex=position;
            }
        });

    }

    public void ekle(View view) {
        AlertPencere(false);
    }

    public void sil(View view) {
        if (seciliIndex>=0){
        vt.urunSil(urunListesi.get(seciliIndex).getKod().toString());}
        listeyiGuncelle();
    }

    public void guncelle(View view) {
        if (seciliIndex>=0){
        AlertPencere(true);}
    }
    public void listeyiGuncelle() {
        urunListesi = vt.tumUrunler();
        urunAdapter.clear();
        for (Urun urun:
             urunListesi) {
            urunAdapter.add(urun.toString());
        }
    }
    private void AlertPencere(boolean guncelle){
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_edit_product,null);
        EditText kod = dialogView.findViewById(R.id.editTextKod);
        EditText ad = dialogView.findViewById(R.id.editTextAd);
        EditText miktar = dialogView.findViewById(R.id.editTextMiktar);
        EditText fiyat = dialogView.findViewById(R.id.editTextFiyat);
        if (guncelle){
            Urun urun = urunListesi.get(seciliIndex);
            kod.setText(urun.getKod().toString());
            ad.setText(urun.getAd().toString());
            miktar.setText(String.valueOf(urun.getMiktar()));
            fiyat.setText(String.valueOf(urun.getFiyat()));
        }
        new AlertDialog.Builder(this).setView(dialogView).setPositiveButton("Kaydet", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String urunKod = kod.getText().toString();
                String urunAd = ad.getText().toString();
                int urunMiktar = Integer.parseInt(miktar.getText().toString());
                double urunFiyat = Double.parseDouble(fiyat.getText().toString());
                Urun urun = new Urun(urunKod,urunAd,urunMiktar,urunFiyat);
                if (guncelle){
                    vt.urunGuncelleme(urun);
                }
                else {
                    vt.urunEkle(urun);
                }

                listeyiGuncelle();

            }
        }).setNegativeButton("İptal",null).show();
    }
}