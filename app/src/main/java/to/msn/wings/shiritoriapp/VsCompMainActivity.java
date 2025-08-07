package to.msn.wings.shiritoriapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;

import java.util.ArrayList;

public class VsCompMainActivity extends AppCompatActivity {

    String bfwdlast;

    SiritoriDatabase helper=new SiritoriDatabase(this);



    int flag;

    public boolean check_word(String word){
        for(int i=0;i<word.length();i++){
                if(word.charAt(i)<'あ'||'ん'<word.charAt(i)){
                    return false;
                }
            }
        return true;

    }

    public boolean used_word(String word) {

        String[]select={word};
        try (SQLiteDatabase db = helper.getReadableDatabase();
             Cursor cs = db.rawQuery("SELECT * FROM used_words\n" +
                     "WHERE word=?", select)) {


            if (cs.moveToFirst()) {
                return true;
            }
            else return false;
        }
    }

    public boolean registered_word(String word){
        String[]select={word};
        try (SQLiteDatabase db = helper.getReadableDatabase();
             Cursor cs = db.rawQuery("SELECT * FROM words\n" +
                     "WHERE word=?", select)) {


            if (cs.moveToFirst()) {
                return true;
            }
            else return false;
        }
    }


    public void register_word(String word){
        String first=word.substring(0,1);
        String last = word.substring(word.length() - 1);

        String[]select={word,first,last};
        try(SQLiteDatabase db=helper.getWritableDatabase();){
            db.execSQL("INSERT INTO words (word,first_char,last_char)VALUES(?,?,?)",select);
        }
        Toast.makeText(this,"登録しました",Toast.LENGTH_SHORT).show();

    }

    public void register_used_word(String word){
        String[]select={word};
        try(SQLiteDatabase db=helper.getWritableDatabase();){
            db.execSQL("INSERT INTO used_words (word)VALUES(?)",select);
        }
    }





    String cpuLast;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.vscomp_activity_main);




        TextView guide = findViewById(R.id.tv2);

        TextView beforeWord = findViewById(R.id.beforeWord);
        EditText nowWord = findViewById(R.id.wordNow);
        Button send = findViewById(R.id.button);

        TextView judge = findViewById(R.id.judge);


        ArrayList<String>data=new ArrayList<>();
        ListView list=findViewById(R.id.list);



        flag=0;
        try(SQLiteDatabase db=helper.getWritableDatabase();
            SQLiteStatement sql=db.compileStatement("DELETE FROM used_words")){

            sql.executeUpdateDelete();
            judge.setText("");
            data.clear();
            beforeWord.setText("しりとり");
            cpuLast = "り";
            guide.setText(String.format("「%s」から始まる単語",cpuLast));
            ArrayAdapter<String>adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,data);
            list.setAdapter(adapter);
        }
        Button reset=findViewById(R.id.newgame);
        reset.setOnClickListener(v -> {


            flag=0;
            try(SQLiteDatabase db=helper.getWritableDatabase();
                SQLiteStatement sql=db.compileStatement("DELETE FROM used_words")){

                sql.executeUpdateDelete();
                judge.setText("");
               data.clear();
               beforeWord.setText("しりとり");
                cpuLast = "り";
                guide.setText(String.format("「%s」から始まる単語", cpuLast));
                ArrayAdapter<String>adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,data);
                list.setAdapter(adapter);
            }
        });



        Button word_list_btn=findViewById(R.id.word_list_btn);

        word_list_btn.setOnClickListener(v -> {
            finish();


        });
        Button list_btn=findViewById(R.id.list_btn);


        list_btn.setOnClickListener(v -> {

            data.clear();
            try(SQLiteDatabase db=helper.getReadableDatabase();
                Cursor cs = db.rawQuery("SELECT * FROM used_words"
                        , null) ){
                boolean eol=cs.moveToFirst();
                while (eol){
                    data.add(cs.getString(1));
                    eol=cs.moveToNext();
                }
            }

            ArrayAdapter<String>adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,data);
            list.setAdapter(adapter);



        });






        send.setOnClickListener(v -> {
            if (flag==0){
                String nwwd=nowWord.getText().toString();
                if (nwwd.length()!=0){
                    String nwwdstart=nwwd.substring(0,1);


                    if (check_word(nwwd)){
                        if (nwwdstart.equals(cpuLast)){
                            if(used_word(nwwd)){
                                Toast.makeText(this, String.format("%sはすでに使われています。", nwwd), Toast.LENGTH_SHORT).show();
                                beforeWord.setText("あなたの負けです");

                                flag=1;
                            }else{
                                if (registered_word(nwwd)){



                                    register_used_word(nwwd);
                                    Toast.makeText(this, String.format("%sを使いました。", nwwd), Toast.LENGTH_SHORT).show();
                                    nowWord.setText("");
                                    bfwdlast = nwwd.substring(nwwd.length() - 1);
                                    if(bfwdlast.equals("ん")){
                                        Toast.makeText(this, String.format("「ん」で終わっています。", nwwd), Toast.LENGTH_SHORT).show();
                                        beforeWord.setText("あなたの負けです");

                                        flag=1;
                                    }else {
                                        String[]select={bfwdlast};
                                        try (SQLiteDatabase db=helper.getReadableDatabase();
                                             Cursor cs=db.rawQuery("select word from words where first_char=?",select)){
                                            boolean eol=cs.moveToFirst();

                                            while (eol){

                                                if(!used_word(cs.getString(0))){
                                                    beforeWord.setText(cs.getString(0));
                                                    cpuLast = cs.getString(0).substring(cs.getString(0).length()-1);
                                                    guide.setText(String.format("「%s」から始まる単語", cpuLast));
                                                    register_used_word(cs.getString(0));
                                                    break;
                                                }
                                                eol=cs.moveToNext();

                                            }
                                            if (cpuLast.equals("ん")){
                                                beforeWord.setText("CPUの負けです");
                                                flag=1;
                                            }
                                            if(eol==false){
                                                beforeWord.setText("CPUの負けです");
                                                flag=1;
                                            }

                                        }
                                    }


                                }else {
                                    Toast.makeText(this, "登録されていません", Toast.LENGTH_SHORT).show();
                                    DialogFragment dialog=new VsCompMyDialogFragment();
                                    Bundle args=new Bundle();
                                    args.putString("new_word",nwwd);
                                    dialog.setArguments(args);


                                    dialog.show(getSupportFragmentManager(),"register_word");


                                }
                            }
                        }else {
                            Toast.makeText(this, "しりとりになっていません", Toast.LENGTH_SHORT).show();
                        }
                    }else {
                        Toast.makeText(this, "ひらがなでお願いします。", Toast.LENGTH_SHORT).show();
                        nowWord.setText("");
                    }
                }
            }
    });


    }
}