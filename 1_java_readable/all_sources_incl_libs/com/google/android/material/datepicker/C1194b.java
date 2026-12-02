package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p033I0.C0329b;

/* renamed from: com.google.android.material.datepicker.b */
/* loaded from: classes.dex */
public final class C1194b implements Parcelable {
    public static final Parcelable.Creator<C1194b> CREATOR = new C0329b(2);

    /* renamed from: b */
    public final C1205m f4180b;

    /* renamed from: c */
    public final C1205m f4181c;

    /* renamed from: d */
    public final C1196d f4182d;

    /* renamed from: e */
    public final C1205m f4183e;

    /* renamed from: f */
    public final int f4184f;

    /* renamed from: g */
    public final int f4185g;

    /* renamed from: h */
    public final int f4186h;

    public C1194b(C1205m c1205m, C1205m c1205m2, C1196d c1196d, C1205m c1205m3, int i) {
        Objects.requireNonNull(c1205m, "start cannot be null");
        Objects.requireNonNull(c1205m2, "end cannot be null");
        Objects.requireNonNull(c1196d, "validator cannot be null");
        this.f4180b = c1205m;
        this.f4181c = c1205m2;
        this.f4183e = c1205m3;
        this.f4184f = i;
        this.f4182d = c1196d;
        if (c1205m3 != null && c1205m.f4239b.compareTo(c1205m3.f4239b) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (c1205m3 != null && c1205m3.f4239b.compareTo(c1205m2.f4239b) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > AbstractC1213u.m2625c(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f4186h = c1205m.m2617d(c1205m2) + 1;
        this.f4185g = (c1205m2.f4241d - c1205m.f4241d) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1194b)) {
            return false;
        }
        C1194b c1194b = (C1194b) obj;
        return this.f4180b.equals(c1194b.f4180b) && this.f4181c.equals(c1194b.f4181c) && Objects.equals(this.f4183e, c1194b.f4183e) && this.f4184f == c1194b.f4184f && this.f4182d.equals(c1194b.f4182d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4180b, this.f4181c, this.f4183e, Integer.valueOf(this.f4184f), this.f4182d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f4180b, 0);
        parcel.writeParcelable(this.f4181c, 0);
        parcel.writeParcelable(this.f4183e, 0);
        parcel.writeParcelable(this.f4182d, 0);
        parcel.writeInt(this.f4184f);
    }
}
