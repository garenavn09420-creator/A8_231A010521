package vn.edu.vhu.ltdd.a8fragment;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/**
 * NC2: ViewModel dùng chung ở cấp Activity (ViewModelProvider(requireActivity()))
 * giúp giữ trạng thái các bản tin đã đọc xuyên suốt khi chuyển tab và khi xoay màn hình.
 */
public class NewsSharedViewModel extends ViewModel {

    private final NewsStateLogic stateLogic = new NewsStateLogic();
    private final MutableLiveData<String> tinGanNhatLive = new MutableLiveData<>(null);
    private final MutableLiveData<Integer> soTinDaDocLive = new MutableLiveData<>(0);

    public void danhDauDaDoc(String tieuDe) {
        stateLogic.danhDauDaDoc(tieuDe);
        // Cập nhật soTinDaDocLive trước khi phát sự kiện tinGanNhatLive để Observer luôn đọc đúng số lượng mới
        soTinDaDocLive.setValue(stateLogic.getSoTinDaDoc());
        tinGanNhatLive.setValue(stateLogic.getTinGanNhat());
    }

    public LiveData<String> getTinGanNhat() {
        return tinGanNhatLive;
    }

    public LiveData<Integer> getSoTinDaDoc() {
        return soTinDaDocLive;
    }

    public boolean daDoc(String tieuDe) {
        return stateLogic.daDoc(tieuDe);
    }
}
