package p135l0;

import android.os.Parcel;
import android.os.Parcelable;
import p004B.C0037g;
import p083X.AbstractC0876b;

/* renamed from: l0.e0 */
/* loaded from: classes.dex */
public final class C1609e0 extends AbstractC0876b {
    public static final Parcelable.Creator<C1609e0> CREATOR = new C0037g(7);

    /* renamed from: d */
    public Parcelable f5733d;

    public C1609e0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5733d = parcel.readParcelable(classLoader == null ? AbstractC1595V.class.getClassLoader() : classLoader);
    }

    @Override // p083X.AbstractC0876b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.f5733d, 0);
    }
}
