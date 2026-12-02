package p107d1;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p010C1.AbstractC0087a;
import p031H2.C0322c;
import p094a1.InterfaceC0982a;
import p143n1.AbstractC1887m;
import p143n1.AbstractC1888n;

/* renamed from: d1.a */
/* loaded from: classes.dex */
public final class C1376a implements InterfaceC0982a {

    /* renamed from: b */
    public static final C0322c f5075b = new C0322c(2);

    /* renamed from: a */
    public final SecretKeySpec f5076a;

    public C1376a(byte[] bArr) {
        AbstractC1888n.m4145a(bArr.length);
        this.f5076a = new SecretKeySpec(bArr, "AES");
    }

    /* renamed from: c */
    public static AlgorithmParameterSpec m3295c(int i, byte[] bArr) {
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            return new GCMParameterSpec(128, bArr, 0, i);
        } catch (ClassNotFoundException unused) {
            if ("The Android Project".equals(System.getProperty("java.vendor"))) {
                return new IvParameterSpec(bArr, 0, i);
            }
            throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
        }
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: a */
    public final byte[] mo2065a(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] m4144a = AbstractC1887m.m4144a(12);
        System.arraycopy(m4144a, 0, bArr3, 0, 12);
        AlgorithmParameterSpec m3295c = m3295c(m4144a.length, m4144a);
        C0322c c0322c = f5075b;
        ((Cipher) c0322c.get()).init(1, this.f5076a, m3295c);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) c0322c.get()).updateAAD(bArr2);
        }
        int doFinal = ((Cipher) c0322c.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (doFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(AbstractC0087a.m238k(doFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: b */
    public final byte[] mo2066b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec m3295c = m3295c(12, bArr);
        C0322c c0322c = f5075b;
        ((Cipher) c0322c.get()).init(2, this.f5076a, m3295c);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) c0322c.get()).updateAAD(bArr2);
        }
        return ((Cipher) c0322c.get()).doFinal(bArr, 12, bArr.length - 12);
    }
}
