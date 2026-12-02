package p106d0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p033I0.C0329b;

/* renamed from: d0.c */
/* loaded from: classes.dex */
public final class C1352c implements Parcelable {
    public static final Parcelable.Creator<C1352c> CREATOR = new C0329b(8);

    /* renamed from: b */
    public final ArrayList f4953b;

    /* renamed from: c */
    public final ArrayList f4954c;

    public C1352c(Parcel parcel) {
        this.f4953b = parcel.createStringArrayList();
        this.f4954c = parcel.createTypedArrayList(C1351b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f4953b);
        parcel.writeTypedList(this.f4954c);
    }
}
