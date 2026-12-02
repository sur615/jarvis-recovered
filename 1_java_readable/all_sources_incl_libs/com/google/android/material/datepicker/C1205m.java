package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import p033I0.C0329b;

/* renamed from: com.google.android.material.datepicker.m */
/* loaded from: classes.dex */
public final class C1205m implements Comparable, Parcelable {
    public static final Parcelable.Creator<C1205m> CREATOR = new C0329b(4);

    /* renamed from: b */
    public final Calendar f4239b;

    /* renamed from: c */
    public final int f4240c;

    /* renamed from: d */
    public final int f4241d;

    /* renamed from: e */
    public final int f4242e;

    /* renamed from: f */
    public final int f4243f;

    /* renamed from: g */
    public final long f4244g;

    /* renamed from: h */
    public String f4245h;

    public C1205m(Calendar calendar) {
        calendar.set(5, 1);
        Calendar m2623a = AbstractC1213u.m2623a(calendar);
        this.f4239b = m2623a;
        this.f4240c = m2623a.get(2);
        this.f4241d = m2623a.get(1);
        this.f4242e = m2623a.getMaximum(7);
        this.f4243f = m2623a.getActualMaximum(5);
        this.f4244g = m2623a.getTimeInMillis();
    }

    /* renamed from: a */
    public static C1205m m2614a(int i, int i3) {
        Calendar m2625c = AbstractC1213u.m2625c(null);
        m2625c.set(1, i);
        m2625c.set(2, i3);
        return new C1205m(m2625c);
    }

    /* renamed from: b */
    public static C1205m m2615b(long j) {
        Calendar m2625c = AbstractC1213u.m2625c(null);
        m2625c.setTimeInMillis(j);
        return new C1205m(m2625c);
    }

    /* renamed from: c */
    public final String m2616c() {
        if (this.f4245h == null) {
            long timeInMillis = this.f4239b.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = AbstractC1213u.f4259a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.f4245h = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.f4245h;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f4239b.compareTo(((C1205m) obj).f4239b);
    }

    /* renamed from: d */
    public final int m2617d(C1205m c1205m) {
        if (!(this.f4239b instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (c1205m.f4240c - this.f4240c) + ((c1205m.f4241d - this.f4241d) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1205m)) {
            return false;
        }
        C1205m c1205m = (C1205m) obj;
        return this.f4240c == c1205m.f4240c && this.f4241d == c1205m.f4241d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4240c), Integer.valueOf(this.f4241d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f4241d);
        parcel.writeInt(this.f4240c);
    }
}
