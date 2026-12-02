package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import p010C1.AbstractC0087a;
import p092a.AbstractC0979a;

/* renamed from: com.google.crypto.tink.shaded.protobuf.j */
/* loaded from: classes.dex */
public abstract class AbstractC1269j implements Iterable, Serializable {

    /* renamed from: c */
    public static final C1267i f4524c = new C1267i(AbstractC1229D.f4445b);

    /* renamed from: d */
    public static final C1263g f4525d;

    /* renamed from: b */
    public int f4526b;

    static {
        f4525d = AbstractC1255c.m2784a() ? new C1263g(1) : new C1263g(0);
    }

    /* renamed from: g */
    public static int m2848g(int i, int i3, int i4) {
        int i5 = i3 - i;
        if ((i | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m238k(i, "Beginning index: ", " < 0"));
        }
        if (i3 < i) {
            throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i, i3, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(AbstractC0087a.m236i(i3, i4, "End index: ", " >= "));
    }

    /* renamed from: h */
    public static C1267i m2849h(int i, int i3, byte[] bArr) {
        byte[] copyOfRange;
        m2848g(i, i + i3, bArr.length);
        switch (f4525d.f4510a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i, i3 + i);
                break;
            default:
                copyOfRange = new byte[i3];
                System.arraycopy(bArr, i, copyOfRange, 0, i3);
                break;
        }
        return new C1267i(copyOfRange);
    }

    /* renamed from: f */
    public abstract byte mo2839f(int i);

    public final int hashCode() {
        int i = this.f4526b;
        if (i == 0) {
            int size = size();
            C1267i c1267i = (C1267i) this;
            int mo2841k = c1267i.mo2841k();
            int i3 = size;
            for (int i4 = mo2841k; i4 < mo2841k + size; i4++) {
                i3 = (i3 * 31) + c1267i.f4517e[i4];
            }
            i = i3 == 0 ? 1 : i3;
            this.f4526b = i;
        }
        return i;
    }

    /* renamed from: i */
    public abstract void mo2840i(int i, byte[] bArr);

    /* renamed from: j */
    public final byte[] m2850j() {
        int size = size();
        if (size == 0) {
            return AbstractC1229D.f4445b;
        }
        byte[] bArr = new byte[size];
        mo2840i(size, bArr);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = AbstractC0979a.m2058u(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            C1267i c1267i = (C1267i) this;
            int m2848g = m2848g(0, 47, c1267i.size());
            sb2.append(AbstractC0979a.m2058u(m2848g == 0 ? f4524c : new C1265h(c1267i.mo2841k(), m2848g, c1267i.f4517e)));
            sb2.append("...");
            sb = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder("<ByteString@");
        sb3.append(hexString);
        sb3.append(" size=");
        sb3.append(size);
        sb3.append(" contents=\"");
        return AbstractC0087a.m243p(sb3, sb, "\">");
    }
}
