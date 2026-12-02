package p105d;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC1547i;
import p033I0.C0329b;

/* renamed from: d.i */
/* loaded from: classes.dex */
public final class C1328i implements Parcelable {
    public static final Parcelable.Creator<C1328i> CREATOR = new C0329b(6);

    /* renamed from: b */
    public final IntentSender f4807b;

    /* renamed from: c */
    public final Intent f4808c;

    /* renamed from: d */
    public final int f4809d;

    /* renamed from: e */
    public final int f4810e;

    public C1328i(IntentSender intentSender, Intent intent, int i, int i3) {
        this.f4807b = intentSender;
        this.f4808c = intent;
        this.f4809d = i;
        this.f4810e = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC1547i.m3505e("dest", parcel);
        parcel.writeParcelable(this.f4807b, i);
        parcel.writeParcelable(this.f4808c, i);
        parcel.writeInt(this.f4809d);
        parcel.writeInt(this.f4810e);
    }
}
