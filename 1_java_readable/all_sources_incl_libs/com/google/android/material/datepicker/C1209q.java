package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.jarvis.assistant.R;
import java.util.Calendar;
import p004B.C0031a;
import p135l0.AbstractC1587M;
import p135l0.AbstractC1623l0;
import p135l0.C1596W;

/* renamed from: com.google.android.material.datepicker.q */
/* loaded from: classes.dex */
public final class C1209q extends AbstractC1587M {

    /* renamed from: d */
    public final C1194b f4255d;

    /* renamed from: e */
    public final C0031a f4256e;

    /* renamed from: f */
    public final int f4257f;

    public C1209q(ContextThemeWrapper contextThemeWrapper, C1194b c1194b, C0031a c0031a) {
        C1205m c1205m = c1194b.f4180b;
        C1205m c1205m2 = c1194b.f4183e;
        if (c1205m.f4239b.compareTo(c1205m2.f4239b) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (c1205m2.f4239b.compareTo(c1194b.f4181c.f4239b) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f4257f = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * C1206n.f4246d) + (C1203k.m2610V(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f4255d = c1194b;
        this.f4256e = c0031a;
        if (this.f5663a.m3552a()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.f5664b = true;
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: a */
    public final int mo2621a() {
        return this.f4255d.f4186h;
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: b */
    public final long mo2622b(int i) {
        Calendar m2623a = AbstractC1213u.m2623a(this.f4255d.f4180b.f4239b);
        m2623a.add(2, i);
        m2623a.set(5, 1);
        Calendar m2623a2 = AbstractC1213u.m2623a(m2623a);
        m2623a2.get(2);
        m2623a2.get(1);
        m2623a2.getMaximum(7);
        m2623a2.getActualMaximum(5);
        m2623a2.getTimeInMillis();
        return m2623a2.getTimeInMillis();
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: c */
    public final void mo1382c(AbstractC1623l0 abstractC1623l0, int i) {
        C1208p c1208p = (C1208p) abstractC1623l0;
        C1194b c1194b = this.f4255d;
        Calendar m2623a = AbstractC1213u.m2623a(c1194b.f4180b.f4239b);
        m2623a.add(2, i);
        C1205m c1205m = new C1205m(m2623a);
        c1208p.f4253u.setText(c1205m.m2616c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) c1208p.f4254v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.m2601a() == null || !c1205m.equals(materialCalendarGridView.m2601a().f4248a)) {
            new C1206n(c1205m, c1194b);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.m2601a().getClass();
        throw null;
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: d */
    public final AbstractC1623l0 mo1383d(ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!C1203k.m2610V(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new C1208p(linearLayout, false);
        }
        linearLayout.setLayoutParams(new C1596W(-1, this.f4257f));
        return new C1208p(linearLayout, true);
    }
}
