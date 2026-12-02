package p135l0;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* renamed from: l0.t0 */
/* loaded from: classes.dex */
public final class C1639t0 {

    /* renamed from: a */
    public final ArrayList f5892a = new ArrayList();

    /* renamed from: b */
    public int f5893b = Integer.MIN_VALUE;

    /* renamed from: c */
    public int f5894c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f5895d = 0;

    /* renamed from: e */
    public final int f5896e;

    /* renamed from: f */
    public final /* synthetic */ StaggeredGridLayoutManager f5897f;

    public C1639t0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.f5897f = staggeredGridLayoutManager;
        this.f5896e = i;
    }

    /* renamed from: a */
    public final void m3699a() {
        View view = (View) this.f5892a.get(r0.size() - 1);
        C1633q0 c1633q0 = (C1633q0) view.getLayoutParams();
        this.f5894c = this.f5897f.f3804r.mo1947c(view);
        c1633q0.getClass();
    }

    /* renamed from: b */
    public final void m3700b() {
        this.f5892a.clear();
        this.f5893b = Integer.MIN_VALUE;
        this.f5894c = Integer.MIN_VALUE;
        this.f5895d = 0;
    }

    /* renamed from: c */
    public final int m3701c() {
        return this.f5897f.f3809w ? m3703e(r1.size() - 1, -1) : m3703e(0, this.f5892a.size());
    }

    /* renamed from: d */
    public final int m3702d() {
        return this.f5897f.f3809w ? m3703e(0, this.f5892a.size()) : m3703e(r1.size() - 1, -1);
    }

    /* renamed from: e */
    public final int m3703e(int i, int i3) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f5897f;
        int mo1957m = staggeredGridLayoutManager.f3804r.mo1957m();
        int mo1953i = staggeredGridLayoutManager.f3804r.mo1953i();
        int i4 = i3 > i ? 1 : -1;
        while (i != i3) {
            View view = (View) this.f5892a.get(i);
            int mo1950f = staggeredGridLayoutManager.f3804r.mo1950f(view);
            int mo1947c = staggeredGridLayoutManager.f3804r.mo1947c(view);
            boolean z2 = mo1950f <= mo1953i;
            boolean z3 = mo1947c >= mo1957m;
            if (z2 && z3 && (mo1950f < mo1957m || mo1947c > mo1953i)) {
                return AbstractC1595V.m3568H(view);
            }
            i += i4;
        }
        return -1;
    }

    /* renamed from: f */
    public final int m3704f(int i) {
        int i3 = this.f5894c;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (this.f5892a.size() == 0) {
            return i;
        }
        m3699a();
        return this.f5894c;
    }

    /* renamed from: g */
    public final View m3705g(int i, int i3) {
        ArrayList arrayList = this.f5892a;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f5897f;
        View view = null;
        if (i3 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f3809w && AbstractC1595V.m3568H(view2) >= i) || ((!staggeredGridLayoutManager.f3809w && AbstractC1595V.m3568H(view2) <= i) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                View view3 = (View) arrayList.get(i4);
                if ((staggeredGridLayoutManager.f3809w && AbstractC1595V.m3568H(view3) <= i) || ((!staggeredGridLayoutManager.f3809w && AbstractC1595V.m3568H(view3) >= i) || !view3.hasFocusable())) {
                    break;
                }
                i4++;
                view = view3;
            }
        }
        return view;
    }

    /* renamed from: h */
    public final int m3706h(int i) {
        int i3 = this.f5893b;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        if (this.f5892a.size() == 0) {
            return i;
        }
        View view = (View) this.f5892a.get(0);
        C1633q0 c1633q0 = (C1633q0) view.getLayoutParams();
        this.f5893b = this.f5897f.f3804r.mo1950f(view);
        c1633q0.getClass();
        return this.f5893b;
    }
}
