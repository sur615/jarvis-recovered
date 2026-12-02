package p055P;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import p024G.C0228c;
import p070S2.AbstractC0730a;

/* renamed from: P.o0 */
/* loaded from: classes.dex */
public abstract class AbstractC0560o0 extends C0570t0 {

    /* renamed from: h */
    public static boolean f1994h;

    /* renamed from: i */
    public static Method f1995i;

    /* renamed from: j */
    public static Class f1996j;

    /* renamed from: k */
    public static Field f1997k;

    /* renamed from: l */
    public static Field f1998l;

    /* renamed from: c */
    public final WindowInsets f1999c;

    /* renamed from: d */
    public C0228c[] f2000d;

    /* renamed from: e */
    public C0228c f2001e;

    /* renamed from: f */
    public C0574v0 f2002f;

    /* renamed from: g */
    public C0228c f2003g;

    public AbstractC0560o0(C0574v0 c0574v0, WindowInsets windowInsets) {
        super(c0574v0);
        this.f2001e = null;
        this.f1999c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: r */
    private C0228c m1308r(int i, boolean z2) {
        C0228c c0228c = C0228c.f820e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i & i3) != 0) {
                c0228c = C0228c.m547a(c0228c, m1319s(i3, z2));
            }
        }
        return c0228c;
    }

    /* renamed from: t */
    private C0228c m1309t() {
        C0574v0 c0574v0 = this.f2002f;
        return c0574v0 != null ? c0574v0.f2018a.mo1323h() : C0228c.f820e;
    }

    /* renamed from: u */
    private C0228c m1310u(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f1994h) {
            m1311v();
        }
        Method method = f1995i;
        if (method != null && f1996j != null && f1997k != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f1997k.get(f1998l.get(invoke));
                if (rect != null) {
                    return C0228c.m548b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: v */
    private static void m1311v() {
        try {
            f1995i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f1996j = cls;
            f1997k = cls.getDeclaredField("mVisibleInsets");
            f1998l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f1997k.setAccessible(true);
            f1998l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        f1994h = true;
    }

    @Override // p055P.C0570t0
    /* renamed from: d */
    public void mo1312d(View view) {
        C0228c m1310u = m1310u(view);
        if (m1310u == null) {
            m1310u = C0228c.f820e;
        }
        m1320w(m1310u);
    }

    @Override // p055P.C0570t0
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f2003g, ((AbstractC0560o0) obj).f2003g);
        }
        return false;
    }

    @Override // p055P.C0570t0
    /* renamed from: f */
    public C0228c mo1313f(int i) {
        return m1308r(i, false);
    }

    @Override // p055P.C0570t0
    /* renamed from: j */
    public final C0228c mo1314j() {
        if (this.f2001e == null) {
            WindowInsets windowInsets = this.f1999c;
            this.f2001e = C0228c.m548b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f2001e;
    }

    @Override // p055P.C0570t0
    /* renamed from: l */
    public C0574v0 mo1315l(int i, int i3, int i4, int i5) {
        C0574v0 m1338g = C0574v0.m1338g(null, this.f1999c);
        int i6 = Build.VERSION.SDK_INT;
        AbstractC0558n0 c0556m0 = i6 >= 30 ? new C0556m0(m1338g) : i6 >= 29 ? new C0554l0(m1338g) : new C0552k0(m1338g);
        c0556m0.mo1287g(C0574v0.m1337e(mo1314j(), i, i3, i4, i5));
        c0556m0.mo1286e(C0574v0.m1337e(mo1323h(), i, i3, i4, i5));
        return c0556m0.mo1285b();
    }

    @Override // p055P.C0570t0
    /* renamed from: n */
    public boolean mo1316n() {
        return this.f1999c.isRound();
    }

    @Override // p055P.C0570t0
    /* renamed from: o */
    public void mo1317o(C0228c[] c0228cArr) {
        this.f2000d = c0228cArr;
    }

    @Override // p055P.C0570t0
    /* renamed from: p */
    public void mo1318p(C0574v0 c0574v0) {
        this.f2002f = c0574v0;
    }

    /* renamed from: s */
    public C0228c m1319s(int i, boolean z2) {
        C0228c mo1323h;
        int i3;
        if (i == 1) {
            return z2 ? C0228c.m548b(0, Math.max(m1309t().f822b, mo1314j().f822b), 0, 0) : C0228c.m548b(0, mo1314j().f822b, 0, 0);
        }
        if (i == 2) {
            if (z2) {
                C0228c m1309t = m1309t();
                C0228c mo1323h2 = mo1323h();
                return C0228c.m548b(Math.max(m1309t.f821a, mo1323h2.f821a), 0, Math.max(m1309t.f823c, mo1323h2.f823c), Math.max(m1309t.f824d, mo1323h2.f824d));
            }
            C0228c mo1314j = mo1314j();
            C0574v0 c0574v0 = this.f2002f;
            mo1323h = c0574v0 != null ? c0574v0.f2018a.mo1323h() : null;
            int i4 = mo1314j.f824d;
            if (mo1323h != null) {
                i4 = Math.min(i4, mo1323h.f824d);
            }
            return C0228c.m548b(mo1314j.f821a, 0, mo1314j.f823c, i4);
        }
        C0228c c0228c = C0228c.f820e;
        if (i == 8) {
            C0228c[] c0228cArr = this.f2000d;
            mo1323h = c0228cArr != null ? c0228cArr[AbstractC0730a.m1556C(8)] : null;
            if (mo1323h != null) {
                return mo1323h;
            }
            C0228c mo1314j2 = mo1314j();
            C0228c m1309t2 = m1309t();
            int i5 = mo1314j2.f824d;
            if (i5 > m1309t2.f824d) {
                return C0228c.m548b(0, 0, 0, i5);
            }
            C0228c c0228c2 = this.f2003g;
            return (c0228c2 == null || c0228c2.equals(c0228c) || (i3 = this.f2003g.f824d) <= m1309t2.f824d) ? c0228c : C0228c.m548b(0, 0, 0, i3);
        }
        if (i == 16) {
            return mo1330i();
        }
        if (i == 32) {
            return mo1329g();
        }
        if (i == 64) {
            return mo1331k();
        }
        if (i != 128) {
            return c0228c;
        }
        C0574v0 c0574v02 = this.f2002f;
        C0547i mo1327e = c0574v02 != null ? c0574v02.f2018a.mo1327e() : mo1327e();
        if (mo1327e == null) {
            return c0228c;
        }
        int i6 = Build.VERSION.SDK_INT;
        return C0228c.m548b(i6 >= 28 ? AbstractC0545h.m1267d(mo1327e.f1972a) : 0, i6 >= 28 ? AbstractC0545h.m1269f(mo1327e.f1972a) : 0, i6 >= 28 ? AbstractC0545h.m1268e(mo1327e.f1972a) : 0, i6 >= 28 ? AbstractC0545h.m1266c(mo1327e.f1972a) : 0);
    }

    /* renamed from: w */
    public void m1320w(C0228c c0228c) {
        this.f2003g = c0228c;
    }
}
