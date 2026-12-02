package p004B;

import android.os.Parcel;
import android.os.Parcelable;
import com.sun.jna.Platform;
import p017E0.C0180g;
import p021F0.C0217b;
import p052O0.C0486a;
import p078V0.C0798d;
import p083X.AbstractC0876b;
import p084X0.C0878B;
import p135l0.C1609e0;
import p141n.C1814a1;

/* renamed from: B.g */
/* loaded from: classes.dex */
public final class C0037g implements Parcelable.ClassLoaderCreator {

    /* renamed from: a */
    public final /* synthetic */ int f113a;

    public /* synthetic */ C0037g(int i) {
        this.f113a = i;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f113a) {
            case 0:
                return new C0038h(parcel, classLoader);
            case 1:
                return new C0180g(parcel, classLoader);
            case 2:
                return new C0217b(parcel, classLoader);
            case 3:
                return new C0486a(parcel, classLoader);
            case 4:
                return new C0798d(parcel, classLoader);
            case 5:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC0876b.f2923c;
                }
                throw new IllegalStateException("superState must be null");
            case 6:
                return new C0878B(parcel, classLoader);
            case Platform.AIX /* 7 */:
                return new C1609e0(parcel, classLoader);
            default:
                return new C1814a1(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f113a) {
            case 0:
                return new C0038h[i];
            case 1:
                return new C0180g[i];
            case 2:
                return new C0217b[i];
            case 3:
                return new C0486a[i];
            case 4:
                return new C0798d[i];
            case 5:
                return new AbstractC0876b[i];
            case 6:
                return new C0878B[i];
            case Platform.AIX /* 7 */:
                return new C1609e0[i];
            default:
                return new C1814a1[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f113a) {
            case 0:
                return new C0038h(parcel, null);
            case 1:
                return new C0180g(parcel, (ClassLoader) null);
            case 2:
                return new C0217b(parcel, null);
            case 3:
                return new C0486a(parcel, null);
            case 4:
                return new C0798d(parcel, (ClassLoader) null);
            case 5:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC0876b.f2923c;
                }
                throw new IllegalStateException("superState must be null");
            case 6:
                return new C0878B(parcel, null);
            case Platform.AIX /* 7 */:
                return new C1609e0(parcel, null);
            default:
                return new C1814a1(parcel, null);
        }
    }
}
