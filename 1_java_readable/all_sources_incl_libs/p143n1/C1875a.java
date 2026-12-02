package p143n1;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p010C1.AbstractC0087a;
import p031H2.C0322c;

/* renamed from: n1.a */
/* loaded from: classes.dex */
public final class C1875a implements InterfaceC1884j {

    /* renamed from: d */
    public static final C0322c f6486d = new C0322c(3);

    /* renamed from: a */
    public final SecretKeySpec f6487a;

    /* renamed from: b */
    public final int f6488b;

    /* renamed from: c */
    public final int f6489c;

    public C1875a(int i, byte[] bArr) {
        if (!AbstractC0087a.m232e(2)) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        AbstractC1888n.m4145a(bArr.length);
        this.f6487a = new SecretKeySpec(bArr, "AES");
        int blockSize = ((Cipher) f6486d.get()).getBlockSize();
        this.f6489c = blockSize;
        if (i < 12 || i > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f6488b = i;
    }

    /* renamed from: a */
    public final void m4136a(byte[] bArr, int i, int i3, byte[] bArr2, int i4, byte[] bArr3, boolean z2) {
        Cipher cipher = (Cipher) f6486d.get();
        byte[] bArr4 = new byte[this.f6489c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f6488b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f6487a;
        if (z2) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i, i3, bArr2, i4) != i3) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
