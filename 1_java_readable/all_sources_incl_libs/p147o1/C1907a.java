package p147o1;

import java.util.Arrays;
import p092a.AbstractC0979a;

/* renamed from: o1.a */
/* loaded from: classes.dex */
public final class C1907a {

    /* renamed from: a */
    public final byte[] f6531a;

    public C1907a(int i, byte[] bArr) {
        byte[] bArr2 = new byte[i];
        this.f6531a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i);
    }

    /* renamed from: a */
    public static C1907a m4156a(byte[] bArr) {
        if (bArr != null) {
            return new C1907a(bArr.length, bArr);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1907a) {
            return Arrays.equals(((C1907a) obj).f6531a, this.f6531a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6531a);
    }

    public final String toString() {
        return "Bytes(" + AbstractC0979a.m2057t(this.f6531a) + ")";
    }
}
