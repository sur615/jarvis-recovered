package p143n1;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p010C1.AbstractC0087a;
import p070S2.AbstractC0730a;
import p094a1.InterfaceC0982a;
import p094a1.InterfaceC0991j;

/* renamed from: n1.g */
/* loaded from: classes.dex */
public final class C1881g implements InterfaceC0982a {

    /* renamed from: a */
    public final InterfaceC1884j f6506a;

    /* renamed from: b */
    public final InterfaceC0991j f6507b;

    /* renamed from: c */
    public final int f6508c;

    public C1881g(InterfaceC1884j interfaceC1884j, InterfaceC0991j interfaceC0991j, int i) {
        this.f6506a = interfaceC1884j;
        this.f6507b = interfaceC0991j;
        this.f6508c = i;
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: a */
    public final byte[] mo2065a(byte[] bArr, byte[] bArr2) {
        C1875a c1875a = (C1875a) this.f6506a;
        c1875a.getClass();
        int length = bArr.length;
        int i = c1875a.f6488b;
        int i3 = Integer.MAX_VALUE - i;
        if (length > i3) {
            throw new GeneralSecurityException(AbstractC0087a.m237j(i3, "plaintext length can not exceed "));
        }
        byte[] bArr3 = new byte[bArr.length + i];
        byte[] m4144a = AbstractC1887m.m4144a(i);
        System.arraycopy(m4144a, 0, bArr3, 0, i);
        c1875a.m4136a(bArr, 0, bArr.length, bArr3, c1875a.f6488b, m4144a, true);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return AbstractC0730a.m1586n(bArr3, this.f6507b.mo2080b(AbstractC0730a.m1586n(bArr2, bArr3, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))));
    }

    @Override // p094a1.InterfaceC0982a
    /* renamed from: b */
    public final byte[] mo2066b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i = this.f6508c;
        if (length < i) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i);
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - i, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f6507b.mo2079a(copyOfRange2, AbstractC0730a.m1586n(bArr2, copyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8)));
        C1875a c1875a = (C1875a) this.f6506a;
        c1875a.getClass();
        int length2 = copyOfRange.length;
        int i3 = c1875a.f6488b;
        if (length2 < i3) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr3 = new byte[i3];
        System.arraycopy(copyOfRange, 0, bArr3, 0, i3);
        int length3 = copyOfRange.length;
        int i4 = c1875a.f6488b;
        byte[] bArr4 = new byte[length3 - i4];
        c1875a.m4136a(copyOfRange, i4, copyOfRange.length - i4, bArr4, 0, bArr3, false);
        return bArr4;
    }
}
