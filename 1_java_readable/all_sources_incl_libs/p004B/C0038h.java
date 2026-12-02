package p004B;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import p083X.AbstractC0876b;

/* renamed from: B.h */
/* loaded from: classes.dex */
public final class C0038h extends AbstractC0876b {
    public static final Parcelable.Creator<C0038h> CREATOR = new C0037g(0);

    /* renamed from: d */
    public SparseArray f114d;

    public C0038h(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        int[] iArr = new int[readInt];
        parcel.readIntArray(iArr);
        Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
        this.f114d = new SparseArray(readInt);
        for (int i = 0; i < readInt; i++) {
            this.f114d.append(iArr[i], readParcelableArray[i]);
        }
    }

    @Override // p083X.AbstractC0876b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        SparseArray sparseArray = this.f114d;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = this.f114d.keyAt(i3);
            parcelableArr[i3] = (Parcelable) this.f114d.valueAt(i3);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i);
    }
}
