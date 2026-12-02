package p098b1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import com.sun.jna.Platform;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;
import p010C1.AbstractC0087a;
import p094a1.InterfaceC0991j;
import p117g0.AbstractC1401b;
import p122h1.AbstractC1454d;
import p122h1.C1453c;
import p125i1.C1475c;
import p140m1.C1689B;
import p140m1.C1690C;
import p140m1.C1691D;
import p140m1.C1693F;
import p140m1.C1697J;
import p140m1.C1704Q;
import p140m1.C1705S;
import p140m1.C1706T;
import p140m1.C1707U;
import p140m1.C1708V;
import p140m1.C1727h;
import p140m1.C1729i;
import p140m1.C1731j;
import p140m1.C1735l;
import p140m1.C1737m;
import p140m1.C1738m0;
import p140m1.C1739n;
import p140m1.C1741o;
import p140m1.C1743p;
import p140m1.C1744p0;
import p140m1.C1747r;
import p140m1.C1749s;
import p140m1.C1751t;
import p140m1.C1753u;
import p140m1.C1754u0;
import p140m1.C1755v;
import p140m1.C1758x;
import p140m1.C1759y;
import p140m1.C1760z;
import p140m1.EnumC1702O;
import p140m1.EnumC1710X;
import p143n1.AbstractC1888n;
import p143n1.InterfaceC1884j;

/* renamed from: b1.h */
/* loaded from: classes.dex */
public final class C1149h extends AbstractC1454d {

    /* renamed from: d */
    public final /* synthetic */ int f3949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1149h(Class cls, C1147f[] c1147fArr, int i) {
        super(cls, c1147fArr);
        this.f3949d = i;
    }

    /* renamed from: s */
    public static C1453c m2495s(int i, int i3) {
        C1749s m3971C = C1751t.m3971C();
        m3971C.m2988e();
        C1751t.m3974z((C1751t) m3971C.f4579c, i);
        C1753u m3983B = C1755v.m3983B();
        m3983B.m2988e();
        C1755v.m3984y((C1755v) m3983B.f4579c);
        C1755v c1755v = (C1755v) m3983B.m2985b();
        m3971C.m2988e();
        C1751t.m3973y((C1751t) m3971C.f4579c, c1755v);
        return new C1453c((C1751t) m3971C.m2985b(), i3);
    }

    /* renamed from: t */
    public static C1453c m2496t(int i, int i3, int i4) {
        EnumC1702O enumC1702O = EnumC1702O.SHA256;
        C1737m m3938D = C1739n.m3938D();
        C1741o m3946B = C1743p.m3946B();
        m3946B.m2988e();
        C1743p.m3947y((C1743p) m3946B.f4579c);
        C1743p c1743p = (C1743p) m3946B.m2985b();
        m3938D.m2988e();
        C1739n.m3939y((C1739n) m3938D.f4579c, c1743p);
        m3938D.m2988e();
        C1739n.m3940z((C1739n) m3938D.f4579c, i);
        C1739n c1739n = (C1739n) m3938D.m2985b();
        C1705S m3833D = C1706T.m3833D();
        C1707U m3840D = C1708V.m3840D();
        m3840D.m2988e();
        C1708V.m3841y((C1708V) m3840D.f4579c, enumC1702O);
        m3840D.m2988e();
        C1708V.m3842z((C1708V) m3840D.f4579c, i3);
        C1708V c1708v = (C1708V) m3840D.m2985b();
        m3833D.m2988e();
        C1706T.m3835y((C1706T) m3833D.f4579c, c1708v);
        m3833D.m2988e();
        C1706T.m3836z((C1706T) m3833D.f4579c, 32);
        C1706T c1706t = (C1706T) m3833D.m2985b();
        C1729i m3907C = C1731j.m3907C();
        m3907C.m2988e();
        C1731j.m3909y((C1731j) m3907C.f4579c, c1739n);
        m3907C.m2988e();
        C1731j.m3910z((C1731j) m3907C.f4579c, c1706t);
        return new C1453c((C1731j) m3907C.m2985b(), i4);
    }

    /* renamed from: u */
    public static C1453c m2497u(int i, int i3) {
        C1759y m3995A = C1760z.m3995A();
        m3995A.m2988e();
        C1760z.m3997y((C1760z) m3995A.f4579c, i);
        return new C1453c((C1760z) m3995A.m2985b(), i3);
    }

