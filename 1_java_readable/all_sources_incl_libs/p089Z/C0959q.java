package p089Z;

import java.nio.ByteBuffer;
import p093a0.C0980a;

/* renamed from: Z.q */
/* loaded from: classes.dex */
public final class C0959q {

    /* renamed from: a */
    public int f3157a = 1;

    /* renamed from: b */
    public final C0962t f3158b;

    /* renamed from: c */
    public C0962t f3159c;

    /* renamed from: d */
    public C0962t f3160d;

    /* renamed from: e */
    public int f3161e;

    /* renamed from: f */
    public int f3162f;

    public C0959q(C0962t c0962t) {
        this.f3158b = c0962t;
        this.f3159c = c0962t;
    }

    /* renamed from: a */
    public final void m1973a() {
        this.f3157a = 1;
        this.f3159c = this.f3158b;
        this.f3162f = 0;
    }

    /* renamed from: b */
    public final boolean m1974b() {
        C0980a m1985c = this.f3159c.f3173b.m1985c();
        int m1132a = m1985c.m1132a(6);
        return !(m1132a == 0 || ((ByteBuffer) m1985c.f1907e).get(m1132a + m1985c.f1904b) == 0) || this.f3161e == 65039;
    }
}
