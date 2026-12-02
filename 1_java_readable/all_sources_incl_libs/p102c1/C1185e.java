package p102c1;

import java.security.GeneralSecurityException;
import p010C1.AbstractC0087a;

/* renamed from: c1.e */
/* loaded from: classes.dex */
public final class C1185e extends AbstractC1186f {

    /* renamed from: c */
    public final /* synthetic */ int f4021c;

    public C1185e(int i, byte[] bArr) {
        this.f4021c = i;
        if (!AbstractC0087a.m231d(1)) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.f4022a = mo2542k(1, bArr);
        this.f4023b = mo2542k(0, bArr);
    }

    @Override // p102c1.AbstractC1186f
    /* renamed from: k */
    public final AbstractC1184d mo2542k(int i, byte[] bArr) {
        switch (this.f4021c) {
            case 0:
                return new C1183c(i, 0, bArr);
            default:
                return new C1183c(i, 1, bArr);
        }
    }
}
