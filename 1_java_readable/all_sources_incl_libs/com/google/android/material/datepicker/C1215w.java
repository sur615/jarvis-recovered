package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.jarvis.assistant.R;
import java.util.Locale;
import p075U0.C0752e;
import p135l0.AbstractC1587M;
import p135l0.AbstractC1623l0;

/* renamed from: com.google.android.material.datepicker.w */
/* loaded from: classes.dex */
public final class C1215w extends AbstractC1587M {

    /* renamed from: d */
    public final C1202j f4261d;

    public C1215w(C1202j c1202j) {
        this.f4261d = c1202j;
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: a */
    public final int mo2621a() {
        return this.f4261d.f4203X.f4185g;
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: c */
    public final void mo1382c(AbstractC1623l0 abstractC1623l0, int i) {
        C1202j c1202j = this.f4261d;
        int i3 = c1202j.f4203X.f4180b.f4241d + i;
        String format = String.format(Locale.getDefault(), "%d", Integer.valueOf(i3));
        TextView textView = ((C1214v) abstractC1623l0).f4260u;
        textView.setText(format);
        Context context = textView.getContext();
        textView.setContentDescription(AbstractC1213u.m2624b().get(1) == i3 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i3)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i3)));
        C1195c c1195c = c1202j.f4206a0;
        if (AbstractC1213u.m2624b().get(1) == i3) {
            C0752e c0752e = c1195c.f4188b;
        } else {
            C0752e c0752e2 = c1195c.f4187a;
        }
        throw null;
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: d */
    public final AbstractC1623l0 mo1383d(ViewGroup viewGroup) {
        return new C1214v((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
