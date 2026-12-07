package com.example.kapecornernifranco;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {
    private String selectedSize = "8 pieces";
    private String selectedPrice = "₱229";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView txtDrink = findViewById(R.id.txtDrink);
        TextView txtPrice = findViewById(R.id.txtPrice);
        Button btnSmall = findViewById(R.id.btnSmall);
        Button btnMedium = findViewById(R.id.btnMedium);
        Button btnLarge = findViewById(R.id.btnLarge);
        Button btnCancel = findViewById(R.id.btnCancel);
        Button btnAdd = findViewById(R.id.btnAdd);
        btnSmall.setOnClickListener(v -> {
            selectedSize = "4 pieces";
            selectedPrice = "₱159";
            txtPrice.setText(selectedPrice);
        });
        btnMedium.setOnClickListener(v -> {
            selectedSize = "8 pieces";
            selectedPrice = "₱229";
            txtPrice.setText(selectedPrice);
        });
        btnLarge.setOnClickListener(v -> {
            selectedSize = "12 pieces";
            selectedPrice = "₱399";
            txtPrice.setText(selectedPrice);
        });
        btnCancel.setOnClickListener(v -> {
            selectedSize = "8 pieces";
            selectedPrice = "₱229";
            txtPrice.setText(selectedPrice);
            Toast.makeText(this, "Selection reset", Toast.LENGTH_SHORT).show();
        });
        btnAdd.setOnClickListener(v -> {
            String itemName = txtDrink.getText().toString();
            String message = "Added " + itemName + " (" + selectedSize + " - " + selectedPrice + ") to order";
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        });
    }
}