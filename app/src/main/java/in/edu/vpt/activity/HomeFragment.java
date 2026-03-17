package in.edu.vpt.activity;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class HomeFragment extends Fragment {

    private RecyclerView rvPopularProducts;
    private ProductAdapter adapter;
    private DatabaseHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        dbHelper = new DatabaseHelper(getContext());
        rvPopularProducts = view.findViewById(R.id.rvPopularProducts);
        rvPopularProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));
        
        adapter = new ProductAdapter(dbHelper.getAllProducts(getContext()));
        rvPopularProducts.setAdapter(adapter);

        EditText etSearch = view.findViewById(R.id.etSearch);
        if (etSearch != null) {
            etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if (actionId == EditorInfo.IME_ACTION_SEARCH || 
                        (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                        String query = etSearch.getText().toString();
                        if (getActivity() instanceof MainActivity) {
                            ((MainActivity) getActivity()).navigateToShop(query);
                        }
                        return true;
                    }
                    return false;
                }
            });
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (adapter != null && dbHelper != null) {
            adapter.setProducts(dbHelper.getAllProducts(getContext()));
        }
    }
}