package p106d0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p033I0.C0329b;

/* renamed from: d0.J */
/* loaded from: classes.dex */
public final class C1338J implements Parcelable {
    public static final Parcelable.Creator<C1338J> CREATOR = new C0329b(10);

    /* renamed from: b */
    public ArrayList f4861b;

    /* renamed from: c */
    public ArrayList f4862c;

    /* renamed from: d */
    public C1351b[] f4863d;

    /* renamed from: e */
    public int f4864e;

    /* renamed from: f */
    public String f4865f;

    /* renamed from: g */
    public ArrayList f4866g;

    /* renamed from: h */
    public ArrayList f4867h;

    /* renamed from: i */
    public ArrayList f4868i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f4861b);
        parcel.writeStringList(this.f4862c);
        parcel.writeTypedArray(this.f4863d, i);
        parcel.writeInt(this.f4864e);
        parcel.writeString(this.f4865f);
        parcel.writeStringList(this.f4866g);
        parcel.writeTypedList(this.f4867h);
        parcel.writeTypedList(this.f4868i);
    }
}
