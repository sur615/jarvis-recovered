package p141n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import p011C2.C0121h;
import p122h1.C1465o;

/* renamed from: n.s */
/* loaded from: classes.dex */
public final class C1856s {

    /* renamed from: b */
    public static final PorterDuff.Mode f6427b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public static C1856s f6428c;

    /* renamed from: a */
    public C1784L0 f6429a;

    /* renamed from: a */
    public static synchronized C1856s m4113a() {
        C1856s c1856s;
        synchronized (C1856s.class) {
            try {
                if (f6428c == null) {
                    m4115d();
                }
                c1856s = f6428c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1856s;
    }

    /* renamed from: c */
    public static synchronized PorterDuffColorFilter m4114c(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter m4034e;
        synchronized (C1856s.class) {
            m4034e = C1784L0.m4034e(i, mode);
        }
        return m4034e;
    }

    /* renamed from: d */
    public static synchronized void m4115d() {
        synchronized (C1856s.class) {
            if (f6428c == null) {
                C1856s c1856s = new C1856s();
                f6428c = c1856s;
                c1856s.f6429a = C1784L0.m4033b();
                C1784L0 c1784l0 = f6428c.f6429a;
                C1465o c1465o = new C1465o();
                synchronized (c1784l0) {
                    c1784l0.f6242e = c1465o;
                }
            }
        }
    }

    /* renamed from: e */
    public static void m4116e(Drawable drawable, C0121h c0121h, int[] iArr) {
        PorterDuff.Mode mode = C1784L0.f6235f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z2 = c0121h.f442b;
        if (!z2 && !c0121h.f441a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        ColorStateList colorStateList = z2 ? (ColorStateList) c0121h.f443c : null;
        PorterDuff.Mode mode2 = c0121h.f441a ? (PorterDuff.Mode) c0121h.f444d : C1784L0.f6235f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilter = C1784L0.m4034e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    /* renamed from: b */
    public final synchronized Drawable m4117b(Context context, int i) {
        return this.f6429a.m4036c(context, i);
    }
}
