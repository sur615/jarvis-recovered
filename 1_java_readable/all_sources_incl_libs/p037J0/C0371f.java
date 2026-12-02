package p037J0;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.chip.Chip;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p001A0.C0002b;
import p024G.AbstractC0226a;
import p028H.AbstractC0265a;
import p028H.AbstractC0266b;
import p028H.InterfaceC0271g;
import p043L1.C0431b;
import p052O0.C0494i;
import p052O0.InterfaceC0493h;
import p064R0.C0709d;
import p068S0.AbstractC0726a;
import p075U0.C0748a;
import p075U0.C0753f;
import p075U0.C0754g;

/* renamed from: J0.f */
/* loaded from: classes.dex */
public final class C0371f extends C0754g implements Drawable.Callback, InterfaceC0493h {

    /* renamed from: G0 */
    public static final int[] f1252G0 = {R.attr.state_enabled};

    /* renamed from: H0 */
    public static final ShapeDrawable f1253H0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A */
    public float f1254A;

    /* renamed from: A0 */
    public ColorStateList f1255A0;

    /* renamed from: B */
    public float f1256B;

    /* renamed from: B0 */
    public WeakReference f1257B0;

    /* renamed from: C */
    public ColorStateList f1258C;

    /* renamed from: C0 */
    public TextUtils.TruncateAt f1259C0;

    /* renamed from: D */
    public float f1260D;

    /* renamed from: D0 */
    public boolean f1261D0;

    /* renamed from: E */
    public ColorStateList f1262E;

    /* renamed from: E0 */
    public int f1263E0;

    /* renamed from: F */
    public CharSequence f1264F;

    /* renamed from: F0 */
    public boolean f1265F0;

    /* renamed from: G */
    public boolean f1266G;

    /* renamed from: H */
    public Drawable f1267H;

    /* renamed from: I */
    public ColorStateList f1268I;

    /* renamed from: J */
    public float f1269J;

    /* renamed from: K */
    public boolean f1270K;

    /* renamed from: L */
    public boolean f1271L;

    /* renamed from: M */
    public Drawable f1272M;

    /* renamed from: N */
    public RippleDrawable f1273N;

    /* renamed from: O */
    public ColorStateList f1274O;

    /* renamed from: P */
    public float f1275P;

    /* renamed from: Q */
    public SpannableStringBuilder f1276Q;

    /* renamed from: R */
    public boolean f1277R;

    /* renamed from: S */
    public boolean f1278S;

    /* renamed from: T */
    public Drawable f1279T;

    /* renamed from: U */
    public ColorStateList f1280U;

    /* renamed from: V */
    public C0002b f1281V;

    /* renamed from: W */
    public C0002b f1282W;

    /* renamed from: X */
    public float f1283X;

    /* renamed from: Y */
    public float f1284Y;

    /* renamed from: Z */
    public float f1285Z;

    /* renamed from: a0 */
    public float f1286a0;

    /* renamed from: b0 */
    public float f1287b0;

    /* renamed from: c0 */
    public float f1288c0;

    /* renamed from: d0 */
    public float f1289d0;

    /* renamed from: e0 */
    public float f1290e0;

    /* renamed from: f0 */
    public final Context f1291f0;

    /* renamed from: g0 */
    public final Paint f1292g0;

    /* renamed from: h0 */
    public final Paint.FontMetrics f1293h0;

    /* renamed from: i0 */
    public final RectF f1294i0;

    /* renamed from: j0 */
    public final PointF f1295j0;

    /* renamed from: k0 */
    public final Path f1296k0;

    /* renamed from: l0 */
    public final C0494i f1297l0;

    /* renamed from: m0 */
    public int f1298m0;

    /* renamed from: n0 */
    public int f1299n0;

    /* renamed from: o0 */
    public int f1300o0;

    /* renamed from: p0 */
    public int f1301p0;

    /* renamed from: q0 */
    public int f1302q0;

    /* renamed from: r0 */
    public int f1303r0;

    /* renamed from: s0 */
    public boolean f1304s0;

    /* renamed from: t0 */
    public int f1305t0;

    /* renamed from: u0 */
    public int f1306u0;

    /* renamed from: v0 */
    public ColorFilter f1307v0;

