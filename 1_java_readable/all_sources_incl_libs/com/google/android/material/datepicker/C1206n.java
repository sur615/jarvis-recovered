package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.jarvis.assistant.R;
import java.util.Calendar;

/* renamed from: com.google.android.material.datepicker.n */
/* loaded from: classes.dex */
public final class C1206n extends BaseAdapter {

    /* renamed from: d */
    public static final int f4246d = AbstractC1213u.m2625c(null).getMaximum(4);

    /* renamed from: e */
    public static final int f4247e = (AbstractC1213u.m2625c(null).getMaximum(7) + AbstractC1213u.m2625c(null).getMaximum(5)) - 1;

    /* renamed from: a */
    public final C1205m f4248a;

    /* renamed from: b */
    public C1195c f4249b;

    /* renamed from: c */
    public final C1194b f4250c;

    public C1206n(C1205m c1205m, C1194b c1194b) {
        this.f4248a = c1205m;
        this.f4250c = c1194b;
        throw null;
    }

    /* renamed from: a */
    public final int m2618a() {
        int i = this.f4250c.f4184f;
        C1205m c1205m = this.f4248a;
        Calendar calendar = c1205m.f4239b;
        int i3 = calendar.get(7);
        if (i <= 0) {
            i = calendar.getFirstDayOfWeek();
        }
        int i4 = i3 - i;
        return i4 < 0 ? i4 + c1205m.f4242e : i4;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        if (i < m2618a() || i > m2620c()) {
            return null;
        }
        int m2618a = (i - m2618a()) + 1;
        Calendar m2623a = AbstractC1213u.m2623a(this.f4248a.f4239b);
        m2623a.set(5, m2618a);
        return Long.valueOf(m2623a.getTimeInMillis());
    }

    /* renamed from: c */
    public final int m2620c() {
        return (m2618a() + this.f4248a.f4243f) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f4247e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.f4248a.f4242e;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.f4249b == null) {
            this.f4249b = new C1195c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int m2618a = i - m2618a();
        if (m2618a >= 0) {
            C1205m c1205m = this.f4248a;
            if (m2618a < c1205m.f4243f) {
                textView.setTag(c1205m);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(m2618a + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                if (getItem(i) == null || textView == null) {
                    return textView;
                }
                textView.getContext();
                AbstractC1213u.m2624b().getTimeInMillis();
                throw null;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        if (getItem(i) == null) {
            textView.getContext();
            AbstractC1213u.m2624b().getTimeInMillis();
            throw null;
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
