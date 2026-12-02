package p135l0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p033I0.C0329b;

/* renamed from: l0.s0 */
/* loaded from: classes.dex */
public final class C1637s0 implements Parcelable {
    public static final Parcelable.Creator<C1637s0> CREATOR = new C0329b(14);

    /* renamed from: b */
    public int f5877b;

    /* renamed from: c */
    public int f5878c;

    /* renamed from: d */
    public int f5879d;

    /* renamed from: e */
    public int[] f5880e;

    /* renamed from: f */
    public int f5881f;

    /* renamed from: g */
    public int[] f5882g;

    /* renamed from: h */
    public ArrayList f5883h;

    /* renamed from: i */
    public boolean f5884i;

    /* renamed from: j */
    public boolean f5885j;

    /* renamed from: k */
    public boolean f5886k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5877b);
        parcel.writeInt(this.f5878c);
        parcel.writeInt(this.f5879d);
        if (this.f5879d > 0) {
            parcel.writeIntArray(this.f5880e);
        }
        parcel.writeInt(this.f5881f);
        if (this.f5881f > 0) {
            parcel.writeIntArray(this.f5882g);
        }
        parcel.writeInt(this.f5884i ? 1 : 0);
        parcel.writeInt(this.f5885j ? 1 : 0);
        parcel.writeInt(this.f5886k ? 1 : 0);
        parcel.writeList(this.f5883h);
    }
}
