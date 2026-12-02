package p135l0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import p089Z.AbstractC0949g;

/* renamed from: l0.J */
/* loaded from: classes.dex */
public final class C1584J extends AbstractC1597X {

    /* renamed from: a */
    public RecyclerView f5656a;

    /* renamed from: b */
    public final C1629o0 f5657b = new C1629o0(this);

    /* renamed from: c */
    public C1583I f5658c;

    /* renamed from: d */
    public C1583I f5659d;

    /* renamed from: b */
    public static int m3538b(View view, AbstractC0949g abstractC0949g) {
        return ((abstractC0949g.mo1948d(view) / 2) + abstractC0949g.mo1950f(view)) - ((abstractC0949g.mo1958n() / 2) + abstractC0949g.mo1957m());
    }

    /* renamed from: c */
    public static View m3539c(AbstractC1595V abstractC1595V, AbstractC0949g abstractC0949g) {
        int m3595v = abstractC1595V.m3595v();
        View view = null;
        if (m3595v == 0) {
            return null;
        }
        int mo1958n = (abstractC0949g.mo1958n() / 2) + abstractC0949g.mo1957m();
        int i = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < m3595v; i3++) {
            View m3593u = abstractC1595V.m3593u(i3);
            int abs = Math.abs(((abstractC0949g.mo1948d(m3593u) / 2) + abstractC0949g.mo1950f(m3593u)) - mo1958n);
            if (abs < i) {
                view = m3593u;
                i = abs;
            }
        }
        return view;
    }

    /* renamed from: a */
    public final int[] m3540a(AbstractC1595V abstractC1595V, View view) {
        int[] iArr = new int[2];
        if (abstractC1595V.mo2316d()) {
            iArr[0] = m3538b(view, m3541d(abstractC1595V));
        } else {
            iArr[0] = 0;
        }
        if (abstractC1595V.mo2318e()) {
            iArr[1] = m3538b(view, m3542e(abstractC1595V));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    /* renamed from: d */
    public final AbstractC0949g m3541d(AbstractC1595V abstractC1595V) {
        C1583I c1583i = this.f5659d;
        if (c1583i == null || ((AbstractC1595V) c1583i.f3138d) != abstractC1595V) {
            this.f5659d = new C1583I(abstractC1595V, 0);
        }
        return this.f5659d;
    }

    /* renamed from: e */
    public final AbstractC0949g m3542e(AbstractC1595V abstractC1595V) {
        C1583I c1583i = this.f5658c;
        if (c1583i == null || ((AbstractC1595V) c1583i.f3138d) != abstractC1595V) {
            this.f5658c = new C1583I(abstractC1595V, 1);
        }
        return this.f5658c;
    }

    /* renamed from: f */
    public final void m3543f() {
        AbstractC1595V layoutManager;
        RecyclerView recyclerView = this.f5656a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        View m3539c = layoutManager.mo2318e() ? m3539c(layoutManager, m3542e(layoutManager)) : layoutManager.mo2316d() ? m3539c(layoutManager, m3541d(layoutManager)) : null;
        if (m3539c == null) {
            return;
        }
        int[] m3540a = m3540a(layoutManager, m3539c);
        int i = m3540a[0];
        if (i == 0 && m3540a[1] == 0) {
            return;
        }
        this.f5656a.m2371g0(i, m3540a[1], false);
    }
}
