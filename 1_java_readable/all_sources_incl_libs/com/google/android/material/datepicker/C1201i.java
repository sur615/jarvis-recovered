package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import p135l0.AbstractC1595V;
import p135l0.AbstractC1598Y;

/* renamed from: com.google.android.material.datepicker.i */
/* loaded from: classes.dex */
public final class C1201i extends AbstractC1598Y {

    /* renamed from: a */
    public final /* synthetic */ C1209q f4199a;

    /* renamed from: b */
    public final /* synthetic */ MaterialButton f4200b;

    /* renamed from: c */
    public final /* synthetic */ C1202j f4201c;

    public C1201i(C1202j c1202j, C1209q c1209q, MaterialButton materialButton) {
        this.f4201c = c1202j;
        this.f4199a = c1209q;
        this.f4200b = materialButton;
    }

    @Override // p135l0.AbstractC1598Y
    /* renamed from: a */
    public final void mo2603a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.f4200b.getText());
        }
    }

    @Override // p135l0.AbstractC1598Y
    /* renamed from: b */
    public final void mo2604b(RecyclerView recyclerView, int i, int i3) {
        int m2299M0;
        C1202j c1202j = this.f4201c;
        if (i < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) c1202j.f4208c0.getLayoutManager();
            View m2301O0 = linearLayoutManager.m2301O0(0, linearLayoutManager.m3595v(), false);
            m2299M0 = m2301O0 == null ? -1 : AbstractC1595V.m3568H(m2301O0);
        } else {
            m2299M0 = ((LinearLayoutManager) c1202j.f4208c0.getLayoutManager()).m2299M0();
        }
        C1194b c1194b = this.f4199a.f4255d;
        Calendar m2623a = AbstractC1213u.m2623a(c1194b.f4180b.f4239b);
        m2623a.add(2, m2299M0);
        c1202j.f4204Y = new C1205m(m2623a);
        Calendar m2623a2 = AbstractC1213u.m2623a(c1194b.f4180b.f4239b);
        m2623a2.add(2, m2299M0);
        m2623a2.set(5, 1);
        Calendar m2623a3 = AbstractC1213u.m2623a(m2623a2);
        m2623a3.get(2);
        m2623a3.get(1);
        m2623a3.getMaximum(7);
        m2623a3.getActualMaximum(5);
        m2623a3.getTimeInMillis();
        long timeInMillis = m2623a3.getTimeInMillis();
        Locale locale = Locale.getDefault();
        AtomicReference atomicReference = AbstractC1213u.f4259a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        this.f4200b.setText(instanceForSkeleton.format(new Date(timeInMillis)));
    }
}
