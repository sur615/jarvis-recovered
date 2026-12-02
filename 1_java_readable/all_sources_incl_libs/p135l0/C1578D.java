package p135l0;

import android.view.View;
import java.util.List;

/* renamed from: l0.D */
/* loaded from: classes.dex */
public final class C1578D {

    /* renamed from: a */
    public boolean f5622a;

    /* renamed from: b */
    public int f5623b;

    /* renamed from: c */
    public int f5624c;

    /* renamed from: d */
    public int f5625d;

    /* renamed from: e */
    public int f5626e;

    /* renamed from: f */
    public int f5627f;

    /* renamed from: g */
    public int f5628g;

    /* renamed from: h */
    public int f5629h;

    /* renamed from: i */
    public int f5630i;

    /* renamed from: j */
    public int f5631j;

    /* renamed from: k */
    public List f5632k;

    /* renamed from: l */
    public boolean f5633l;

    /* renamed from: a */
    public final void m3533a(View view) {
        int m3672b;
        int size = this.f5632k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            View view3 = ((AbstractC1623l0) this.f5632k.get(i3)).f5799a;
            C1596W c1596w = (C1596W) view3.getLayoutParams();
            if (view3 != view && !c1596w.f5693a.m3679i() && (m3672b = (c1596w.f5693a.m3672b() - this.f5625d) * this.f5626e) >= 0 && m3672b < i) {
                view2 = view3;
                if (m3672b == 0) {
                    break;
                } else {
                    i = m3672b;
                }
            }
        }
        if (view2 == null) {
            this.f5625d = -1;
        } else {
            this.f5625d = ((C1596W) view2.getLayoutParams()).f5693a.m3672b();
        }
    }

    /* renamed from: b */
    public final View m3534b(C1603b0 c1603b0) {
        List list = this.f5632k;
        if (list == null) {
            View view = c1603b0.m3631k(this.f5625d, Long.MAX_VALUE).f5799a;
            this.f5625d += this.f5626e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((AbstractC1623l0) this.f5632k.get(i)).f5799a;
            C1596W c1596w = (C1596W) view2.getLayoutParams();
            if (!c1596w.f5693a.m3679i() && this.f5625d == c1596w.f5693a.m3672b()) {
                m3533a(view2);
                return view2;
            }
        }
        return null;
    }
}
