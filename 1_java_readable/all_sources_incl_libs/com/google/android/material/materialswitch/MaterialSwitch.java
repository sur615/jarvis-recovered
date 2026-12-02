package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import com.jarvis.assistant.R;
import p024G.AbstractC0226a;
import p026G1.C0247h;
import p028H.AbstractC0265a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p052O0.AbstractC0496k;
import p090Z0.AbstractC0969a;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class MaterialSwitch extends SwitchCompat {

    /* renamed from: k0 */
    public static final int[] f4280k0 = {R.attr.state_with_icon};

    /* renamed from: U */
    public Drawable f4281U;

    /* renamed from: V */
    public Drawable f4282V;

    /* renamed from: W */
    public int f4283W;

    /* renamed from: a0 */
    public Drawable f4284a0;

    /* renamed from: b0 */
    public Drawable f4285b0;

    /* renamed from: c0 */
    public ColorStateList f4286c0;

    /* renamed from: d0 */
    public ColorStateList f4287d0;

    /* renamed from: e0 */
    public PorterDuff.Mode f4288e0;

    /* renamed from: f0 */
    public ColorStateList f4289f0;

    /* renamed from: g0 */
    public ColorStateList f4290g0;

    /* renamed from: h0 */
    public PorterDuff.Mode f4291h0;

    /* renamed from: i0 */
    public int[] f4292i0;

    /* renamed from: j0 */
    public int[] f4293j0;

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch), attributeSet, R.attr.materialSwitchStyle);
        this.f4283W = -1;
        Context context2 = getContext();
        this.f4281U = super.getThumbDrawable();
        this.f4286c0 = super.getThumbTintList();
        super.setThumbTintList(null);
        this.f4284a0 = super.getTrackDrawable();
        this.f4289f0 = super.getTrackTintList();
        super.setTrackTintList(null);
        int[] iArr = AbstractC2397a.f8089t;
        AbstractC0496k.m1115a(context2, attributeSet, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch);
        AbstractC0496k.m1116b(context2, attributeSet, iArr, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.materialSwitchStyle, R.style.Widget_Material3_CompoundButton_MaterialSwitch);
        C0247h c0247h = new C0247h(context2, obtainStyledAttributes);
        this.f4282V = c0247h.m601l(0);
        this.f4283W = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        this.f4287d0 = c0247h.m600k(2);
        int i = obtainStyledAttributes.getInt(3, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f4288e0 = AbstractC0496k.m1121g(i, mode);
        this.f4285b0 = c0247h.m601l(4);
        this.f4290g0 = c0247h.m600k(5);
        this.f4291h0 = AbstractC0496k.m1121g(obtainStyledAttributes.getInt(6, -1), mode);
        c0247h.m610w();
        setEnforceSwitchWidth(false);
        m2627e();
        m2628f();
    }

    /* renamed from: g */
    public static void m2626g(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f3) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        AbstractC0265a.m674g(drawable, AbstractC0226a.m542b(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f3));
    }

    /* renamed from: e */
    public final void m2627e() {
        this.f4281U = AbstractC0407d.m889s(this.f4281U, this.f4286c0, getThumbTintMode());
        this.f4282V = AbstractC0407d.m889s(this.f4282V, this.f4287d0, this.f4288e0);
        m2629h();
        Drawable drawable = this.f4281U;
        Drawable drawable2 = this.f4282V;
        int i = this.f4283W;
        super.setThumbDrawable(AbstractC0407d.m879l(drawable, drawable2, i, i));
        refreshDrawableState();
    }

    /* renamed from: f */
    public final void m2628f() {
        this.f4284a0 = AbstractC0407d.m889s(this.f4284a0, this.f4289f0, getTrackTintMode());
        this.f4285b0 = AbstractC0407d.m889s(this.f4285b0, this.f4290g0, this.f4291h0);
        m2629h();
        Drawable drawable = this.f4284a0;
        if (drawable != null && this.f4285b0 != null) {
            drawable = new LayerDrawable(new Drawable[]{this.f4284a0, this.f4285b0});
        } else if (drawable == null) {
            drawable = this.f4285b0;
        }
        if (drawable != null) {
            setSwitchMinWidth(drawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getThumbDrawable() {
        return this.f4281U;
    }

    public Drawable getThumbIconDrawable() {
        return this.f4282V;
    }

    public int getThumbIconSize() {
        return this.f4283W;
    }

    public ColorStateList getThumbIconTintList() {
        return this.f4287d0;
    }

    public PorterDuff.Mode getThumbIconTintMode() {
        return this.f4288e0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getThumbTintList() {
        return this.f4286c0;
    }

    public Drawable getTrackDecorationDrawable() {
        return this.f4285b0;
    }

    public ColorStateList getTrackDecorationTintList() {
        return this.f4290g0;
    }

    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.f4291h0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getTrackDrawable() {
        return this.f4284a0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getTrackTintList() {
        return this.f4289f0;
    }

    /* renamed from: h */
    public final void m2629h() {
        if (this.f4286c0 == null && this.f4287d0 == null && this.f4289f0 == null && this.f4290g0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.f4286c0;
        if (colorStateList != null) {
            m2626g(this.f4281U, colorStateList, this.f4292i0, this.f4293j0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.f4287d0;
        if (colorStateList2 != null) {
            m2626g(this.f4282V, colorStateList2, this.f4292i0, this.f4293j0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.f4289f0;
        if (colorStateList3 != null) {
            m2626g(this.f4284a0, colorStateList3, this.f4292i0, this.f4293j0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.f4290g0;
        if (colorStateList4 != null) {
            m2626g(this.f4285b0, colorStateList4, this.f4292i0, this.f4293j0, thumbPosition);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        m2629h();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.f4282V != null) {
            View.mergeDrawableStates(onCreateDrawableState, f4280k0);
        }
        int[] iArr = new int[onCreateDrawableState.length];
        int i3 = 0;
        for (int i4 : onCreateDrawableState) {
            if (i4 != 16842912) {
                iArr[i3] = i4;
                i3++;
            }
        }
        this.f4292i0 = iArr;
        this.f4293j0 = AbstractC0407d.m897z(onCreateDrawableState);
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(Drawable drawable) {
        this.f4281U = drawable;
        m2627e();
    }

    public void setThumbIconDrawable(Drawable drawable) {
        this.f4282V = drawable;
        m2627e();
    }

    public void setThumbIconResource(int i) {
        setThumbIconDrawable(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setThumbIconSize(int i) {
        if (this.f4283W != i) {
            this.f4283W = i;
            m2627e();
        }
    }

    public void setThumbIconTintList(ColorStateList colorStateList) {
        this.f4287d0 = colorStateList;
        m2627e();
    }

    public void setThumbIconTintMode(PorterDuff.Mode mode) {
        this.f4288e0 = mode;
        m2627e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(ColorStateList colorStateList) {
        this.f4286c0 = colorStateList;
        m2627e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        m2627e();
    }

    public void setTrackDecorationDrawable(Drawable drawable) {
        this.f4285b0 = drawable;
        m2628f();
    }

    public void setTrackDecorationResource(int i) {
        setTrackDecorationDrawable(AbstractC0415l.m962d0(getContext(), i));
    }

    public void setTrackDecorationTintList(ColorStateList colorStateList) {
        this.f4290g0 = colorStateList;
        m2628f();
    }

    public void setTrackDecorationTintMode(PorterDuff.Mode mode) {
        this.f4291h0 = mode;
        m2628f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(Drawable drawable) {
        this.f4284a0 = drawable;
        m2628f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(ColorStateList colorStateList) {
        this.f4289f0 = colorStateList;
        m2628f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        m2628f();
    }
}
