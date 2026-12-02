package p033I0;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p010C1.AbstractC0087a;

/* renamed from: I0.c */
/* loaded from: classes.dex */
public final class C0330c extends View.BaseSavedState {
    public static final Parcelable.Creator<C0330c> CREATOR = new C0329b(0);

    /* renamed from: b */
    public int f1135b;

    public final String toString() {
        StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" CheckedState=");
        int i = this.f1135b;
        return AbstractC0087a.m243p(sb, i != 1 ? i != 2 ? "unchecked" : "indeterminate" : "checked", "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Integer.valueOf(this.f1135b));
    }
}
