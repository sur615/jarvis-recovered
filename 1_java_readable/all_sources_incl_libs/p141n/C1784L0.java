package p141n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.jarvis.assistant.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p016E.AbstractC0171a;
import p028H.AbstractC0265a;
import p122h1.C1465o;
import p161s.AbstractC2014d;
import p161s.C2015e;
import p161s.C2022l;
import p169u0.C2196p;

/* renamed from: n.L0 */
/* loaded from: classes.dex */
public final class C1784L0 {

    /* renamed from: g */
    public static C1784L0 f6236g;

    /* renamed from: a */
    public WeakHashMap f6238a;

    /* renamed from: b */
    public final WeakHashMap f6239b = new WeakHashMap(0);

    /* renamed from: c */
    public TypedValue f6240c;

    /* renamed from: d */
    public boolean f6241d;

    /* renamed from: e */
    public C1465o f6242e;

    /* renamed from: f */
    public static final PorterDuff.Mode f6235f = PorterDuff.Mode.SRC_IN;

    /* renamed from: h */
    public static final C1782K0 f6237h = new C1782K0(6);

    /* renamed from: b */
    public static synchronized C1784L0 m4033b() {
        C1784L0 c1784l0;
        synchronized (C1784L0.class) {
            try {
                if (f6236g == null) {
                    f6236g = new C1784L0();
                }
                c1784l0 = f6236g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1784l0;
    }

    /* renamed from: e */
    public static synchronized PorterDuffColorFilter m4034e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C1784L0.class) {
            C1782K0 c1782k0 = f6237h;
            c1782k0.getClass();
            int i3 = (31 + i) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) c1782k0.m4247a(Integer.valueOf(mode.hashCode() + i3));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
            }
        }
        return porterDuffColorFilter;
    }

    /* renamed from: a */
    public final Drawable m4035a(Context context, int i) {
        Drawable drawable;
        if (this.f6240c == null) {
            this.f6240c = new TypedValue();
        }
        TypedValue typedValue = this.f6240c;
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            C2015e c2015e = (C2015e) this.f6239b.get(context);
            drawable = null;
            if (c2015e != null) {
                WeakReference weakReference = (WeakReference) c2015e.m4242c(j, null);
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawable = constantState.newDrawable(context.getResources());
                    } else {
                        int m4239b = AbstractC2014d.m4239b(c2015e.f6743c, c2015e.f6745e, j);
                        if (m4239b >= 0) {
                            Object[] objArr = c2015e.f6744d;
                            Object obj = objArr[m4239b];
                            Object obj2 = C2015e.f6741f;
                            if (obj != obj2) {
                                objArr[m4239b] = obj2;
                                c2015e.f6742b = true;
                            }
                        }
                    }
                }
            }
        }
        if (drawable != null) {
            return drawable;
        }
        LayerDrawable layerDrawable = null;
        if (this.f6242e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{m4036c(context, R.drawable.abc_cab_background_internal_bg), m4036c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawable = C1465o.m3434g(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = C1465o.m3434g(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = C1465o.m3434g(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                    if (constantState2 != null) {
                        C2015e c2015e2 = (C2015e) this.f6239b.get(context);
                        if (c2015e2 == null) {
                            c2015e2 = new C2015e();
                            this.f6239b.put(context, c2015e2);
                        }
                        c2015e2.m4244e(j, new WeakReference(constantState2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return layerDrawable;
    }

    /* renamed from: c */
    public final synchronized Drawable m4036c(Context context, int i) {
        return m4037d(context, i, false);
    }

    /* renamed from: d */
    public final synchronized Drawable m4037d(Context context, int i, boolean z2) {
        Drawable m4035a;
        try {
            if (!this.f6241d) {
                this.f6241d = true;
                Drawable m4036c = m4036c(context, R.drawable.abc_vector_test);
                if (m4036c == null || (!(m4036c instanceof C2196p) && !"android.graphics.drawable.VectorDrawable".equals(m4036c.getClass().getName()))) {
                    this.f6241d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            m4035a = m4035a(context, i);
            if (m4035a == null) {
                m4035a = AbstractC0171a.m391b(context, i);
            }
            if (m4035a != null) {
                m4035a = m4039g(context, i, z2, m4035a);
            }
            if (m4035a != null) {
                AbstractC1843l0.m4101a(m4035a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m4035a;
    }

    /* renamed from: f */
    public final synchronized ColorStateList m4038f(Context context, int i) {
        ColorStateList colorStateList;
        C2022l c2022l;
        WeakHashMap weakHashMap = this.f6238a;
        ColorStateList colorStateList2 = null;
        colorStateList = (weakHashMap == null || (c2022l = (C2022l) weakHashMap.get(context)) == null) ? null : (ColorStateList) c2022l.m4260b(i, null);
        if (colorStateList == null) {
            C1465o c1465o = this.f6242e;
            if (c1465o != null) {
                colorStateList2 = c1465o.m3441j(context, i);
            }
            if (colorStateList2 != null) {
                if (this.f6238a == null) {
                    this.f6238a = new WeakHashMap();
                }
                C2022l c2022l2 = (C2022l) this.f6238a.get(context);
                if (c2022l2 == null) {
                    c2022l2 = new C2022l();
                    this.f6238a.put(context, c2022l2);
                }
                c2022l2.m4259a(i, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ee  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable m4039g(Context context, int i, boolean z2, Drawable drawable) {
        int i3;
        boolean z3;
        int round;
        ColorStateList m4038f = m4038f(context, i);
        PorterDuff.Mode mode = null;
        if (m4038f != null) {
            Drawable mutate = drawable.mutate();
            AbstractC0265a.m675h(mutate, m4038f);
            if (this.f6242e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode == null) {
                return mutate;
            }
            AbstractC0265a.m676i(mutate, mode);
            return mutate;
        }
        if (this.f6242e != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int m4045c = AbstractC1795R0.m4045c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C1856s.f6427b;
                C1465o.m3435o(findDrawableByLayerId, m4045c, mode2);
                C1465o.m3435o(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC1795R0.m4045c(context, R.attr.colorControlNormal), mode2);
                C1465o.m3435o(layerDrawable.findDrawableByLayerId(android.R.id.progress), AbstractC1795R0.m4045c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int m4044b = AbstractC1795R0.m4044b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C1856s.f6427b;
                C1465o.m3435o(findDrawableByLayerId2, m4044b, mode3);
                C1465o.m3435o(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC1795R0.m4045c(context, R.attr.colorControlActivated), mode3);
                C1465o.m3435o(layerDrawable2.findDrawableByLayerId(android.R.id.progress), AbstractC1795R0.m4045c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        C1465o c1465o = this.f6242e;
        boolean z4 = false;
        if (c1465o != null) {
            PorterDuff.Mode mode4 = C1856s.f6427b;
            if (C1465o.m3431b((int[]) c1465o.f5393a, i)) {
                i3 = R.attr.colorControlNormal;
            } else if (C1465o.m3431b((int[]) c1465o.f5395c, i)) {
                i3 = R.attr.colorControlActivated;
            } else {
                if (C1465o.m3431b((int[]) c1465o.f5396d, i)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                    z3 = true;
                    round = Math.round(40.8f);
                    i3 = 16842800;
                    if (z3) {
                        Drawable mutate2 = drawable.mutate();
                        mutate2.setColorFilter(C1856s.m4114c(AbstractC1795R0.m4045c(context, i3), mode4));
                        if (round != -1) {
                            mutate2.setAlpha(round);
                        }
                        z4 = true;
                    }
                } else if (i != R.drawable.abc_dialog_material_background) {
                    i3 = 0;
                    z3 = false;
                    round = -1;
                    if (z3) {
                    }
                }
                i3 = 16842801;
            }
            z3 = true;
            round = -1;
            if (z3) {
            }
        }
        if (z4 || !z2) {
            return drawable;
        }
        return null;
    }
}
