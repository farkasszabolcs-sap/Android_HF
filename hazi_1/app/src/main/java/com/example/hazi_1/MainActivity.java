package com.example.hazi_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnAdd=findViewById(R.id.btnAdd);
        Button btnSub=findViewById(R.id.btnSub);
        Button btnMult=findViewById(R.id.btnMult);
        Button btnDiv=findViewById(R.id.btnDiv);
        EditText num1=findViewById(R.id.edtNumber1);
        EditText num2=findViewById(R.id.edtNumber2);



        TextView result=findViewById(R.id.result);


        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    double eredmeny=Double.parseDouble(num1.getText().toString())+Double.parseDouble(num2.getText().toString());
                    result.setText(Double.toString(eredmeny));
                }
                catch(NumberFormatException e){
                    result.setText("Hibas");

                }



            }
        });
        btnSub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    double eredmeny=Double.parseDouble(num1.getText().toString())-Double.parseDouble(num2.getText().toString());
                    result.setText(Double.toString(eredmeny));
                }
                catch(NumberFormatException e){
                    result.setText("Hibas");

                }



            }
        });
        btnMult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    double eredmeny=Double.parseDouble(num1.getText().toString())*Double.parseDouble(num2.getText().toString());
                    result.setText(Double.toString(eredmeny));
                }
                catch(NumberFormatException e){
                    result.setText("Hibas");

                }



            }
        });
        btnDiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    double eredmeny=Double.parseDouble(num1.getText().toString())/Double.parseDouble(num2.getText().toString());
                    result.setText(Double.toString(eredmeny));
                }
                catch(NumberFormatException e){
                    result.setText("Hibas");

                }



            }
        });
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    double eredmeny=Double.parseDouble(num1.getText().toString())+Double.parseDouble(num2.getText().toString());
                    result.setText(Double.toString(eredmeny));
                }
                catch(NumberFormatException e){
                    result.setText("Hibas");

                }



            }
        });




    }








}