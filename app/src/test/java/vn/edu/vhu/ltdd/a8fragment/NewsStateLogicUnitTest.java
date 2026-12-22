package vn.edu.vhu.ltdd.a8fragment;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class NewsStateLogicUnitTest {

    @Test
    public void testInitialStateEmpty() {
        NewsStateLogic logic = new NewsStateLogic();
        assertNull(logic.getTinGanNhat());
        assertEquals(0, logic.getSoTinDaDoc());
        assertFalse(logic.daDoc("VHU khai giảng năm học mới"));
    }

    @Test
    public void testMarkReadTracksUniqueAndLatest() {
        NewsStateLogic logic = new NewsStateLogic();
        logic.danhDauDaDoc("VHU khai giảng năm học mới");
        logic.danhDauDaDoc("Android Studio ra bản cập nhật");
        logic.danhDauDaDoc("VHU khai giảng năm học mới"); // đọc lại không tăng trùng

        assertEquals(2, logic.getSoTinDaDoc());
        assertEquals("VHU khai giảng năm học mới", logic.getTinGanNhat());
        assertTrue(logic.daDoc("VHU khai giảng năm học mới"));
        assertTrue(logic.daDoc("Android Studio ra bản cập nhật"));
    }

    @Test
    public void testIgnoreBlankTitle() {
        NewsStateLogic logic = new NewsStateLogic();
        logic.danhDauDaDoc("   ");
        logic.danhDauDaDoc(null);
        assertEquals(0, logic.getSoTinDaDoc());
        assertNull(logic.getTinGanNhat());
    }
}
