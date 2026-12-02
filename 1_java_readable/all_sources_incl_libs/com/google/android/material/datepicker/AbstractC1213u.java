package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.material.datepicker.u */
/* loaded from: classes.dex */
public abstract class AbstractC1213u {

    /* renamed from: a */
    public static final AtomicReference f4259a = new AtomicReference();

    /* renamed from: a */
    public static Calendar m2623a(Calendar calendar) {
        Calendar m2625c = m2625c(calendar);
        Calendar m2625c2 = m2625c(null);
        m2625c2.set(m2625c.get(1), m2625c.get(2), m2625c.get(5));
        return m2625c2;
    }

    /* renamed from: b */
    public static Calendar m2624b() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        return calendar;
    }

    /* renamed from: c */
    public static Calendar m2625c(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }
}
