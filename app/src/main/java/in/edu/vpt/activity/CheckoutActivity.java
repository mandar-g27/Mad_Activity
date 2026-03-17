package in.edu.vpt.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class CheckoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        TextView tvSubtotalValue = findViewById(R.id.tvSubtotalValue);
        TextView tvTaxesValue = findViewById(R.id.tvTaxesValue);
        TextView tvTotalAmount = findViewById(R.id.tvTotalAmount);

        double total = CartManager.getTotalPrice();
        double taxes = total * 0.08;
        double finalTotal = total + taxes;

        tvSubtotalValue.setText(String.format(Locale.US, "$%.2f", total));
        tvTaxesValue.setText(String.format(Locale.US, "$%.2f", taxes));
        tvTotalAmount.setText(String.format(Locale.US, "$%.2f", finalTotal));
        
        Button btnPlaceOrder = findViewById(R.id.btnPlaceOrder);
        btnPlaceOrder.setOnClickListener(v -> {
            CartManager.clearCart();
            startActivity(new Intent(CheckoutActivity.this, OrderSuccessActivity.class));
            finish();
        });
    }
}