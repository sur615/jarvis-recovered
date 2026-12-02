package p077V;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p033I0.C0329b;

/* renamed from: V.k */
/* loaded from: classes.dex */
public final class C0786k extends View.BaseSavedState {
    public static final Parcelable.Creator<C0786k> CREATOR = new C0329b(1);

    /* renamed from: b */
    public int f2598b;

    public final String toString() {
        return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f2598b + "}";
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f2598b);
    }
}
