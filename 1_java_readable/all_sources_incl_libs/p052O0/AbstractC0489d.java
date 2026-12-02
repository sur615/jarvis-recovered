package p052O0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import p141n.AbstractC1865w0;
import p188z0.AbstractC2397a;

/* renamed from: O0.d */
/* loaded from: classes.dex */
public abstract class AbstractC0489d extends AbstractC1865w0 {

    /* renamed from: q */
    public Drawable f1843q;

    /* renamed from: r */
    public final Rect f1844r;

    /* renamed from: s */
    public final Rect f1845s;

    /* renamed from: t */
    public int f1846t;

    /* renamed from: u */
    public final boolean f1847u;

    /* renamed from: v */
    public boolean f1848v;

    public AbstractC0489d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1844r = new Rect();
        this.f1845s = new Rect();
        this.f1846t = 119;
        this.f1847u = true;
        this.f1848v = false;
        int[] iArr = AbstractC2397a.f8078i;
        AbstractC0496k.m1115a(context, attributeSet, 0, 0);
        AbstractC0496k.m1116b(context, attributeSet, iArr, 0, 0, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        this.f1846t = obtainStyledAttributes.getInt(1, this.f1846t);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f1847u = obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f1843q;
        if (drawable != null) {
            if (this.f1848v) {
                this.f1848v = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z2 = this.f1847u;
                Rect rect = this.f1844r;
                if (z2) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i = this.f1846t;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f1845s;
                Gravity.apply(i, intrinsicWidth, intrinsicHeight, rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void drawableHotspotChanged(float f3, float f4) {
        super.drawableHotspotChanged(f3, f4);
        Drawable drawable = this.f1843q;
        if (drawable != null) {
            drawable.setHotspot(f3, f4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1843q;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f1843q.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f1843q;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f1846t;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1843q;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // p141n.AbstractC1865w0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        super.onLayout(z2, i, i3, i4, i5);
        this.f1848v = z2 | this.f1848v;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i3, int i4, int i5) {
        super.onSizeChanged(i, i3, i4, i5);
        this.f1848v = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f1843q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f1843q);
            }
            this.f1843q = drawable;
            this.f1848v = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f1846t == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i) {
        if (this.f1846t != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f1846t = i;
            if (i == 119 && this.f1843q != null) {
                this.f1843q.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1843q;
    }
}
