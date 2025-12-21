package com.example.hazi_6;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {
    private static final String FRAG1_TAG = "Fragment1Tag";
    private static final String FRAG2_TAG = "Fragment2Tag";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        if (savedInstanceState == null) {

            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

            if (getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE) {
                fragmentTransaction.add(R.id.fragment_container_1, new Fragment1(), FRAG1_TAG);
                fragmentTransaction.add(R.id.fragment_container_2, new Fragment2(), FRAG2_TAG);

            } else {

                if (fragmentManager.findFragmentByTag(FRAG2_TAG) != null) {
                    fragmentTransaction.remove(fragmentManager.findFragmentByTag(FRAG2_TAG));
                }

                fragmentTransaction.add(R.id.fragment_container_1, new Fragment1(), FRAG1_TAG);
            }

            fragmentTransaction.commit();
        }


    }
}