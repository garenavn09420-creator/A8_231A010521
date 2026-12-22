package vn.edu.vhu.ltdd.a8fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

/** Tab Cá nhân — truyền layout qua super(...) và quan sát số tin đã đọc từ NC2 ViewModel. */
public class ProfileFragment extends Fragment {

    private static final String KEY_TEN = "key_ten";
    private static final String KEY_MSSV = "key_mssv";

    public static ProfileFragment newInstance(String ten, String mssv) {
        ProfileFragment f = new ProfileFragment();
        Bundle args = new Bundle();
        args.putString(KEY_TEN, ten);
        args.putString(KEY_MSSV, mssv);
        f.setArguments(args);
        return f;
    }

    public ProfileFragment() {
        super(R.layout.fragment_profile);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Bundle args = requireArguments();
        ((TextView) view.findViewById(R.id.tvTen)).setText(args.getString(KEY_TEN));
        ((TextView) view.findViewById(R.id.tvMssv)).setText(
                getString(R.string.profile_mssv, args.getString(KEY_MSSV)));

        // NC2: Dùng chung ViewModel ở cấp Activity để hiển thị thống kê đồng bộ giữa các tab
        TextView tvThongKe = view.findViewById(R.id.tvThongKeDoc);
        NewsSharedViewModel vm = new ViewModelProvider(requireActivity()).get(NewsSharedViewModel.class);
        vm.getSoTinDaDoc().observe(getViewLifecycleOwner(), count -> {
            int soTin = count != null ? count : 0;
            tvThongKe.setText(getString(R.string.profile_read_stats, soTin, NewsListFragment.TIEU_DE.length));
        });
    }
}
