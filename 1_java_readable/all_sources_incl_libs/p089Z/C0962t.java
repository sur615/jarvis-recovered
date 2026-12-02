package p089Z;

import android.util.SparseArray;

/* renamed from: Z.t */
/* loaded from: classes.dex */
public final class C0962t {

    /* renamed from: a */
    public final SparseArray f3172a;

    /* renamed from: b */
    public C0965w f3173b;

    public C0962t(int i) {
        this.f3172a = new SparseArray(i);
    }

    /* renamed from: a */
    public final void m1977a(C0965w c0965w, int i, int i3) {
        int m1983a = c0965w.m1983a(i);
        SparseArray sparseArray = this.f3172a;
        C0962t c0962t = sparseArray == null ? null : (C0962t) sparseArray.get(m1983a);
        if (c0962t == null) {
            c0962t = new C0962t(1);
            sparseArray.put(c0965w.m1983a(i), c0962t);
        }
        if (i3 > i) {
            c0962t.m1977a(c0965w, i + 1, i3);
        } else {
            c0962t.f3173b = c0965w;
        }
    }
}
