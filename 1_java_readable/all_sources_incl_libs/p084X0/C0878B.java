package p084X0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import p004B.C0037g;
import p083X.AbstractC0876b;

/* renamed from: X0.B */
/* loaded from: classes.dex */
public final class C0878B extends AbstractC0876b {
    public static final Parcelable.Creator<C0878B> CREATOR = new C0037g(6);

    /* renamed from: d */
    public CharSequence f2925d;

    /* renamed from: e */
    public boolean f2926e;

    public C0878B(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2925d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2926e = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f2925d) + "}";
    }

    @Override // p083X.AbstractC0876b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        TextUtils.writeToParcel(this.f2925d, parcel, i);
        parcel.writeInt(this.f2926e ? 1 : 0);
    }
}