    /* renamed from: v */
    public static C1453c m2498v(int i, int i3) {
        C1690C m3795A = C1691D.m3795A();
        m3795A.m2988e();
        C1691D.m3797y((C1691D) m3795A.f4579c, i);
        return new C1453c((C1691D) m3795A.m2985b(), i3);
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: k */
    public int mo2499k() {
        switch (this.f3949d) {
            case 0:
                return 2;
            case 1:
            default:
                return super.mo2499k();
            case 2:
                return 2;
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: l */
    public final String mo2500l() {
        switch (this.f3949d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
            case 1:
                return "type.googleapis.com/google.crypto.tink.AesEaxKey";
            case 2:
                return "type.googleapis.com/google.crypto.tink.AesGcmKey";
            case 3:
                return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
            case 4:
                return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
            case 5:
                return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
            case 6:
                return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
            case Platform.AIX /* 7 */:
                return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
            default:
                return "type.googleapis.com/google.crypto.tink.AesSivKey";
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: n */
    public final AbstractC1401b mo2501n() {
        switch (this.f3949d) {
            case 0:
                return new C1148g(this);
            case 1:
                return new C1148g(this, (byte) 0);
            case 2:
                return new C1148g(this, (char) 0);
            case 3:
                return new C1148g(this, 0);
            case 4:
                return new C1148g(this, (short) 0);
            case 5:
                return new C1148g(this, (byte) 0, false);
            case 6:
                return new C1148g(this, (byte) 0, (byte) 0);
            case Platform.AIX /* 7 */:
                return new C1148g(this, (byte) 0, (char) 0);
            default:
                return new C1148g(this, (byte) 0, 0);
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: o */
    public final EnumC1710X mo2502o() {
        switch (this.f3949d) {
        }
        return EnumC1710X.SYMMETRIC;
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: p */
    public final AbstractC1251a mo2503p(AbstractC1269j abstractC1269j) {
        switch (this.f3949d) {
            case 0:
                return C1727h.m3901F(abstractC1269j, C1285r.m2953a());
            case 1:
                return C1747r.m3963F(abstractC1269j, C1285r.m2953a());
            case 2:
                return C1758x.m3990D(abstractC1269j, C1285r.m2953a());
            case 3:
                return C1689B.m3790D(abstractC1269j, C1285r.m2953a());
            case 4:
                return C1697J.m3810D(abstractC1269j, C1285r.m2953a());
            case 5:
                return C1738m0.m3932D(abstractC1269j, C1285r.m2953a());
            case 6:
                return C1744p0.m3951D(abstractC1269j, C1285r.m2953a());
            case Platform.AIX /* 7 */:
                return C1754u0.m3978D(abstractC1269j, C1285r.m2953a());
            default:
                return C1693F.m3800D(abstractC1269j, C1285r.m2953a());
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: r */
    public final void mo2504r(AbstractC1251a abstractC1251a) {
        switch (this.f3949d) {
            case 0:
                C1727h c1727h = (C1727h) abstractC1251a;
                AbstractC1888n.m4147c(c1727h.m3906D());
                C1147f[] c1147fArr = {new C1147f(InterfaceC1884j.class, 1)};
                HashMap hashMap = new HashMap();
                for (int i = 0; i < 1; i++) {
                    C1147f c1147f = c1147fArr[i];
                    boolean containsKey = hashMap.containsKey(c1147f.f3945a);
                    Class cls = c1147f.f3945a;
                    if (containsKey) {
                        throw new IllegalArgumentException(AbstractC0087a.m240m(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    hashMap.put(cls, c1147f);
                }
                Class cls2 = c1147fArr[0].f3945a;
                Collections.unmodifiableMap(hashMap);
                C1735l m3904B = c1727h.m3904B();
                AbstractC1888n.m4147c(m3904B.m3930E());
                AbstractC1888n.m4145a(m3904B.m3928C().size());
                C1743p m3929D = m3904B.m3929D();
                if (m3929D.m3949A() < 12 || m3929D.m3949A() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                C1147f[] c1147fArr2 = {new C1147f(InterfaceC0991j.class, 11)};
                HashMap hashMap2 = new HashMap();
                C1147f c1147f2 = c1147fArr2[0];
                boolean containsKey2 = hashMap2.containsKey(c1147f2.f3945a);
                Class cls3 = c1147f2.f3945a;
                if (containsKey2) {
                    throw new IllegalArgumentException(AbstractC0087a.m240m(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                hashMap2.put(cls3, c1147f2);
                Class cls4 = c1147fArr2[0].f3945a;
                Collections.unmodifiableMap(hashMap2);
                C1704Q m3905C = c1727h.m3905C();
                AbstractC1888n.m4147c(m3905C.m3831E());
                if (m3905C.m3829C().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                C1475c.m3454u(m3905C.m3830D());
                return;
            case 1:
                C1747r c1747r = (C1747r) abstractC1251a;
                AbstractC1888n.m4147c(c1747r.m3968D());
                AbstractC1888n.m4145a(c1747r.m3966B().size());
                if (c1747r.m3967C().m3986A() != 12 && c1747r.m3967C().m3986A() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                C1758x c1758x = (C1758x) abstractC1251a;
                AbstractC1888n.m4147c(c1758x.m3994B());
                AbstractC1888n.m4145a(c1758x.m3993A().size());
                return;
            case 3:
                C1689B c1689b = (C1689B) abstractC1251a;
                AbstractC1888n.m4147c(c1689b.m3794B());
                AbstractC1888n.m4145a(c1689b.m3793A().size());
                return;
            case 4:
                C1697J c1697j = (C1697J) abstractC1251a;
                AbstractC1888n.m4147c(c1697j.m3814B());
                if (c1697j.m3813A().size() != 32) {
                    throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
                }
                return;
            case 5:
                AbstractC1888n.m4147c(((C1738m0) abstractC1251a).m3936B());
                return;
            case 6:
                AbstractC1888n.m4147c(((C1744p0) abstractC1251a).m3955B());
                return;
            case Platform.AIX /* 7 */:
                C1754u0 c1754u0 = (C1754u0) abstractC1251a;
                AbstractC1888n.m4147c(c1754u0.m3982B());
                if (c1754u0.m3981A().size() != 32) {
                    throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
                }
                return;
            default:
                C1693F c1693f = (C1693F) abstractC1251a;
                AbstractC1888n.m4147c(c1693f.m3804B());
                if (c1693f.m3803A().size() == 64) {
                    return;
                }
                throw new InvalidKeyException("invalid key size: " + c1693f.m3803A().size() + ". Valid keys must have 64 bytes.");
        }
    }
}
