package p135l0;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* renamed from: l0.N */
/* loaded from: classes.dex */
public final class C1588N extends Observable {
    /* renamed from: a */
    public final boolean m3552a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    /* renamed from: b */
    public final void m3553b(int i, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            C1607d0 c1607d0 = (C1607d0) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = c1607d0.f5727a;
            recyclerView.m2378k(null);
            C1602b c1602b = recyclerView.f3749f;
            c1602b.getClass();
            if (i != i3) {
                ArrayList arrayList = (ArrayList) c1602b.f5710c;
                arrayList.add(c1602b.m3611l(null, 8, i, i3));
                c1602b.f5708a |= 8;
                if (arrayList.size() == 1) {
                    c1607d0.m3649a();
                }
            }
        }
    }

    /* renamed from: c */
    public final void m3554c(int i, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            C1607d0 c1607d0 = (C1607d0) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = c1607d0.f5727a;
            recyclerView.m2378k(null);
            C1602b c1602b = recyclerView.f3749f;
            if (i3 < 1) {
                c1602b.getClass();
            } else {
                ArrayList arrayList = (ArrayList) c1602b.f5710c;
                arrayList.add(c1602b.m3611l(null, 4, i, i3));
                c1602b.f5708a |= 4;
                if (arrayList.size() == 1) {
                    c1607d0.m3649a();
                }
            }
        }
    }

    /* renamed from: d */
    public final void m3555d(int i, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            C1607d0 c1607d0 = (C1607d0) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = c1607d0.f5727a;
            recyclerView.m2378k(null);
            C1602b c1602b = recyclerView.f3749f;
            if (i3 < 1) {
                c1602b.getClass();
            } else {
                ArrayList arrayList = (ArrayList) c1602b.f5710c;
                arrayList.add(c1602b.m3611l(null, 1, i, i3));
                c1602b.f5708a |= 1;
                if (arrayList.size() == 1) {
                    c1607d0.m3649a();
                }
            }
        }
    }

    /* renamed from: e */
    public final void m3556e(int i, int i3) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            C1607d0 c1607d0 = (C1607d0) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = c1607d0.f5727a;
            recyclerView.m2378k(null);
            C1602b c1602b = recyclerView.f3749f;
            if (i3 < 1) {
                c1602b.getClass();
            } else {
                ArrayList arrayList = (ArrayList) c1602b.f5710c;
                arrayList.add(c1602b.m3611l(null, 2, i, i3));
                c1602b.f5708a |= 2;
                if (arrayList.size() == 1) {
                    c1607d0.m3649a();
                }
            }
        }
    }
}
