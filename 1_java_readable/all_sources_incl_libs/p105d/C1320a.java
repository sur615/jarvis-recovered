package p105d;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC1547i;
import p033I0.C0329b;

/* renamed from: d.a */
/* loaded from: classes.dex */
public final class C1320a implements Parcelable {
    public static final Parcelable.Creator<C1320a> CREATOR = new C0329b(5);

    /* renamed from: b */
    public final int f4792b;

    /* renamed from: c */
    public final Intent f4793c;

    public C1320a(int i, Intent intent) {
        this.f4792b = i;
        this.f4793c = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i = this.f4792b;
        sb.append(i != -1 ? i != 0 ? String.valueOf(i) : "RESULT_CANCELED" : "RESULT_OK");
        sb.append(", data=");
        sb.append(this.f4793c);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC1547i.m3505e("dest", parcel);
        parcel.writeInt(this.f4792b);
        Intent intent = this.f4793c;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }
}
