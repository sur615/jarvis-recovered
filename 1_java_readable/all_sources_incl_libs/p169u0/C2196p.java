package p169u0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.room.RoomSQLiteQuery;
import com.sun.jna.win32.DLLCallback;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p020F.AbstractC0199b;
import p020F.AbstractC0200c;
import p028H.AbstractC0265a;
import p028H.AbstractC0266b;
import p040K2.AbstractC0407d;
import p161s.C2012b;

/* renamed from: u0.p */
/* loaded from: classes.dex */
public final class C2196p extends AbstractC2187g {

    /* renamed from: k */
    public static final PorterDuff.Mode f7230k = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public C2194n f7231c;

    /* renamed from: d */
    public PorterDuffColorFilter f7232d;

    /* renamed from: e */
    public ColorFilter f7233e;

    /* renamed from: f */
    public boolean f7234f;

    /* renamed from: g */
    public boolean f7235g;

    /* renamed from: h */
    public final float[] f7236h;

    /* renamed from: i */
    public final Matrix f7237i;

    /* renamed from: j */
    public final Rect f7238j;

    public C2196p() {
        this.f7235g = true;
        this.f7236h = new float[9];
        this.f7237i = new Matrix();
        this.f7238j = new Rect();
        C2194n c2194n = new C2194n();
        c2194n.f7219c = null;
        c2194n.f7220d = f7230k;
        c2194n.f7218b = new C2193m();
        this.f7231c = c2194n;
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m4575a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f7175b;
        if (drawable == null) {
            return false;
        }
        AbstractC0265a.m669b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f7238j;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f7233e;
        if (colorFilter == null) {
            colorFilter = this.f7232d;
        }
        Matrix matrix = this.f7237i;
        canvas.getMatrix(matrix);
        float[] fArr = this.f7236h;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && AbstractC0266b.m677a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        C2194n c2194n = this.f7231c;
        Bitmap bitmap = c2194n.f7222f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != c2194n.f7222f.getHeight()) {
            c2194n.f7222f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            c2194n.f7227k = true;
        }
        if (this.f7235g) {
            C2194n c2194n2 = this.f7231c;
            if (c2194n2.f7227k || c2194n2.f7223g != c2194n2.f7219c || c2194n2.f7224h != c2194n2.f7220d || c2194n2.f7226j != c2194n2.f7221e || c2194n2.f7225i != c2194n2.f7218b.getRootAlpha()) {
                C2194n c2194n3 = this.f7231c;
                c2194n3.f7222f.eraseColor(0);
                Canvas canvas2 = new Canvas(c2194n3.f7222f);
                C2193m c2193m = c2194n3.f7218b;
                c2193m.m4574a(c2193m.f7208g, C2193m.f7201p, canvas2, min, min2);
                C2194n c2194n4 = this.f7231c;
                c2194n4.f7223g = c2194n4.f7219c;
                c2194n4.f7224h = c2194n4.f7220d;
                c2194n4.f7225i = c2194n4.f7218b.getRootAlpha();
                c2194n4.f7226j = c2194n4.f7221e;
                c2194n4.f7227k = false;
            }
        } else {
            C2194n c2194n5 = this.f7231c;
            c2194n5.f7222f.eraseColor(0);
            Canvas canvas3 = new Canvas(c2194n5.f7222f);
            C2193m c2193m2 = c2194n5.f7218b;
            c2193m2.m4574a(c2193m2.f7208g, C2193m.f7201p, canvas3, min, min2);
        }
        C2194n c2194n6 = this.f7231c;
        if (c2194n6.f7218b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (c2194n6.f7228l == null) {
                Paint paint2 = new Paint();
                c2194n6.f7228l = paint2;
                paint2.setFilterBitmap(true);
            }
            c2194n6.f7228l.setAlpha(c2194n6.f7218b.getRootAlpha());
            c2194n6.f7228l.setColorFilter(colorFilter);
            paint = c2194n6.f7228l;
        }
        canvas.drawBitmap(c2194n6.f7222f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.getAlpha() : this.f7231c.f7218b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f7231c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f7175b;
        return drawable != null ? AbstractC0265a.m670c(drawable) : this.f7233e;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f7175b != null) {
            return new C2195o(this.f7175b.getConstantState());
        }
        this.f7231c.f7217a = getChangingConfigurations();
        return this.f7231c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f7231c.f7218b.f7210i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f7231c.f7218b.f7209h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.isAutoMirrored() : this.f7231c.f7221e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            C2194n c2194n = this.f7231c;
            if (c2194n != null) {
                C2193m c2193m = c2194n.f7218b;
                if (c2193m.f7215n == null) {
                    c2193m.f7215n = Boolean.valueOf(c2193m.f7208g.mo4571a());
                }
                if (c2193m.f7215n.booleanValue() || ((colorStateList = this.f7231c.f7219c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f7234f && super.mutate() == this) {
            C2194n c2194n = this.f7231c;
            C2194n c2194n2 = new C2194n();
            c2194n2.f7219c = null;
            c2194n2.f7220d = f7230k;
            if (c2194n != null) {
                c2194n2.f7217a = c2194n.f7217a;
                C2193m c2193m = new C2193m(c2194n.f7218b);
                c2194n2.f7218b = c2193m;
                if (c2194n.f7218b.f7206e != null) {
                    c2193m.f7206e = new Paint(c2194n.f7218b.f7206e);
                }
                if (c2194n.f7218b.f7205d != null) {
                    c2194n2.f7218b.f7205d = new Paint(c2194n.f7218b.f7205d);
                }
                c2194n2.f7219c = c2194n.f7219c;
                c2194n2.f7220d = c2194n.f7220d;
                c2194n2.f7221e = c2194n.f7221e;
            }
            this.f7231c = c2194n2;
            this.f7234f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z2;
        PorterDuff.Mode mode;
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C2194n c2194n = this.f7231c;
        ColorStateList colorStateList = c2194n.f7219c;
        if (colorStateList == null || (mode = c2194n.f7220d) == null) {
            z2 = false;
        } else {
            this.f7232d = m4575a(colorStateList, mode);
            invalidateSelf();
            z2 = true;
        }
        C2193m c2193m = c2194n.f7218b;
        if (c2193m.f7215n == null) {
            c2193m.f7215n = Boolean.valueOf(c2193m.f7208g.mo4571a());
        }
        if (c2193m.f7215n.booleanValue()) {
            boolean mo4572b = c2194n.f7218b.f7208g.mo4572b(iArr);
            c2194n.f7227k |= mo4572b;
            if (mo4572b) {
                invalidateSelf();
                return true;
            }
        }
        return z2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f7231c.f7218b.getRootAlpha() != i) {
            this.f7231c.f7218b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.setAutoMirrored(z2);
        } else {
            this.f7231c.f7221e = z2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f7233e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            AbstractC0407d.m884n0(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            AbstractC0265a.m675h(drawable, colorStateList);
            return;
        }
        C2194n c2194n = this.f7231c;
        if (c2194n.f7219c != colorStateList) {
            c2194n.f7219c = colorStateList;
            this.f7232d = m4575a(colorStateList, c2194n.f7220d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            AbstractC0265a.m676i(drawable, mode);
            return;
        }
        C2194n c2194n = this.f7231c;
        if (c2194n.f7220d != mode) {
            c2194n.f7220d = mode;
            this.f7232d = m4575a(c2194n.f7219c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f7175b;
        return drawable != null ? drawable.setVisible(z2, z3) : super.setVisible(z2, z3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C2193m c2193m;
        int i;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        Paint.Join join;
        Paint.Cap cap;
        Paint.Join join2;
        Drawable drawable = this.f7175b;
        if (drawable != null) {
            AbstractC0265a.m671d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C2194n c2194n = this.f7231c;
        c2194n.f7218b = new C2193m();
        TypedArray m500f = AbstractC0199b.m500f(resources, theme, attributeSet, AbstractC2181a.f7157a);
        C2194n c2194n2 = this.f7231c;
        C2193m c2193m2 = c2194n2.f7218b;
        int i5 = !AbstractC0199b.m497c(xmlPullParser, "tintMode") ? -1 : m500f.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (i5 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i5 != 5) {
            if (i5 != 9) {
                switch (i5) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case DLLCallback.DLL_FPTRS /* 16 */:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c2194n2.f7220d = mode;
        int i7 = 1;
        ColorStateList colorStateList = null;
        boolean z4 = false;
        if (AbstractC0199b.m497c(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            m500f.getValue(1, typedValue);
            int i8 = typedValue.type;
            if (i8 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i8 >= 28 && i8 <= 31) {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = m500f.getResources();
                int resourceId = m500f.getResourceId(1, 0);
                ThreadLocal threadLocal = AbstractC0200c.f724a;
                try {
                    colorStateList = AbstractC0200c.m508a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            c2194n2.f7219c = colorStateList2;
        }
        boolean z5 = c2194n2.f7221e;
        if (AbstractC0199b.m497c(xmlPullParser, "autoMirrored")) {
            z5 = m500f.getBoolean(5, z5);
        }
        c2194n2.f7221e = z5;
        float f3 = c2193m2.f7211j;
        if (AbstractC0199b.m497c(xmlPullParser, "viewportWidth")) {
            f3 = m500f.getFloat(7, f3);
        }
        c2193m2.f7211j = f3;
        float f4 = c2193m2.f7212k;
        if (AbstractC0199b.m497c(xmlPullParser, "viewportHeight")) {
            f4 = m500f.getFloat(8, f4);
        }
        c2193m2.f7212k = f4;
        if (c2193m2.f7211j <= 0.0f) {
            throw new XmlPullParserException(m500f.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f4 > 0.0f) {
            c2193m2.f7209h = m500f.getDimension(3, c2193m2.f7209h);
            float dimension = m500f.getDimension(2, c2193m2.f7210i);
            c2193m2.f7210i = dimension;
            if (c2193m2.f7209h <= 0.0f) {
                throw new XmlPullParserException(m500f.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = c2193m2.getAlpha();
                if (AbstractC0199b.m497c(xmlPullParser, "alpha")) {
                    alpha = m500f.getFloat(4, alpha);
                }
                c2193m2.setAlpha(alpha);
                String string = m500f.getString(0);
                if (string != null) {
                    c2193m2.f7214m = string;
                    c2193m2.f7216o.put(string, c2193m2);
                }
                m500f.recycle();
                c2194n.f7217a = getChangingConfigurations();
                c2194n.f7227k = true;
                C2194n c2194n3 = this.f7231c;
                C2193m c2193m3 = c2194n3.f7218b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(c2193m3.f7208g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z6 = true;
                while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != i6)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        C2190j c2190j = (C2190j) arrayDeque.peek();
                        boolean equals = "path".equals(name);
                        i = depth;
                        C2012b c2012b = c2193m3.f7216o;
                        if (equals) {
                            C2189i c2189i = new C2189i();
                            c2189i.f7177e = 0.0f;
                            c2189i.f7179g = 1.0f;
                            c2189i.f7180h = 1.0f;
                            c2189i.f7181i = 0.0f;
                            c2189i.f7182j = 1.0f;
                            c2189i.f7183k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            c2189i.f7184l = cap2;
                            Paint.Join join3 = Paint.Join.MITER;
                            c2189i.f7185m = join3;
                            c2193m = c2193m3;
                            c2189i.f7186n = 4.0f;
                            TypedArray m500f2 = AbstractC0199b.m500f(resources, theme, attributeSet, AbstractC2181a.f7159c);
                            if (AbstractC0199b.m497c(xmlPullParser, "pathData")) {
                                String string2 = m500f2.getString(0);
                                if (string2 != null) {
                                    c2189i.f7199b = string2;
                                }
                                String string3 = m500f2.getString(2);
                                if (string3 != null) {
                                    c2189i.f7198a = AbstractC0407d.m888r(string3);
                                }
                                c2189i.f7178f = AbstractC0199b.m496b(m500f2, xmlPullParser, theme, "fillColor", 1);
                                float f5 = c2189i.f7180h;
                                if (AbstractC0199b.m497c(xmlPullParser, "fillAlpha")) {
                                    f5 = m500f2.getFloat(12, f5);
                                }
                                c2189i.f7180h = f5;
                                int i9 = !AbstractC0199b.m497c(xmlPullParser, "strokeLineCap") ? -1 : m500f2.getInt(8, -1);
                                Paint.Cap cap3 = c2189i.f7184l;
                                if (i9 != 0) {
                                    join = join3;
                                    if (i9 != 1) {
                                        cap = i9 != 2 ? cap3 : Paint.Cap.SQUARE;
                                    } else {
                                        cap = Paint.Cap.ROUND;
                                    }
                                } else {
                                    join = join3;
                                    cap = cap2;
                                }
                                c2189i.f7184l = cap;
                                int i10 = !AbstractC0199b.m497c(xmlPullParser, "strokeLineJoin") ? -1 : m500f2.getInt(9, -1);
                                Paint.Join join4 = c2189i.f7185m;
                                if (i10 == 0) {
                                    join2 = join;
                                } else if (i10 != 1) {
                                    join2 = i10 != 2 ? join4 : Paint.Join.BEVEL;
                                } else {
                                    join2 = Paint.Join.ROUND;
                                }
                                c2189i.f7185m = join2;
                                float f6 = c2189i.f7186n;
                                if (AbstractC0199b.m497c(xmlPullParser, "strokeMiterLimit")) {
                                    f6 = m500f2.getFloat(10, f6);
                                }
                                c2189i.f7186n = f6;
                                c2189i.f7176d = AbstractC0199b.m496b(m500f2, xmlPullParser, theme, "strokeColor", 3);
                                float f7 = c2189i.f7179g;
                                if (AbstractC0199b.m497c(xmlPullParser, "strokeAlpha")) {
                                    f7 = m500f2.getFloat(11, f7);
                                }
                                c2189i.f7179g = f7;
                                float f8 = c2189i.f7177e;
                                if (AbstractC0199b.m497c(xmlPullParser, "strokeWidth")) {
                                    f8 = m500f2.getFloat(4, f8);
                                }
                                c2189i.f7177e = f8;
                                float f9 = c2189i.f7182j;
                                if (AbstractC0199b.m497c(xmlPullParser, "trimPathEnd")) {
                                    f9 = m500f2.getFloat(6, f9);
                                }
                                c2189i.f7182j = f9;
                                float f10 = c2189i.f7183k;
                                if (AbstractC0199b.m497c(xmlPullParser, "trimPathOffset")) {
                                    f10 = m500f2.getFloat(7, f10);
                                }
                                c2189i.f7183k = f10;
                                float f11 = c2189i.f7181i;
                                if (AbstractC0199b.m497c(xmlPullParser, "trimPathStart")) {
                                    f11 = m500f2.getFloat(5, f11);
                                }
                                c2189i.f7181i = f11;
                                int i11 = c2189i.f7200c;
                                if (AbstractC0199b.m497c(xmlPullParser, "fillType")) {
                                    i11 = m500f2.getInt(13, i11);
                                }
                                c2189i.f7200c = i11;
                            }
                            m500f2.recycle();
                            c2190j.f7188b.add(c2189i);
                            if (c2189i.getPathName() != null) {
                                c2012b.put(c2189i.getPathName(), c2189i);
                            }
                            c2194n3.f7217a = c2194n3.f7217a;
                            z3 = false;
                            i3 = 1;
                            z6 = false;
                        } else {
                            c2193m = c2193m3;
                            if ("clip-path".equals(name)) {
                                C2188h c2188h = new C2188h();
                                if (AbstractC0199b.m497c(xmlPullParser, "pathData")) {
                                    TypedArray m500f3 = AbstractC0199b.m500f(resources, theme, attributeSet, AbstractC2181a.f7160d);
                                    String string4 = m500f3.getString(0);
                                    if (string4 != null) {
                                        c2188h.f7199b = string4;
                                    }
                                    String string5 = m500f3.getString(1);
                                    if (string5 != null) {
                                        c2188h.f7198a = AbstractC0407d.m888r(string5);
                                    }
                                    c2188h.f7200c = !AbstractC0199b.m497c(xmlPullParser, "fillType") ? 0 : m500f3.getInt(2, 0);
                                    m500f3.recycle();
                                }
                                c2190j.f7188b.add(c2188h);
                                if (c2188h.getPathName() != null) {
                                    c2012b.put(c2188h.getPathName(), c2188h);
                                }
                                c2194n3.f7217a = c2194n3.f7217a;
                            } else if ("group".equals(name)) {
                                C2190j c2190j2 = new C2190j();
                                TypedArray m500f4 = AbstractC0199b.m500f(resources, theme, attributeSet, AbstractC2181a.f7158b);
                                float f12 = c2190j2.f7189c;
                                if (AbstractC0199b.m497c(xmlPullParser, "rotation")) {
                                    f12 = m500f4.getFloat(5, f12);
                                }
                                c2190j2.f7189c = f12;
                                i3 = 1;
                                c2190j2.f7190d = m500f4.getFloat(1, c2190j2.f7190d);
                                c2190j2.f7191e = m500f4.getFloat(2, c2190j2.f7191e);
                                float f13 = c2190j2.f7192f;
                                if (AbstractC0199b.m497c(xmlPullParser, "scaleX")) {
                                    f13 = m500f4.getFloat(3, f13);
                                }
                                c2190j2.f7192f = f13;
                                float f14 = c2190j2.f7193g;
                                if (AbstractC0199b.m497c(xmlPullParser, "scaleY")) {
                                    f14 = m500f4.getFloat(4, f14);
                                }
                                c2190j2.f7193g = f14;
                                float f15 = c2190j2.f7194h;
                                if (AbstractC0199b.m497c(xmlPullParser, "translateX")) {
                                    f15 = m500f4.getFloat(6, f15);
                                }
                                c2190j2.f7194h = f15;
                                float f16 = c2190j2.f7195i;
                                if (AbstractC0199b.m497c(xmlPullParser, "translateY")) {
                                    f16 = m500f4.getFloat(7, f16);
                                }
                                c2190j2.f7195i = f16;
                                z3 = false;
                                String string6 = m500f4.getString(0);
                                if (string6 != null) {
                                    c2190j2.f7197k = string6;
                                }
                                c2190j2.m4573c();
                                m500f4.recycle();
                                c2190j.f7188b.add(c2190j2);
                                arrayDeque.push(c2190j2);
                                if (c2190j2.getGroupName() != null) {
                                    c2012b.put(c2190j2.getGroupName(), c2190j2);
                                }
                                c2194n3.f7217a = c2194n3.f7217a;
                            }
                            z3 = false;
                            i3 = 1;
                        }
                        z2 = z3;
                        i4 = 3;
                    } else {
                        c2193m = c2193m3;
                        i = depth;
                        i3 = i7;
                        z2 = z4;
                        i4 = 3;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i6 = i4;
                    z4 = z2;
                    i7 = i3;
                    depth = i;
                    c2193m3 = c2193m;
                }
                if (!z6) {
                    this.f7232d = m4575a(c2194n.f7219c, c2194n.f7220d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(m500f.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(m500f.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public C2196p(C2194n c2194n) {
        this.f7235g = true;
        this.f7236h = new float[9];
        this.f7237i = new Matrix();
        this.f7238j = new Rect();
        this.f7231c = c2194n;
        this.f7232d = m4575a(c2194n.f7219c, c2194n.f7220d);
    }
}
