package p106d0;

import android.os.Parcel;
import android.os.Parcelable;
import p033I0.C0329b;

/* renamed from: d0.F */
/* loaded from: classes.dex */
public final class C1334F implements Parcelable {
    public static final Parcelable.Creator<C1334F> CREATOR = new C0329b(9);

    /* renamed from: b */
    public String f4818b;

    /* renamed from: c */
    public int f4819c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4818b);
        parcel.writeInt(this.f4819c);
    }
}
