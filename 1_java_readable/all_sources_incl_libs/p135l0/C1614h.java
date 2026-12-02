package p135l0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.sun.jna.Function;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p010C1.AbstractC0087a;
import p035I2.C0352a;
import p055P.AbstractC0521P;

/* renamed from: l0.h */
/* loaded from: classes.dex */
public final class C1614h {

    /* renamed from: a */
    public final C1586L f5753a;

    /* renamed from: e */
    public View f5757e;

    /* renamed from: d */
    public int f5756d = 0;

    /* renamed from: b */
    public final C0352a f5754b = new C0352a();

    /* renamed from: c */
    public final ArrayList f5755c = new ArrayList();

    public C1614h(C1586L c1586l) {
        this.f5753a = c1586l;
    }

    /* renamed from: a */
    public final void m3656a(View view, int i, boolean z2) {
        RecyclerView recyclerView = this.f5753a.f5662a;
        int childCount = i < 0 ? recyclerView.getChildCount() : m3661f(i);
        this.f5754b.m725e(childCount, z2);
        if (z2) {
            m3664i(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.m2332L(view);
    }

    /* renamed from: b */
    public final void m3657b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z2) {
        RecyclerView recyclerView = this.f5753a.f5662a;
        int childCount = i < 0 ? recyclerView.getChildCount() : m3661f(i);
        this.f5754b.m725e(childCount, z2);
        if (z2) {
            m3664i(view);
        }
        AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
        if (m2332L != null) {
            if (!m2332L.m3681k() && !m2332L.m3686p()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(m2332L);
                throw new IllegalArgumentException(AbstractC0087a.m239l(recyclerView, sb));
            }
            if (RecyclerView.f3708B0) {
                Log.d("RecyclerView", "reAttach " + m2332L);
            }
            m2332L.f5808j &= -257;
        } else if (RecyclerView.f3707A0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(childCount);
            throw new IllegalArgumentException(AbstractC0087a.m239l(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    /* renamed from: c */
    public final void m3658c(int i) {
        int m3661f = m3661f(i);
        this.f5754b.m727g(m3661f);
        RecyclerView recyclerView = this.f5753a.f5662a;
        View childAt = recyclerView.getChildAt(m3661f);
        if (childAt != null) {
            AbstractC1623l0 m2332L = RecyclerView.m2332L(childAt);
            if (m2332L != null) {
                if (m2332L.m3681k() && !m2332L.m3686p()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(m2332L);
                    throw new IllegalArgumentException(AbstractC0087a.m239l(recyclerView, sb));
                }
                if (RecyclerView.f3708B0) {
                    Log.d("RecyclerView", "tmpDetach " + m2332L);
                }
                m2332L.m3671a(Function.MAX_NARGS);
            }
        } else if (RecyclerView.f3707A0) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(m3661f);
            throw new IllegalArgumentException(AbstractC0087a.m239l(recyclerView, sb2));
        }
        recyclerView.detachViewFromParent(m3661f);
    }

    /* renamed from: d */
    public final View m3659d(int i) {
        return this.f5753a.f5662a.getChildAt(m3661f(i));
    }

    /* renamed from: e */
    public final int m3660e() {
        return this.f5753a.f5662a.getChildCount() - this.f5755c.size();
    }

    /* renamed from: f */
    public final int m3661f(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = this.f5753a.f5662a.getChildCount();
        int i3 = i;
        while (i3 < childCount) {
            C0352a c0352a = this.f5754b;
            int m722b = i - (i3 - c0352a.m722b(i3));
            if (m722b == 0) {
                while (c0352a.m724d(i3)) {
                    i3++;
                }
                return i3;
            }
            i3 += m722b;
        }
        return -1;
    }

    /* renamed from: g */
    public final View m3662g(int i) {
        return this.f5753a.f5662a.getChildAt(i);
    }

    /* renamed from: h */
    public final int m3663h() {
        return this.f5753a.f5662a.getChildCount();
    }

    /* renamed from: i */
    public final void m3664i(View view) {
        this.f5755c.add(view);
        C1586L c1586l = this.f5753a;
        AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
        if (m2332L != null) {
            int i = m2332L.f5815q;
            View view2 = m2332L.f5799a;
            if (i != -1) {
                m2332L.f5814p = i;
            } else {
                WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                m2332L.f5814p = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = c1586l.f5662a;
            if (recyclerView.m2353O()) {
                m2332L.f5815q = 4;
                recyclerView.f3780u0.add(m2332L);
            } else {
                WeakHashMap weakHashMap2 = AbstractC0521P.f1916a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    /* renamed from: j */
    public final void m3665j(View view) {
        if (this.f5755c.remove(view)) {
            C1586L c1586l = this.f5753a;
            AbstractC1623l0 m2332L = RecyclerView.m2332L(view);
            if (m2332L != null) {
                int i = m2332L.f5814p;
                RecyclerView recyclerView = c1586l.f5662a;
                if (recyclerView.m2353O()) {
                    m2332L.f5815q = i;
                    recyclerView.f3780u0.add(m2332L);
                } else {
                    WeakHashMap weakHashMap = AbstractC0521P.f1916a;
                    m2332L.f5799a.setImportantForAccessibility(i);
                }
                m2332L.f5814p = 0;
            }
        }
    }

    public final String toString() {
        return this.f5754b.toString() + ", hidden list:" + this.f5755c.size();
    }
}
