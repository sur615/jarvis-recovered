package p098b1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.sun.jna.Platform;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p010C1.AbstractC0087a;
import p094a1.InterfaceC0991j;
import p117g0.AbstractC1401b;
import p122h1.AbstractC1454d;
import p122h1.C1453c;
import p125i1.C1475c;
import p140m1.C1688A;
import p140m1.C1689B;
import p140m1.C1691D;
import p140m1.C1692E;
import p140m1.C1693F;
import p140m1.C1694G;
import p140m1.C1695H;
import p140m1.C1696I;
import p140m1.C1697J;
import p140m1.C1699L;
import p140m1.C1703P;
import p140m1.C1704Q;
import p140m1.C1706T;
import p140m1.C1708V;
import p140m1.C1725g;
import p140m1.C1727h;
import p140m1.C1731j;
import p140m1.C1733k;
import p140m1.C1735l;
import p140m1.C1736l0;
import p140m1.C1738m0;
import p140m1.C1739n;
import p140m1.C1740n0;
import p140m1.C1742o0;
import p140m1.C1743p;
import p140m1.C1744p0;
import p140m1.C1745q;
import p140m1.C1746q0;
import p140m1.C1747r;
import p140m1.C1751t;
import p140m1.C1752t0;
import p140m1.C1754u0;
import p140m1.C1755v;
import p140m1.C1756v0;
import p140m1.C1757w;
import p140m1.C1758x;
import p140m1.C1760z;
import p140m1.EnumC1702O;
import p143n1.AbstractC1887m;
import p143n1.AbstractC1888n;
import p143n1.InterfaceC1884j;

/* renamed from: b1.g */
/* loaded from: classes.dex */
public final class C1148g extends AbstractC1401b {

    /* renamed from: b */
    public final /* synthetic */ int f3947b = 0;

