package to.msn.wings.shiritoriapp;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class VsCompMyDialogFragment extends DialogFragment {



 VsCompMainActivity activity;


    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

        activity=(VsCompMainActivity)requireActivity();
        Bundle args=requireArguments();
        String new_word=args.getString("new_word");
        AlertDialog.Builder builder=new AlertDialog.Builder(requireActivity());

        builder.setTitle("記録されていない単語です！")
                .setMessage(String.format("%sを登録しますか?",new_word))
                .setPositiveButton("はい",((dialog, which) -> {
                        activity.register_word(new_word);
                }))
                .setNegativeButton("いいえ",(dialog, which) -> {

                });


        return builder.create();
    }
}
