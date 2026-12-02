package p134l;

import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.Window;
import java.util.List;

/* renamed from: l.l */
/* loaded from: classes.dex */
public abstract class AbstractC1573l {
    /* renamed from: a */
    public static void m3527a(Window.Callback callback, List<KeyboardShortcutGroup> list, Menu menu, int i) {
        callback.onProvideKeyboardShortcuts(list, menu, i);
    }
}
