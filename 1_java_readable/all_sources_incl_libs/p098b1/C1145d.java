package p098b1;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import p026G1.C0247h;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p094a1.AbstractC0983b;
import p094a1.C0992k;
import p094a1.InterfaceC0982a;
import p122h1.AbstractC1466p;
import p122h1.C1456f;
import p122h1.C1457g;
import p132k1.C1515a;

/* renamed from: b1.d */
/* loaded from: classes.dex */
public final class C1145d implements InterfaceC0982a {

    /* renamed from: a */
    public final C0247h f3940a;

    /* renamed from: b */
    public final C0752e f3941b;

    /* renamed from: c */
    public final C0752e f3942c;

    public C1145d(C0247h c0247h) {
        this.f3940a = c0247h;
        boolean isEmpty = ((C1515a) c0247h.f887d).f5521a.isEmpty();
        C0752e c0752e = AbstractC1466p.f5399a;
        if (isEmpty) {
            this.f3941b = c0752e;
            this.f3942c = c0752e;
            return;
        }
        C1456f c1456f = (C1456f) C1457g.f5378b.f5380a.get();
        c1456f = c1456f == null ? C1457g.f5379c : c1456f;
        AbstractC1466p.m3447a(c0247h);
        c1456f.getClass();
        this.f3941b = c0752e;
        this.f3942c = c0752e;
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: a */
    public final byte[] mo2065a(byte[] bArr, byte[] bArr2) {
        C0752e c0752e = this.f3941b;
        C0247h c0247h = this.f3940a;
        try {
            byte[] bArr3 = ((C0992k) c0247h.f886c).f3246c;
            byte[] m1586n = AbstractC0730a.m1586n(bArr3 == null ? null : Arrays.copyOf(bArr3, bArr3.length), ((InterfaceC0982a) ((C0992k) c0247h.f886c).f3245b).mo2065a(bArr, bArr2));
            int i = ((C0992k) c0247h.f886c).f3249f;
            int length = bArr.length;
            c0752e.getClass();
            return m1586n;
        } catch (GeneralSecurityException e) {
            c0752e.getClass();
            throw e;
        }
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: b */
    public final byte[] mo2066b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        C0247h c0247h = this.f3940a;
        C0752e c0752e = this.f3942c;
        if (length > 5) {
            byte[] copyOf = Arrays.copyOf(bArr, 5);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            Iterator it = c0247h.m605p(copyOf).iterator();
            while (it.hasNext()) {
                try {
                    byte[] mo2066b = ((InterfaceC0982a) ((C0992k) it.next()).f3245b).mo2066b(copyOfRange, bArr2);
                    c0752e.getClass();
                    return mo2066b;
                } catch (GeneralSecurityException e) {
                    C1146e.f3943a.info("ciphertext prefix matches a key, but cannot decrypt: " + e);
                }
            }
        }
        Iterator it2 = c0247h.m605p(AbstractC0983b.f3232a).iterator();
        while (it2.hasNext()) {
            try {
                byte[] mo2066b2 = ((InterfaceC0982a) ((C0992k) it2.next()).f3245b).mo2066b(bArr, bArr2);
                c0752e.getClass();
                return mo2066b2;
            } catch (GeneralSecurityException unused) {
            }
        }
        c0752e.getClass();
        throw new GeneralSecurityException("decryption failed");
    }
}
