package p039J2;

import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: J2.C */
/* loaded from: classes.dex */
public final class C0376C {

    /* renamed from: a */
    public int f1321a;

    /* renamed from: b */
    public final int[] f1322b = new int[10];

    /* renamed from: a */
    public final int m799a() {
        if ((this.f1321a & 128) != 0) {
            return this.f1322b[7];
        }
        return 65535;
    }

    /* renamed from: b */
    public final void m800b(C0376C c0376c) {
        AbstractC1547i.m3505e("other", c0376c);
        for (int i = 0; i < 10; i++) {
            if (((1 << i) & c0376c.f1321a) != 0) {
                m801c(i, c0376c.f1322b[i]);
            }
        }
    }

    /* renamed from: c */
    public final void m801c(int i, int i3) {
        if (i >= 0) {
            int[] iArr = this.f1322b;
            if (i >= iArr.length) {
                return;
            }
            this.f1321a = (1 << i) | this.f1321a;
            iArr[i] = i3;
        }
    }
}
