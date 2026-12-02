package p064R0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import p020F.AbstractC0214q;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p188z0.AbstractC2397a;

/* renamed from: R0.d */
/* loaded from: classes.dex */
public final class C0709d {

    /* renamed from: a */
    public final ColorStateList f2356a;

    /* renamed from: b */
    public final String f2357b;

    /* renamed from: c */
    public final int f2358c;

    /* renamed from: d */
    public final int f2359d;

    /* renamed from: e */
    public final float f2360e;

    /* renamed from: f */
    public final float f2361f;

    /* renamed from: g */
    public final float f2362g;

    /* renamed from: h */
    public final boolean f2363h;

    /* renamed from: i */
    public final float f2364i;

    /* renamed from: j */
    public final ColorStateList f2365j;

    /* renamed from: k */
    public float f2366k;

    /* renamed from: l */
    public final int f2367l;

    /* renamed from: m */
    public boolean f2368m = false;

    /* renamed from: n */
    public Typeface f2369n;

    public C0709d(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC2397a.f8066C);
        this.f2366k = obtainStyledAttributes.getDimension(0, 0.0f);
        this.f2365j = AbstractC0407d.m859B(context, obtainStyledAttributes, 3);
        AbstractC0407d.m859B(context, obtainStyledAttributes, 4);
        AbstractC0407d.m859B(context, obtainStyledAttributes, 5);
        this.f2358c = obtainStyledAttributes.getInt(2, 0);
        this.f2359d = obtainStyledAttributes.getInt(1, 1);
        int i3 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f2367l = obtainStyledAttributes.getResourceId(i3, 0);
        this.f2357b = obtainStyledAttributes.getString(i3);
        obtainStyledAttributes.getBoolean(14, false);
        this.f2356a = AbstractC0407d.m859B(context, obtainStyledAttributes, 6);
        this.f2360e = obtainStyledAttributes.getFloat(7, 0.0f);
        this.f2361f = obtainStyledAttributes.getFloat(8, 0.0f);
        this.f2362g = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i, AbstractC2397a.f8090u);
        this.f2363h = obtainStyledAttributes2.hasValue(0);
        this.f2364i = obtainStyledAttributes2.getFloat(0, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    /* renamed from: a */
    public final void m1537a() {
        String str;
        Typeface typeface = this.f2369n;
        int i = this.f2358c;
        if (typeface == null && (str = this.f2357b) != null) {
            this.f2369n = Typeface.create(str, i);
        }
        if (this.f2369n == null) {
            int i3 = this.f2359d;
            if (i3 == 1) {
                this.f2369n = Typeface.SANS_SERIF;
            } else if (i3 == 2) {
                this.f2369n = Typeface.SERIF;
            } else if (i3 != 3) {
                this.f2369n = Typeface.DEFAULT;
            } else {
                this.f2369n = Typeface.MONOSPACE;
            }
            this.f2369n = Typeface.create(this.f2369n, i);
        }
    }

    /* renamed from: b */
    public final Typeface m1538b(Context context) {
        if (this.f2368m) {
            return this.f2369n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface m522a = AbstractC0214q.m522a(context, this.f2367l);
                this.f2369n = m522a;
                if (m522a != null) {
                    this.f2369n = Typeface.create(m522a, this.f2358c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e) {
                Log.d("TextAppearance", "Error loading font " + this.f2357b, e);
            }
        }
        m1537a();
        this.f2368m = true;
        return this.f2369n;
    }

    /* renamed from: c */
    public final void m1539c(Context context, AbstractC0415l abstractC0415l) {
        if (m1540d(context)) {
            m1538b(context);
        } else {
            m1537a();
        }
        int i = this.f2367l;
        if (i == 0) {
            this.f2368m = true;
        }
        if (this.f2368m) {
            abstractC0415l.mo741r0(this.f2369n, true);
            return;
        }
        try {
            C0707b c0707b = new C0707b(this, abstractC0415l);
            ThreadLocal threadLocal = AbstractC0214q.f751a;
            if (context.isRestricted()) {
                c0707b.m505a(-4);
            } else {
                AbstractC0214q.m523b(context, i, new TypedValue(), 0, c0707b, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f2368m = true;
            abstractC0415l.mo740q0(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.f2357b, e);
            this.f2368m = true;
            abstractC0415l.mo740q0(-3);
        }
    }

    /* renamed from: d */
    public final boolean m1540d(Context context) {
        Typeface typeface = null;
        int i = this.f2367l;
        if (i != 0) {
            ThreadLocal threadLocal = AbstractC0214q.f751a;
            if (!context.isRestricted()) {
                typeface = AbstractC0214q.m523b(context, i, new TypedValue(), 0, null, false, true);
            }
        }
        return typeface != null;
    }

    /* renamed from: e */
    public final void m1541e(Context context, TextPaint textPaint, AbstractC0415l abstractC0415l) {
        m1542f(context, textPaint, abstractC0415l);
        ColorStateList colorStateList = this.f2365j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f2356a;
        textPaint.setShadowLayer(this.f2362g, this.f2360e, this.f2361f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: f */
    public final void m1542f(Context context, TextPaint textPaint, AbstractC0415l abstractC0415l) {
        if (m1540d(context)) {
            m1543g(context, textPaint, m1538b(context));
            return;
        }
        m1537a();
        m1543g(context, textPaint, this.f2369n);
        m1539c(context, new C0708c(this, context, textPaint, abstractC0415l));
    }

    /* renamed from: g */
    public final void m1543g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface m1560G = AbstractC0730a.m1560G(context.getResources().getConfiguration(), typeface);
        if (m1560G != null) {
            typeface = m1560G;
        }
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f2358c;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f2366k);
        if (this.f2363h) {
            textPaint.setLetterSpacing(this.f2364i);
        }
    }
}
