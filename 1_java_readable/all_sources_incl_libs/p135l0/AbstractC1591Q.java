package p135l0;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import p035I2.C0352a;
import p055P.C0559o;

/* renamed from: l0.Q */
/* loaded from: classes.dex */
public abstract class AbstractC1591Q {

    /* renamed from: a */
    public C1586L f5666a;

    /* renamed from: b */
    public ArrayList f5667b;

    /* renamed from: c */
    public long f5668c;

    /* renamed from: d */
    public long f5669d;

    /* renamed from: e */
    public long f5670e;

    /* renamed from: f */
    public long f5671f;

    /* renamed from: b */
    public static void m3557b(AbstractC1623l0 abstractC1623l0) {
        RecyclerView recyclerView;
        int i = abstractC1623l0.f5808j;
        if (abstractC1623l0.m3677g() || (i & 4) != 0 || (recyclerView = abstractC1623l0.f5816r) == null) {
            return;
        }
        recyclerView.m2348I(abstractC1623l0);
    }

    /* renamed from: a */
    public abstract boolean mo3558a(AbstractC1623l0 abstractC1623l0, AbstractC1623l0 abstractC1623l02, C0559o c0559o, C0559o c0559o2);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3559c(AbstractC1623l0 abstractC1623l0) {
        C1586L c1586l = this.f5666a;
        if (c1586l != null) {
            boolean z2 = true;
            abstractC1623l0.m3685o(true);
            if (abstractC1623l0.f5806h != null && abstractC1623l0.f5807i == null) {
                abstractC1623l0.f5806h = null;
            }
            abstractC1623l0.f5807i = null;
            if ((abstractC1623l0.f5808j & 16) != 0) {
                return;
            }
            RecyclerView recyclerView = c1586l.f5662a;
            recyclerView.m2373h0();
            C1614h c1614h = recyclerView.f3751g;
            C0352a c0352a = c1614h.f5754b;
            C1586L c1586l2 = c1614h.f5753a;
            int i = c1614h.f5756d;
            View view = abstractC1623l0.f5799a;
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
                }
                try {
                    c1614h.f5756d = 2;
                    int indexOfChild = c1586l2.f5662a.indexOfChild(view);
                    if (indexOfChild == -1) {
                        c1614h.m3665j(view);
                    } else if (c0352a.m724d(indexOfChild)) {
                        c0352a.m727g(indexOfChild);
                        c1614h.m3665j(view);
                        c1586l2.m3551h(indexOfChild);
                    }
                    if (z2) {
                        AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
                        C1603b0 c1603b0 = recyclerView.f3745d;
                        c1603b0.m3632l(m2332L);
                        c1603b0.m3629i(m2332L);
                        if (RecyclerView.f3708B0) {
                            Log.d("RecyclerView", "after removing animated view: " + view + ", " + recyclerView);
                        }
                    }
                    recyclerView.m2375i0(!z2);
                    if (z2 && abstractC1623l0.m3681k()) {
                        recyclerView.removeDetachedView(view, false);
                        return;
                    }
                } finally {
                    c1614h.f5756d = 0;
                }
            }
            if (c1614h.f5757e != view) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
            }
            z2 = false;
            if (z2) {
            }
            recyclerView.m2375i0(!z2);
            if (z2) {
            }
        }
    }

    /* renamed from: d */
    public abstract void mo3560d(AbstractC1623l0 abstractC1623l0);

    /* renamed from: e */
    public abstract void mo3561e();

    /* renamed from: f */
    public abstract boolean mo3562f();
}
