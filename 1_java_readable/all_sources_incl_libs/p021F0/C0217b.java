package p021F0;

import android.os.Parcel;
import android.os.Parcelable;
import p004B.C0037g;
import p083X.AbstractC0876b;

/* renamed from: F0.b */
/* loaded from: classes.dex */
public final class C0217b extends AbstractC0876b {
    public static final Parcelable.Creator<C0217b> CREATOR = new C0037g(2);

    /* renamed from: d */
    public boolean f765d;

    public C0217b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            C0217b.class.getClassLoader();
        }
        this.f765d = parcel.readInt() == 1;
    }

    @Override // p083X.AbstractC0876b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f765d ? 1 : 0);
    }
}
