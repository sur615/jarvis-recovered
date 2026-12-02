package p174v1;

import p162s1.C2023a;

/* renamed from: v1.b */
/* loaded from: classes.dex */
public abstract class AbstractC2211b {

    /* renamed from: a */
    public static final boolean f7267a;

    /* renamed from: b */
    public static final C2023a f7268b;

    /* renamed from: c */
    public static final C2023a f7269c;

    /* renamed from: d */
    public static final C2023a f7270d;

    static {
        boolean z2;
        try {
            Class.forName("java.sql.Date");
            z2 = true;
        } catch (ClassNotFoundException unused) {
            z2 = false;
        }
        f7267a = z2;
        if (z2) {
            f7268b = C2210a.f7262c;
            f7269c = C2210a.f7263d;
            f7270d = C2210a.f7264e;
        } else {
            f7268b = null;
            f7269c = null;
            f7270d = null;
        }
    }
}
