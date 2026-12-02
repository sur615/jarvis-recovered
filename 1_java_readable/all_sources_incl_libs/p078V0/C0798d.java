package p078V0;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;
import p004B.C0037g;
import p083X.AbstractC0876b;

/* renamed from: V0.d */
/* loaded from: classes.dex */
public final class C0798d extends AbstractC0876b {
    public static final Parcelable.Creator<C0798d> CREATOR = new C0037g(4);

    /* renamed from: d */
    public final int f2613d;

    public C0798d(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2613d = parcel.readInt();
    }

    @Override // p083X.AbstractC0876b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f2613d);
    }

    public C0798d(AbsSavedState absSavedState, SideSheetBehavior sideSheetBehavior) {
        super(absSavedState);
        this.f2613d = sideSheetBehavior.f4301h;
    }
}
