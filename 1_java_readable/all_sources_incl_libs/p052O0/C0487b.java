package p052O0;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.animation.LinearInterpolator;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import p001A0.AbstractC0001a;
import p049N.AbstractC0479h;
import p055P.AbstractC0521P;
import p064R0.C0706a;
import p070S2.AbstractC0730a;
import p113f0.C1393a;

/* renamed from: O0.b */
/* loaded from: classes.dex */
public final class C0487b {

    /* renamed from: A */
    public CharSequence f1783A;

    /* renamed from: B */
    public CharSequence f1784B;

    /* renamed from: C */
    public boolean f1785C;

    /* renamed from: E */
    public Bitmap f1787E;

    /* renamed from: F */
    public float f1788F;

    /* renamed from: G */
    public float f1789G;

    /* renamed from: H */
    public float f1790H;

    /* renamed from: I */
    public float f1791I;

    /* renamed from: J */
    public float f1792J;

    /* renamed from: K */
    public int f1793K;

    /* renamed from: L */
    public int[] f1794L;

    /* renamed from: M */
    public boolean f1795M;

    /* renamed from: N */
    public final TextPaint f1796N;

    /* renamed from: O */
    public final TextPaint f1797O;

    /* renamed from: P */
    public LinearInterpolator f1798P;

    /* renamed from: Q */
    public LinearInterpolator f1799Q;

    /* renamed from: R */
    public float f1800R;

    /* renamed from: S */
    public float f1801S;

    /* renamed from: T */
    public float f1802T;

    /* renamed from: U */
    public ColorStateList f1803U;

    /* renamed from: V */
    public float f1804V;

    /* renamed from: W */
    public float f1805W;

    /* renamed from: X */
    public float f1806X;

    /* renamed from: Y */
    public StaticLayout f1807Y;

    /* renamed from: Z */
    public float f1808Z;

    /* renamed from: a */
    public final TextInputLayout f1809a;

    /* renamed from: a0 */
    public float f1810a0;

    /* renamed from: b */
    public float f1811b;

    /* renamed from: b0 */
    public float f1812b0;

    /* renamed from: c */
    public final Rect f1813c;

    /* renamed from: c0 */
    public CharSequence f1814c0;

    /* renamed from: d */
    public final Rect f1815d;

    /* renamed from: e */
    public final RectF f1817e;

    /* renamed from: j */
    public ColorStateList f1824j;

    /* renamed from: k */
    public ColorStateList f1825k;

    /* renamed from: l */
    public float f1826l;

    /* renamed from: m */
    public float f1827m;

    /* renamed from: n */
    public float f1828n;

    /* renamed from: o */
    public float f1829o;

    /* renamed from: p */
    public float f1830p;

    /* renamed from: q */
    public float f1831q;

    /* renamed from: r */
    public Typeface f1832r;

    /* renamed from: s */
    public Typeface f1833s;

    /* renamed from: t */
    public Typeface f1834t;

    /* renamed from: u */
    public Typeface f1835u;

    /* renamed from: v */
    public Typeface f1836v;

    /* renamed from: w */
    public Typeface f1837w;

    /* renamed from: x */
    public Typeface f1838x;

    /* renamed from: y */
    public C0706a f1839y;

    /* renamed from: f */
    public int f1819f = 16;

    /* renamed from: g */
    public int f1821g = 16;

    /* renamed from: h */
    public float f1822h = 15.0f;

    /* renamed from: i */
    public float f1823i = 15.0f;

    /* renamed from: z */
    public final TextUtils.TruncateAt f1840z = TextUtils.TruncateAt.END;

    /* renamed from: D */
    public final boolean f1786D = true;

    /* renamed from: d0 */
    public final int f1816d0 = 1;

    /* renamed from: e0 */
    public final float f1818e0 = 1.0f;

    /* renamed from: f0 */
    public final int f1820f0 = 1;

    public C0487b(TextInputLayout textInputLayout) {
        this.f1809a = textInputLayout;
        TextPaint textPaint = new TextPaint(129);
        this.f1796N = textPaint;
        this.f1797O = new TextPaint(textPaint);
        this.f1815d = new Rect();
        this.f1813c = new Rect();
        this.f1817e = new RectF();
        m1105g(textInputLayout.getContext().getResources().getConfiguration());
    }

