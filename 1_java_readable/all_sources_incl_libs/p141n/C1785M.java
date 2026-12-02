package p141n;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p033I0.C0329b;

/* renamed from: n.M */
/* loaded from: classes.dex */
public final class C1785M extends View.BaseSavedState {
    public static final Parcelable.Creator<C1785M> CREATOR = new C0329b(15);

    /* renamed from: b */
    public boolean f6243b;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f6243b ? (byte) 1 : (byte) 0);
    }
}
