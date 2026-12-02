package p039J2;

import kotlin.jvm.internal.AbstractC1547i;
import p062Q2.C0689k;
import p075U0.C0752e;

/* renamed from: J2.b */
/* loaded from: classes.dex */
public final class C0379b {

    /* renamed from: d */
    public static final C0689k f1324d;

    /* renamed from: e */
    public static final C0689k f1325e;

    /* renamed from: f */
    public static final C0689k f1326f;

    /* renamed from: g */
    public static final C0689k f1327g;

    /* renamed from: h */
    public static final C0689k f1328h;

    /* renamed from: i */
    public static final C0689k f1329i;

    /* renamed from: a */
    public final C0689k f1330a;

    /* renamed from: b */
    public final C0689k f1331b;

    /* renamed from: c */
    public final int f1332c;

    static {
        C0689k c0689k = C0689k.f2307e;
        f1324d = C0752e.m1616k(":");
        f1325e = C0752e.m1616k(":status");
        f1326f = C0752e.m1616k(":method");
        f1327g = C0752e.m1616k(":path");
        f1328h = C0752e.m1616k(":scheme");
        f1329i = C0752e.m1616k(":authority");
    }

    public C0379b(C0689k c0689k, C0689k c0689k2) {
        AbstractC1547i.m3505e("name", c0689k);
        AbstractC1547i.m3505e("value", c0689k2);
        this.f1330a = c0689k;
        this.f1331b = c0689k2;
        this.f1332c = c0689k2.mo1489c() + c0689k.mo1489c() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0379b)) {
            return false;
        }
        C0379b c0379b = (C0379b) obj;
        return AbstractC1547i.m3501a(this.f1330a, c0379b.f1330a) && AbstractC1547i.m3501a(this.f1331b, c0379b.f1331b);
    }

    public final int hashCode() {
        return this.f1331b.hashCode() + (this.f1330a.hashCode() * 31);
    }

    public final String toString() {
        return this.f1330a.m1496j() + ": " + this.f1331b.m1496j();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0379b(String str, String str2) {
        this(C0752e.m1616k(str), C0752e.m1616k(str2));
        AbstractC1547i.m3505e("name", str);
        AbstractC1547i.m3505e("value", str2);
        C0689k c0689k = C0689k.f2307e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0379b(C0689k c0689k, String str) {
        this(c0689k, C0752e.m1616k(str));
        AbstractC1547i.m3505e("name", c0689k);
        AbstractC1547i.m3505e("value", str);
        C0689k c0689k2 = C0689k.f2307e;
    }
}
