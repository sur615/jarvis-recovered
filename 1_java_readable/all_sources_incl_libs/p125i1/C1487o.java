package p125i1;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import p026G1.C0247h;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p094a1.AbstractC0983b;
import p094a1.C0992k;
import p094a1.InterfaceC0991j;
import p122h1.AbstractC1466p;
import p122h1.C1456f;
import p122h1.C1457g;
import p132k1.C1515a;
import p140m1.EnumC1748r0;

/* renamed from: i1.o */
/* loaded from: classes.dex */
public final class C1487o implements InterfaceC0991j {

    /* renamed from: a */
    public final C0247h f5450a;

    /* renamed from: b */
    public final C0752e f5451b;

    /* renamed from: c */
    public final C0752e f5452c;

    public C1487o(C0247h c0247h) {
        this.f5450a = c0247h;
        boolean isEmpty = ((C1515a) c0247h.f887d).f5521a.isEmpty();
        C0752e c0752e = AbstractC1466p.f5399a;
        if (isEmpty) {
            this.f5451b = c0752e;
            this.f5452c = c0752e;
            return;
        }
        C1456f c1456f = (C1456f) C1457g.f5378b.f5380a.get();
        c1456f = c1456f == null ? C1457g.f5379c : c1456f;
        AbstractC1466p.m3447a(c0247h);
        c1456f.getClass();
        this.f5451b = c0752e;
        this.f5452c = c0752e;
    }

    @Override // p094a1.InterfaceC0991j
    /* renamed from: a */
    public final void mo2079a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        C0752e c0752e = this.f5452c;
        if (length <= 5) {
            c0752e.getClass();
            throw new GeneralSecurityException("tag too short");
        }
        byte[] copyOf = Arrays.copyOf(bArr, 5);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
        C0247h c0247h = this.f5450a;
        for (C0992k c0992k : c0247h.m605p(copyOf)) {
            byte[] m1586n = c0992k.f3248e.equals(EnumC1748r0.LEGACY) ? AbstractC0730a.m1586n(bArr2, C1488p.f5454b) : bArr2;
            try {
                ((InterfaceC0991j) c0992k.f3245b).mo2079a(copyOfRange, m1586n);
                int length2 = m1586n.length;
                c0752e.getClass();
                return;
            } catch (GeneralSecurityException e) {
                C1488p.f5453a.info("tag prefix matches a key, but cannot verify: " + e);
            }
        }
        Iterator it = c0247h.m605p(AbstractC0983b.f3232a).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0991j) ((C0992k) it.next()).f3245b).mo2079a(bArr, bArr2);
                int length3 = bArr2.length;
                c0752e.getClass();
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        c0752e.getClass();
        throw new GeneralSecurityException("invalid MAC");
    }

    @Override // p094a1.InterfaceC0991j
    /* renamed from: b */
    public final byte[] mo2080b(byte[] bArr) {
        C0752e c0752e = this.f5451b;
        C0247h c0247h = this.f5450a;
        if (((C0992k) c0247h.f886c).f3248e.equals(EnumC1748r0.LEGACY)) {
            bArr = AbstractC0730a.m1586n(bArr, C1488p.f5454b);
        }
        try {
            byte[] bArr2 = ((C0992k) c0247h.f886c).f3246c;
            byte[] m1586n = AbstractC0730a.m1586n(bArr2 == null ? null : Arrays.copyOf(bArr2, bArr2.length), ((InterfaceC0991j) ((C0992k) c0247h.f886c).f3245b).mo2080b(bArr));
            int i = ((C0992k) c0247h.f886c).f3249f;
            int length = bArr.length;
            c0752e.getClass();
            return m1586n;
        } catch (GeneralSecurityException e) {
            c0752e.getClass();
            throw e;
        }
    }
}
