package vn.edu.vhu.ltdd.a8fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

/** Danh sách tin tức — tích hợp Fragment Result API, NC2 ViewModel và NC4 animations. */
public class NewsListFragment extends Fragment {

    private static final String TAG = "A8_231A010521/List";

    /** Khóa của kênh trao đổi kết quả giữa hai Fragment qua Fragment Result API. */
    public static final String REQUEST_KEY = "news_request";

    public static final String[] TIEU_DE = {
            "VHU khai giảng năm học mới",
            "Android Studio ra bản cập nhật",
            "Flutter 3.47 có gì mới?"
    };
    public static final String[] NOI_DUNG = {
            "Trường Đại học Văn Hiến tổ chức lễ khai giảng với sự tham dự của toàn thể sinh viên khóa mới...",
            "Bản cập nhật tập trung vào tốc độ build, trình soạn thảo layout và công cụ phân tích bộ nhớ...",
            "Phiên bản này bổ sung RadioGroup, cải tiến hiệu năng trên web và nhiều widget Material 3..."
    };

    private TextView tvDaDoc;
    private NewsSharedViewModel viewModel;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.d(TAG, "onAttach");
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_news_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.d(TAG, "onViewCreated");
        tvDaDoc = view.findViewById(R.id.tvDaDoc);
        LinearLayout box = view.findViewById(R.id.boxTin);

        // NC2: Lấy ViewModel dùng chung ở cấp Activity để giữ trạng thái khi chuyển tab & xoay máy
        viewModel = new ViewModelProvider(requireActivity()).get(NewsSharedViewModel.class);

        Button[] nutTin = new Button[TIEU_DE.length];
        for (int i = 0; i < TIEU_DE.length; i++) {
            final int viTri = i;
            Button b = new Button(requireContext());
            b.setAllCaps(false);
            b.setOnClickListener(v -> moChiTiet(viTri));
            nutTin[i] = b;
            box.addView(b);
        }

        // Quan sát LiveData từ NC2 ViewModel với getViewLifecycleOwner() để tự cập nhật giao diện
        viewModel.getTinGanNhat().observe(getViewLifecycleOwner(), tieuDe -> {
            for (int i = 0; i < TIEU_DE.length; i++) {
                nutTin[i].setText(viewModel.daDoc(TIEU_DE[i]) ? "✓ " + TIEU_DE[i] : TIEU_DE[i]);
            }
            if (tieuDe != null && !tieuDe.isEmpty()) {
                Integer soTin = viewModel.getSoTinDaDoc().getValue();
                int count = soTin != null ? soTin : 1;
                tvDaDoc.setText(getString(R.string.list_last_read_count, tieuDe, count, TIEU_DE.length));
            } else {
                tvDaDoc.setText(R.string.list_none_read);
            }
        });

        // Lắng nghe kết quả từ NewsDetailFragment qua Fragment Result API
        getParentFragmentManager().setFragmentResultListener(
                REQUEST_KEY, getViewLifecycleOwner(),
                (requestKey, bundle) -> {
                    String tieuDe = bundle.getString(NewsDetailFragment.KEY_TIEU_DE, "");
                    Log.d(TAG, "Nhận kết quả (Fragment Result API): đã đọc " + tieuDe);
                    viewModel.danhDauDaDoc(tieuDe);
                });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        tvDaDoc = null; // Giải phóng tham chiếu View để tránh rò rỉ bộ nhớ
        Log.d(TAG, "onDestroyView - View bị hủy (Fragment còn sống trong back stack nếu mở chi tiết)");
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }

    private void moChiTiet(int viTri) {
        NewsDetailFragment f = NewsDetailFragment.newInstance(TIEU_DE[viTri], NOI_DUNG[viTri]);
        getParentFragmentManager()
                .beginTransaction()
                // NC4: Hiệu ứng chuyển Fragment trượt vào / mờ dần và trượt ra khi nhấn Back
                .setCustomAnimations(
                        R.anim.slide_in_right,
                        R.anim.fade_out,
                        R.anim.fade_in,
                        R.anim.slide_out_right)
                .replace(R.id.fragmentContainer, f)
                .addToBackStack("chi_tiet") // có addToBackStack -> bấm Back quay lại danh sách
                .setReorderingAllowed(true)
                .commit();
    }
}