    /* renamed from: a */
    public static int m1099a(int i, int i3, float f3) {
        float f4 = 1.0f - f3;
        return Color.argb(Math.round((Color.alpha(i3) * f3) + (Color.alpha(i) * f4)), Math.round((Color.red(i3) * f3) + (Color.red(i) * f4)), Math.round((Color.green(i3) * f3) + (Color.green(i) * f4)), Math.round((Color.blue(i3) * f3) + (Color.blue(i) * f4)));
    }

    /* renamed from: f */
    public static float m1100f(float f3, float f4, float f5, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f5 = timeInterpolator.getInterpolation(f5);
        }
        return AbstractC0001a.m0a(f3, f4, f5);
    }

    /* renamed from: b */
    public final boolean m1101b(CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        boolean z2 = this.f1809a.getLayoutDirection() == 1;
        if (this.f1786D) {
            return (z2 ? AbstractC0479h.f1768d : AbstractC0479h.f1767c).m419b(charSequence, charSequence.length());
        }
        return z2;
    }

    /* renamed from: c */
    public final void m1102c(float f3, boolean z2) {
        float f4;
        float f5;
        Typeface typeface;
        boolean z3;
        Layout.Alignment alignment;
        if (this.f1783A == null) {
            return;
        }
        float width = this.f1815d.width();
        float width2 = this.f1813c.width();
        if (Math.abs(f3 - 1.0f) < 1.0E-5f) {
            f4 = this.f1823i;
            f5 = this.f1804V;
            this.f1788F = 1.0f;
            typeface = this.f1832r;
        } else {
            float f6 = this.f1822h;
            float f7 = this.f1805W;
            Typeface typeface2 = this.f1835u;
            if (Math.abs(f3 - 0.0f) < 1.0E-5f) {
                this.f1788F = 1.0f;
            } else {
                this.f1788F = m1100f(this.f1822h, this.f1823i, f3, this.f1799Q) / this.f1822h;
            }
            float f8 = this.f1823i / this.f1822h;
            width = (z2 || width2 * f8 <= width) ? width2 : Math.min(width / f8, width2);
            f4 = f6;
            f5 = f7;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f1796N;
        if (width > 0.0f) {
            boolean z4 = this.f1789G != f4;
            boolean z5 = this.f1806X != f5;
            boolean z6 = this.f1838x != typeface;
            StaticLayout staticLayout = this.f1807Y;
            boolean z7 = z4 || z5 || (staticLayout != null && (width > ((float) staticLayout.getWidth()) ? 1 : (width == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z6 || this.f1795M;
            this.f1789G = f4;
            this.f1806X = f5;
            this.f1838x = typeface;
            this.f1795M = false;
            textPaint.setLinearText(this.f1788F != 1.0f);
            z3 = z7;
        } else {
            z3 = false;
        }
        if (this.f1784B == null || z3) {
            textPaint.setTextSize(this.f1789G);
            textPaint.setTypeface(this.f1838x);
            textPaint.setLetterSpacing(this.f1806X);
            boolean m1101b = m1101b(this.f1783A);
            this.f1785C = m1101b;
            int i = this.f1816d0;
            if (i <= 1 || m1101b) {
                i = 1;
            }
            if (i == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f1819f, m1101b ? 1 : 0) & 7;
                alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.f1785C ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f1785C ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
            }
            C0492g c0492g = new C0492g(this.f1783A, textPaint, (int) width);
            c0492g.f1859k = this.f1840z;
            c0492g.f1858j = m1101b;
            c0492g.f1853e = alignment;
            c0492g.f1857i = false;
            c0492g.f1854f = i;
            c0492g.f1855g = this.f1818e0;
            c0492g.f1856h = this.f1820f0;
            StaticLayout m1113a = c0492g.m1113a();
            m1113a.getClass();
            this.f1807Y = m1113a;
            this.f1784B = m1113a.getText();
        }
    }

    /* renamed from: d */
    public final float m1103d() {
        TextPaint textPaint = this.f1797O;
        textPaint.setTextSize(this.f1823i);
        textPaint.setTypeface(this.f1832r);
        textPaint.setLetterSpacing(this.f1804V);
        return -textPaint.ascent();
    }

    /* renamed from: e */
    public final int m1104e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f1794L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* renamed from: g */
    public final void m1105g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f1834t;
            if (typeface != null) {
                this.f1833s = AbstractC0730a.m1560G(configuration, typeface);
            }
            Typeface typeface2 = this.f1837w;
            if (typeface2 != null) {
                this.f1836v = AbstractC0730a.m1560G(configuration, typeface2);
            }
            Typeface typeface3 = this.f1833s;
            if (typeface3 == null) {
                typeface3 = this.f1834t;
            }
            this.f1832r = typeface3;
            Typeface typeface4 = this.f1836v;
            if (typeface4 == null) {
                typeface4 = this.f1837w;
            }
            this.f1835u = typeface4;
            m1106h(true);
        }
    }

    /* renamed from: h */
    public final void m1106h(boolean z2) {
        float measureText;
        StaticLayout staticLayout;
        TextInputLayout textInputLayout = this.f1809a;
        if ((textInputLayout.getHeight() <= 0 || textInputLayout.getWidth() <= 0) && !z2) {
            return;
        }
        m1102c(1.0f, z2);
        CharSequence charSequence = this.f1784B;
        TextPaint textPaint = this.f1796N;
        if (charSequence != null && (staticLayout = this.f1807Y) != null) {
            this.f1814c0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f1840z);
        }
        CharSequence charSequence2 = this.f1814c0;
        if (charSequence2 != null) {
            this.f1808Z = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f1808Z = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f1821g, this.f1785C ? 1 : 0);
        int i = absoluteGravity & 112;
        Rect rect = this.f1815d;
        if (i == 48) {
            this.f1827m = rect.top;
        } else if (i != 80) {
            this.f1827m = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f1827m = textPaint.ascent() + rect.bottom;
        }
        int i3 = absoluteGravity & 8388615;
        if (i3 == 1) {
            this.f1829o = rect.centerX() - (this.f1808Z / 2.0f);
        } else if (i3 != 5) {
            this.f1829o = rect.left;
        } else {
            this.f1829o = rect.right - this.f1808Z;
        }
        m1102c(0.0f, z2);
        float height = this.f1807Y != null ? r1.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f1807Y;
        if (staticLayout2 == null || this.f1816d0 <= 1) {
            CharSequence charSequence3 = this.f1784B;
            measureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            measureText = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f1807Y;
        if (staticLayout3 != null) {
            staticLayout3.getLineCount();
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f1819f, this.f1785C ? 1 : 0);
        int i4 = absoluteGravity2 & 112;
        Rect rect2 = this.f1813c;
        if (i4 == 48) {
            this.f1826l = rect2.top;
        } else if (i4 != 80) {
            this.f1826l = rect2.centerY() - (height / 2.0f);
        } else {
            this.f1826l = textPaint.descent() + (rect2.bottom - height);
        }
        int i5 = absoluteGravity2 & 8388615;
        if (i5 == 1) {
            this.f1828n = rect2.centerX() - (measureText / 2.0f);
        } else if (i5 != 5) {
            this.f1828n = rect2.left;
        } else {
            this.f1828n = rect2.right - measureText;
        }
        Bitmap bitmap = this.f1787E;
        if (bitmap != null) {
            bitmap.recycle();
            this.f1787E = null;
        }
        m1110l(this.f1811b);
        float f3 = this.f1811b;
        float m1100f = m1100f(rect2.left, rect.left, f3, this.f1798P);
        RectF rectF = this.f1817e;
        rectF.left = m1100f;
        rectF.top = m1100f(this.f1826l, this.f1827m, f3, this.f1798P);
        rectF.right = m1100f(rect2.right, rect.right, f3, this.f1798P);
        rectF.bottom = m1100f(rect2.bottom, rect.bottom, f3, this.f1798P);
        this.f1830p = m1100f(this.f1828n, this.f1829o, f3, this.f1798P);
        this.f1831q = m1100f(this.f1826l, this.f1827m, f3, this.f1798P);
        m1110l(f3);
        C1393a c1393a = AbstractC0001a.f3b;
        this.f1810a0 = 1.0f - m1100f(0.0f, 1.0f, 1.0f - f3, c1393a);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        textInputLayout.postInvalidateOnAnimation();
        this.f1812b0 = m1100f(1.0f, 0.0f, f3, c1393a);
        textInputLayout.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f1825k;
        ColorStateList colorStateList2 = this.f1824j;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(m1099a(m1104e(colorStateList2), m1104e(this.f1825k), f3));
        } else {
            textPaint.setColor(m1104e(colorStateList));
        }
        float f4 = this.f1804V;
        float f5 = this.f1805W;
        if (f4 != f5) {
            textPaint.setLetterSpacing(m1100f(f5, f4, f3, c1393a));
        } else {
            textPaint.setLetterSpacing(f4);
        }
        this.f1790H = AbstractC0001a.m0a(0.0f, this.f1800R, f3);
        this.f1791I = AbstractC0001a.m0a(0.0f, this.f1801S, f3);
        this.f1792J = AbstractC0001a.m0a(0.0f, this.f1802T, f3);
        int m1099a = m1099a(0, m1104e(this.f1803U), f3);
        this.f1793K = m1099a;
        textPaint.setShadowLayer(this.f1790H, this.f1791I, this.f1792J, m1099a);
        textInputLayout.postInvalidateOnAnimation();
    }

    /* renamed from: i */
    public final void m1107i(ColorStateList colorStateList) {
        if (this.f1825k == colorStateList && this.f1824j == colorStateList) {
            return;
        }
        this.f1825k = colorStateList;
        this.f1824j = colorStateList;
        m1106h(false);
    }

    /* renamed from: j */
    public final boolean m1108j(Typeface typeface) {
        C0706a c0706a = this.f1839y;
        if (c0706a != null) {
            c0706a.f2349e = true;
        }
        if (this.f1834t == typeface) {
            return false;
        }
        this.f1834t = typeface;
        Typeface m1560G = AbstractC0730a.m1560G(this.f1809a.getContext().getResources().getConfiguration(), typeface);
        this.f1833s = m1560G;
        if (m1560G == null) {
            m1560G = this.f1834t;
        }
        this.f1832r = m1560G;
        return true;
    }

    /* renamed from: k */
    public final void m1109k(float f3) {
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (f3 != this.f1811b) {
            this.f1811b = f3;
            float f4 = this.f1813c.left;
            Rect rect = this.f1815d;
            float m1100f = m1100f(f4, rect.left, f3, this.f1798P);
            RectF rectF = this.f1817e;
            rectF.left = m1100f;
            rectF.top = m1100f(this.f1826l, this.f1827m, f3, this.f1798P);
            rectF.right = m1100f(r1.right, rect.right, f3, this.f1798P);
            rectF.bottom = m1100f(r1.bottom, rect.bottom, f3, this.f1798P);
            this.f1830p = m1100f(this.f1828n, this.f1829o, f3, this.f1798P);
            this.f1831q = m1100f(this.f1826l, this.f1827m, f3, this.f1798P);
            m1110l(f3);
            C1393a c1393a = AbstractC0001a.f3b;
            this.f1810a0 = 1.0f - m1100f(0.0f, 1.0f, 1.0f - f3, c1393a);
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            TextInputLayout textInputLayout = this.f1809a;
            textInputLayout.postInvalidateOnAnimation();
            this.f1812b0 = m1100f(1.0f, 0.0f, f3, c1393a);
            textInputLayout.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f1825k;
            ColorStateList colorStateList2 = this.f1824j;
            TextPaint textPaint = this.f1796N;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(m1099a(m1104e(colorStateList2), m1104e(this.f1825k), f3));
            } else {
                textPaint.setColor(m1104e(colorStateList));
            }
            float f5 = this.f1804V;
            float f6 = this.f1805W;
            if (f5 != f6) {
                textPaint.setLetterSpacing(m1100f(f6, f5, f3, c1393a));
            } else {
                textPaint.setLetterSpacing(f5);
            }
            this.f1790H = AbstractC0001a.m0a(0.0f, this.f1800R, f3);
            this.f1791I = AbstractC0001a.m0a(0.0f, this.f1801S, f3);
            this.f1792J = AbstractC0001a.m0a(0.0f, this.f1802T, f3);
            int m1099a = m1099a(0, m1104e(this.f1803U), f3);
            this.f1793K = m1099a;
            textPaint.setShadowLayer(this.f1790H, this.f1791I, this.f1792J, m1099a);
            textInputLayout.postInvalidateOnAnimation();
        }
    }

    /* renamed from: l */
    public final void m1110l(float f3) {
        m1102c(f3, false);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        this.f1809a.postInvalidateOnAnimation();
    }

    /* renamed from: m */
    public final void m1111m(Typeface typeface) {
        boolean z2;
        boolean m1108j = m1108j(typeface);
        if (this.f1837w != typeface) {
            this.f1837w = typeface;
            Typeface m1560G = AbstractC0730a.m1560G(this.f1809a.getContext().getResources().getConfiguration(), typeface);
            this.f1836v = m1560G;
            if (m1560G == null) {
                m1560G = this.f1837w;
            }
            this.f1835u = m1560G;
            z2 = true;
        } else {
            z2 = false;
        }
        if (m1108j || z2) {
            m1106h(false);
        }
    }
}
