# A8_231A010521 — Lab A8: Giao diện modular với Fragment (Bản tin VHU)

- **Học phần:** INT4211 – Lập trình trên các thiết bị di động
- **Sinh viên:** Lê Hoàng Thiện Nhân
- **MSSV:** 231A010521
- **Package:** `vn.edu.vhu.ltdd.a8fragment`
- **Ngôn ngữ / SDK:** Java / Minimum SDK API 24

## Chức năng đã hoàn thành
1. **Kiến trúc 1 Activity + nhiều Fragment:**
   - `MainActivity` sử dụng `FragmentContainerView` (không dùng `FrameLayout`) và `BottomNavigationView` 3 tab (`Trang chủ`, `Tin tức`, `Cá nhân`), chỉ nạp tab mặc định khi `savedInstanceState == null` để tránh nạp chồng khi xoay màn hình.
2. **4 Fragment chuẩn quy ước:**
   - `HomeFragment`: ghi log đầy đủ 11 callback vòng đời Fragment (`TAG = A8_231A010521/Home`).
   - `NewsListFragment`: hiển thị danh sách bản tin VHU, mở chi tiết bằng `replace` + `addToBackStack("chi_tiet")`, nhận kết quả trả về qua **Fragment Result API** (`setFragmentResultListener` với `getViewLifecycleOwner()`).
   - `NewsDetailFragment`: nhận dữ liệu theo mẫu **`newInstance` + `Bundle` arguments** (không dùng constructor có tham số), gửi kết quả bằng `setFragmentResult` và quay lại bằng `popBackStack()`.
   - `ProfileFragment`: truyền layout qua `super(R.layout.fragment_profile)` kết hợp `newInstance`.
3. **Hai bài nâng cao đã chọn (2/4 bài):**
   - **NC2:** Giữ trạng thái bản tin đã đọc xuyên suốt các tab và sau xoay màn hình bằng `NewsSharedViewModel` dùng chung ở cấp Activity (`new ViewModelProvider(requireActivity())`).
   - **NC4:** Hiệu ứng chuyển Fragment mượt mà bằng `setCustomAnimations` (`slide_in_right`, `fade_out`, `fade_in`, `slide_out_right`).
