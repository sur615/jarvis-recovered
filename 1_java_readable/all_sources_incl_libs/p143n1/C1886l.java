package p143n1;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import p094a1.InterfaceC0991j;
import p136l1.InterfaceC1648a;

/* renamed from: n1.l */
/* loaded from: classes.dex */
public final class C1886l implements InterfaceC0991j {

    /* renamed from: a */
    public final InterfaceC1648a f6515a;

    /* renamed from: b */
    public final int f6516b;

    public C1886l(InterfaceC1648a interfaceC1648a, int i) {
        this.f6515a = interfaceC1648a;
        this.f6516b = i;
        if (i < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC1648a.mo592a(i, new byte[0]);
    }

    @Override // p094a1.InterfaceC0991j
    /* renamed from: a */
    public final void mo2079a(byte[] bArr, byte[] bArr2) {
        if (!MessageDigest.isEqual(mo2080b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // p094a1.InterfaceC0991j
    /* renamed from: b */
    public final byte[] mo2080b(byte[] bArr) {
        return this.f6515a.mo592a(this.f6516b, bArr);
    }
}
