package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: com.google.android.material.datepicker.o */
/* loaded from: classes.dex */
public final class C1207o implements AdapterView.OnItemClickListener {

    /* renamed from: b */
    public final /* synthetic */ MaterialCalendarGridView f4251b;

    /* renamed from: c */
    public final /* synthetic */ C1209q f4252c;

    public C1207o(C1209q c1209q, MaterialCalendarGridView materialCalendarGridView) {
        this.f4252c = c1209q;
        this.f4251b = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.f4251b;
        C1206n m2601a = materialCalendarGridView.m2601a();
        if (i < m2601a.m2618a() || i > m2601a.m2620c()) {
            return;
        }
        if (materialCalendarGridView.m2601a().getItem(i).longValue() >= ((C1202j) this.f4252c.f4256e.f95c).f4203X.f4182d.f4189b) {
            throw null;
        }
    }
}
