package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p033I0.C0329b;

/* renamed from: com.google.android.material.datepicker.d */
/* loaded from: classes.dex */
public final class C1196d implements Parcelable {
    public static final Parcelable.Creator<C1196d> CREATOR = new C0329b(3);

    /* renamed from: b */
    public final long f4189b;

    public C1196d(long j) {
        this.f4189b = j;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1196d) && this.f4189b == ((C1196d) obj).f4189b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f4189b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f4189b);
    }
}
