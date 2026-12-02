package p143n1;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import p010C1.AbstractC0087a;
import p031H2.C0322c;
import p094a1.InterfaceC0982a;
import p102c1.C1182b;
import p102c1.C1185e;

/* renamed from: n1.c */
/* loaded from: classes.dex */
public final class C1877c implements InterfaceC0982a {

    /* renamed from: a */
    public final /* synthetic */ int f6496a;

    /* renamed from: b */
    public final Object f6497b;

    public C1877c(int i, byte[] bArr) {
        this.f6496a = i;
        switch (i) {
            case 1:
                this.f6497b = new C1185e(0, bArr);
                return;
            case 2:
                this.f6497b = new C1185e(1, bArr);
                return;
            default:
                if (!AbstractC0087a.m232e(2)) {
                    throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
                }
                this.f6497b = new C1182b(bArr);
                return;
        }
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: a */
    public final byte[] mo2065a(byte[] bArr, byte[] bArr2) {
        switch (this.f6496a) {
            case 0:
                byte[] m4144a = AbstractC1887m.m4144a(12);
                C1182b c1182b = (C1182b) this.f6497b;
                c1182b.getClass();
                if (m4144a.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                if (bArr.length > 2147483619) {
                    throw new GeneralSecurityException("plaintext too long");
                }
                boolean z2 = c1182b.f4017b;
                byte[] bArr3 = new byte[z2 ? bArr.length + 28 : bArr.length + 16];
                if (z2) {
                    System.arraycopy(m4144a, 0, bArr3, 0, 12);
                }
                AlgorithmParameterSpec m2511a = C1182b.m2511a(m4144a);
                C0322c c0322c = C1182b.f4015c;
                ((Cipher) c0322c.get()).init(1, c1182b.f4016a, m2511a);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) c0322c.get()).updateAAD(bArr2);
                }
                int doFinal = ((Cipher) c0322c.get()).doFinal(bArr, 0, bArr.length, bArr3, z2 ? 12 : 0);
                if (doFinal == bArr.length + 16) {
                    return bArr3;
                }
                throw new GeneralSecurityException(AbstractC0087a.m238k(doFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
            case 1:
                ByteBuffer allocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] m4144a2 = AbstractC1887m.m4144a(12);
                allocate.put(m4144a2);
                ((C1185e) this.f6497b).m2548g(allocate, m4144a2, bArr, bArr2);
                return allocate.array();
            default:
                ByteBuffer allocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] m4144a3 = AbstractC1887m.m4144a(24);
                allocate2.put(m4144a3);
                ((C1185e) this.f6497b).m2548g(allocate2, m4144a3, bArr, bArr2);
                return allocate2.array();
        }
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: b */
    public final byte[] mo2066b(byte[] bArr, byte[] bArr2) {
        switch (this.f6496a) {
            case 0:
                byte[] copyOf = Arrays.copyOf(bArr, 12);
                C1182b c1182b = (C1182b) this.f6497b;
                c1182b.getClass();
                if (copyOf.length != 12) {
                    throw new GeneralSecurityException("iv is wrong size");
                }
                boolean z2 = c1182b.f4017b;
                if (bArr.length < (z2 ? 28 : 16)) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                if (z2 && !ByteBuffer.wrap(copyOf).equals(ByteBuffer.wrap(bArr, 0, 12))) {
                    throw new GeneralSecurityException("iv does not match prepended iv");
                }
                AlgorithmParameterSpec m2511a = C1182b.m2511a(copyOf);
                C0322c c0322c = C1182b.f4015c;
                ((Cipher) c0322c.get()).init(2, c1182b.f4016a, m2511a);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) c0322c.get()).updateAAD(bArr2);
                }
                int i = z2 ? 12 : 0;
                int length = bArr.length;
                if (z2) {
                    length -= 12;
                }
                return ((Cipher) c0322c.get()).doFinal(bArr, i, length);
            case 1:
                if (bArr.length < 28) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                return ((C1185e) this.f6497b).m2547f(ByteBuffer.wrap(bArr, 12, bArr.length - 12), Arrays.copyOf(bArr, 12), bArr2);
            default:
                if (bArr.length < 40) {
                    throw new GeneralSecurityException("ciphertext too short");
                }
                return ((C1185e) this.f6497b).m2547f(ByteBuffer.wrap(bArr, 24, bArr.length - 24), Arrays.copyOf(bArr, 24), bArr2);
        }
    }
}
