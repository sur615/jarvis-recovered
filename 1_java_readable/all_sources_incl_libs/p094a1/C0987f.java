package p094a1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1297z;
import com.google.crypto.tink.shaded.protobuf.C1231F;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1277n;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p026G1.C0247h;
import p117g0.AbstractC1401b;
import p122h1.AbstractC1454d;
import p122h1.AbstractC1470t;
import p140m1.C1709W;
import p140m1.C1711Y;
import p140m1.C1716b0;
import p140m1.C1720d0;
import p140m1.C1722e0;
import p140m1.C1724f0;
import p140m1.C1726g0;
import p140m1.EnumC1710X;
import p140m1.EnumC1748r0;

/* renamed from: a1.f */
/* loaded from: classes.dex */
public final class C0987f {

    /* renamed from: c */
    public static final C0987f f3236c;

    /* renamed from: d */
    public static final C0987f f3237d;

    /* renamed from: e */
    public static final C0987f f3238e;

    /* renamed from: a */
    public final /* synthetic */ int f3239a;

    /* renamed from: b */
    public final Object f3240b;

    static {
        int i = 0;
        f3236c = new C0987f(i, "ENABLED");
        f3237d = new C0987f(i, "DISABLED");
        f3238e = new C0987f(i, "DESTROYED");
    }

    public /* synthetic */ C0987f(int i, Object obj) {
        this.f3239a = i;
        this.f3240b = obj;
    }

    /* renamed from: a */
    public synchronized void m2073a(C1716b0 c1716b0) {
        C1724f0 m2074b;
        synchronized (this) {
            m2074b = m2074b(AbstractC0995n.m2087d(c1716b0), c1716b0.m3867C());
        }
        C1720d0 c1720d0 = (C1720d0) this.f3240b;
        c1720d0.m2988e();
        C1726g0.m3894z((C1726g0) c1720d0.f4579c, m2074b);
    }

    /* renamed from: b */
    public synchronized C1724f0 m2074b(C1711Y c1711y, EnumC1748r0 enumC1748r0) {
        int m3448a;
        synchronized (this) {
            m3448a = AbstractC1470t.m3448a();
            while (m2076d(m3448a)) {
                m3448a = AbstractC1470t.m3448a();
            }
        }
        return (C1724f0) r1.m2985b();
        if (enumC1748r0 == EnumC1748r0.UNKNOWN_PREFIX) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        C1722e0 m3882H = C1724f0.m3882H();
        m3882H.m2988e();
        C1724f0.m3883y((C1724f0) m3882H.f4579c, c1711y);
        m3882H.m2988e();
        C1724f0.m3881B((C1724f0) m3882H.f4579c, m3448a);
        m3882H.m2988e();
        C1724f0.m3880A((C1724f0) m3882H.f4579c);
        m3882H.m2988e();
        C1724f0.m3884z((C1724f0) m3882H.f4579c, enumC1748r0);
        return (C1724f0) m3882H.m2985b();
    }

    /* renamed from: c */
    public synchronized C0247h m2075c() {
        return C0247h.m588j((C1726g0) ((C1720d0) this.f3240b).m2985b());
    }

    /* renamed from: d */
    public synchronized boolean m2076d(int i) {
        Iterator it = Collections.unmodifiableList(((C1726g0) ((C1720d0) this.f3240b).f4579c).m3897C()).iterator();
        while (it.hasNext()) {
            if (((C1724f0) it.next()).m3886D() == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public C1711Y m2077e(AbstractC1269j abstractC1269j) {
        AbstractC1454d abstractC1454d = (AbstractC1454d) this.f3240b;
        try {
            AbstractC1401b mo2501n = abstractC1454d.mo2501n();
            AbstractC1251a mo2493c = mo2501n.mo2493c(abstractC1269j);
            mo2501n.mo2494d(mo2493c);
            AbstractC1251a mo2491a = mo2501n.mo2491a(mo2493c);
            C1709W m3847F = C1711Y.m3847F();
            String mo2500l = abstractC1454d.mo2500l();
            m3847F.m2988e();
            C1711Y.m3848y((C1711Y) m3847F.f4579c, mo2500l);
            try {
                int mo2777b = ((AbstractC1297z) mo2491a).mo2777b(null);
                byte[] bArr = new byte[mo2777b];
                C1277n c1277n = new C1277n(mo2777b, bArr);
                mo2491a.mo2781f(c1277n);
                if (c1277n.f4553c - c1277n.f4554d != 0) {
                    throw new IllegalStateException("Did not write as much data as expected.");
                }
                C1267i c1267i = new C1267i(bArr);
                m3847F.m2988e();
                C1711Y.m3849z((C1711Y) m3847F.f4579c, c1267i);
                EnumC1710X mo2502o = abstractC1454d.mo2502o();
                m3847F.m2988e();
                C1711Y.m3845A((C1711Y) m3847F.f4579c, mo2502o);
                return (C1711Y) m3847F.m2985b();
            } catch (IOException e) {
                throw new RuntimeException(mo2491a.m2778c("ByteString"), e);
            }
        } catch (C1231F e3) {
            throw new GeneralSecurityException("Unexpected proto", e3);
        }
    }

    public String toString() {
        switch (this.f3239a) {
            case 0:
                return (String) this.f3240b;
            default:
                return super.toString();
        }
    }

    public C0987f(AbstractC1454d abstractC1454d, Class cls) {
        this.f3239a = 2;
        if (((Map) abstractC1454d.f5377c).keySet().contains(cls) || Void.class.equals(cls)) {
            this.f3240b = abstractC1454d;
            return;
        }
        throw new IllegalArgumentException("Given internalKeyMananger " + abstractC1454d.toString() + " does not support primitive class " + cls.getName());
    }
}
