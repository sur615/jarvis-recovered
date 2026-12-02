package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.jarvis.assistant.R;
import p040K2.AbstractC0407d;
import p075U0.C0752e;
import p092a.AbstractC0979a;
import p188z0.AbstractC2397a;

/* renamed from: com.google.android.material.datepicker.c */
/* loaded from: classes.dex */
public final class C1195c {

    /* renamed from: a */
    public final C0752e f4187a;

    /* renamed from: b */
    public final C0752e f4188b;

    public C1195c(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC0979a.m2027N(context, R.attr.materialCalendarStyle, C1202j.class.getCanonicalName()).data, AbstractC2397a.f8083n);
        C0752e.m1614i(context, obtainStyledAttributes.getResourceId(4, 0));
        C0752e.m1614i(context, obtainStyledAttributes.getResourceId(2, 0));
        C0752e.m1614i(context, obtainStyledAttributes.getResourceId(3, 0));
        C0752e.m1614i(context, obtainStyledAttributes.getResourceId(5, 0));
        ColorStateList m859B = AbstractC0407d.m859B(context, obtainStyledAttributes, 7);
        this.f4187a = C0752e.m1614i(context, obtainStyledAttributes.getResourceId(9, 0));
        C0752e.m1614i(context, obtainStyledAttributes.getResourceId(8, 0));
        this.f4188b = C0752e.m1614i(context, obtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(m859B.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
