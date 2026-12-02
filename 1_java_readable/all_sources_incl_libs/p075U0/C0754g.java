package p075U0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;
import p004B.C0031a;
import p024G.AbstractC0226a;
import p043L1.C0431b;
import p046M0.AbstractC0466a;
import p046M0.AbstractC0467b;
import p050N0.C0480a;
import p070S2.AbstractC0730a;
import p072T0.C0732a;

/* renamed from: U0.g */
/* loaded from: classes.dex */
public class C0754g extends Drawable implements InterfaceC0768u {

    /* renamed from: x */
    public static final Paint f2479x;

    /* renamed from: b */
    public C0753f f2480b;

    /* renamed from: c */
    public final AbstractC0766s[] f2481c;

    /* renamed from: d */
    public final AbstractC0766s[] f2482d;

    /* renamed from: e */
    public final BitSet f2483e;

    /* renamed from: f */
    public boolean f2484f;

    /* renamed from: g */
    public final Matrix f2485g;

    /* renamed from: h */
    public final Path f2486h;

    /* renamed from: i */
    public final Path f2487i;

    /* renamed from: j */
    public final RectF f2488j;

    /* renamed from: k */
    public final RectF f2489k;

    /* renamed from: l */
    public final Region f2490l;

    /* renamed from: m */
    public final Region f2491m;

    /* renamed from: n */
    public C0757j f2492n;

    /* renamed from: o */
    public final Paint f2493o;

    /* renamed from: p */
    public final Paint f2494p;

    /* renamed from: q */
    public final C0732a f2495q;

    /* renamed from: r */
    public final C0031a f2496r;

    /* renamed from: s */
    public final C0759l f2497s;

    /* renamed from: t */
    public PorterDuffColorFilter f2498t;

    /* renamed from: u */
    public PorterDuffColorFilter f2499u;

    /* renamed from: v */
    public final RectF f2500v;

    /* renamed from: w */
    public boolean f2501w;

