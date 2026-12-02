package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;
import p135l0.AbstractC1595V;

/* renamed from: com.google.android.material.datepicker.f */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1198f implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f4193b;

    /* renamed from: c */
    public final /* synthetic */ C1209q f4194c;

    /* renamed from: d */
    public final /* synthetic */ C1202j f4195d;

    public /* synthetic */ ViewOnClickListenerC1198f(C1202j c1202j, C1209q c1209q, int i) {
        this.f4193b = i;
        this.f4195d = c1202j;
        this.f4194c = c1209q;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4193b) {
            case 0:
                C1202j c1202j = this.f4195d;
                int m2299M0 = ((LinearLayoutManager) c1202j.f4208c0.getLayoutManager()).m2299M0() - 1;
                if (m2299M0 >= 0) {
                    Calendar m2623a = AbstractC1213u.m2623a(this.f4194c.f4255d.f4180b.f4239b);
                    m2623a.add(2, m2299M0);
                    c1202j.m2606Q(new C1205m(m2623a));
                    break;
                }
                break;
            default:
                C1202j c1202j2 = this.f4195d;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) c1202j2.f4208c0.getLayoutManager();
                View m2301O0 = linearLayoutManager.m2301O0(0, linearLayoutManager.m3595v(), false);
                int m3568H = (m2301O0 == null ? -1 : AbstractC1595V.m3568H(m2301O0)) + 1;
                if (m3568H < c1202j2.f4208c0.getAdapter().mo2621a()) {
                    Calendar m2623a2 = AbstractC1213u.m2623a(this.f4194c.f4255d.f4180b.f4239b);
                    m2623a2.add(2, m3568H);
                    c1202j2.m2606Q(new C1205m(m2623a2));
                    break;
                }
                break;
        }
    }
}
