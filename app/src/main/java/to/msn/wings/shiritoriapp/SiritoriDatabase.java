package to.msn.wings.shiritoriapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class SiritoriDatabase extends SQLiteOpenHelper {

    static final private String DBNAME="siritori.sqlite";
    static final private int VERSION=1;

    public SiritoriDatabase(Context context){
        super(context,DBNAME,null,VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        if (db!=null){
            db.execSQL("CREATE TABLE used_words (id INTEGER PRIMARY KEY AUTOINCREMENT , word TEXT)");
            db.execSQL("CREATE TABLE words (id INTEGER PRIMARY KEY AUTOINCREMENT , word TEXT,first_char TEXT, last_char TEXXT)");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('あさ', 'あ', 'さ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('あめ', 'あ', 'め');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('あり', 'あ', 'り');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('いす', 'い', 'す');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('いぬ', 'い', 'ぬ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('いけ', 'い', 'け');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('うみ', 'う', 'み');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('うた', 'う', 'た');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('えき', 'え', 'き');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('えび', 'え', 'び');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('おに', 'お', 'に');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('おゆ', 'お', 'ゆ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('かお', 'か', 'お');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('かさ', 'か', 'さ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('かみ', 'か', 'み');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('かわ', 'か', 'わ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('きつね', 'き', 'ね');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('きもの', 'き', 'の');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('くつ', 'く', 'つ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('くま', 'く', 'ま');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('けしき', 'け', 'き');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('けむり', 'け', 'り');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('こえ', 'こ', 'え');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ことり', 'こ', 'り');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('こども', 'こ', 'も');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('さけ', 'さ', 'け');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('さる', 'さ', 'る');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('しお', 'し', 'お');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('しろ', 'し', 'ろ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('すし', 'す', 'し');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('せみ', 'せ', 'み');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('せなか', 'せ', 'か');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('そら', 'そ', 'ら');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('そと', 'そ', 'と');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('たこ', 'た', 'こ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('たにん', 'た', 'ん');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ちず', 'ち', 'ず');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ちゃわん', 'ち', 'ん');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('つき', 'つ', 'き');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('てがみ', 'て', 'み');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('てんき', 'て', 'き');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('とけい', 'と', 'い');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ともだち', 'と', 'ち');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('なみ', 'な', 'み');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('なべ', 'な', 'べ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('にわ', 'に', 'わ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ぬの', 'ぬ', 'の');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ねこ', 'ね', 'こ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('のり', 'の', 'り');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('はし', 'は', 'し');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('はな', 'は', 'な');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('はる', 'は', 'る');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ひかり', 'ひ', 'り');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ひと', 'ひ', 'と');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ふね', 'ふ', 'ね');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('へや', 'へ', 'や');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ほし', 'ほ', 'し');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ほん', 'ほ', 'ん');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('まくら', 'ま', 'ら');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('まど', 'ま', 'ど');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('みみ', 'み', 'み');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('むし', 'む', 'し');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('めがね', 'め', 'ね');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('もり', 'も', 'り');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('やま', 'や', 'ま');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('やね', 'や', 'ね');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ゆき', 'ゆ', 'き');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('よる', 'よ', 'る');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('らいおん', 'ら', 'ん');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('らっぱ', 'ら', 'ぱ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('りす', 'り', 'す');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('るす', 'る', 'す');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('れいぞうこ', 'れ', 'こ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ろうそく', 'ろ', 'く');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('わたし', 'わ', 'し');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('わに', 'わ', 'に');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('おかし', 'お', 'し');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('おさら', 'お', 'ら');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('つくえ', 'つ', 'え');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('すな', 'す', 'な');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('くも', 'く', 'も');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('うし', 'う', 'し');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('あじ', 'あ', 'じ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('しんぶん', 'し', 'ん');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('かがみ', 'か', 'み');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('てぶくろ', 'て', 'ろ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('まんが', 'ま', 'が');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('けいたい', 'け', 'い');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('き', 'き', 'き');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('みず', 'み', 'ず');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('かぜ', 'か', 'ぜ');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ゆび', 'ゆ', 'び');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('かど', 'か', 'ど');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('こおり', 'こ', 'り');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('あし', 'あ', 'し');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('かめ', 'か', 'め');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ふとん', 'ふ', 'ん');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('もも', 'も', 'も');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('そば', 'そ', 'ば');");
            db.execSQL("INSERT INTO words (word, first_char, last_char) VALUES ('ちかてつ', 'ち', 'つ');");




        }
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (db!=null){
            db.execSQL("DROP TABLE IF EXISTS used_words");
            db.execSQL("DROP TABLE IF EXISTS words");
            onCreate(db);
        }
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
    }
}
