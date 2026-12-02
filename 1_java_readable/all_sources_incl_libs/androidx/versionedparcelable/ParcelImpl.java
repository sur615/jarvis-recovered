package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p033I0.C0329b;
import p173v0.C2208b;
import p173v0.InterfaceC2209c;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C0329b(16);

    /* renamed from: b */
    public final InterfaceC2209c f3832b;

    public ParcelImpl(Parcel parcel) {
        this.f3832b = new C2208b(parcel).m4598g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new C2208b(parcel).m4600i(this.f3832b);
    }
}
