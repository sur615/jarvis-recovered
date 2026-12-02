package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.jarvis.assistant.R;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: com.google.android.material.datepicker.e */
/* loaded from: classes.dex */
public final class C1197e extends BaseAdapter {

    /* renamed from: a */
    public final Calendar f4190a;

    /* renamed from: b */
    public final int f4191b;

    /* renamed from: c */
    public final int f4192c;

    public C1197e() {
        Calendar m2625c = AbstractC1213u.m2625c(null);
        this.f4190a = m2625c;
        this.f4191b = m2625c.getMaximum(7);
        this.f4192c = m2625c.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f4191b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        int i3 = this.f4191b;
        if (i >= i3) {
            return null;
        }
        int i4 = i + this.f4192c;
        if (i4 > i3) {
            i4 -= i3;
        }
        return Integer.valueOf(i4);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i3 = i + this.f4192c;
        int i4 = this.f4191b;
        if (i3 > i4) {
            i3 -= i4;
        }
        Calendar calendar = this.f4190a;
        calendar.set(7, i3);
        textView.setText(calendar.getDisplayName(7, 4, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C1197e(int i) {
        Calendar m2625c = AbstractC1213u.m2625c(null);
        this.f4190a = m2625c;
        this.f4191b = m2625c.getMaximum(7);
        this.f4192c = i;
    }
}
