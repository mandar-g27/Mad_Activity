package in.edu.vpt.activity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ShopFragment extends Fragment {

    private RecyclerView rvProducts;
    private ProductAdapter adapter;
    private String query;
    private DatabaseHelper dbHelper;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            query = getArguments().getString("query");
        }
        dbHelper = new DatabaseHelper(getContext());
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_shop, container, false);

        rvProducts = view.findViewById(R.id.rvProducts);
        rvProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));

        loadProducts();

        TextView tvTitle = view.findViewById(R.id.tvTitle);
        if (tvTitle != null && query != null && !query.isEmpty()) {
            tvTitle.setText("Results for: " + query);
        }

        view.findViewById(R.id.btnBack).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToHome();
            }
        });

        return view;
    }

    private void loadProducts() {
        List<Product> products;
        if (query != null && !query.isEmpty()) {
            products = dbHelper.searchProducts(getContext(), query);
        } else {
            products = dbHelper.getAllProducts(getContext());
        }

        if (adapter == null) {
            adapter = new ProductAdapter(products);
            rvProducts.setAdapter(adapter);
        } else {
            adapter.setProducts(products);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        loadProducts();
    }
}