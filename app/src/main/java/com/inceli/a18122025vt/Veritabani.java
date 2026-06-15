package com.inceli.a18122025vt;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class Veritabani extends SQLiteOpenHelper {
    private static final String VERITABANI_ADI="urunler.db";
    private static final int SURUM = 1;
    private final String TABLO_ADI="urunler";
    private final String SUTUN_KOD="kod";
    private final String SUTUN_AD="ad";
    private final String SUTUN_MIKTAR="miktar";
    private final String SUTUN_FIYAT="fiyat";

    public Veritabani(@Nullable Context context) {
        super(context, VERITABANI_ADI, null, SURUM);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String tabloOlustur = "CREATE TABLE "+TABLO_ADI
                +" ("+SUTUN_KOD+" TEXT PRIMARY KEY, "+
                SUTUN_AD+" TEXT, "+
                SUTUN_MIKTAR+" INTEGER, "+
                SUTUN_FIYAT+" REAL)";
        db.execSQL(tabloOlustur);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS "+TABLO_ADI);
        onCreate(db);
    }
    public boolean urunEkle(Urun urun){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(SUTUN_KOD,urun.getKod());
        values.put(SUTUN_AD,urun.getAd());
        values.put(SUTUN_MIKTAR,urun.getMiktar());
        values.put(SUTUN_FIYAT,urun.getFiyat());
        long sonuc=db.insert(TABLO_ADI,null,values);
        return sonuc>0;
    }
    public boolean urunGuncelleme(Urun urun){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(SUTUN_AD,urun.getAd());
        values.put(SUTUN_MIKTAR,urun.getMiktar());
        values.put(SUTUN_FIYAT,urun.getFiyat());
        long sonuc=db.update(TABLO_ADI,values,SUTUN_KOD+"=?",new String[]{urun.getKod()});
        db.close();
        return sonuc>0;
    }
    public boolean urunSil(String kod){
        SQLiteDatabase db = this.getWritableDatabase();
        long sonuc=db.delete(TABLO_ADI,SUTUN_KOD+"=?",new String[]{kod});
        db.close();
        return sonuc>0;
    }
    public ArrayList<Urun> tumUrunler(){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM "+TABLO_ADI,null);
        ArrayList<Urun> urunListesi = new ArrayList<>();
        if (cursor.moveToFirst()){
            do {
                Urun urun = new Urun(cursor.getString(0), cursor.getString(1),cursor.getInt(2),cursor.getDouble(3));
                urunListesi.add(urun);
            } while(cursor.moveToNext());
            cursor.close();
            db.close();
        }
        return urunListesi;
    }
}
