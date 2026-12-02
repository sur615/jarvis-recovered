package p143n1;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p010C1.AbstractC0087a;
import p026G1.C0247h;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p094a1.InterfaceC0984c;

/* renamed from: n1.d */
/* loaded from: classes.dex */
public final class C1878d implements InterfaceC0984c {

    /* renamed from: c */
    public static final List f6498c = Arrays.asList(64);

    /* renamed from: d */
    public static final byte[] f6499d = new byte[16];

    /* renamed from: e */
    public static final byte[] f6500e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* renamed from: a */
    public final C0247h f6501a;

    /* renamed from: b */
    public final byte[] f6502b;

    public C1878d(byte[] bArr) {
        if (!AbstractC0087a.m231d(1)) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (f6498c.contains(Integer.valueOf(bArr.length))) {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.f6502b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.f6501a = new C0247h(copyOfRange);
        } else {
            throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
        }
    }

    @Override // p094a1.InterfaceC0984c
    /* renamed from: a */
    public final byte[] mo2068a(byte[] bArr, byte[] bArr2) {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = (Cipher) C1883i.f6511b.f6513a.m4143a("AES/CTR/NoPadding");
        byte[] m4140c = m4140c(bArr2, bArr);
        byte[] bArr3 = (byte[]) m4140c.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipher.init(1, new SecretKeySpec(this.f6502b, "AES"), new IvParameterSpec(bArr3));
        return AbstractC0730a.m1586n(m4140c, cipher.doFinal(bArr));
    }

    @Override // p094a1.InterfaceC0984c
    /* renamed from: b */
    public final byte[] mo2069b(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipher = (Cipher) C1883i.f6511b.f6513a.m4143a("AES/CTR/NoPadding");
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) copyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & Byte.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & Byte.MAX_VALUE);
        cipher.init(2, new SecretKeySpec(this.f6502b, "AES"), new IvParameterSpec(bArr3));
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] doFinal = cipher.doFinal(copyOfRange2);
        if (copyOfRange2.length == 0 && doFinal == null && "The Android Project".equals(System.getProperty("java.vendor"))) {
            doFinal = new byte[0];
        }
        if (MessageDigest.isEqual(copyOfRange, m4140c(bArr2, doFinal))) {
            return doFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    /* renamed from: c */
    public final byte[] m4140c(byte[]... bArr) {
        byte[] m1573T;
        int length = bArr.length;
        C0247h c0247h = this.f6501a;
        if (length == 0) {
            return c0247h.mo592a(16, f6500e);
        }
        byte[] mo592a = c0247h.mo592a(16, f6499d);
        for (int i = 0; i < bArr.length - 1; i++) {
            byte[] bArr2 = bArr[i];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            mo592a = AbstractC0730a.m1573T(AbstractC0407d.m892u(mo592a), c0247h.mo592a(16, bArr2));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        if (bArr3.length >= 16) {
            if (bArr3.length < mo592a.length) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            int length2 = bArr3.length - mo592a.length;
            m1573T = Arrays.copyOf(bArr3, bArr3.length);
            for (int i3 = 0; i3 < mo592a.length; i3++) {
                int i4 = length2 + i3;
                m1573T[i4] = (byte) (m1573T[i4] ^ mo592a[i3]);
            }
        } else {
            if (bArr3.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] copyOf = Arrays.copyOf(bArr3, 16);
            copyOf[bArr3.length] = Byte.MIN_VALUE;
            m1573T = AbstractC0730a.m1573T(copyOf, AbstractC0407d.m892u(mo592a));
        }
        return c0247h.mo592a(16, m1573T);
    }
}
