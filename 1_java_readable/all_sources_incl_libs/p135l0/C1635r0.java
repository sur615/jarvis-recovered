package p135l0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p033I0.C0329b;

/* renamed from: l0.r0 */
/* loaded from: classes.dex */
public final class C1635r0 implements Parcelable {
    public static final Parcelable.Creator<C1635r0> CREATOR = new C0329b(13);

    /* renamed from: b */
    public int f5869b;

    /* renamed from: c */
    public int f5870c;

    /* renamed from: d */
    public int[] f5871d;

    /* renamed from: e */
    public boolean f5872e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f5869b + ", mGapDir=" + this.f5870c + ", mHasUnwantedGapAfter=" + this.f5872e + ", mGapPerSpan=" + Arrays.toString(this.f5871d) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5869b);
        parcel.writeInt(this.f5870c);
        parcel.writeInt(this.f5872e ? 1 : 0);
        int[] iArr = this.f5871d;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f5871d);
        }
    }
}
