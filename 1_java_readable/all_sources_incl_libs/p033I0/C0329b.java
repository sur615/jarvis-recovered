package p033I0;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.RoomSQLiteQuery;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.material.datepicker.C1194b;
import com.google.android.material.datepicker.C1196d;
import com.google.android.material.datepicker.C1205m;
import com.sun.jna.Platform;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC1547i;
import p077V.C0786k;
import p105d.C1320a;
import p105d.C1328i;
import p106d0.C1334F;
import p106d0.C1338J;
import p106d0.C1342N;
import p106d0.C1351b;
import p106d0.C1352c;
import p135l0.C1579E;
import p135l0.C1635r0;
import p135l0.C1637s0;
import p141n.C1785M;

/* renamed from: I0.b */
/* loaded from: classes.dex */
public final class C0329b implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f1134a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1134a) {
            case 0:
                C0330c c0330c = new C0330c(parcel);
                c0330c.f1135b = ((Integer) parcel.readValue(C0330c.class.getClassLoader())).intValue();
                return c0330c;
            case 1:
                C0786k c0786k = new C0786k(parcel);
                c0786k.f2598b = parcel.readInt();
                return c0786k;
            case 2:
                return new C1194b((C1205m) parcel.readParcelable(C1205m.class.getClassLoader()), (C1205m) parcel.readParcelable(C1205m.class.getClassLoader()), (C1196d) parcel.readParcelable(C1196d.class.getClassLoader()), (C1205m) parcel.readParcelable(C1205m.class.getClassLoader()), parcel.readInt());
            case 3:
                return new C1196d(parcel.readLong());
            case 4:
                return C1205m.m2614a(parcel.readInt(), parcel.readInt());
            case 5:
                AbstractC1547i.m3505e("parcel", parcel);
                return new C1320a(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
            case 6:
                AbstractC1547i.m3505e("inParcel", parcel);
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                AbstractC1547i.m3502b(readParcelable);
                return new C1328i((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case Platform.AIX /* 7 */:
                return new C1351b(parcel);
            case Platform.ANDROID /* 8 */:
                return new C1352c(parcel);
            case Platform.GNU /* 9 */:
                C1334F c1334f = new C1334F();
                c1334f.f4818b = parcel.readString();
                c1334f.f4819c = parcel.readInt();
                return c1334f;
            case 10:
                C1338J c1338j = new C1338J();
                c1338j.f4865f = null;
                c1338j.f4866g = new ArrayList();
                c1338j.f4867h = new ArrayList();
                c1338j.f4861b = parcel.createStringArrayList();
                c1338j.f4862c = parcel.createStringArrayList();
                c1338j.f4863d = (C1351b[]) parcel.createTypedArray(C1351b.CREATOR);
                c1338j.f4864e = parcel.readInt();
                c1338j.f4865f = parcel.readString();
                c1338j.f4866g = parcel.createStringArrayList();
                c1338j.f4867h = parcel.createTypedArrayList(C1352c.CREATOR);
                c1338j.f4868i = parcel.createTypedArrayList(C1334F.CREATOR);
                return c1338j;
            case Platform.NETBSD /* 11 */:
                return new C1342N(parcel);
            case 12:
                C1579E c1579e = new C1579E();
                c1579e.f5634b = parcel.readInt();
                c1579e.f5635c = parcel.readInt();
                c1579e.f5636d = parcel.readInt() == 1;
                return c1579e;
            case 13:
                C1635r0 c1635r0 = new C1635r0();
                c1635r0.f5869b = parcel.readInt();
                c1635r0.f5870c = parcel.readInt();
                c1635r0.f5872e = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    c1635r0.f5871d = iArr;
                    parcel.readIntArray(iArr);
                }
                return c1635r0;
            case 14:
                C1637s0 c1637s0 = new C1637s0();
                c1637s0.f5877b = parcel.readInt();
                c1637s0.f5878c = parcel.readInt();
                int readInt2 = parcel.readInt();
                c1637s0.f5879d = readInt2;
                if (readInt2 > 0) {
                    int[] iArr2 = new int[readInt2];
                    c1637s0.f5880e = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int readInt3 = parcel.readInt();
                c1637s0.f5881f = readInt3;
                if (readInt3 > 0) {
                    int[] iArr3 = new int[readInt3];
                    c1637s0.f5882g = iArr3;
                    parcel.readIntArray(iArr3);
                }
                c1637s0.f5884i = parcel.readInt() == 1;
                c1637s0.f5885j = parcel.readInt() == 1;
                c1637s0.f5886k = parcel.readInt() == 1;
                c1637s0.f5883h = parcel.readArrayList(C1635r0.class.getClassLoader());
                return c1637s0;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                C1785M c1785m = new C1785M(parcel);
                c1785m.f6243b = parcel.readByte() != 0;
                return c1785m;
            default:
                return new ParcelImpl(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f1134a) {
            case 0:
                return new C0330c[i];
            case 1:
                return new C0786k[i];
            case 2:
                return new C1194b[i];
            case 3:
                return new C1196d[i];
            case 4:
                return new C1205m[i];
            case 5:
                return new C1320a[i];
            case 6:
                return new C1328i[i];
            case Platform.AIX /* 7 */:
                return new C1351b[i];
            case Platform.ANDROID /* 8 */:
                return new C1352c[i];
            case Platform.GNU /* 9 */:
                return new C1334F[i];
            case 10:
                return new C1338J[i];
            case Platform.NETBSD /* 11 */:
                return new C1342N[i];
            case 12:
                return new C1579E[i];
            case 13:
                return new C1635r0[i];
            case 14:
                return new C1637s0[i];
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                return new C1785M[i];
            default:
                return new ParcelImpl[i];
        }
    }
}
