package p083X;

import android.os.Parcel;
import android.os.Parcelable;
import p004B.C0037g;

/* renamed from: X.b */
/* loaded from: classes.dex */
public abstract class AbstractC0876b implements Parcelable {

    /* renamed from: b */
    public final Parcelable f2924b;

    /* renamed from: c */
    public static final C0875a f2923c = new C0875a();
    public static final Parcelable.Creator<AbstractC0876b> CREATOR = new C0037g(5);

    public AbstractC0876b() {
        this.f2924b = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f2924b, i);
    }

    public AbstractC0876b(Parcelable parcelable) {
        if (parcelable != null) {
            this.f2924b = parcelable == f2923c ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC0876b(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f2924b = readParcelable == null ? f2923c : readParcelable;
    }
}
