package p055P;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;
import p024G.C0228c;

/* renamed from: P.v0 */
/* loaded from: classes.dex */
public final class C0574v0 {

    /* renamed from: b */
    public static final C0574v0 f2017b;

    /* renamed from: a */
    public final C0570t0 f2018a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f2017b = C0568s0.f2011q;
        } else {
            f2017b = C0570t0.f2012b;
        }
    }

    public C0574v0(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.f2018a = new C0568s0(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f2018a = new C0566r0(this, windowInsets);
        } else if (i >= 28) {
            this.f2018a = new C0564q0(this, windowInsets);
        } else {
            this.f2018a = new C0562p0(this, windowInsets);
        }
    }

    /* renamed from: e */
    public static C0228c m1337e(C0228c c0228c, int i, int i3, int i4, int i5) {
        int max = Math.max(0, c0228c.f821a - i);
        int max2 = Math.max(0, c0228c.f822b - i3);
        int max3 = Math.max(0, c0228c.f823c - i4);
        int max4 = Math.max(0, c0228c.f824d - i5);
        return (max == i && max2 == i3 && max3 == i4 && max4 == i5) ? c0228c : C0228c.m548b(max, max2, max3, max4);
    }

    /* renamed from: g */
    public static C0574v0 m1338g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        C0574v0 c0574v0 = new C0574v0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            C0574v0 m1168a = AbstractC0511F.m1168a(view);
            C0570t0 c0570t0 = c0574v0.f2018a;
            c0570t0.mo1318p(m1168a);
            c0570t0.mo1312d(view.getRootView());
        }
        return c0574v0;
    }

    /* renamed from: a */
    public final int m1339a() {
        return this.f2018a.mo1314j().f824d;
    }

    /* renamed from: b */
    public final int m1340b() {
        return this.f2018a.mo1314j().f821a;
    }

    /* renamed from: c */
    public final int m1341c() {
        return this.f2018a.mo1314j().f823c;
    }

    /* renamed from: d */
    public final int m1342d() {
        return this.f2018a.mo1314j().f822b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0574v0)) {
            return false;
        }
        return Objects.equals(this.f2018a, ((C0574v0) obj).f2018a);
    }

    /* renamed from: f */
    public final WindowInsets m1343f() {
        C0570t0 c0570t0 = this.f2018a;
        if (c0570t0 instanceof AbstractC0560o0) {
            return ((AbstractC0560o0) c0570t0).f1999c;
        }
        return null;
    }

    public final int hashCode() {
        C0570t0 c0570t0 = this.f2018a;
        if (c0570t0 == null) {
            return 0;
        }
        return c0570t0.hashCode();
    }

    public C0574v0() {
        this.f2018a = new C0570t0(this);
    }
}
