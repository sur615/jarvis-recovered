package p157r;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: r.b */
/* loaded from: classes.dex */
public final class C1971b extends Drawable {

    /* renamed from: a */
    public float f6635a;

    /* renamed from: b */
    public final Paint f6636b;

    /* renamed from: c */
    public final RectF f6637c;

    /* renamed from: d */
    public final Rect f6638d;

    /* renamed from: e */
    public float f6639e;

    /* renamed from: h */
    public ColorStateList f6642h;

    /* renamed from: i */
    public PorterDuffColorFilter f6643i;

    /* renamed from: j */
    public ColorStateList f6644j;

    /* renamed from: f */
    public boolean f6640f = false;

    /* renamed from: g */
    public boolean f6641g = true;

    /* renamed from: k */
    public PorterDuff.Mode f6645k = PorterDuff.Mode.SRC_IN;

    public C1971b(ColorStateList colorStateList, float f3) {
        this.f6635a = f3;
        Paint paint = new Paint(5);
        this.f6636b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f6642h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f6642h.getDefaultColor()));
        this.f6637c = new RectF();
        this.f6638d = new Rect();
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m4199a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: b */
    public final void m4200b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f6637c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f6638d;
        rect2.set(rect);
        if (this.f6640f) {
            rect2.inset((int) Math.ceil(AbstractC1972c.m4201a(this.f6639e, this.f6635a, this.f6641g)), (int) Math.ceil(AbstractC1972c.m4202b(this.f6639e, this.f6635a, this.f6641g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z2;
        Paint paint = this.f6636b;
        if (this.f6643i == null || paint.getColorFilter() != null) {
            z2 = false;
        } else {
            paint.setColorFilter(this.f6643i);
            z2 = true;
        }
        RectF rectF = this.f6637c;
        float f3 = this.f6635a;
        canvas.drawRoundRect(rectF, f3, f3, paint);
        if (z2) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f6638d, this.f6635a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f6644j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f6642h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m4200b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f6642h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f6636b;
        boolean z2 = colorForState != paint.getColor();
        if (z2) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f6644j;
        if (colorStateList2 == null || (mode = this.f6645k) == null) {
            return z2;
        }
        this.f6643i = m4199a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f6636b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f6636b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f6644j = colorStateList;
        this.f6643i = m4199a(colorStateList, this.f6645k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f6645k = mode;
        this.f6643i = m4199a(this.f6644j, mode);
        invalidateSelf();
    }
}
