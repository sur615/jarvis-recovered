package p125i1;

import java.security.GeneralSecurityException;
import p015D2.C0168a;
import p122h1.AbstractC1470t;
import p122h1.C1451a;
import p122h1.C1452b;
import p122h1.C1460j;
import p122h1.C1461k;
import p140m1.EnumC1702O;
import p140m1.EnumC1748r0;
import p147o1.C1907a;

/* renamed from: i1.l */
/* loaded from: classes.dex */
public abstract class AbstractC1484l {

    /* renamed from: a */
    public static final C1461k f5446a;

    /* renamed from: b */
    public static final C1460j f5447b;

    /* renamed from: c */
    public static final C1452b f5448c;

    /* renamed from: d */
    public static final C1451a f5449d;

    static {
        C1907a m3449b = AbstractC1470t.m3449b("type.googleapis.com/google.crypto.tink.HmacKey");
        f5446a = new C1461k(C1483k.class);
        f5447b = new C1460j(m3449b);
        f5448c = new C1452b(C1482j.class);
        f5449d = new C1451a(m3449b, new C0168a(12));
    }

    /* renamed from: a */
    public static C1476d m3458a(EnumC1702O enumC1702O) {
        int ordinal = enumC1702O.ordinal();
        if (ordinal == 1) {
            return C1476d.f5421g;
        }
        if (ordinal == 2) {
            return C1476d.f5424j;
        }
        if (ordinal == 3) {
            return C1476d.f5423i;
        }
        if (ordinal == 4) {
            return C1476d.f5425k;
        }
        if (ordinal == 5) {
            return C1476d.f5422h;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + enumC1702O.m3822a());
    }

    /* renamed from: b */
    public static C1476d m3459b(EnumC1748r0 enumC1748r0) {
        int ordinal = enumC1748r0.ordinal();
        if (ordinal == 1) {
            return C1476d.f5426l;
        }
        if (ordinal == 2) {
            return C1476d.f5428n;
        }
        if (ordinal == 3) {
            return C1476d.f5429o;
        }
        if (ordinal == 4) {
            return C1476d.f5427m;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1748r0.m3970b());
    }
}
