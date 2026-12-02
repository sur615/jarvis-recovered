package p125i1;

import java.security.GeneralSecurityException;
import p015D2.C0168a;
import p122h1.AbstractC1470t;
import p122h1.C1451a;
import p122h1.C1452b;
import p122h1.C1460j;
import p122h1.C1461k;
import p140m1.EnumC1748r0;
import p147o1.C1907a;

/* renamed from: i1.f */
/* loaded from: classes.dex */
public abstract class AbstractC1478f {

    /* renamed from: a */
    public static final C1461k f5435a;

    /* renamed from: b */
    public static final C1460j f5436b;

    /* renamed from: c */
    public static final C1452b f5437c;

    /* renamed from: d */
    public static final C1451a f5438d;

    static {
        C1907a m3449b = AbstractC1470t.m3449b("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f5435a = new C1461k(C1477e.class);
        f5436b = new C1460j(m3449b);
        f5437c = new C1452b(C1473a.class);
        f5438d = new C1451a(m3449b, new C0168a(10));
    }

    /* renamed from: a */
    public static C1476d m3456a(EnumC1748r0 enumC1748r0) {
        int ordinal = enumC1748r0.ordinal();
        if (ordinal == 1) {
            return C1476d.f5417c;
        }
        if (ordinal == 2) {
            return C1476d.f5419e;
        }
        if (ordinal == 3) {
            return C1476d.f5420f;
        }
        if (ordinal == 4) {
            return C1476d.f5418d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1748r0.m3970b());
    }
}
