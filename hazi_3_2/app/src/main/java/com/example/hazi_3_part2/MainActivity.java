package com.example.hazi_3_part2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Product> products= new ArrayList<>();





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


        EditText code=findViewById(R.id.product_code);
        EditText name=findViewById(R.id.product_name);
        EditText price=findViewById(R.id.product_price);
        Button addProduct=findViewById(R.id.add_product);
        Button cancel_button=findViewById(R.id.cancel_button);
        Button view_list=findViewById(R.id.list_items);
        TextView product_list=findViewById(R.id.products_lists);

        addProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

               String product_code=code.getText().toString();
               String product_name=name.getText().toString();
               String product_price=price.getText().toString().trim();
               Double double_product_price=Double.parseDouble(product_price);




                if (product_code.isEmpty() || product_name.isEmpty() || product_price.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Minden mezőt ki kell tölteni!", Toast.LENGTH_SHORT).show();
                    return;
                }
                Product product=new Product(product_code,product_name,double_product_price);

                products.add(product);
                code.setText("");
                name.setText("");
                price.setText("");

            }
        });

        cancel_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                code.setText("");
                name.setText("");
                price.setText("");
            }
        });

        view_list.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(products.isEmpty()){
                    product_list.setText("Meg nincs termek");
                }
                StringBuilder sb=new StringBuilder();

                for(Product p:products){
                    sb.append(p.getCode()).append("-").append(p.getName()).append("-").append(p.getPrice()).append("\n");


                }
                product_list.setText(sb.toString());


            }
        });


    }

}