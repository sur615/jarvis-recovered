package p141n;

import android.os.Parcel;
import android.os.Parcelable;
import p004B.C0037g;
import p083X.AbstractC0876b;

/* renamed from: n.a1 */
/* loaded from: classes.dex */
public final class C1814a1 extends AbstractC0876b {
    public static final Parcelable.Creator<C1814a1> CREATOR = new C0037g(8);

    /* renamed from: d */
    public int f6307d;

    /* renamed from: e */
    public boolean f6308e;

    public C1814a1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6307d = parcel.readInt();
        this.f6308e = parcel.readInt() != 0;
    }

    @Override // p083X.AbstractC0876b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f6307d);
        parcel.writeInt(this.f6308e ? 1 : 0);
    }
}
