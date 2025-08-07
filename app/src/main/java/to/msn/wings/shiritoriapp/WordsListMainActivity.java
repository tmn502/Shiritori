package to.msn.wings.shiritoriapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class WordsListMainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_words_list_main);

        SiritoriDatabase helper=new SiritoriDatabase(this);
        ArrayList<String> data=new ArrayList<>();
        ListView wordList=findViewById(R.id.list);
        data.clear();
        try(SQLiteDatabase db=helper.getReadableDatabase();
            Cursor cs = db.rawQuery("SELECT word FROM words order by word " , null) ){
            boolean eol=cs.moveToFirst();
            while (eol){
                data.add(cs.getString(0));
                eol=cs.moveToNext();
            }
        }

        ArrayAdapter<String> adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,data);
        wordList.setAdapter(adapter);

        Button btn=findViewById(R.id.titlebtn);
        btn.setOnClickListener(v -> {
            finish();
        });


    }
}