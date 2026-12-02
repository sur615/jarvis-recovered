package p106d0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p033I0.C0329b;

/* renamed from: d0.N */
/* loaded from: classes.dex */
public final class C1342N implements Parcelable {
    public static final Parcelable.Creator<C1342N> CREATOR = new C0329b(11);

    /* renamed from: b */
    public final String f4877b;

    /* renamed from: c */
    public final String f4878c;

    /* renamed from: d */
    public final boolean f4879d;

    /* renamed from: e */
    public final int f4880e;

    /* renamed from: f */
    public final int f4881f;

    /* renamed from: g */
    public final String f4882g;

    /* renamed from: h */
    public final boolean f4883h;

    /* renamed from: i */
    public final boolean f4884i;

    /* renamed from: j */
    public final boolean f4885j;

    /* renamed from: k */
    public final Bundle f4886k;

    /* renamed from: l */
    public final boolean f4887l;

    /* renamed from: m */
    public final int f4888m;

    /* renamed from: n */
    public Bundle f4889n;

    public C1342N(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        this.f4877b = abstractComponentCallbacksC1369t.getClass().getName();
        this.f4878c = abstractComponentCallbacksC1369t.f5037f;
        this.f4879d = abstractComponentCallbacksC1369t.f5045n;
        this.f4880e = abstractComponentCallbacksC1369t.f5054w;
        this.f4881f = abstractComponentCallbacksC1369t.f5055x;
        this.f4882g = abstractComponentCallbacksC1369t.f5056y;
        this.f4883h = abstractComponentCallbacksC1369t.f5014B;
        this.f4884i = abstractComponentCallbacksC1369t.f5044m;
        this.f4885j = abstractComponentCallbacksC1369t.f5013A;
        this.f4886k = abstractComponentCallbacksC1369t.f5038g;
        this.f4887l = abstractComponentCallbacksC1369t.f5057z;
        this.f4888m = abstractComponentCallbacksC1369t.f5025M.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f4877b);
        sb.append(" (");
        sb.append(this.f4878c);
        sb.append(")}:");
        if (this.f4879d) {
            sb.append(" fromLayout");
        }
        int i = this.f4881f;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.f4882g;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f4883h) {
            sb.append(" retainInstance");
        }
        if (this.f4884i) {
            sb.append(" removing");
        }
        if (this.f4885j) {
            sb.append(" detached");
        }
        if (this.f4887l) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4877b);
        parcel.writeString(this.f4878c);
        parcel.writeInt(this.f4879d ? 1 : 0);
        parcel.writeInt(this.f4880e);
        parcel.writeInt(this.f4881f);
        parcel.writeString(this.f4882g);
        parcel.writeInt(this.f4883h ? 1 : 0);
        parcel.writeInt(this.f4884i ? 1 : 0);
        parcel.writeInt(this.f4885j ? 1 : 0);
        parcel.writeBundle(this.f4886k);
        parcel.writeInt(this.f4887l ? 1 : 0);
        parcel.writeBundle(this.f4889n);
        parcel.writeInt(this.f4888m);
    }

    public C1342N(Parcel parcel) {
        this.f4877b = parcel.readString();
        this.f4878c = parcel.readString();
        this.f4879d = parcel.readInt() != 0;
        this.f4880e = parcel.readInt();
        this.f4881f = parcel.readInt();
        this.f4882g = parcel.readString();
        this.f4883h = parcel.readInt() != 0;
        this.f4884i = parcel.readInt() != 0;
        this.f4885j = parcel.readInt() != 0;
        this.f4886k = parcel.readBundle();
        this.f4887l = parcel.readInt() != 0;
        this.f4889n = parcel.readBundle();
        this.f4888m = parcel.readInt();
    }
}