    static {
        Paint paint = new Paint(1);
        f2479x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C0754g() {
        this(new C0757j());
    }

    /* renamed from: a */
    public final void m1635a(RectF rectF, Path path) {
        C0753f c0753f = this.f2480b;
        this.f2497s.m1657a(c0753f.f2463a, c0753f.f2471i, rectF, this.f2496r, path);
        if (this.f2480b.f2470h != 1.0f) {
            Matrix matrix = this.f2485g;
            matrix.reset();
            float f3 = this.f2480b.f2470h;
            matrix.setScale(f3, f3, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f2500v, true);
    }

    /* renamed from: b */
    public final int m1636b(int i) {
        int i3;
        C0753f c0753f = this.f2480b;
        float f3 = c0753f.f2475m + 0.0f + c0753f.f2474l;
        C0480a c0480a = c0753f.f2464b;
        if (c0480a == null || !c0480a.f1770a || AbstractC0226a.m545e(i, 255) != c0480a.f1773d) {
            return i;
        }
        float min = (c0480a.f1774e <= 0.0f || f3 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f3 / r4)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int alpha = Color.alpha(i);
        int m1559F = AbstractC0730a.m1559F(AbstractC0226a.m545e(i, 255), c0480a.f1771b, min);
        if (min > 0.0f && (i3 = c0480a.f1772c) != 0) {
            m1559F = AbstractC0226a.m543c(AbstractC0226a.m545e(i3, C0480a.f1769f), m1559F);
        }
        return AbstractC0226a.m545e(m1559F, alpha);
    }

    /* renamed from: c */
    public final void m1637c(Canvas canvas) {
        if (this.f2483e.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.f2480b.f2477o;
        Path path = this.f2486h;
        C0732a c0732a = this.f2495q;
        if (i != 0) {
            canvas.drawPath(path, c0732a.f2421a);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            AbstractC0766s abstractC0766s = this.f2481c[i3];
            int i4 = this.f2480b.f2476n;
            Matrix matrix = AbstractC0766s.f2544b;
            abstractC0766s.mo1659a(matrix, c0732a, i4, canvas);
            this.f2482d[i3].mo1659a(matrix, c0732a, this.f2480b.f2476n, canvas);
        }
        if (this.f2501w) {
            double d3 = 0;
            int sin = (int) (Math.sin(Math.toRadians(d3)) * this.f2480b.f2477o);
            int cos = (int) (Math.cos(Math.toRadians(d3)) * this.f2480b.f2477o);
            canvas.translate(-sin, -cos);
            canvas.drawPath(path, f2479x);
            canvas.translate(sin, cos);
        }
    }

    /* renamed from: d */
    public final void m1638d(Canvas canvas, Paint paint, Path path, C0757j c0757j, RectF rectF) {
        if (!c0757j.m1655d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float mo1604a = c0757j.f2508f.mo1604a(rectF) * this.f2480b.f2471i;
            canvas.drawRoundRect(rectF, mo1604a, mo1604a, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f2493o;
        paint.setColorFilter(this.f2498t);
        int alpha = paint.getAlpha();
        int i = this.f2480b.f2473k;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f2494p;
        paint2.setColorFilter(this.f2499u);
        paint2.setStrokeWidth(this.f2480b.f2472j);
        int alpha2 = paint2.getAlpha();
        int i3 = this.f2480b.f2473k;
        paint2.setAlpha(((i3 + (i3 >>> 7)) * alpha2) >>> 8);
        boolean z2 = this.f2484f;
        Path path = this.f2486h;
        if (z2) {
            float f3 = -(m1642h() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            C0757j c0757j = this.f2480b.f2463a;
            C0431b m1656e = c0757j.m1656e();
            InterfaceC0750c interfaceC0750c = c0757j.f2507e;
            if (!(interfaceC0750c instanceof C0755h)) {
                interfaceC0750c = new C0749b(f3, interfaceC0750c);
            }
            m1656e.f1525e = interfaceC0750c;
            InterfaceC0750c interfaceC0750c2 = c0757j.f2508f;
            if (!(interfaceC0750c2 instanceof C0755h)) {
                interfaceC0750c2 = new C0749b(f3, interfaceC0750c2);
            }
            m1656e.f1526f = interfaceC0750c2;
            InterfaceC0750c interfaceC0750c3 = c0757j.f2510h;
            if (!(interfaceC0750c3 instanceof C0755h)) {
                interfaceC0750c3 = new C0749b(f3, interfaceC0750c3);
            }
            m1656e.f1528h = interfaceC0750c3;
            InterfaceC0750c interfaceC0750c4 = c0757j.f2509g;
            if (!(interfaceC0750c4 instanceof C0755h)) {
                interfaceC0750c4 = new C0749b(f3, interfaceC0750c4);
            }
            m1656e.f1527g = interfaceC0750c4;
            C0757j m1025a = m1656e.m1025a();
            this.f2492n = m1025a;
            float f4 = this.f2480b.f2471i;
            RectF rectF = this.f2489k;
            rectF.set(m1640f());
            float strokeWidth = m1642h() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f2497s.m1657a(m1025a, f4, rectF, null, this.f2487i);
            m1635a(m1640f(), path);
            this.f2484f = false;
        }
        C0753f c0753f = this.f2480b;
        c0753f.getClass();
        if (c0753f.f2476n > 0) {
            int i4 = Build.VERSION.SDK_INT;
            if (!m1644j() && !path.isConvex() && i4 < 29) {
                canvas.save();
                double d3 = 0;
                canvas.translate((int) (Math.sin(Math.toRadians(d3)) * this.f2480b.f2477o), (int) (Math.cos(Math.toRadians(d3)) * this.f2480b.f2477o));
                if (this.f2501w) {
                    RectF rectF2 = this.f2500v;
                    int width = (int) (rectF2.width() - getBounds().width());
                    int height = (int) (rectF2.height() - getBounds().height());
                    if (width < 0 || height < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap createBitmap = Bitmap.createBitmap((this.f2480b.f2476n * 2) + ((int) rectF2.width()) + width, (this.f2480b.f2476n * 2) + ((int) rectF2.height()) + height, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(createBitmap);
                    float f5 = (getBounds().left - this.f2480b.f2476n) - width;
                    float f6 = (getBounds().top - this.f2480b.f2476n) - height;
                    canvas2.translate(-f5, -f6);
                    m1637c(canvas2);
                    canvas.drawBitmap(createBitmap, f5, f6, (Paint) null);
                    createBitmap.recycle();
                    canvas.restore();
                } else {
                    m1637c(canvas);
                    canvas.restore();
                }
            }
        }
        C0753f c0753f2 = this.f2480b;
        Paint.Style style = c0753f2.f2478p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            m1638d(canvas, paint, path, c0753f2.f2463a, m1640f());
        }
        if (m1642h()) {
            mo1639e(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    /* renamed from: e */
    public void mo1639e(Canvas canvas) {
        Paint paint = this.f2494p;
        Path path = this.f2487i;
        C0757j c0757j = this.f2492n;
        RectF rectF = this.f2489k;
        rectF.set(m1640f());
        float strokeWidth = m1642h() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        m1638d(canvas, paint, path, c0757j, rectF);
    }

    /* renamed from: f */
    public final RectF m1640f() {
        RectF rectF = this.f2488j;
        rectF.set(getBounds());
        return rectF;
    }

    /* renamed from: g */
    public final float m1641g() {
        return this.f2480b.f2463a.f2507e.mo1604a(m1640f());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2480b.f2473k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f2480b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f2480b.getClass();
        if (m1644j()) {
            outline.setRoundRect(getBounds(), m1641g() * this.f2480b.f2471i);
            return;
        }
        RectF m1640f = m1640f();
        Path path = this.f2486h;
        m1635a(m1640f, path);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            AbstractC0467b.m1043a(outline, path);
            return;
        }
        if (i >= 29) {
            try {
                AbstractC0466a.m1042a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            AbstractC0466a.m1042a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f2480b.f2469g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f2490l;
        region.set(bounds);
        RectF m1640f = m1640f();
        Path path = this.f2486h;
        m1635a(m1640f, path);
        Region region2 = this.f2491m;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    /* renamed from: h */
    public final boolean m1642h() {
        Paint.Style style = this.f2480b.f2478p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f2494p.getStrokeWidth() > 0.0f;
    }

    /* renamed from: i */
    public final void m1643i(Context context) {
        this.f2480b.f2464b = new C0480a(context);
        m1651q();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f2484f = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        if (!super.isStateful() && ((colorStateList = this.f2480b.f2467e) == null || !colorStateList.isStateful())) {
            this.f2480b.getClass();
            ColorStateList colorStateList3 = this.f2480b.f2466d;
            if ((colorStateList3 == null || !colorStateList3.isStateful()) && ((colorStateList2 = this.f2480b.f2465c) == null || !colorStateList2.isStateful())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public final boolean m1644j() {
        return this.f2480b.f2463a.m1655d(m1640f());
    }

    /* renamed from: k */
    public final void m1645k(float f3) {
        C0753f c0753f = this.f2480b;
        if (c0753f.f2475m != f3) {
            c0753f.f2475m = f3;
            m1651q();
        }
    }

    /* renamed from: l */
    public final void m1646l(ColorStateList colorStateList) {
        C0753f c0753f = this.f2480b;
        if (c0753f.f2465c != colorStateList) {
            c0753f.f2465c = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: m */
    public final void m1647m(float f3) {
        C0753f c0753f = this.f2480b;
        if (c0753f.f2471i != f3) {
            c0753f.f2471i = f3;
            this.f2484f = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f2480b = new C0753f(this.f2480b);
        return this;
    }

    /* renamed from: n */
    public final void m1648n() {
        this.f2495q.m1599a(-12303292);
        this.f2480b.getClass();
        super.invalidateSelf();
    }

    /* renamed from: o */
    public final boolean m1649o(int[] iArr) {
        boolean z2;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f2480b.f2465c == null || color2 == (colorForState2 = this.f2480b.f2465c.getColorForState(iArr, (color2 = (paint2 = this.f2493o).getColor())))) {
            z2 = false;
        } else {
            paint2.setColor(colorForState2);
            z2 = true;
        }
        if (this.f2480b.f2466d == null || color == (colorForState = this.f2480b.f2466d.getColorForState(iArr, (color = (paint = this.f2494p).getColor())))) {
            return z2;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f2484f = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z2 = m1649o(iArr) || m1650p();
        if (z2) {
            invalidateSelf();
        }
        return z2;
    }

    /* renamed from: p */
    public final boolean m1650p() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f2498t;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f2499u;
        C0753f c0753f = this.f2480b;
        ColorStateList colorStateList = c0753f.f2467e;
        PorterDuff.Mode mode = c0753f.f2468f;
        Paint paint = this.f2493o;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int m1636b = m1636b(color);
            porterDuffColorFilter = m1636b != color ? new PorterDuffColorFilter(m1636b, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(m1636b(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.f2498t = porterDuffColorFilter;
        this.f2480b.getClass();
        this.f2499u = null;
        this.f2480b.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f2498t) && Objects.equals(porterDuffColorFilter3, this.f2499u)) ? false : true;
    }

    /* renamed from: q */
    public final void m1651q() {
        C0753f c0753f = this.f2480b;
        float f3 = c0753f.f2475m + 0.0f;
        c0753f.f2476n = (int) Math.ceil(0.75f * f3);
        this.f2480b.f2477o = (int) Math.ceil(f3 * 0.25f);
        m1650p();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C0753f c0753f = this.f2480b;
        if (c0753f.f2473k != i) {
            c0753f.f2473k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2480b.getClass();
        super.invalidateSelf();
    }

    @Override // p075U0.InterfaceC0768u
    public final void setShapeAppearanceModel(C0757j c0757j) {
        this.f2480b.f2463a = c0757j;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f2480b.f2467e = colorStateList;
        m1650p();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        C0753f c0753f = this.f2480b;
        if (c0753f.f2468f != mode) {
            c0753f.f2468f = mode;
            m1650p();
            super.invalidateSelf();
        }
    }

    public C0754g(Context context, AttributeSet attributeSet, int i, int i3) {
        this(C0757j.m1653b(context, attributeSet, i, i3).m1025a());
    }

    public C0754g(C0757j c0757j) {
        this(new C0753f(c0757j));
    }

    public C0754g(C0753f c0753f) {
        C0759l c0759l;
        this.f2481c = new AbstractC0766s[4];
        this.f2482d = new AbstractC0766s[4];
        this.f2483e = new BitSet(8);
        this.f2485g = new Matrix();
        this.f2486h = new Path();
        this.f2487i = new Path();
        this.f2488j = new RectF();
        this.f2489k = new RectF();
        this.f2490l = new Region();
        this.f2491m = new Region();
        Paint paint = new Paint(1);
        this.f2493o = paint;
        Paint paint2 = new Paint(1);
        this.f2494p = paint2;
        this.f2495q = new C0732a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c0759l = AbstractC0758k.f2515a;
        } else {
            c0759l = new C0759l();
        }
        this.f2497s = c0759l;
        this.f2500v = new RectF();
        this.f2501w = true;
        this.f2480b = c0753f;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m1650p();
        m1649o(getState());
        this.f2496r = new C0031a(16, this);
    }
}
