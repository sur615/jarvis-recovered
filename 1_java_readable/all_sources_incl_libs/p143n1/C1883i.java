package p143n1;

import p110e1.AbstractC1389a;
import p127j0.C1501d;

/* renamed from: n1.i */
/* loaded from: classes.dex */
public final class C1883i {

    /* renamed from: b */
    public static final C1883i f6511b = new C1883i(new C1501d(4));

    /* renamed from: c */
    public static final C1883i f6512c = new C1883i(new C1501d(8));

    /* renamed from: a */
    public final C1882h f6513a;

    static {
        new C1883i(new C1501d(10));
        new C1883i(new C1501d(9));
        new C1883i(new C1501d(5));
        new C1883i(new C1501d(7));
        new C1883i(new C1501d(6));
    }

    public C1883i(C1501d c1501d) {
        if (AbstractC1389a.f5088b.get()) {
            this.f6513a = new C1882h(c1501d, 2);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.f6513a = new C1882h(c1501d, 0);
        } else {
            this.f6513a = new C1882h(c1501d, 1);
        }
    }
}
