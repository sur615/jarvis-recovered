package p125i1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p117g0.AbstractC1401b;
import p122h1.C1453c;
import p140m1.C1713a;
import p140m1.C1715b;
import p140m1.C1717c;
import p140m1.C1719d;
import p140m1.C1721e;
import p140m1.C1723f;
import p143n1.AbstractC1887m;

/* renamed from: i1.b */
/* loaded from: classes.dex */
public final class C1474b extends AbstractC1401b {
    @Override // p117g0.AbstractC1401b
    /* renamed from: a */
    public final AbstractC1251a mo2491a(AbstractC1251a abstractC1251a) {
        C1719d c1719d = (C1719d) abstractC1251a;
        C1713a m3855E = C1715b.m3855E();
        m3855E.m2988e();
        C1715b.m3857y((C1715b) m3855E.f4579c);
        byte[] m4144a = AbstractC1887m.m4144a(c1719d.m3874A());
        C1267i m2849h = AbstractC1269j.m2849h(0, m4144a.length, m4144a);
        m3855E.m2988e();
        C1715b.m3858z((C1715b) m3855E.f4579c, m2849h);
        C1723f m3875B = c1719d.m3875B();
        m3855E.m2988e();
        C1715b.m3854A((C1715b) m3855E.f4579c, m3875B);
        return (C1715b) m3855E.m2985b();
    }

    @Override // p117g0.AbstractC1401b
    /* renamed from: b */
    public final Map mo2492b() {
        HashMap hashMap = new HashMap();
        C1717c m3870C = C1719d.m3870C();
        m3870C.m2988e();
        C1719d.m3872y((C1719d) m3870C.f4579c);
        C1721e m3876B = C1723f.m3876B();
        m3876B.m2988e();
        C1723f.m3877y((C1723f) m3876B.f4579c);
        C1723f c1723f = (C1723f) m3876B.m2985b();
        m3870C.m2988e();
        C1719d.m3873z((C1719d) m3870C.f4579c, c1723f);
        hashMap.put("AES_CMAC", new C1453c((C1719d) m3870C.m2985b(), 1));
        C1717c m3870C2 = C1719d.m3870C();
        m3870C2.m2988e();
        C1719d.m3872y((C1719d) m3870C2.f4579c);
        C1721e m3876B2 = C1723f.m3876B();
        m3876B2.m2988e();
        C1723f.m3877y((C1723f) m3876B2.f4579c);
        C1723f c1723f2 = (C1723f) m3876B2.m2985b();
        m3870C2.m2988e();
        C1719d.m3873z((C1719d) m3870C2.f4579c, c1723f2);
        hashMap.put("AES256_CMAC", new C1453c((C1719d) m3870C2.m2985b(), 1));
        C1717c m3870C3 = C1719d.m3870C();
        m3870C3.m2988e();
        C1719d.m3872y((C1719d) m3870C3.f4579c);
        C1721e m3876B3 = C1723f.m3876B();
        m3876B3.m2988e();
        C1723f.m3877y((C1723f) m3876B3.f4579c);
        C1723f c1723f3 = (C1723f) m3876B3.m2985b();
        m3870C3.m2988e();
        C1719d.m3873z((C1719d) m3870C3.f4579c, c1723f3);
        hashMap.put("AES256_CMAC_RAW", new C1453c((C1719d) m3870C3.m2985b(), 3));
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // p117g0.AbstractC1401b
    /* renamed from: c */
    public final AbstractC1251a mo2493c(AbstractC1269j abstractC1269j) {
        return C1719d.m3871D(abstractC1269j, C1285r.m2953a());
    }

    @Override // p117g0.AbstractC1401b
    /* renamed from: d */
    public final void mo2494d(AbstractC1251a abstractC1251a) {
        C1719d c1719d = (C1719d) abstractC1251a;
        C1475c.m3453t(c1719d.m3875B());
        if (c1719d.m3874A() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}
