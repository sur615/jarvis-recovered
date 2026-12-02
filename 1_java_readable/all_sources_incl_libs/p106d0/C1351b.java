package p106d0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import p033I0.C0329b;

/* renamed from: d0.b */
/* loaded from: classes.dex */
public final class C1351b implements Parcelable {
    public static final Parcelable.Creator<C1351b> CREATOR = new C0329b(7);

    /* renamed from: b */
    public final int[] f4939b;

    /* renamed from: c */
    public final ArrayList f4940c;

    /* renamed from: d */
    public final int[] f4941d;

    /* renamed from: e */
    public final int[] f4942e;

    /* renamed from: f */
    public final int f4943f;

    /* renamed from: g */
    public final String f4944g;

    /* renamed from: h */
    public final int f4945h;

    /* renamed from: i */
    public final int f4946i;

    /* renamed from: j */
    public final CharSequence f4947j;

    /* renamed from: k */
    public final int f4948k;

    /* renamed from: l */
    public final CharSequence f4949l;

    /* renamed from: m */
    public final ArrayList f4950m;

    /* renamed from: n */
    public final ArrayList f4951n;

    /* renamed from: o */
    public final boolean f4952o;

    public C1351b(C1350a c1350a) {
        int size = c1350a.f4921a.size();
        this.f4939b = new int[size * 6];
        if (!c1350a.f4927g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f4940c = new ArrayList(size);
        this.f4941d = new int[size];
        this.f4942e = new int[size];
        int i = 0;
        for (int i3 = 0; i3 < size; i3++) {
            C1344P c1344p = (C1344P) c1350a.f4921a.get(i3);
            int i4 = i + 1;
            this.f4939b[i] = c1344p.f4895a;
            ArrayList arrayList = this.f4940c;
            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1344p.f4896b;
            arrayList.add(abstractComponentCallbacksC1369t != null ? abstractComponentCallbacksC1369t.f5037f : null);
            int[] iArr = this.f4939b;
            iArr[i4] = c1344p.f4897c ? 1 : 0;
            iArr[i + 2] = c1344p.f4898d;
            iArr[i + 3] = c1344p.f4899e;
            int i5 = i + 5;
            iArr[i + 4] = c1344p.f4900f;
            i += 6;
            iArr[i5] = c1344p.f4901g;
            this.f4941d[i3] = c1344p.f4902h.ordinal();
            this.f4942e[i3] = c1344p.f4903i.ordinal();
        }
        this.f4943f = c1350a.f4926f;
        this.f4944g = c1350a.f4928h;
        this.f4945h = c1350a.f4938r;
        this.f4946i = c1350a.f4929i;
        this.f4947j = c1350a.f4930j;
        this.f4948k = c1350a.f4931k;
        this.f4949l = c1350a.f4932l;
        this.f4950m = c1350a.f4933m;
        this.f4951n = c1350a.f4934n;
        this.f4952o = c1350a.f4935o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f4939b);
        parcel.writeStringList(this.f4940c);
        parcel.writeIntArray(this.f4941d);
        parcel.writeIntArray(this.f4942e);
        parcel.writeInt(this.f4943f);
        parcel.writeString(this.f4944g);
        parcel.writeInt(this.f4945h);
        parcel.writeInt(this.f4946i);
        TextUtils.writeToParcel(this.f4947j, parcel, 0);
        parcel.writeInt(this.f4948k);
        TextUtils.writeToParcel(this.f4949l, parcel, 0);
        parcel.writeStringList(this.f4950m);
        parcel.writeStringList(this.f4951n);
        parcel.writeInt(this.f4952o ? 1 : 0);
    }

    public C1351b(Parcel parcel) {
        this.f4939b = parcel.createIntArray();
        this.f4940c = parcel.createStringArrayList();
        this.f4941d = parcel.createIntArray();
        this.f4942e = parcel.createIntArray();
        this.f4943f = parcel.readInt();
        this.f4944g = parcel.readString();
        this.f4945h = parcel.readInt();
        this.f4946i = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f4947j = (CharSequence) creator.createFromParcel(parcel);
        this.f4948k = parcel.readInt();
        this.f4949l = (CharSequence) creator.createFromParcel(parcel);
        this.f4950m = parcel.createStringArrayList();
        this.f4951n = parcel.createStringArrayList();
        this.f4952o = parcel.readInt() != 0;
    }
}