    /* renamed from: w0 */
    public PorterDuffColorFilter f1308w0;

    /* renamed from: x0 */
    public ColorStateList f1309x0;

    /* renamed from: y */
    public ColorStateList f1310y;

    /* renamed from: y0 */
    public PorterDuff.Mode f1311y0;

    /* renamed from: z */
    public ColorStateList f1312z;

    /* renamed from: z0 */
    public int[] f1313z0;

    public C0371f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.jarvis.assistant.R.attr.chipStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Chip_Action);
        this.f1256B = -1.0f;
        this.f1292g0 = new Paint(1);
        this.f1293h0 = new Paint.FontMetrics();
        this.f1294i0 = new RectF();
        this.f1295j0 = new PointF();
        this.f1296k0 = new Path();
        this.f1306u0 = 255;
        this.f1311y0 = PorterDuff.Mode.SRC_IN;
        this.f1257B0 = new WeakReference(null);
        m1643i(context);
        this.f1291f0 = context;
        C0494i c0494i = new C0494i(this);
        this.f1297l0 = c0494i;
        this.f1264F = GeminiConstants.RELEASE_API_KEY;
        c0494i.f1860a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f1252G0;
        setState(iArr);
        if (!Arrays.equals(this.f1313z0, iArr)) {
            this.f1313z0 = iArr;
            if (m770X()) {
                m777z(getState(), iArr);
            }
        }
        this.f1261D0 = true;
        int[] iArr2 = AbstractC0726a.f2409a;
        f1253H0.setTint(-1);
    }

    /* renamed from: Y */
    public static void m744Y(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: w */
    public static boolean m745w(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: x */
    public static boolean m746x(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: A */
    public final void m747A(boolean z2) {
        if (this.f1277R != z2) {
            this.f1277R = z2;
            float m773t = m773t();
            if (!z2 && this.f1304s0) {
                this.f1304s0 = false;
            }
            float m773t2 = m773t();
            invalidateSelf();
            if (m773t != m773t2) {
                m776y();
            }
        }
    }

    /* renamed from: B */
    public final void m748B(Drawable drawable) {
        if (this.f1279T != drawable) {
            float m773t = m773t();
            this.f1279T = drawable;
            float m773t2 = m773t();
            m744Y(this.f1279T);
            m771r(this.f1279T);
            invalidateSelf();
            if (m773t != m773t2) {
                m776y();
            }
        }
    }

    /* renamed from: C */
    public final void m749C(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f1280U != colorStateList) {
            this.f1280U = colorStateList;
            if (this.f1278S && (drawable = this.f1279T) != null && this.f1277R) {
                AbstractC0265a.m675h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: D */
    public final void m750D(boolean z2) {
        if (this.f1278S != z2) {
            boolean m768V = m768V();
            this.f1278S = z2;
            boolean m768V2 = m768V();
            if (m768V != m768V2) {
                if (m768V2) {
                    m771r(this.f1279T);
                } else {
                    m744Y(this.f1279T);
                }
                invalidateSelf();
                m776y();
            }
        }
    }

    /* renamed from: E */
    public final void m751E(float f3) {
        if (this.f1256B != f3) {
            this.f1256B = f3;
            C0431b m1656e = this.f2480b.f2463a.m1656e();
            m1656e.f1525e = new C0748a(f3);
            m1656e.f1526f = new C0748a(f3);
            m1656e.f1527g = new C0748a(f3);
            m1656e.f1528h = new C0748a(f3);
            setShapeAppearanceModel(m1656e.m1025a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F */
    public final void m752F(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1267H;
        if (drawable3 != 0) {
            boolean z2 = drawable3 instanceof InterfaceC0271g;
            drawable2 = drawable3;
            if (z2) {
                drawable2 = null;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float m773t = m773t();
            this.f1267H = drawable != null ? drawable.mutate() : null;
            float m773t2 = m773t();
            m744Y(drawable2);
            if (m769W()) {
                m771r(this.f1267H);
            }
            invalidateSelf();
            if (m773t != m773t2) {
                m776y();
            }
        }
    }

    /* renamed from: G */
    public final void m753G(float f3) {
        if (this.f1269J != f3) {
            float m773t = m773t();
            this.f1269J = f3;
            float m773t2 = m773t();
            invalidateSelf();
            if (m773t != m773t2) {
                m776y();
            }
        }
    }

    /* renamed from: H */
    public final void m754H(ColorStateList colorStateList) {
        this.f1270K = true;
        if (this.f1268I != colorStateList) {
            this.f1268I = colorStateList;
            if (m769W()) {
                AbstractC0265a.m675h(this.f1267H, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: I */
    public final void m755I(boolean z2) {
        if (this.f1266G != z2) {
            boolean m769W = m769W();
            this.f1266G = z2;
            boolean m769W2 = m769W();
            if (m769W != m769W2) {
                if (m769W2) {
                    m771r(this.f1267H);
                } else {
                    m744Y(this.f1267H);
                }
                invalidateSelf();
                m776y();
            }
        }
    }

    /* renamed from: J */
    public final void m756J(ColorStateList colorStateList) {
        if (this.f1258C != colorStateList) {
            this.f1258C = colorStateList;
            if (this.f1265F0) {
                C0753f c0753f = this.f2480b;
                if (c0753f.f2466d != colorStateList) {
                    c0753f.f2466d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    /* renamed from: K */
    public final void m757K(float f3) {
        if (this.f1260D != f3) {
            this.f1260D = f3;
            this.f1292g0.setStrokeWidth(f3);
            if (this.f1265F0) {
                this.f2480b.f2472j = f3;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m758L(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1272M;
        if (drawable3 != 0) {
            boolean z2 = drawable3 instanceof InterfaceC0271g;
            drawable2 = drawable3;
            if (z2) {
            }
            if (drawable2 == drawable) {
                float m774u = m774u();
                this.f1272M = drawable != null ? drawable.mutate() : null;
                int[] iArr = AbstractC0726a.f2409a;
                this.f1273N = new RippleDrawable(AbstractC0726a.m1552a(this.f1262E), this.f1272M, f1253H0);
                float m774u2 = m774u();
                m744Y(drawable2);
                if (m770X()) {
                    m771r(this.f1272M);
                }
                invalidateSelf();
                if (m774u != m774u2) {
                    m776y();
                    return;
                }
                return;
            }
            return;
        }
        drawable2 = null;
        if (drawable2 == drawable) {
        }
    }

    /* renamed from: M */
    public final void m759M(float f3) {
        if (this.f1289d0 != f3) {
            this.f1289d0 = f3;
            invalidateSelf();
            if (m770X()) {
                m776y();
            }
        }
    }

    /* renamed from: N */
    public final void m760N(float f3) {
        if (this.f1275P != f3) {
            this.f1275P = f3;
            invalidateSelf();
            if (m770X()) {
                m776y();
            }
        }
    }

    /* renamed from: O */
    public final void m761O(float f3) {
        if (this.f1288c0 != f3) {
            this.f1288c0 = f3;
            invalidateSelf();
            if (m770X()) {
                m776y();
            }
        }
    }

    /* renamed from: P */
    public final void m762P(ColorStateList colorStateList) {
        if (this.f1274O != colorStateList) {
            this.f1274O = colorStateList;
            if (m770X()) {
                AbstractC0265a.m675h(this.f1272M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: Q */
    public final void m763Q(boolean z2) {
        if (this.f1271L != z2) {
            boolean m770X = m770X();
            this.f1271L = z2;
            boolean m770X2 = m770X();
            if (m770X != m770X2) {
                if (m770X2) {
                    m771r(this.f1272M);
                } else {
                    m744Y(this.f1272M);
                }
                invalidateSelf();
                m776y();
            }
        }
    }

    /* renamed from: R */
    public final void m764R(float f3) {
        if (this.f1285Z != f3) {
            float m773t = m773t();
            this.f1285Z = f3;
            float m773t2 = m773t();
            invalidateSelf();
            if (m773t != m773t2) {
                m776y();
            }
        }
    }

    /* renamed from: S */
    public final void m765S(float f3) {
        if (this.f1284Y != f3) {
            float m773t = m773t();
            this.f1284Y = f3;
            float m773t2 = m773t();
            invalidateSelf();
            if (m773t != m773t2) {
                m776y();
            }
        }
    }

    /* renamed from: T */
    public final void m766T(ColorStateList colorStateList) {
        if (this.f1262E != colorStateList) {
            this.f1262E = colorStateList;
            this.f1255A0 = null;
            onStateChange(getState());
        }
    }

    /* renamed from: U */
    public final void m767U(C0709d c0709d) {
        C0494i c0494i = this.f1297l0;
        if (c0494i.f1865f != c0709d) {
            c0494i.f1865f = c0709d;
            if (c0709d != null) {
                TextPaint textPaint = c0494i.f1860a;
                Context context = this.f1291f0;
                C0367b c0367b = c0494i.f1861b;
                c0709d.m1542f(context, textPaint, c0367b);
                InterfaceC0493h interfaceC0493h = (InterfaceC0493h) c0494i.f1864e.get();
                if (interfaceC0493h != null) {
                    textPaint.drawableState = interfaceC0493h.getState();
                }
                c0709d.m1541e(context, textPaint, c0367b);
                c0494i.f1863d = true;
            }
            InterfaceC0493h interfaceC0493h2 = (InterfaceC0493h) c0494i.f1864e.get();
            if (interfaceC0493h2 != null) {
                C0371f c0371f = (C0371f) interfaceC0493h2;
                c0371f.m776y();
                c0371f.invalidateSelf();
                c0371f.onStateChange(interfaceC0493h2.getState());
            }
        }
    }

    /* renamed from: V */
    public final boolean m768V() {
        return this.f1278S && this.f1279T != null && this.f1304s0;
    }

    /* renamed from: W */
    public final boolean m769W() {
        return this.f1266G && this.f1267H != null;
    }

    /* renamed from: X */
    public final boolean m770X() {
        return this.f1271L && this.f1272M != null;
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        RectF rectF;
        int i3;
        int i4;
        int i5;
        RectF rectF2;
        int i6;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.f1306u0) == 0) {
            return;
        }
        int saveLayerAlpha = i < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        boolean z2 = this.f1265F0;
        Paint paint = this.f1292g0;
        RectF rectF3 = this.f1294i0;
        if (!z2) {
            paint.setColor(this.f1298m0);
            paint.setStyle(Paint.Style.FILL);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, m775v(), m775v(), paint);
        }
        if (!this.f1265F0) {
            paint.setColor(this.f1299n0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f1307v0;
            if (colorFilter == null) {
                colorFilter = this.f1308w0;
            }
            paint.setColorFilter(colorFilter);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, m775v(), m775v(), paint);
        }
        if (this.f1265F0) {
            super.draw(canvas);
        }
        if (this.f1260D > 0.0f && !this.f1265F0) {
            paint.setColor(this.f1301p0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f1265F0) {
                ColorFilter colorFilter2 = this.f1307v0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f1308w0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f3 = bounds.left;
            float f4 = this.f1260D / 2.0f;
            rectF3.set(f3 + f4, bounds.top + f4, bounds.right - f4, bounds.bottom - f4);
            float f5 = this.f1256B - (this.f1260D / 2.0f);
            canvas.drawRoundRect(rectF3, f5, f5, paint);
        }
        paint.setColor(this.f1302q0);
        paint.setStyle(Paint.Style.FILL);
        rectF3.set(bounds);
        if (this.f1265F0) {
            RectF rectF4 = new RectF(bounds);
            Path path = this.f1296k0;
            C0753f c0753f = this.f2480b;
            this.f2497s.m1657a(c0753f.f2463a, c0753f.f2471i, rectF4, this.f2496r, path);
            m1638d(canvas, paint, path, this.f2480b.f2463a, m1640f());
        } else {
            canvas.drawRoundRect(rectF3, m775v(), m775v(), paint);
        }
        if (m769W()) {
            m772s(bounds, rectF3);
            float f6 = rectF3.left;
            float f7 = rectF3.top;
            canvas.translate(f6, f7);
            this.f1267H.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.f1267H.draw(canvas);
            canvas.translate(-f6, -f7);
        }
        if (m768V()) {
            m772s(bounds, rectF3);
            float f8 = rectF3.left;
            float f9 = rectF3.top;
            canvas.translate(f8, f9);
            this.f1279T.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.f1279T.draw(canvas);
            canvas.translate(-f8, -f9);
        }
        if (!this.f1261D0 || this.f1264F == null) {
            rectF = rectF3;
            i3 = saveLayerAlpha;
            i4 = 0;
            i5 = 255;
        } else {
            PointF pointF = this.f1295j0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f1264F;
            C0494i c0494i = this.f1297l0;
            if (charSequence != null) {
                float m773t = m773t() + this.f1283X + this.f1286a0;
                if (AbstractC0266b.m677a(this) == 0) {
                    pointF.x = bounds.left + m773t;
                } else {
                    pointF.x = bounds.right - m773t;
                    align = Paint.Align.RIGHT;
                }
                float centerY = bounds.centerY();
                TextPaint textPaint = c0494i.f1860a;
                Paint.FontMetrics fontMetrics = this.f1293h0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = centerY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF3.setEmpty();
            if (this.f1264F != null) {
                float m773t2 = m773t() + this.f1283X + this.f1286a0;
                float m774u = m774u() + this.f1290e0 + this.f1287b0;
                if (AbstractC0266b.m677a(this) == 0) {
                    rectF3.left = bounds.left + m773t2;
                    rectF3.right = bounds.right - m774u;
                } else {
                    rectF3.left = bounds.left + m774u;
                    rectF3.right = bounds.right - m773t2;
                }
                rectF3.top = bounds.top;
                rectF3.bottom = bounds.bottom;
            }
            C0709d c0709d = c0494i.f1865f;
            TextPaint textPaint2 = c0494i.f1860a;
            if (c0709d != null) {
                textPaint2.drawableState = getState();
                c0494i.f1865f.m1541e(this.f1291f0, textPaint2, c0494i.f1861b);
            }
            textPaint2.setTextAlign(align);
            boolean z3 = Math.round(c0494i.m1114a(this.f1264F.toString())) > Math.round(rectF3.width());
            if (z3) {
                i6 = canvas.save();
                canvas.clipRect(rectF3);
            } else {
                i6 = 0;
            }
            CharSequence charSequence2 = this.f1264F;
            if (z3 && this.f1259C0 != null) {
                charSequence2 = TextUtils.ellipsize(charSequence2, textPaint2, rectF3.width(), this.f1259C0);
            }
            CharSequence charSequence3 = charSequence2;
            int length = charSequence3.length();
            float f10 = pointF.x;
            float f11 = pointF.y;
            rectF = rectF3;
            i3 = saveLayerAlpha;
            i4 = 0;
            i5 = 255;
            canvas.drawText(charSequence3, 0, length, f10, f11, textPaint2);
            if (z3) {
                canvas.restoreToCount(i6);
            }
        }
        if (m770X()) {
            rectF.setEmpty();
            if (m770X()) {
                float f12 = this.f1290e0 + this.f1289d0;
                if (AbstractC0266b.m677a(this) == 0) {
                    float f13 = bounds.right - f12;
                    rectF2 = rectF;
                    rectF2.right = f13;
                    rectF2.left = f13 - this.f1275P;
                } else {
                    rectF2 = rectF;
                    float f14 = bounds.left + f12;
                    rectF2.left = f14;
                    rectF2.right = f14 + this.f1275P;
                }
                float exactCenterY = bounds.exactCenterY();
                float f15 = this.f1275P;
                float f16 = exactCenterY - (f15 / 2.0f);
                rectF2.top = f16;
                rectF2.bottom = f16 + f15;
            } else {
                rectF2 = rectF;
            }
            float f17 = rectF2.left;
            float f18 = rectF2.top;
            canvas.translate(f17, f18);
            this.f1272M.setBounds(i4, i4, (int) rectF2.width(), (int) rectF2.height());
            int[] iArr = AbstractC0726a.f2409a;
            this.f1273N.setBounds(this.f1272M.getBounds());
            this.f1273N.jumpToCurrentState();
            this.f1273N.draw(canvas);
            canvas.translate(-f17, -f18);
        }
        if (this.f1306u0 < i5) {
            canvas.restoreToCount(i3);
        }
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f1306u0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f1307v0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f1254A;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(m774u() + this.f1297l0.m1114a(this.f1264F.toString()) + m773t() + this.f1283X + this.f1286a0 + this.f1287b0 + this.f1290e0), this.f1263E0);
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (this.f1265F0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f1254A, this.f1256B);
        } else {
            outline.setRoundRect(bounds, this.f1256B);
        }
        outline.setAlpha(this.f1306u0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        C0709d c0709d;
        ColorStateList colorStateList;
        return m745w(this.f1310y) || m745w(this.f1312z) || m745w(this.f1258C) || !((c0709d = this.f1297l0.f1865f) == null || (colorStateList = c0709d.f2365j) == null || !colorStateList.isStateful()) || ((this.f1278S && this.f1279T != null && this.f1277R) || m746x(this.f1267H) || m746x(this.f1279T) || m745w(this.f1309x0));
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m769W()) {
            onLayoutDirectionChanged |= AbstractC0266b.m678b(this.f1267H, i);
        }
        if (m768V()) {
            onLayoutDirectionChanged |= AbstractC0266b.m678b(this.f1279T, i);
        }
        if (m770X()) {
            onLayoutDirectionChanged |= AbstractC0266b.m678b(this.f1272M, i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (m769W()) {
            onLevelChange |= this.f1267H.setLevel(i);
        }
        if (m768V()) {
            onLevelChange |= this.f1279T.setLevel(i);
        }
        if (m770X()) {
            onLevelChange |= this.f1272M.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f1265F0) {
            super.onStateChange(iArr);
        }
        return m777z(iArr, this.f1313z0);
    }

    /* renamed from: r */
    public final void m771r(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        AbstractC0266b.m678b(drawable, AbstractC0266b.m677a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f1272M) {
            if (drawable.isStateful()) {
                drawable.setState(this.f1313z0);
            }
            AbstractC0265a.m675h(drawable, this.f1274O);
            return;
        }
        Drawable drawable2 = this.f1267H;
        if (drawable == drawable2 && this.f1270K) {
            AbstractC0265a.m675h(drawable2, this.f1268I);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* renamed from: s */
    public final void m772s(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m769W() || m768V()) {
            float f3 = this.f1283X + this.f1284Y;
            Drawable drawable = this.f1304s0 ? this.f1279T : this.f1267H;
            float f4 = this.f1269J;
            if (f4 <= 0.0f && drawable != null) {
                f4 = drawable.getIntrinsicWidth();
            }
            if (AbstractC0266b.m677a(this) == 0) {
                float f5 = rect.left + f3;
                rectF.left = f5;
                rectF.right = f5 + f4;
            } else {
                float f6 = rect.right - f3;
                rectF.right = f6;
                rectF.left = f6 - f4;
            }
            Drawable drawable2 = this.f1304s0 ? this.f1279T : this.f1267H;
            float f7 = this.f1269J;
            if (f7 <= 0.0f && drawable2 != null) {
                f7 = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f1291f0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= f7) {
                    f7 = drawable2.getIntrinsicHeight();
                }
            }
            float exactCenterY = rect.exactCenterY() - (f7 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + f7;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f1306u0 != i) {
            this.f1306u0 = i;
            invalidateSelf();
        }
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f1307v0 != colorFilter) {
            this.f1307v0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f1309x0 != colorStateList) {
            this.f1309x0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p075U0.C0754g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f1311y0 != mode) {
            this.f1311y0 = mode;
            ColorStateList colorStateList = this.f1309x0;
            this.f1308w0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        if (m769W()) {
            visible |= this.f1267H.setVisible(z2, z3);
        }
        if (m768V()) {
            visible |= this.f1279T.setVisible(z2, z3);
        }
        if (m770X()) {
            visible |= this.f1272M.setVisible(z2, z3);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* renamed from: t */
    public final float m773t() {
        if (!m769W() && !m768V()) {
            return 0.0f;
        }
        float f3 = this.f1284Y;
        Drawable drawable = this.f1304s0 ? this.f1279T : this.f1267H;
        float f4 = this.f1269J;
        if (f4 <= 0.0f && drawable != null) {
            f4 = drawable.getIntrinsicWidth();
        }
        return f4 + f3 + this.f1285Z;
    }

    /* renamed from: u */
    public final float m774u() {
        if (m770X()) {
            return this.f1288c0 + this.f1275P + this.f1289d0;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: v */
    public final float m775v() {
        return this.f1265F0 ? m1641g() : this.f1256B;
    }

    /* renamed from: y */
    public final void m776y() {
        InterfaceC0370e interfaceC0370e = (InterfaceC0370e) this.f1257B0.get();
        if (interfaceC0370e != null) {
            Chip chip = (Chip) interfaceC0370e;
            chip.m2594b(chip.f4170q);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00dc  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m777z(int[] iArr, int[] iArr2) {
        boolean z2;
        boolean z3;
        int colorForState;
        ColorStateList colorStateList;
        boolean z4 = true;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f1310y;
        int m1636b = m1636b(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f1298m0) : 0);
        if (this.f1298m0 != m1636b) {
            this.f1298m0 = m1636b;
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.f1312z;
        int m1636b2 = m1636b(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f1299n0) : 0);
        if (this.f1299n0 != m1636b2) {
            this.f1299n0 = m1636b2;
            onStateChange = true;
        }
        int m543c = AbstractC0226a.m543c(m1636b2, m1636b);
        if ((this.f1300o0 != m543c) | (this.f2480b.f2465c == null)) {
            this.f1300o0 = m543c;
            m1646l(ColorStateList.valueOf(m543c));
            onStateChange = true;
        }
        ColorStateList colorStateList4 = this.f1258C;
        int colorForState2 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f1301p0) : 0;
        if (this.f1301p0 != colorForState2) {
            this.f1301p0 = colorForState2;
            onStateChange = true;
        }
        int colorForState3 = (this.f1255A0 == null || !AbstractC0726a.m1553b(iArr)) ? 0 : this.f1255A0.getColorForState(iArr, this.f1302q0);
        if (this.f1302q0 != colorForState3) {
            this.f1302q0 = colorForState3;
        }
        C0709d c0709d = this.f1297l0.f1865f;
        int colorForState4 = (c0709d == null || (colorStateList = c0709d.f2365j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f1303r0);
        if (this.f1303r0 != colorForState4) {
            this.f1303r0 = colorForState4;
            onStateChange = true;
        }
        int[] state = getState();
        if (state != null) {
            int length = state.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (state[i] != 16842912) {
                    i++;
                } else if (this.f1277R) {
                    z2 = true;
                }
            }
        }
        z2 = false;
        if (this.f1304s0 != z2 && this.f1279T != null) {
            float m773t = m773t();
            this.f1304s0 = z2;
            if (m773t != m773t()) {
                onStateChange = true;
                z3 = true;
                ColorStateList colorStateList5 = this.f1309x0;
                colorForState = colorStateList5 == null ? colorStateList5.getColorForState(iArr, this.f1305t0) : 0;
                if (this.f1305t0 == colorForState) {
                    this.f1305t0 = colorForState;
                    ColorStateList colorStateList6 = this.f1309x0;
                    PorterDuff.Mode mode = this.f1311y0;
                    this.f1308w0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
                } else {
                    z4 = onStateChange;
                }
                if (m746x(this.f1267H)) {
                    z4 |= this.f1267H.setState(iArr);
                }
                if (m746x(this.f1279T)) {
                    z4 |= this.f1279T.setState(iArr);
                }
                if (m746x(this.f1272M)) {
                    int[] iArr3 = new int[iArr.length + iArr2.length];
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                    z4 |= this.f1272M.setState(iArr3);
                }
                int[] iArr4 = AbstractC0726a.f2409a;
                if (m746x(this.f1273N)) {
                    z4 |= this.f1273N.setState(iArr2);
                }
                if (z4) {
                    invalidateSelf();
                }
                if (z3) {
                    m776y();
                }
                return z4;
            }
            onStateChange = true;
        }
        z3 = false;
        ColorStateList colorStateList52 = this.f1309x0;
        if (colorStateList52 == null) {
        }
        if (this.f1305t0 == colorForState) {
        }
        if (m746x(this.f1267H)) {
        }
        if (m746x(this.f1279T)) {
        }
        if (m746x(this.f1272M)) {
        }
        int[] iArr42 = AbstractC0726a.f2409a;
        if (m746x(this.f1273N)) {
        }
        if (z4) {
        }
        if (z3) {
        }
        return z4;
    }
}
