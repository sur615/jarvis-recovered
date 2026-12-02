package p055P;

import p024G.C0228c;
import p070S2.AbstractC0730a;

/* renamed from: P.n0 */
/* loaded from: classes.dex */
public abstract class AbstractC0558n0 {

    /* renamed from: a */
    public final C0574v0 f1990a;

    /* renamed from: b */
    public C0228c[] f1991b;

    public AbstractC0558n0() {
        this(new C0574v0());
    }

    /* renamed from: a */
    public final void m1306a() {
        C0228c[] c0228cArr = this.f1991b;
        if (c0228cArr != null) {
            C0228c c0228c = c0228cArr[0];
            C0228c c0228c2 = c0228cArr[1];
            C0574v0 c0574v0 = this.f1990a;
            if (c0228c2 == null) {
                c0228c2 = c0574v0.f2018a.mo1313f(2);
            }
            if (c0228c == null) {
                c0228c = c0574v0.f2018a.mo1313f(1);
            }
            mo1287g(C0228c.m547a(c0228c, c0228c2));
            C0228c c0228c3 = this.f1991b[AbstractC0730a.m1556C(16)];
            if (c0228c3 != null) {
                mo1297f(c0228c3);
            }
            C0228c c0228c4 = this.f1991b[AbstractC0730a.m1556C(32)];
            if (c0228c4 != null) {
                mo1296d(c0228c4);
            }
            C0228c c0228c5 = this.f1991b[AbstractC0730a.m1556C(64)];
            if (c0228c5 != null) {
                mo1298h(c0228c5);
            }
        }
    }

    /* renamed from: b */
    public abstract C0574v0 mo1285b();

    /* renamed from: c */
    public void mo1304c(int i, C0228c c0228c) {
        if (this.f1991b == null) {
            this.f1991b = new C0228c[9];
        }
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i & i3) != 0) {
                this.f1991b[AbstractC0730a.m1556C(i3)] = c0228c;
            }
        }
    }

    /* renamed from: d */
    public void mo1296d(C0228c c0228c) {
    }

    /* renamed from: e */
    public abstract void mo1286e(C0228c c0228c);

    /* renamed from: f */
    public void mo1297f(C0228c c0228c) {
    }

    /* renamed from: g */
    public abstract void mo1287g(C0228c c0228c);

    /* renamed from: h */
    public void mo1298h(C0228c c0228c) {
    }

    public AbstractC0558n0(C0574v0 c0574v0) {
        this.f1990a = c0574v0;
    }
}
