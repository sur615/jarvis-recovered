package p157r;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import p019E2.C0197c;
import p127j0.C1501d;
import p153q.AbstractC1952a;

/* renamed from: r.a */
/* loaded from: classes.dex */
public abstract class AbstractC1970a extends FrameLayout {

    /* renamed from: g */
    public static final int[] f6628g = {R.attr.colorBackground};

    /* renamed from: h */
    public static final C1501d f6629h = new C1501d(12);

    /* renamed from: b */
    public boolean f6630b;

    /* renamed from: c */
    public boolean f6631c;

    /* renamed from: d */
    public final Rect f6632d;

    /* renamed from: e */
    public final Rect f6633e;

    /* renamed from: f */
    public final C0197c f6634f;

    public AbstractC1970a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.jarvis.assistant.R.attr.materialCardViewStyle);
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f6632d = rect;
        this.f6633e = new Rect();
        C0197c c0197c = new C0197c(21, this);
        this.f6634f = c0197c;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1952a.f6621a, com.jarvis.assistant.R.attr.materialCardViewStyle, com.jarvis.assistant.R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f6628g);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            valueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.jarvis.assistant.R.color.cardview_light_background) : getResources().getColor(com.jarvis.assistant.R.color.cardview_dark_background));
        }
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.f6630b = obtainStyledAttributes.getBoolean(7, false);
        this.f6631c = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        C1501d c1501d = f6629h;
        C1971b c1971b = new C1971b(valueOf, dimension);
        c0197c.f709c = c1971b;
        setBackgroundDrawable(c1971b);
        setClipToOutline(true);
        setElevation(dimension2);
        c1501d.m3470f(c0197c, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((C1971b) ((Drawable) this.f6634f.f709c)).f6642h;
    }

    public float getCardElevation() {
        return ((AbstractC1970a) this.f6634f.f710d).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f6632d.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f6632d.left;
    }

    public int getContentPaddingRight() {
        return this.f6632d.right;
    }

    public int getContentPaddingTop() {
        return this.f6632d.top;
    }

    public float getMaxCardElevation() {
        return ((C1971b) ((Drawable) this.f6634f.f709c)).f6639e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f6631c;
    }

    public float getRadius() {
        return ((C1971b) ((Drawable) this.f6634f.f709c)).f6635a;
    }

    public boolean getUseCompatPadding() {
        return this.f6630b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i3) {
        super.onMeasure(i, i3);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList valueOf = ColorStateList.valueOf(i);
        C1971b c1971b = (C1971b) ((Drawable) this.f6634f.f709c);
        if (valueOf == null) {
            c1971b.getClass();
            valueOf = ColorStateList.valueOf(0);
        }
        c1971b.f6642h = valueOf;
        c1971b.f6636b.setColor(valueOf.getColorForState(c1971b.getState(), c1971b.f6642h.getDefaultColor()));
        c1971b.invalidateSelf();
    }

    public void setCardElevation(float f3) {
        ((AbstractC1970a) this.f6634f.f710d).setElevation(f3);
    }

    public void setMaxCardElevation(float f3) {
        f6629h.m3470f(this.f6634f, f3);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i3, int i4, int i5) {
    }

    public void setPreventCornerOverlap(boolean z2) {
        if (z2 != this.f6631c) {
            this.f6631c = z2;
            C1501d c1501d = f6629h;
            C0197c c0197c = this.f6634f;
            c1501d.m3470f(c0197c, ((C1971b) ((Drawable) c0197c.f709c)).f6639e);
        }
    }

    public void setRadius(float f3) {
        C1971b c1971b = (C1971b) ((Drawable) this.f6634f.f709c);
        if (f3 == c1971b.f6635a) {
            return;
        }
        c1971b.f6635a = f3;
        c1971b.m4200b(null);
        c1971b.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z2) {
        if (this.f6630b != z2) {
            this.f6630b = z2;
            C1501d c1501d = f6629h;
            C0197c c0197c = this.f6634f;
            c1501d.m3470f(c0197c, ((C1971b) ((Drawable) c0197c.f709c)).f6639e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        C1971b c1971b = (C1971b) ((Drawable) this.f6634f.f709c);
        if (colorStateList == null) {
            c1971b.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        c1971b.f6642h = colorStateList;
        c1971b.f6636b.setColor(colorStateList.getColorForState(c1971b.getState(), c1971b.f6642h.getDefaultColor()));
        c1971b.invalidateSelf();
    }
}
