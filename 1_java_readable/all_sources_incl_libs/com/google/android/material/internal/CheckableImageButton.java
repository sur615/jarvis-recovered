package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import p017E0.C0184k;
import p052O0.C0486a;
import p055P.AbstractC0521P;
import p141n.C1864w;

/* loaded from: classes.dex */
public class CheckableImageButton extends C1864w implements Checkable {

    /* renamed from: h */
    public static final int[] f4263h = {R.attr.state_checked};

    /* renamed from: e */
    public boolean f4264e;

    /* renamed from: f */
    public boolean f4265f;

    /* renamed from: g */
    public boolean f4266g;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.jarvis.assistant.R.attr.imageButtonStyle);
        this.f4265f = true;
        this.f4266g = true;
        AbstractC0521P.m1224l(this, new C0184k(2, this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f4264e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        return this.f4264e ? View.mergeDrawableStates(super.onCreateDrawableState(i + 1), f4263h) : super.onCreateDrawableState(i);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0486a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0486a c0486a = (C0486a) parcelable;
        super.onRestoreInstanceState(c0486a.f2924b);
        setChecked(c0486a.f1782d);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0486a c0486a = new C0486a(super.onSaveInstanceState());
        c0486a.f1782d = this.f4264e;
        return c0486a;
    }

    public void setCheckable(boolean z2) {
        if (this.f4265f != z2) {
            this.f4265f = z2;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        if (!this.f4265f || this.f4264e == z2) {
            return;
        }
        this.f4264e = z2;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z2) {
        this.f4266g = z2;
    }

    @Override // android.view.View
    public void setPressed(boolean z2) {
        if (this.f4266g) {
            super.setPressed(z2);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f4264e);
    }
}
