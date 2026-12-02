package p122h1;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p004B.C0040j;
import p085X1.C0906b;
import p094a1.AbstractC0983b;
import p140m1.EnumC1710X;
import p147o1.C1907a;

/* renamed from: h1.i */
/* loaded from: classes.dex */
public final class C1459i {

    /* renamed from: b */
    public static final C1459i f5383b = new C1459i();

    /* renamed from: a */
    public final AtomicReference f5384a = new AtomicReference(new C1469s(new C0040j(10)));

    /* renamed from: a */
    public final AbstractC0983b m3426a(C1465o c1465o) {
        AtomicReference atomicReference = this.f5384a;
        C1469s c1469s = (C1469s) atomicReference.get();
        c1469s.getClass();
        C1907a c1907a = (C1907a) c1465o.f5394b;
        if (!c1469s.f5405b.containsKey(new C1467q(C1465o.class, c1907a))) {
            try {
                C1455e c1455e = new C1455e();
                ((EnumC1710X) c1465o.f5396d).ordinal();
                return c1455e;
            } catch (GeneralSecurityException e) {
                throw new C0906b("Creating a LegacyProtoKey failed", e);
            }
        }
        C1469s c1469s2 = (C1469s) atomicReference.get();
        c1469s2.getClass();
        C1467q c1467q = new C1467q(C1465o.class, c1907a);
        HashMap hashMap = c1469s2.f5405b;
        if (hashMap.containsKey(c1467q)) {
            return ((C1451a) hashMap.get(c1467q)).f5371b.m363b(c1465o);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + c1467q + " available");
    }

    /* renamed from: b */
    public final synchronized void m3427b(C1451a c1451a) {
        C0040j c0040j = new C0040j((C1469s) this.f5384a.get());
        c0040j.m129C(c1451a);
        this.f5384a.set(new C1469s(c0040j));
    }

    /* renamed from: c */
    public final synchronized void m3428c(C1452b c1452b) {
        C0040j c0040j = new C0040j((C1469s) this.f5384a.get());
        c0040j.m130D(c1452b);
        this.f5384a.set(new C1469s(c0040j));
    }

    /* renamed from: d */
    public final synchronized void m3429d(C1460j c1460j) {
        C0040j c0040j = new C0040j((C1469s) this.f5384a.get());
        c0040j.m131E(c1460j);
        this.f5384a.set(new C1469s(c0040j));
    }

    /* renamed from: e */
    public final synchronized void m3430e(C1461k c1461k) {
        C0040j c0040j = new C0040j((C1469s) this.f5384a.get());
        c0040j.m132F(c1461k);
        this.f5384a.set(new C1469s(c0040j));
    }
}
