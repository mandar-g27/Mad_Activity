package in.edu.vpt.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

public class CartFragment extends Fragment implements CartAdapter.OnCartChangedListener {
    
    private RecyclerView rvCartItems;
    private CartAdapter adapter;
    private TextView tvTotalPrice;
    private Button btnCheckout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);
        
        rvCartItems = view.findViewById(R.id.rvCartItems);
        tvTotalPrice = view.findViewById(R.id.tvTotalPrice);
        btnCheckout = view.findViewById(R.id.btnCheckout);

        view.findViewById(R.id.btnBack).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToHome();
            }
        });

        rvCartItems.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new CartAdapter(CartManager.getCartItems(), this);
        rvCartItems.setAdapter(adapter);

        updateTotal();

        btnCheckout.setOnClickListener(v -> {
            if (!CartManager.getCartItems().isEmpty()) {
                startActivity(new Intent(getActivity(), CheckoutActivity.class));
            }
        });
        
        return view;
    }

    private void updateTotal() {
        double total = CartManager.getTotalPrice();
        tvTotalPrice.setText(String.format(Locale.US, "$%.2f", total));
        btnCheckout.setEnabled(!CartManager.getCartItems().isEmpty());
    }

    @Override
    public void onCartChanged() {
        updateTotal();
    }
}