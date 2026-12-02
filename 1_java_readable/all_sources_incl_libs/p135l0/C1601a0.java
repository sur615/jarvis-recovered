package p135l0;

import android.util.SparseArray;
import java.util.Set;

/* renamed from: l0.a0 */
/* loaded from: classes.dex */
public final class C1601a0 {

    /* renamed from: a */
    public SparseArray f5705a;

    /* renamed from: b */
    public int f5706b;

    /* renamed from: c */
    public Set f5707c;

    /* renamed from: a */
    public final C1599Z m3599a(int i) {
        SparseArray sparseArray = this.f5705a;
        C1599Z c1599z = (C1599Z) sparseArray.get(i);
        if (c1599z != null) {
            return c1599z;
        }
        C1599Z c1599z2 = new C1599Z();
        sparseArray.put(i, c1599z2);
        return c1599z2;
    }
}
