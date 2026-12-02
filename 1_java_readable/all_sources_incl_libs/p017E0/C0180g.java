package p017E0;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p004B.C0037g;
import p083X.AbstractC0876b;

/* renamed from: E0.g */
/* loaded from: classes.dex */
public final class C0180g extends AbstractC0876b {
    public static final Parcelable.Creator<C0180g> CREATOR = new C0037g(1);

    /* renamed from: d */
    public final int f655d;

    /* renamed from: e */
    public final int f656e;

    /* renamed from: f */
    public final boolean f657f;

    /* renamed from: g */
    public final boolean f658g;

    /* renamed from: h */
    public final boolean f659h;

    public C0180g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f655d = parcel.readInt();
        this.f656e = parcel.readInt();
        this.f657f = parcel.readInt() == 1;
        this.f658g = parcel.readInt() == 1;
        this.f659h = parcel.readInt() == 1;
    }

    @Override // p083X.AbstractC0876b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f655d);
        parcel.writeInt(this.f656e);
        parcel.writeInt(this.f657f ? 1 : 0);
        parcel.writeInt(this.f658g ? 1 : 0);
        parcel.writeInt(this.f659h ? 1 : 0);
    }

    public C0180g(AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
        super(absSavedState);
        this.f655d = bottomSheetBehavior.f4073L;
        this.f656e = bottomSheetBehavior.f4096e;
        this.f657f = bottomSheetBehavior.f4090b;
        this.f658g = bottomSheetBehavior.f4070I;
        this.f659h = bottomSheetBehavior.f4071J;
    }
}
