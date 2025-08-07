package to.msn.wings.shiritoriapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button solo=findViewById(R.id.solobtn);
        Button vsComp=findViewById(R.id.vsCompbtn);
        Button wordsList=findViewById(R.id.wordsListbtn);

        solo.setOnClickListener(v -> {
            Intent i=new Intent(this,SoloMainActivity.class);
            startActivity(i);
        });

        vsComp.setOnClickListener(v -> {
            Intent i=new Intent(this,VsCompMainActivity.class);
            startActivity(i);
        });


        wordsList.setOnClickListener(v -> {
            Intent i=new Intent(this,WordsListMainActivity.class);
            startActivity(i);

        });



    }
}