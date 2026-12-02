package p125i1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1251a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.C1285r;
import java.security.GeneralSecurityException;
import p015D2.C0168a;
import p094a1.InterfaceC0991j;
import p098b1.C1147f;
import p098b1.C1148g;
import p117g0.AbstractC1401b;
import p122h1.AbstractC1454d;
import p122h1.C1453c;
import p122h1.C1462l;
import p140m1.C1704Q;
import p140m1.C1705S;
import p140m1.C1706T;
import p140m1.C1707U;
import p140m1.C1708V;
import p140m1.C1715b;
import p140m1.C1719d;
import p140m1.C1723f;
import p140m1.EnumC1702O;
import p140m1.EnumC1710X;
import p143n1.AbstractC1888n;

/* renamed from: i1.c */
/* loaded from: classes.dex */
public final class C1475c extends AbstractC1454d {

    /* renamed from: e */
    public static final C1462l f5414e = new C1462l(C1473a.class, new C0168a(9));

    /* renamed from: f */
    public static final C1462l f5415f = new C1462l(C1482j.class, new C0168a(11));

    /* renamed from: d */
    public final /* synthetic */ int f5416d = 1;

    public /* synthetic */ C1475c(Class cls, C1147f[] c1147fArr) {
        super(cls, c1147fArr);
    }

    /* renamed from: s */
    public static C1453c m3452s(int i, int i3, EnumC1702O enumC1702O, int i4) {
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
        C1706T.m3836z((C1706T) m3833D.f4579c, i);
        return new C1453c((C1706T) m3833D.m2985b(), i4);
    }

    /* renamed from: t */
    public static void m3453t(C1723f c1723f) {
        if (c1723f.m3879A() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (c1723f.m3879A() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* renamed from: u */
    public static void m3454u(C1708V c1708v) {
        if (c1708v.m3844C() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int ordinal = c1708v.m3843B().ordinal();
        if (ordinal == 1) {
            if (c1708v.m3844C() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (ordinal == 2) {
            if (c1708v.m3844C() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (ordinal == 3) {
            if (c1708v.m3844C() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (ordinal == 4) {
            if (c1708v.m3844C() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (ordinal != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (c1708v.m3844C() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: k */
    public int mo2499k() {
        switch (this.f5416d) {
            case 1:
                return 2;
            default:
                return super.mo2499k();
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: l */
    public final String mo2500l() {
        switch (this.f5416d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCmacKey";
            default:
                return "type.googleapis.com/google.crypto.tink.HmacKey";
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: n */
    public final AbstractC1401b mo2501n() {
        switch (this.f5416d) {
            case 0:
                return new C1474b(C1719d.class);
            default:
                return new C1148g(this);
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: o */
    public final EnumC1710X mo2502o() {
        switch (this.f5416d) {
        }
        return EnumC1710X.SYMMETRIC;
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: p */
    public final AbstractC1251a mo2503p(AbstractC1269j abstractC1269j) {
        switch (this.f5416d) {
            case 0:
                return C1715b.m3856F(abstractC1269j, C1285r.m2953a());
            default:
                return C1704Q.m3826G(abstractC1269j, C1285r.m2953a());
        }
    }

    @Override // p122h1.AbstractC1454d
    /* renamed from: r */
    public final void mo2504r(AbstractC1251a abstractC1251a) {
        switch (this.f5416d) {
            case 0:
                C1715b c1715b = (C1715b) abstractC1251a;
                AbstractC1888n.m4147c(c1715b.m3861D());
                if (c1715b.m3859B().size() != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                m3453t(c1715b.m3860C());
                return;
            default:
                C1704Q c1704q = (C1704Q) abstractC1251a;
                AbstractC1888n.m4147c(c1704q.m3831E());
                if (c1704q.m3829C().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                m3454u(c1704q.m3830D());
                return;
        }
    }

    public C1475c() {
        super(C1704Q.class, new C1147f(InterfaceC0991j.class, 11));
    }
}
