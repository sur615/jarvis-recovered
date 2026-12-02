package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.jarvis.assistant.R;
import java.util.WeakHashMap;
import p055P.AbstractC0521P;
import p055P.C0581z;
import p135l0.AbstractC1623l0;

/* renamed from: com.google.android.material.datepicker.p */
/* loaded from: classes.dex */
public final class C1208p extends AbstractC1623l0 {

    /* renamed from: u */
    public final TextView f4253u;

    /* renamed from: v */
    public final MaterialCalendarGridView f4254v;

    public C1208p(LinearLayout linearLayout, boolean z2) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f4253u = textView;
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        new C0581z(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).m1137f(textView, Boolean.TRUE);
        this.f4254v = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z2) {
            return;
        }
        textView.setVisibility(8);
    }
}
