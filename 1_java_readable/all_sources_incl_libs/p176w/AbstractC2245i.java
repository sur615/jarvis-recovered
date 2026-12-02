package p176w;

import java.util.ArrayList;
import p179x.AbstractC2278h;
import p179x.C2284n;

/* renamed from: w.i */
/* loaded from: classes.dex */
public abstract class AbstractC2245i extends C2240d {

    /* renamed from: q0 */
    public C2240d[] f7510q0 = new C2240d[4];

    /* renamed from: r0 */
    public int f7511r0 = 0;

    /* renamed from: R */
    public final void m4724R(int i, ArrayList arrayList, C2284n c2284n) {
        for (int i3 = 0; i3 < this.f7511r0; i3++) {
            C2240d c2240d = this.f7510q0[i3];
            ArrayList arrayList2 = c2284n.f7629a;
            if (!arrayList2.contains(c2240d)) {
                arrayList2.add(c2240d);
            }
        }
        for (int i4 = 0; i4 < this.f7511r0; i4++) {
            AbstractC2278h.m4771b(this.f7510q0[i4], i, arrayList, c2284n);
        }
    }

    /* renamed from: S */
    public void mo4718S() {
    }
}
