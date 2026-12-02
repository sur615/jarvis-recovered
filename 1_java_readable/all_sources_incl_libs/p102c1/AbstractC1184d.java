package p102c1;

import com.google.crypto.tink.shaded.protobuf.C1231F;
import com.google.crypto.tink.shaded.protobuf.C1267i;
import com.google.crypto.tink.shaded.protobuf.C1271k;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import p070S2.AbstractC0730a;

/* renamed from: c1.d */
/* loaded from: classes.dex */
public abstract class AbstractC1184d {

    /* renamed from: a */
    public int f4019a;

    /* renamed from: b */
    public Object f4020b;

    /* renamed from: d */
    public static int m2514d(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    /* renamed from: e */
    public static long m2515e(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* renamed from: h */
    public static C1271k m2516h(byte[] bArr, int i, int i3, boolean z2) {
        C1271k c1271k = new C1271k(bArr, i, i3, z2);
        try {
            c1271k.mo2527l(i3);
            return c1271k;
        } catch (C1231F e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: A */
    public abstract String mo2517A();

    /* renamed from: B */
    public abstract int mo2518B();

    /* renamed from: C */
    public abstract int mo2519C();

    /* renamed from: D */
    public abstract long mo2520D();

    /* renamed from: a */
    public ByteBuffer m2521a(int i, byte[] bArr) {
        int[] mo2512c = mo2512c(AbstractC1181a.m2510c(bArr), i);
        int[] iArr = (int[]) mo2512c.clone();
        AbstractC1181a.m2509b(iArr);
        for (int i3 = 0; i3 < mo2512c.length; i3++) {
            mo2512c[i3] = mo2512c[i3] + iArr[i3];
        }
        ByteBuffer order = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(mo2512c, 0, 16);
        return order;
    }

    /* renamed from: b */
    public abstract void mo2522b(int i);

    /* renamed from: c */
    public abstract int[] mo2512c(int[] iArr, int i);

    /* renamed from: f */
    public abstract int mo2523f();

    /* renamed from: g */
    public abstract boolean mo2524g();

    /* renamed from: i */
    public abstract int mo2513i();

    /* renamed from: j */
    public abstract void mo2525j(int i);

    /* renamed from: k */
    public void m2526k(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (bArr.length != mo2513i()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + mo2513i());
        }
        int remaining = byteBuffer2.remaining();
        int i = remaining / 64;
        int i3 = i + 1;
        for (int i4 = 0; i4 < i3; i4++) {
            ByteBuffer m2521a = m2521a(this.f4019a + i4, bArr);
            if (i4 == i) {
                AbstractC0730a.m1571R(byteBuffer, byteBuffer2, m2521a, remaining % 64);
            } else {
                AbstractC0730a.m1571R(byteBuffer, byteBuffer2, m2521a, 64);
            }
        }
    }

    /* renamed from: l */
    public abstract int mo2527l(int i);

    /* renamed from: m */
    public abstract boolean mo2528m();

    /* renamed from: n */
    public abstract C1267i mo2529n();

    /* renamed from: o */
    public abstract double mo2530o();

    /* renamed from: p */
    public abstract int mo2531p();

    /* renamed from: q */
    public abstract int mo2532q();

    /* renamed from: r */
    public abstract long mo2533r();

    /* renamed from: s */
    public abstract float mo2534s();

    /* renamed from: t */
    public abstract int mo2535t();

    /* renamed from: u */
    public abstract long mo2536u();

    /* renamed from: v */
    public abstract int mo2537v();

    /* renamed from: w */
    public abstract long mo2538w();

    /* renamed from: x */
    public abstract int mo2539x();

    /* renamed from: y */
    public abstract long mo2540y();

    /* renamed from: z */
    public abstract String mo2541z();
}
