package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p004B.C0031a;
import p021F0.C0217b;
import p021F0.C0218c;
import p021F0.InterfaceC0216a;
import p028H.AbstractC0265a;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p043L1.C0431b;
import p052O0.AbstractC0496k;
import p055P.AbstractC0521P;
import p068S0.AbstractC0726a;
import p075U0.C0748a;
import p075U0.C0757j;
import p075U0.InterfaceC0768u;
import p090Z0.AbstractC0969a;
import p141n.C1850p;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class MaterialButton extends C1850p implements Checkable, InterfaceC0768u {

    /* renamed from: s */
    public static final int[] f4119s = {R.attr.state_checkable};

    /* renamed from: t */
    public static final int[] f4120t = {R.attr.state_checked};

    /* renamed from: e */
    public final C0218c f4121e;

    /* renamed from: f */
    public final LinkedHashSet f4122f;

    /* renamed from: g */
    public InterfaceC0216a f4123g;

    /* renamed from: h */
    public PorterDuff.Mode f4124h;

    /* renamed from: i */
    public ColorStateList f4125i;

    /* renamed from: j */
    public Drawable f4126j;

    /* renamed from: k */
    public String f4127k;

    /* renamed from: l */
    public int f4128l;

    /* renamed from: m */
    public int f4129m;

    /* renamed from: n */
    public int f4130n;

    /* renamed from: o */
    public int f4131o;

    /* renamed from: p */
    public boolean f4132p;

    /* renamed from: q */
    public boolean f4133q;

    /* renamed from: r */
    public int f4134r;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, com.jarvis.assistant.R.attr.materialButtonStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Button), attributeSet, com.jarvis.assistant.R.attr.materialButtonStyle);
        this.f4122f = new LinkedHashSet();
        this.f4132p = false;
        this.f4133q = false;
        Context context2 = getContext();
        TypedArray m1120f = AbstractC0496k.m1120f(context2, attributeSet, AbstractC2397a.f8081l, com.jarvis.assistant.R.attr.materialButtonStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f4131o = m1120f.getDimensionPixelSize(12, 0);
        int i = m1120f.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f4124h = AbstractC0496k.m1121g(i, mode);
        this.f4125i = AbstractC0407d.m859B(getContext(), m1120f, 14);
        this.f4126j = AbstractC0407d.m861F(getContext(), m1120f, 10);
        this.f4134r = m1120f.getInteger(11, 1);
        this.f4128l = m1120f.getDimensionPixelSize(13, 0);
        C0218c c0218c = new C0218c(this, C0757j.m1653b(context2, attributeSet, com.jarvis.assistant.R.attr.materialButtonStyle, com.jarvis.assistant.R.style.Widget_MaterialComponents_Button).m1025a());
        this.f4121e = c0218c;
        c0218c.f768c = m1120f.getDimensionPixelOffset(1, 0);
        c0218c.f769d = m1120f.getDimensionPixelOffset(2, 0);
        c0218c.f770e = m1120f.getDimensionPixelOffset(3, 0);
        c0218c.f771f = m1120f.getDimensionPixelOffset(4, 0);
        if (m1120f.hasValue(8)) {
            int dimensionPixelSize = m1120f.getDimensionPixelSize(8, -1);
            c0218c.f772g = dimensionPixelSize;
            float f3 = dimensionPixelSize;
            C0431b m1656e = c0218c.f767b.m1656e();
            m1656e.f1525e = new C0748a(f3);
            m1656e.f1526f = new C0748a(f3);
            m1656e.f1527g = new C0748a(f3);
            m1656e.f1528h = new C0748a(f3);
            c0218c.m526c(m1656e.m1025a());
            c0218c.f781p = true;
        }
        c0218c.f773h = m1120f.getDimensionPixelSize(20, 0);
        c0218c.f774i = AbstractC0496k.m1121g(m1120f.getInt(7, -1), mode);
        c0218c.f775j = AbstractC0407d.m859B(getContext(), m1120f, 6);
        c0218c.f776k = AbstractC0407d.m859B(getContext(), m1120f, 19);
        c0218c.f777l = AbstractC0407d.m859B(getContext(), m1120f, 16);
        c0218c.f782q = m1120f.getBoolean(5, false);
        c0218c.f785t = m1120f.getDimensionPixelSize(9, 0);
        c0218c.f783r = m1120f.getBoolean(21, true);
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (m1120f.hasValue(0)) {
            c0218c.f780o = true;
            setSupportBackgroundTintList(c0218c.f775j);
            setSupportBackgroundTintMode(c0218c.f774i);
        } else {
            c0218c.m528e();
        }
        setPaddingRelative(paddingStart + c0218c.f768c, paddingTop + c0218c.f770e, paddingEnd + c0218c.f769d, paddingBottom + c0218c.f771f);
        m1120f.recycle();
        setCompoundDrawablePadding(this.f4131o);
        m2579d(this.f4126j != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f3 = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            f3 = Math.max(f3, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(f3);
    }

    /* renamed from: a */
    public final boolean m2576a() {
        C0218c c0218c = this.f4121e;
        return c0218c != null && c0218c.f782q;
    }

    /* renamed from: b */
    public final boolean m2577b() {
        C0218c c0218c = this.f4121e;
        return (c0218c == null || c0218c.f780o) ? false : true;
    }

    /* renamed from: c */
    public final void m2578c() {
        int i = this.f4134r;
        boolean z2 = true;
        if (i != 1 && i != 2) {
            z2 = false;
        }
        if (z2) {
            setCompoundDrawablesRelative(this.f4126j, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.f4126j, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.f4126j, null, null);
        }
    }

    /* renamed from: d */
    public final void m2579d(boolean z2) {
        Drawable drawable = this.f4126j;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f4126j = mutate;
            AbstractC0265a.m675h(mutate, this.f4125i);
            PorterDuff.Mode mode = this.f4124h;
            if (mode != null) {
                AbstractC0265a.m676i(this.f4126j, mode);
            }
            int i = this.f4128l;
            if (i == 0) {
                i = this.f4126j.getIntrinsicWidth();
            }
            int i3 = this.f4128l;
            if (i3 == 0) {
                i3 = this.f4126j.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f4126j;
            int i4 = this.f4129m;
            int i5 = this.f4130n;
            drawable2.setBounds(i4, i5, i + i4, i3 + i5);
            this.f4126j.setVisible(true, z2);
        }
        if (z2) {
            m2578c();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i6 = this.f4134r;
        if (((i6 == 1 || i6 == 2) && drawable3 != this.f4126j) || (((i6 == 3 || i6 == 4) && drawable5 != this.f4126j) || ((i6 == 16 || i6 == 32) && drawable4 != this.f4126j))) {
            m2578c();
        }
    }

    /* renamed from: e */
    public final void m2580e(int i, int i3) {
        if (this.f4126j == null || getLayout() == null) {
            return;
        }
        int i4 = this.f4134r;
        if (!(i4 == 1 || i4 == 2) && i4 != 3 && i4 != 4) {
            if (i4 == 16 || i4 == 32) {
                this.f4129m = 0;
                if (i4 == 16) {
                    this.f4130n = 0;
                    m2579d(false);
                    return;
                }
                int i5 = this.f4128l;
                if (i5 == 0) {
                    i5 = this.f4126j.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i3 - getTextHeight()) - getPaddingTop()) - i5) - this.f4131o) - getPaddingBottom()) / 2);
                if (this.f4130n != max) {
                    this.f4130n = max;
                    m2579d(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f4130n = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i6 = this.f4134r;
        if (i6 == 1 || i6 == 3 || ((i6 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i6 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f4129m = 0;
            m2579d(false);
            return;
        }
        int i7 = this.f4128l;
        if (i7 == 0) {
            i7 = this.f4126j.getIntrinsicWidth();
        }
        int textLayoutWidth = i - getTextLayoutWidth();
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - i7) - this.f4131o) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f4134r == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f4129m != paddingEnd) {
            this.f4129m = paddingEnd;
            m2579d(false);
        }
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f4127k)) {
            return (m2576a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f4127k;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m2577b()) {
            return this.f4121e.f772g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f4126j;
    }

    public int getIconGravity() {
        return this.f4134r;
    }

    public int getIconPadding() {
        return this.f4131o;
    }

    public int getIconSize() {
        return this.f4128l;
    }

    public ColorStateList getIconTint() {
        return this.f4125i;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f4124h;
    }

    public int getInsetBottom() {
        return this.f4121e.f771f;
    }

    public int getInsetTop() {
        return this.f4121e.f770e;
    }

    public ColorStateList getRippleColor() {
        if (m2577b()) {
            return this.f4121e.f777l;
        }
        return null;
    }

    public C0757j getShapeAppearanceModel() {
        if (m2577b()) {
            return this.f4121e.f767b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m2577b()) {
            return this.f4121e.f776k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m2577b()) {
            return this.f4121e.f773h;
        }
        return 0;
    }

    @Override // p141n.C1850p
    public ColorStateList getSupportBackgroundTintList() {
        return m2577b() ? this.f4121e.f775j : super.getSupportBackgroundTintList();
    }

    @Override // p141n.C1850p
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m2577b() ? this.f4121e.f774i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f4132p;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m2577b()) {
            AbstractC0415l.m935F0(this, this.f4121e.m525b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (m2576a()) {
            View.mergeDrawableStates(onCreateDrawableState, f4119s);
        }
        if (this.f4132p) {
            View.mergeDrawableStates(onCreateDrawableState, f4120t);
        }
        return onCreateDrawableState;
    }

    @Override // p141n.C1850p, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f4132p);
    }

    @Override // p141n.C1850p, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m2576a());
        accessibilityNodeInfo.setChecked(this.f4132p);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // p141n.C1850p, android.widget.TextView, android.view.View
    public final void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        super.onLayout(z2, i, i3, i4, i5);
        m2580e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0217b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0217b c0217b = (C0217b) parcelable;
        super.onRestoreInstanceState(c0217b.f2924b);
        setChecked(c0217b.f765d);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        C0217b c0217b = new C0217b(super.onSaveInstanceState());
        c0217b.f765d = this.f4132p;
        return c0217b;
    }

    @Override // p141n.C1850p, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i3, int i4) {
        super.onTextChanged(charSequence, i, i3, i4);
        m2580e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f4121e.f783r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f4126j != null) {
            if (this.f4126j.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f4127k = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!m2577b()) {
            super.setBackgroundColor(i);
            return;
        }
        C0218c c0218c = this.f4121e;
        if (c0218c.m525b(false) != null) {
            c0218c.m525b(false).setTint(i);
        }
    }

    @Override // p141n.C1850p, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m2577b()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        C0218c c0218c = this.f4121e;
        c0218c.f780o = true;
        ColorStateList colorStateList = c0218c.f775j;
        MaterialButton materialButton = c0218c.f766a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(c0218c.f774i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // p141n.C1850p, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? AbstractC0415l.m962d0(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z2) {
        if (m2577b()) {
            this.f4121e.f782q = z2;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        if (m2576a() && isEnabled() && this.f4132p != z2) {
            this.f4132p = z2;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z3 = this.f4132p;
                if (!materialButtonToggleGroup.f4141g) {
                    materialButtonToggleGroup.m2582b(getId(), z3);
                }
            }
            if (this.f4133q) {
                return;
            }
            this.f4133q = true;
            Iterator it = this.f4122f.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            this.f4133q = false;
        }
    }

    public void setCornerRadius(int i) {
        if (m2577b()) {
            C0218c c0218c = this.f4121e;
            if (c0218c.f781p && c0218c.f772g == i) {
                return;
            }
            c0218c.f772g = i;
            c0218c.f781p = true;
            float f3 = i;
            C0431b m1656e = c0218c.f767b.m1656e();
            m1656e.f1525e = new C0748a(f3);
            m1656e.f1526f = new C0748a(f3);
            m1656e.f1527g = new C0748a(f3);
            m1656e.f1528h = new C0748a(f3);
            c0218c.m526c(m1656e.m1025a());
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m2577b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        if (m2577b()) {
            this.f4121e.m525b(false).m1645k(f3);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f4126j != drawable) {
            this.f4126j = drawable;
            m2579d(true);
            m2580e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f4134r != i) {
            this.f4134r = i;
            m2580e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f4131o != i) {
            this.f4131o = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? AbstractC0415l.m962d0(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f4128l != i) {
            this.f4128l = i;
            m2579d(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f4125i != colorStateList) {
            this.f4125i = colorStateList;
            m2579d(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f4124h != mode) {
            this.f4124h = mode;
            m2579d(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(AbstractC0415l.m961c0(getContext(), i));
    }

    public void setInsetBottom(int i) {
        C0218c c0218c = this.f4121e;
        c0218c.m527d(c0218c.f770e, i);
    }

    public void setInsetTop(int i) {
        C0218c c0218c = this.f4121e;
        c0218c.m527d(i, c0218c.f771f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(InterfaceC0216a interfaceC0216a) {
        this.f4123g = interfaceC0216a;
    }

    @Override // android.view.View
    public void setPressed(boolean z2) {
        InterfaceC0216a interfaceC0216a = this.f4123g;
        if (interfaceC0216a != null) {
            ((MaterialButtonToggleGroup) ((C0031a) interfaceC0216a).f95c).invalidate();
        }
        super.setPressed(z2);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m2577b()) {
            C0218c c0218c = this.f4121e;
            if (c0218c.f777l != colorStateList) {
                c0218c.f777l = colorStateList;
                MaterialButton materialButton = c0218c.f766a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(AbstractC0726a.m1552a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (m2577b()) {
            setRippleColor(AbstractC0415l.m961c0(getContext(), i));
        }
    }

    @Override // p075U0.InterfaceC0768u
    public void setShapeAppearanceModel(C0757j c0757j) {
        if (!m2577b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f4121e.m526c(c0757j);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z2) {
        if (m2577b()) {
            C0218c c0218c = this.f4121e;
            c0218c.f779n = z2;
            c0218c.m529f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m2577b()) {
            C0218c c0218c = this.f4121e;
            if (c0218c.f776k != colorStateList) {
                c0218c.f776k = colorStateList;
                c0218c.m529f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (m2577b()) {
            setStrokeColor(AbstractC0415l.m961c0(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (m2577b()) {
            C0218c c0218c = this.f4121e;
            if (c0218c.f773h != i) {
                c0218c.f773h = i;
                c0218c.m529f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m2577b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // p141n.C1850p
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!m2577b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        C0218c c0218c = this.f4121e;
        if (c0218c.f775j != colorStateList) {
            c0218c.f775j = colorStateList;
            if (c0218c.m525b(false) != null) {
                AbstractC0265a.m675h(c0218c.m525b(false), c0218c.f775j);
            }
        }
    }

    @Override // p141n.C1850p
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!m2577b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        C0218c c0218c = this.f4121e;
        if (c0218c.f774i != mode) {
            c0218c.f774i = mode;
            if (c0218c.m525b(false) == null || c0218c.f774i == null) {
                return;
            }
            AbstractC0265a.m676i(c0218c.m525b(false), c0218c.f774i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        m2580e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z2) {
        this.f4121e.f783r = z2;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f4132p);
    }
}