    /* renamed from: c */
    public final /* synthetic */ AbstractC1454d f3948c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1149h c1149h, byte b3, boolean z2) {
        super(C1740n0.class);
        this.f3948c = c1149h;
    }

    @Override // p117g0.AbstractC1401b
    /* renamed from: a */
    public final AbstractC1251a mo2491a(AbstractC1251a abstractC1251a) {
        switch (this.f3947b) {
            case 0:
                C1731j c1731j = (C1731j) abstractC1251a;
                C1147f[] c1147fArr = {new C1147f(InterfaceC1884j.class, 1)};
                HashMap hashMap = new HashMap();
                for (C1147f c1147f : c1147fArr) {
                    boolean containsKey = hashMap.containsKey(c1147f.f3945a);
                    Class cls = c1147f.f3945a;
                    if (containsKey) {
                        throw new IllegalArgumentException(AbstractC0087a.m240m(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    hashMap.put(cls, c1147f);
                }
                if (c1147fArr.length > 0) {
                    Class cls2 = c1147fArr[0].f3945a;
                }
                Collections.unmodifiableMap(hashMap);
                C1739n m3911A = c1731j.m3911A();
                C1733k m3925F = C1735l.m3925F();
                C1743p m3942C = m3911A.m3942C();
                m3925F.m2988e();
                C1735l.m3927z((C1735l) m3925F.f4579c, m3942C);
                byte[] m4144a = AbstractC1887m.m4144a(m3911A.m3941B());
                C1267i m2849h = AbstractC1269j.m2849h(0, m4144a.length, m4144a);
                m3925F.m2988e();
                C1735l.m3923A((C1735l) m3925F.f4579c, m2849h);
                m3925F.m2988e();
                C1735l.m3926y((C1735l) m3925F.f4579c);
                C1735l c1735l = (C1735l) m3925F.m2985b();
                C1147f[] c1147fArr2 = {new C1147f(InterfaceC0991j.class, 11)};
                HashMap hashMap2 = new HashMap();
                for (C1147f c1147f2 : c1147fArr2) {
                    boolean containsKey2 = hashMap2.containsKey(c1147f2.f3945a);
                    Class cls3 = c1147f2.f3945a;
                    if (containsKey2) {
                        throw new IllegalArgumentException(AbstractC0087a.m240m(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    hashMap2.put(cls3, c1147f2);
                }
                if (c1147fArr2.length > 0) {
                    Class cls4 = c1147fArr2[0].f3945a;
                }
                Collections.unmodifiableMap(hashMap2);
                C1706T m3912B = c1731j.m3912B();
                C1703P m3825F = C1704Q.m3825F();
                m3825F.m2988e();
                C1704Q.m3827y((C1704Q) m3825F.f4579c);
                C1708V m3838C = m3912B.m3838C();
                m3825F.m2988e();
                C1704Q.m3828z((C1704Q) m3825F.f4579c, m3838C);
                byte[] m4144a2 = AbstractC1887m.m4144a(m3912B.m3837B());
                C1267i m2849h2 = AbstractC1269j.m2849h(0, m4144a2.length, m4144a2);
                m3825F.m2988e();
                C1704Q.m3823A((C1704Q) m3825F.f4579c, m2849h2);
                C1704Q c1704q = (C1704Q) m3825F.m2985b();
                C1725g m3900E = C1727h.m3900E();
                m3900E.m2988e();
                C1727h.m3903z((C1727h) m3900E.f4579c, c1735l);
                m3900E.m2988e();
                C1727h.m3899A((C1727h) m3900E.f4579c, c1704q);
                ((C1149h) this.f3948c).getClass();
                m3900E.m2988e();
                C1727h.m3902y((C1727h) m3900E.f4579c);
                return (C1727h) m3900E.m2985b();
            case 1:
                C1751t c1751t = (C1751t) abstractC1251a;
                C1745q m3962E = C1747r.m3962E();
                byte[] m4144a3 = AbstractC1887m.m4144a(c1751t.m3975A());
                C1267i m2849h3 = AbstractC1269j.m2849h(0, m4144a3.length, m4144a3);
                m3962E.m2988e();
                C1747r.m3961A((C1747r) m3962E.f4579c, m2849h3);
                C1755v m3976B = c1751t.m3976B();
                m3962E.m2988e();
                C1747r.m3965z((C1747r) m3962E.f4579c, m3976B);
                ((C1149h) this.f3948c).getClass();
                m3962E.m2988e();
                C1747r.m3964y((C1747r) m3962E.f4579c);
                return (C1747r) m3962E.m2985b();
            case 2:
                C1757w m3989C = C1758x.m3989C();
                byte[] m4144a4 = AbstractC1887m.m4144a(((C1760z) abstractC1251a).m3998z());
                C1267i m2849h4 = AbstractC1269j.m2849h(0, m4144a4.length, m4144a4);
                m3989C.m2988e();
                C1758x.m3992z((C1758x) m3989C.f4579c, m2849h4);
                ((C1149h) this.f3948c).getClass();
                m3989C.m2988e();
                C1758x.m3991y((C1758x) m3989C.f4579c);
                return (C1758x) m3989C.m2985b();
            case 3:
                C1688A m3789C = C1689B.m3789C();
                byte[] m4144a5 = AbstractC1887m.m4144a(((C1691D) abstractC1251a).m3798z());
                C1267i m2849h5 = AbstractC1269j.m2849h(0, m4144a5.length, m4144a5);
                m3789C.m2988e();
                C1689B.m3792z((C1689B) m3789C.f4579c, m2849h5);
                ((C1149h) this.f3948c).getClass();
                m3789C.m2988e();
                C1689B.m3791y((C1689B) m3789C.f4579c);
                return (C1689B) m3789C.m2985b();
            case 4:
                C1696I m3809C = C1697J.m3809C();
                ((C1149h) this.f3948c).getClass();
                m3809C.m2988e();
                C1697J.m3811y((C1697J) m3809C.f4579c);
                byte[] m4144a6 = AbstractC1887m.m4144a(32);
                C1267i m2849h6 = AbstractC1269j.m2849h(0, m4144a6.length, m4144a6);
                m3809C.m2988e();
                C1697J.m3812z((C1697J) m3809C.f4579c, m2849h6);
                return (C1697J) m3809C.m2985b();
            case 5:
                C1736l0 m3931C = C1738m0.m3931C();
                m3931C.m2988e();
                C1738m0.m3934z((C1738m0) m3931C.f4579c, (C1740n0) abstractC1251a);
                ((C1149h) this.f3948c).getClass();
                m3931C.m2988e();
                C1738m0.m3933y((C1738m0) m3931C.f4579c);
                return (C1738m0) m3931C.m2985b();
            case 6:
                C1742o0 m3950C = C1744p0.m3950C();
                m3950C.m2988e();
                C1744p0.m3953z((C1744p0) m3950C.f4579c, (C1746q0) abstractC1251a);
                ((C1149h) this.f3948c).getClass();
                m3950C.m2988e();
                C1744p0.m3952y((C1744p0) m3950C.f4579c);
                return (C1744p0) m3950C.m2985b();
            case Platform.AIX /* 7 */:
                C1752t0 m3977C = C1754u0.m3977C();
                ((C1149h) this.f3948c).getClass();
                m3977C.m2988e();
                C1754u0.m3979y((C1754u0) m3977C.f4579c);
                byte[] m4144a7 = AbstractC1887m.m4144a(32);
                C1267i m2849h7 = AbstractC1269j.m2849h(0, m4144a7.length, m4144a7);
                m3977C.m2988e();
                C1754u0.m3980z((C1754u0) m3977C.f4579c, m2849h7);
                return (C1754u0) m3977C.m2985b();
            case Platform.ANDROID /* 8 */:
                C1692E m3799C = C1693F.m3799C();
                byte[] m4144a8 = AbstractC1887m.m4144a(((C1695H) abstractC1251a).m3808z());
                C1267i m2849h8 = AbstractC1269j.m2849h(0, m4144a8.length, m4144a8);
                m3799C.m2988e();
                C1693F.m3802z((C1693F) m3799C.f4579c, m2849h8);
                ((C1149h) this.f3948c).getClass();
                m3799C.m2988e();
                C1693F.m3801y((C1693F) m3799C.f4579c);
                return (C1693F) m3799C.m2985b();
            default:
                C1706T c1706t = (C1706T) abstractC1251a;
                C1703P m3825F2 = C1704Q.m3825F();
                ((C1475c) this.f3948c).getClass();
                m3825F2.m2988e();
                C1704Q.m3827y((C1704Q) m3825F2.f4579c);
                C1708V m3838C2 = c1706t.m3838C();
                m3825F2.m2988e();
                C1704Q.m3828z((C1704Q) m3825F2.f4579c, m3838C2);
                byte[] m4144a9 = AbstractC1887m.m4144a(c1706t.m3837B());
                C1267i m2849h9 = AbstractC1269j.m2849h(0, m4144a9.length, m4144a9);
                m3825F2.m2988e();
                C1704Q.m3823A((C1704Q) m3825F2.f4579c, m2849h9);
                return (C1704Q) m3825F2.m2985b();
        }
    }

    @Override // p117g0.AbstractC1401b
    /* renamed from: b */
    public Map mo2492b() {
        switch (this.f3947b) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put("AES128_CTR_HMAC_SHA256", C1149h.m2496t(16, 16, 1));
                hashMap.put("AES128_CTR_HMAC_SHA256_RAW", C1149h.m2496t(16, 16, 3));
                hashMap.put("AES256_CTR_HMAC_SHA256", C1149h.m2496t(32, 32, 1));
                hashMap.put("AES256_CTR_HMAC_SHA256_RAW", C1149h.m2496t(32, 32, 3));
                return Collections.unmodifiableMap(hashMap);
            case 1:
                HashMap hashMap2 = new HashMap();
                hashMap2.put("AES128_EAX", C1149h.m2495s(16, 1));
                hashMap2.put("AES128_EAX_RAW", C1149h.m2495s(16, 3));
                hashMap2.put("AES256_EAX", C1149h.m2495s(32, 1));
                hashMap2.put("AES256_EAX_RAW", C1149h.m2495s(32, 3));
                return Collections.unmodifiableMap(hashMap2);
            case 2:
                HashMap hashMap3 = new HashMap();
                hashMap3.put("AES128_GCM", C1149h.m2497u(16, 1));
                hashMap3.put("AES128_GCM_RAW", C1149h.m2497u(16, 3));
                hashMap3.put("AES256_GCM", C1149h.m2497u(32, 1));
                hashMap3.put("AES256_GCM_RAW", C1149h.m2497u(32, 3));
                return Collections.unmodifiableMap(hashMap3);
            case 3:
                HashMap hashMap4 = new HashMap();
                hashMap4.put("AES128_GCM_SIV", C1149h.m2498v(16, 1));
                hashMap4.put("AES128_GCM_SIV_RAW", C1149h.m2498v(16, 3));
                hashMap4.put("AES256_GCM_SIV", C1149h.m2498v(32, 1));
                hashMap4.put("AES256_GCM_SIV_RAW", C1149h.m2498v(32, 3));
                return Collections.unmodifiableMap(hashMap4);
            case 4:
                HashMap hashMap5 = new HashMap();
                hashMap5.put("CHACHA20_POLY1305", new C1453c(C1699L.m3815y(), 1));
                hashMap5.put("CHACHA20_POLY1305_RAW", new C1453c(C1699L.m3815y(), 3));
                return Collections.unmodifiableMap(hashMap5);
            case 5:
            case 6:
            default:
                return super.mo2492b();
            case Platform.AIX /* 7 */:
                HashMap hashMap6 = new HashMap();
                hashMap6.put("XCHACHA20_POLY1305", new C1453c(C1756v0.m3987y(), 1));
                hashMap6.put("XCHACHA20_POLY1305_RAW", new C1453c(C1756v0.m3987y(), 3));
                return Collections.unmodifiableMap(hashMap6);
            case Platform.ANDROID /* 8 */:
                HashMap hashMap7 = new HashMap();
                C1694G m3805A = C1695H.m3805A();
                m3805A.m2988e();
                C1695H.m3807y((C1695H) m3805A.f4579c);
                hashMap7.put("AES256_SIV", new C1453c((C1695H) m3805A.m2985b(), 1));
                C1694G m3805A2 = C1695H.m3805A();
                m3805A2.m2988e();
                C1695H.m3807y((C1695H) m3805A2.f4579c);
                hashMap7.put("AES256_SIV_RAW", new C1453c((C1695H) m3805A2.m2985b(), 3));
                return Collections.unmodifiableMap(hashMap7);
            case Platform.GNU /* 9 */:
                HashMap hashMap8 = new HashMap();
                EnumC1702O enumC1702O = EnumC1702O.SHA256;
                hashMap8.put("HMAC_SHA256_128BITTAG", C1475c.m3452s(32, 16, enumC1702O, 1));
                hashMap8.put("HMAC_SHA256_128BITTAG_RAW", C1475c.m3452s(32, 16, enumC1702O, 3));
                hashMap8.put("HMAC_SHA256_256BITTAG", C1475c.m3452s(32, 32, enumC1702O, 1));
                hashMap8.put("HMAC_SHA256_256BITTAG_RAW", C1475c.m3452s(32, 32, enumC1702O, 3));
                EnumC1702O enumC1702O2 = EnumC1702O.SHA512;
                hashMap8.put("HMAC_SHA512_128BITTAG", C1475c.m3452s(64, 16, enumC1702O2, 1));
                hashMap8.put("HMAC_SHA512_128BITTAG_RAW", C1475c.m3452s(64, 16, enumC1702O2, 3));
                hashMap8.put("HMAC_SHA512_256BITTAG", C1475c.m3452s(64, 32, enumC1702O2, 1));
                hashMap8.put("HMAC_SHA512_256BITTAG_RAW", C1475c.m3452s(64, 32, enumC1702O2, 3));
                hashMap8.put("HMAC_SHA512_512BITTAG", C1475c.m3452s(64, 64, enumC1702O2, 1));
                hashMap8.put("HMAC_SHA512_512BITTAG_RAW", C1475c.m3452s(64, 64, enumC1702O2, 3));
                return Collections.unmodifiableMap(hashMap8);
        }
    }

    @Override // p117g0.AbstractC1401b
    /* renamed from: c */
    public final AbstractC1251a mo2493c(AbstractC1269j abstractC1269j) {
        switch (this.f3947b) {
            case 0:
                return C1731j.m3908D(abstractC1269j, C1285r.m2953a());
            case 1:
                return C1751t.m3972D(abstractC1269j, C1285r.m2953a());
            case 2:
                return C1760z.m3996B(abstractC1269j, C1285r.m2953a());
            case 3:
                return C1691D.m3796B(abstractC1269j, C1285r.m2953a());
            case 4:
                return C1699L.m3816z(abstractC1269j, C1285r.m2953a());
            case 5:
                return C1740n0.m3943A(abstractC1269j, C1285r.m2953a());
            case 6:
                return C1746q0.m3956C(abstractC1269j, C1285r.m2953a());
            case Platform.AIX /* 7 */:
                return C1756v0.m3988z(abstractC1269j, C1285r.m2953a());
            case Platform.ANDROID /* 8 */:
                return C1695H.m3806B(abstractC1269j, C1285r.m2953a());
            default:
                return C1706T.m3834E(abstractC1269j, C1285r.m2953a());
        }
    }

    @Override // p117g0.AbstractC1401b
    /* renamed from: d */
    public final void mo2494d(AbstractC1251a abstractC1251a) {
        switch (this.f3947b) {
            case 0:
                C1731j c1731j = (C1731j) abstractC1251a;
                C1147f[] c1147fArr = {new C1147f(InterfaceC1884j.class, 1)};
                HashMap hashMap = new HashMap();
                for (C1147f c1147f : c1147fArr) {
                    boolean containsKey = hashMap.containsKey(c1147f.f3945a);
                    Class cls = c1147f.f3945a;
                    if (containsKey) {
                        throw new IllegalArgumentException(AbstractC0087a.m240m(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    hashMap.put(cls, c1147f);
                }
                if (c1147fArr.length > 0) {
                    Class cls2 = c1147fArr[0].f3945a;
                }
                Collections.unmodifiableMap(hashMap);
                C1739n m3911A = c1731j.m3911A();
                AbstractC1888n.m4145a(m3911A.m3941B());
                C1743p m3942C = m3911A.m3942C();
                if (m3942C.m3949A() < 12 || m3942C.m3949A() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                C1147f[] c1147fArr2 = {new C1147f(InterfaceC0991j.class, 11)};
                HashMap hashMap2 = new HashMap();
                for (C1147f c1147f2 : c1147fArr2) {
                    boolean containsKey2 = hashMap2.containsKey(c1147f2.f3945a);
                    Class cls3 = c1147f2.f3945a;
                    if (containsKey2) {
                        throw new IllegalArgumentException(AbstractC0087a.m240m(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    hashMap2.put(cls3, c1147f2);
                }
                if (c1147fArr2.length > 0) {
                    Class cls4 = c1147fArr2[0].f3945a;
                }
                Collections.unmodifiableMap(hashMap2);
                C1706T m3912B = c1731j.m3912B();
                if (m3912B.m3837B() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                C1475c.m3454u(m3912B.m3838C());
                AbstractC1888n.m4145a(c1731j.m3911A().m3941B());
                return;
            case 1:
                C1751t c1751t = (C1751t) abstractC1251a;
                AbstractC1888n.m4145a(c1751t.m3975A());
                if (c1751t.m3976B().m3986A() != 12 && c1751t.m3976B().m3986A() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                AbstractC1888n.m4145a(((C1760z) abstractC1251a).m3998z());
                return;
            case 3:
                AbstractC1888n.m4145a(((C1691D) abstractC1251a).m3798z());
                return;
            case 4:
                return;
            case 5:
                return;
            case 6:
                C1746q0 c1746q0 = (C1746q0) abstractC1251a;
                if (c1746q0.m3958A().isEmpty() || !c1746q0.m3959B()) {
                    throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
                }
                return;
            case Platform.AIX /* 7 */:
                return;
            case Platform.ANDROID /* 8 */:
                C1695H c1695h = (C1695H) abstractC1251a;
                if (c1695h.m3808z() == 64) {
                    return;
                }
                throw new InvalidAlgorithmParameterException("invalid key size: " + c1695h.m3808z() + ". Valid keys must have 64 bytes.");
            default:
                C1706T c1706t = (C1706T) abstractC1251a;
                if (c1706t.m3837B() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                C1475c.m3454u(c1706t.m3838C());
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1149h c1149h, byte b3, byte b4) {
        super(C1746q0.class);
        this.f3948c = c1149h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1149h c1149h, char c3) {
        super(C1760z.class);
        this.f3948c = c1149h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1149h c1149h, byte b3) {
        super(C1751t.class);
        this.f3948c = c1149h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1149h c1149h, int i) {
        super(C1691D.class);
        this.f3948c = c1149h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1149h c1149h, short s3) {
        super(C1699L.class);
        this.f3948c = c1149h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1149h c1149h, byte b3, char c3) {
        super(C1756v0.class);
        this.f3948c = c1149h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1149h c1149h, byte b3, int i) {
        super(C1695H.class);
        this.f3948c = c1149h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1149h c1149h) {
        super(C1731j.class);
        this.f3948c = c1149h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1148g(C1475c c1475c) {
        super(C1706T.class);
        this.f3948c = c1475c;
    }
}
