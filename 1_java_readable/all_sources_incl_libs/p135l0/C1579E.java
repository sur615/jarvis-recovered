package p135l0;

import android.os.Parcel;
import android.os.Parcelable;
import p033I0.C0329b;

/* renamed from: l0.E */
/* loaded from: classes.dex */
public final class C1579E implements Parcelable {
    public static final Parcelable.Creator<C1579E> CREATOR = new C0329b(12);

    /* renamed from: b */
    public int f5634b;

    /* renamed from: c */
    public int f5635c;

    /* renamed from: d */
    public boolean f5636d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5634b);
        parcel.writeInt(this.f5635c);
        parcel.writeInt(this.f5636d ? 1 : 0);
    }
}
