package p052O0;

import android.os.Parcel;
import android.os.Parcelable;
import p004B.C0037g;
import p083X.AbstractC0876b;

/* renamed from: O0.a */
/* loaded from: classes.dex */
public final class C0486a extends AbstractC0876b {
    public static final Parcelable.Creator<C0486a> CREATOR = new C0037g(3);

    /* renamed from: d */
    public boolean f1782d;

    public C0486a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1782d = parcel.readInt() == 1;
    }

    @Override // p083X.AbstractC0876b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f1782d ? 1 : 0);
    }
}
