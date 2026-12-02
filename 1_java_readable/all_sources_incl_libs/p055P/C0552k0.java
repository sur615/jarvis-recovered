package p055P;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import p024G.C0228c;

/* renamed from: P.k0 */
/* loaded from: classes.dex */
public final class C0552k0 extends AbstractC0558n0 {

    /* renamed from: e */
    public static Field f1978e;

    /* renamed from: f */
    public static boolean f1979f;

    /* renamed from: g */
    public static Constructor f1980g;

    /* renamed from: h */
    public static boolean f1981h;

    /* renamed from: c */
    public WindowInsets f1982c;

    /* renamed from: d */
    public C0228c f1983d;

    public C0552k0() {
        this.f1982c = m1284i();
    }

    /* renamed from: i */
    private static WindowInsets m1284i() {
        if (!f1979f) {
            try {
                f1978e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e);
            }
            f1979f = true;
        }
        Field field = f1978e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
            }
        }
        if (!f1981h) {
            try {
                f1980g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
            }
            f1981h = true;
        }
        Constructor constructor = f1980g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
            }
        }
        return null;
    }

    @Override // p055P.AbstractC0558n0
    /* renamed from: b */
    public C0574v0 mo1285b() {
        m1306a();
        C0574v0 m1338g = C0574v0.m1338g(null, this.f1982c);
        C0228c[] c0228cArr = this.f1991b;
        C0570t0 c0570t0 = m1338g.f2018a;
        c0570t0.mo1317o(c0228cArr);
        c0570t0.mo1325q(this.f1983d);
        return m1338g;
    }

    @Override // p055P.AbstractC0558n0
    /* renamed from: e */
    public void mo1286e(C0228c c0228c) {
        this.f1983d = c0228c;
    }

    @Override // p055P.AbstractC0558n0
    /* renamed from: g */
    public void mo1287g(C0228c c0228c) {
        WindowInsets windowInsets = this.f1982c;
        if (windowInsets != null) {
            this.f1982c = windowInsets.replaceSystemWindowInsets(c0228c.f821a, c0228c.f822b, c0228c.f823c, c0228c.f824d);
        }
    }

    public C0552k0(C0574v0 c0574v0) {
        super(c0574v0);
        this.f1982c = c0574v0.m1343f();
    }
}
