package p124i0;

import androidx.lifecycle.AbstractC1032d0;
import p106d0.C1339K;
import p161s.C2022l;

/* renamed from: i0.a */
/* loaded from: classes.dex */
public class C1472a extends AbstractC1032d0 {

    /* renamed from: c */
    public static final C1339K f5410c = new C1339K(1);

    /* renamed from: b */
    public final C2022l f5411b = new C2022l();

    @Override // androidx.lifecycle.AbstractC1032d0
    /* renamed from: d */
    public final void mo1434d() {
        C2022l c2022l = this.f5411b;
        int i = c2022l.f6773d;
        if (i > 0) {
            c2022l.f6772c[0].getClass();
            throw new ClassCastException();
        }
        Object[] objArr = c2022l.f6772c;
        for (int i3 = 0; i3 < i; i3++) {
            objArr[i3] = null;
        }
        c2022l.f6773d = 0;
    }
}
