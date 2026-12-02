package p134l;

import android.view.ActionMode;
import android.view.SearchEvent;
import android.view.Window;

/* renamed from: l.k */
/* loaded from: classes.dex */
public abstract class AbstractC1572k {
    /* renamed from: a */
    public static boolean m3525a(Window.Callback callback, SearchEvent searchEvent) {
        return callback.onSearchRequested(searchEvent);
    }

    /* renamed from: b */
    public static ActionMode m3526b(Window.Callback callback, ActionMode.Callback callback2, int i) {
        return callback.onWindowStartingActionMode(callback2, i);
    }
}
