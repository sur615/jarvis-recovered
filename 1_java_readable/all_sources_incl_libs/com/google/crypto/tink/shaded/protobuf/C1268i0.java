package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;

/* renamed from: com.google.crypto.tink.shaded.protobuf.i0 */
/* loaded from: classes.dex */
public final class C1268i0 {

    /* renamed from: f */
    public static final C1268i0 f4518f = new C1268i0(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f4519a;

    /* renamed from: b */
    public int[] f4520b;

    /* renamed from: c */
    public Object[] f4521c;

    /* renamed from: d */
    public int f4522d = -1;

    /* renamed from: e */
    public boolean f4523e;

    public C1268i0(int i, int[] iArr, Object[] objArr, boolean z2) {
        this.f4519a = i;
        this.f4520b = iArr;
        this.f4521c = objArr;
        this.f4523e = z2;
    }

    /* renamed from: c */
    public static C1268i0 m2843c() {
        return new C1268i0(0, new int[8], new Object[8], true);
    }

    /* renamed from: a */
    public final void m2844a(int i) {
        int[] iArr = this.f4520b;
        if (i > iArr.length) {
            int i3 = this.f4519a;
            int i4 = (i3 / 2) + i3;
            if (i4 >= i) {
                i = i4;
            }
            if (i < 8) {
                i = 8;
            }
            this.f4520b = Arrays.copyOf(iArr, i);
            this.f4521c = Arrays.copyOf(this.f4521c, i);
        }
    }

    /* renamed from: b */
    public final int m2845b() {
        int m2919p0;
        int i = this.f4522d;
        if (i != -1) {
            return i;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f4519a; i4++) {
            int i5 = this.f4520b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                m2919p0 = C1277n.m2919p0(i6, ((Long) this.f4521c[i4]).longValue());
            } else if (i7 == 1) {
                ((Long) this.f4521c[i4]).getClass();
                m2919p0 = C1277n.m2904a0(i6);
            } else if (i7 == 2) {
                m2919p0 = C1277n.m2899V(i6, (AbstractC1269j) this.f4521c[i4]);
            } else if (i7 == 3) {
                i3 = ((C1268i0) this.f4521c[i4]).m2845b() + (C1277n.m2916m0(i6) * 2) + i3;
            } else {
                if (i7 != 5) {
                    throw new IllegalStateException(C1231F.m2678c());
                }
                ((Integer) this.f4521c[i4]).getClass();
                m2919p0 = C1277n.m2903Z(i6);
            }
            i3 = m2919p0 + i3;
        }
        this.f4522d = i3;
        return i3;
    }

    /* renamed from: d */
    public final void m2846d(int i, Object obj) {
        if (!this.f4523e) {
            throw new UnsupportedOperationException();
        }
        m2844a(this.f4519a + 1);
        int[] iArr = this.f4520b;
        int i3 = this.f4519a;
        iArr[i3] = i;
        this.f4521c[i3] = obj;
        this.f4519a = i3 + 1;
    }

    /* renamed from: e */
    public final void m2847e(C1240O c1240o) {
        if (this.f4519a == 0) {
            return;
        }
        c1240o.getClass();
        for (int i = 0; i < this.f4519a; i++) {
            int i3 = this.f4520b[i];
            Object obj = this.f4521c[i];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                c1240o.m2704j(i4, ((Long) obj).longValue());
            } else if (i5 == 1) {
                c1240o.m2700f(i4, ((Long) obj).longValue());
            } else if (i5 == 2) {
                c1240o.m2696b(i4, (AbstractC1269j) obj);
            } else if (i5 == 3) {
                C1277n c1277n = (C1277n) c1240o.f4464a;
                c1277n.m2930y0(i4, 3);
                ((C1268i0) obj).m2847e(c1240o);
                c1277n.m2930y0(i4, 4);
            } else {
                if (i5 != 5) {
                    throw new RuntimeException(C1231F.m2678c());
                }
                c1240o.m2699e(i4, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1268i0)) {
            return false;
        }
        C1268i0 c1268i0 = (C1268i0) obj;
        int i = this.f4519a;
        if (i == c1268i0.f4519a) {
            int[] iArr = this.f4520b;
            int[] iArr2 = c1268i0.f4520b;
            int i3 = 0;
            while (true) {
                if (i3 >= i) {
                    Object[] objArr = this.f4521c;
                    Object[] objArr2 = c1268i0.f4521c;
                    int i4 = this.f4519a;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (objArr[i5].equals(objArr2[i5])) {
                        }
                    }
                    return true;
                }
                if (iArr[i3] != iArr2[i3]) {
                    break;
                }
                i3++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f4519a;
        int i3 = (527 + i) * 31;
        int[] iArr = this.f4520b;
        int i4 = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = (i3 + i5) * 31;
        Object[] objArr = this.f4521c;
        int i8 = this.f4519a;
        for (int i9 = 0; i9 < i8; i9++) {
            i4 = (i4 * 31) + objArr[i9].hashCode();
        }
        return i7 + i4;
    }
}
