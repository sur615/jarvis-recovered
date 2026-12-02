package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.google.android.material.datepicker.l */
/* loaded from: classes.dex */
public final class C1204l<S> extends AbstractC1210r {

    /* renamed from: W */
    public int f4237W;

    /* renamed from: X */
    public C1194b f4238X;

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: D */
    public final void mo2605D(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f4237W);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f4238X);
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: v */
    public final void mo2608v(Bundle bundle) {
        super.mo2608v(bundle);
        if (bundle == null) {
            bundle = this.f5038g;
        }
        this.f4237W = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f4238X = (C1194b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // p106d0.AbstractComponentCallbacksC1369t
    /* renamed from: w */
    public final View mo1378w(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(m3284i(), this.f4237W));
        throw null;
    }
}
