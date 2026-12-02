package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import p025G0.C0239d;
import p025G0.InterfaceC0236a;
import p028H.AbstractC0265a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p043L1.C0431b;
import p052O0.AbstractC0496k;
import p068S0.AbstractC0726a;
import p070S2.AbstractC0730a;
import p075U0.C0748a;
import p075U0.C0753f;
import p075U0.C0754g;
import p075U0.C0757j;
import p075U0.InterfaceC0768u;
import p090Z0.AbstractC0969a;
import p157r.AbstractC1970a;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class MaterialCardView extends AbstractC1970a implements Checkable, InterfaceC0768u {

    /* renamed from: m */
    public static final int[] f4146m = {R.attr.state_checkable};

    /* renamed from: n */
    public static final int[] f4147n = {R.attr.state_checked};

    /* renamed from: o */
    public static final int[] f4148o = {com.jarvis.assistant.R.attr.state_dragged};

    /* renamed from: i */
    public final C0239d f4149i;

    /* renamed from: j */
    public final boolean f4150j;

    /* renamed from: k */
    public boolean f4151k;

    /* renamed from: l */
    public boolean f4152l;

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, com.jarvis.assistant.R.attr.materialCardViewStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_CardView), attributeSet);
        this.f4151k = false;
        this.f4152l = false;
        this.f4150j = true;
        TypedArray m1120f = AbstractC0496k.m1120f(getContext(), attributeSet, AbstractC2397a.f8085p, com.jarvis.assistant.R.attr.materialCardViewStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_CardView, new int[0]);
        C0239d c0239d = new C0239d(this, attributeSet);
        this.f4149i = c0239d;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        C0754g c0754g = c0239d.f848c;
        c0754g.m1646l(cardBackgroundColor);
        c0239d.f847b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c0239d.m583l();
        MaterialCardView materialCardView = c0239d.f846a;
        ColorStateList m859B = AbstractC0407d.m859B(materialCardView.getContext(), m1120f, 11);
        c0239d.f859n = m859B;
        if (m859B == null) {
            c0239d.f859n = ColorStateList.valueOf(-1);
        }
        c0239d.f853h = m1120f.getDimensionPixelSize(12, 0);
        boolean z2 = m1120f.getBoolean(0, false);
        c0239d.f864s = z2;
        materialCardView.setLongClickable(z2);
        c0239d.f857l = AbstractC0407d.m859B(materialCardView.getContext(), m1120f, 6);
        c0239d.m578g(AbstractC0407d.m861F(materialCardView.getContext(), m1120f, 2));
        c0239d.f851f = m1120f.getDimensionPixelSize(5, 0);
        c0239d.f850e = m1120f.getDimensionPixelSize(4, 0);
        c0239d.f852g = m1120f.getInteger(3, 8388661);
        ColorStateList m859B2 = AbstractC0407d.m859B(materialCardView.getContext(), m1120f, 7);
        c0239d.f856k = m859B2;
        if (m859B2 == null) {
            c0239d.f856k = ColorStateList.valueOf(AbstractC0730a.m1596x(materialCardView, com.jarvis.assistant.R.attr.colorControlHighlight));
        }
        ColorStateList m859B3 = AbstractC0407d.m859B(materialCardView.getContext(), m1120f, 1);
        C0754g c0754g2 = c0239d.f849d;
        c0754g2.m1646l(m859B3 == null ? ColorStateList.valueOf(0) : m859B3);
        int[] iArr = AbstractC0726a.f2409a;
        RippleDrawable rippleDrawable = c0239d.f860o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(c0239d.f856k);
        }
        c0754g.m1645k(materialCardView.getCardElevation());
        float f3 = c0239d.f853h;
        ColorStateList colorStateList = c0239d.f859n;
        c0754g2.f2480b.f2472j = f3;
        c0754g2.invalidateSelf();
        C0753f c0753f = c0754g2.f2480b;
        if (c0753f.f2466d != colorStateList) {
            c0753f.f2466d = colorStateList;
            c0754g2.onStateChange(c0754g2.getState());
        }
        materialCardView.setBackgroundInternal(c0239d.m575d(c0754g));
        Drawable m574c = c0239d.m581j() ? c0239d.m574c() : c0754g2;
        c0239d.f854i = m574c;
        materialCardView.setForeground(c0239d.m575d(m574c));
        m1120f.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f4149i.f848c.getBounds());
        return rectF;
    }

    /* renamed from: b */
    public final void m2586b() {
        C0239d c0239d;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (c0239d = this.f4149i).f860o) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i = bounds.bottom;
        c0239d.f860o.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
        c0239d.f860o.setBounds(bounds.left, bounds.top, bounds.right, i);
    }

    @Override // p157r.AbstractC1970a
    public ColorStateList getCardBackgroundColor() {
        return this.f4149i.f848c.f2480b.f2465c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f4149i.f849d.f2480b.f2465c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f4149i.f855j;
    }

    public int getCheckedIconGravity() {
        return this.f4149i.f852g;
    }

    public int getCheckedIconMargin() {
        return this.f4149i.f850e;
    }

    public int getCheckedIconSize() {
        return this.f4149i.f851f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f4149i.f857l;
    }

    @Override // p157r.AbstractC1970a
    public int getContentPaddingBottom() {
        return this.f4149i.f847b.bottom;
    }

    @Override // p157r.AbstractC1970a
    public int getContentPaddingLeft() {
        return this.f4149i.f847b.left;
    }

    @Override // p157r.AbstractC1970a
    public int getContentPaddingRight() {
        return this.f4149i.f847b.right;
    }

    @Override // p157r.AbstractC1970a
    public int getContentPaddingTop() {
        return this.f4149i.f847b.top;
    }

    public float getProgress() {
        return this.f4149i.f848c.f2480b.f2471i;
    }

    @Override // p157r.AbstractC1970a
    public float getRadius() {
        return this.f4149i.f848c.m1641g();
    }

    public ColorStateList getRippleColor() {
        return this.f4149i.f856k;
    }

    public C0757j getShapeAppearanceModel() {
        return this.f4149i.f858m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f4149i.f859n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f4149i.f859n;
    }

    public int getStrokeWidth() {
        return this.f4149i.f853h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f4151k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0239d c0239d = this.f4149i;
        c0239d.m582k();
        AbstractC0415l.m935F0(this, c0239d.f848c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 3);
        C0239d c0239d = this.f4149i;
        if (c0239d != null && c0239d.f864s) {
            View.mergeDrawableStates(onCreateDrawableState, f4146m);
        }
        if (this.f4151k) {
            View.mergeDrawableStates(onCreateDrawableState, f4147n);
        }
        if (this.f4152l) {
            View.mergeDrawableStates(onCreateDrawableState, f4148o);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f4151k);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        C0239d c0239d = this.f4149i;
        accessibilityNodeInfo.setCheckable(c0239d != null && c0239d.f864s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f4151k);
    }

    @Override // p157r.AbstractC1970a, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        super.onMeasure(i, i3);
        this.f4149i.m576e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f4150j) {
            C0239d c0239d = this.f4149i;
            if (!c0239d.f863r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                c0239d.f863r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // p157r.AbstractC1970a
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f4149i.f848c.m1646l(colorStateList);
    }

    @Override // p157r.AbstractC1970a
    public void setCardElevation(float f3) {
        super.setCardElevation(f3);
        C0239d c0239d = this.f4149i;
        c0239d.f848c.m1645k(c0239d.f846a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        C0754g c0754g = this.f4149i.f849d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c0754g.m1646l(colorStateList);
    }

    public void setCheckable(boolean z2) {
        this.f4149i.f864s = z2;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        if (this.f4151k != z2) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f4149i.m578g(drawable);
    }

    public void setCheckedIconGravity(int i) {
        C0239d c0239d = this.f4149i;
        if (c0239d.f852g != i) {
            c0239d.f852g = i;
            MaterialCardView materialCardView = c0239d.f846a;
            c0239d.m576e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i) {
        this.f4149i.f850e = i;
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.f4149i.f850e = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconResource(int i) {
        this.f4149i.m578g(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.f4149i.f851f = i;
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.f4149i.f851f = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C0239d c0239d = this.f4149i;
        c0239d.f857l = colorStateList;
        Drawable drawable = c0239d.f855j;
        if (drawable != null) {
            AbstractC0265a.m675h(drawable, colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z2) {
        super.setClickable(z2);
        C0239d c0239d = this.f4149i;
        if (c0239d != null) {
            c0239d.m582k();
        }
    }

    public void setDragged(boolean z2) {
        if (this.f4152l != z2) {
            this.f4152l = z2;
            refreshDrawableState();
            m2586b();
            invalidate();
        }
    }

    @Override // p157r.AbstractC1970a
    public void setMaxCardElevation(float f3) {
        super.setMaxCardElevation(f3);
        this.f4149i.m584m();
    }

    public void setOnCheckedChangeListener(InterfaceC0236a interfaceC0236a) {
    }

    @Override // p157r.AbstractC1970a
    public void setPreventCornerOverlap(boolean z2) {
        super.setPreventCornerOverlap(z2);
        C0239d c0239d = this.f4149i;
        c0239d.m584m();
        c0239d.m583l();
    }

    public void setProgress(float f3) {
        C0239d c0239d = this.f4149i;
        c0239d.f848c.m1647m(f3);
        C0754g c0754g = c0239d.f849d;
        if (c0754g != null) {
            c0754g.m1647m(f3);
        }
        C0754g c0754g2 = c0239d.f862q;
        if (c0754g2 != null) {
            c0754g2.m1647m(f3);
        }
    }

    @Override // p157r.AbstractC1970a
    public void setRadius(float f3) {
        super.setRadius(f3);
        C0239d c0239d = this.f4149i;
        C0431b m1656e = c0239d.f858m.m1656e();
        m1656e.f1525e = new C0748a(f3);
        m1656e.f1526f = new C0748a(f3);
        m1656e.f1527g = new C0748a(f3);
        m1656e.f1528h = new C0748a(f3);
        c0239d.m579h(m1656e.m1025a());
        c0239d.f854i.invalidateSelf();
        if (c0239d.m580i() || (c0239d.f846a.getPreventCornerOverlap() && !c0239d.f848c.m1644j())) {
            c0239d.m583l();
        }
        if (c0239d.m580i()) {
            c0239d.m584m();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C0239d c0239d = this.f4149i;
        c0239d.f856k = colorStateList;
        int[] iArr = AbstractC0726a.f2409a;
        RippleDrawable rippleDrawable = c0239d.f860o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        ColorStateList m961c0 = AbstractC0415l.m961c0(getContext(), i);
        C0239d c0239d = this.f4149i;
        c0239d.f856k = m961c0;
        int[] iArr = AbstractC0726a.f2409a;
        RippleDrawable rippleDrawable = c0239d.f860o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(m961c0);
        }
    }

    @Override // p075U0.InterfaceC0768u
    public void setShapeAppearanceModel(C0757j c0757j) {
        setClipToOutline(c0757j.m1655d(getBoundsAsRectF()));
        this.f4149i.m579h(c0757j);
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(int i) {
        C0239d c0239d = this.f4149i;
        if (i != c0239d.f853h) {
            c0239d.f853h = i;
            C0754g c0754g = c0239d.f849d;
            ColorStateList colorStateList = c0239d.f859n;
            c0754g.f2480b.f2472j = i;
            c0754g.invalidateSelf();
            C0753f c0753f = c0754g.f2480b;
            if (c0753f.f2466d != colorStateList) {
                c0753f.f2466d = colorStateList;
                c0754g.onStateChange(c0754g.getState());
            }
        }
        invalidate();
    }

    @Override // p157r.AbstractC1970a
    public void setUseCompatPadding(boolean z2) {
        super.setUseCompatPadding(z2);
        C0239d c0239d = this.f4149i;
        c0239d.m584m();
        c0239d.m583l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        C0239d c0239d = this.f4149i;
        if (c0239d != null && c0239d.f864s && isEnabled()) {
            this.f4151k = !this.f4151k;
            refreshDrawableState();
            m2586b();
            c0239d.m577f(this.f4151k, true);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        C0239d c0239d = this.f4149i;
        if (c0239d.f859n != colorStateList) {
            c0239d.f859n = colorStateList;
            C0754g c0754g = c0239d.f849d;
            c0754g.f2480b.f2472j = c0239d.f853h;
            c0754g.invalidateSelf();
            C0753f c0753f = c0754g.f2480b;
            if (c0753f.f2466d != colorStateList) {
                c0753f.f2466d = colorStateList;
                c0754g.onStateChange(c0754g.getState());
            }
        }
        invalidate();
    }

    @Override // p157r.AbstractC1970a
    public void setCardBackgroundColor(int i) {
        this.f4149i.f848c.m1646l(ColorStateList.valueOf(i));
    }
}
