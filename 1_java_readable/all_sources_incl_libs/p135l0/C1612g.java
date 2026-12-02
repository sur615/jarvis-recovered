package p135l0;

import p004B.C0031a;

/* renamed from: l0.g */
/* loaded from: classes.dex */
public final class C1612g {

    /* renamed from: a */
    public final C0031a f5749a;

    /* renamed from: b */
    public int f5750b = 0;

    /* renamed from: c */
    public int f5751c = -1;

    /* renamed from: d */
    public int f5752d = -1;

    public C1612g(C0031a c0031a) {
        this.f5749a = c0031a;
    }

    /* renamed from: a */
    public final void m3653a() {
        int i = this.f5750b;
        if (i == 0) {
            return;
        }
        C0031a c0031a = this.f5749a;
        if (i == 1) {
            c0031a.m104s(this.f5751c, this.f5752d);
        } else if (i == 2) {
            c0031a.m106u(this.f5751c, this.f5752d);
        } else if (i == 3) {
            ((AbstractC1582H) c0031a.f95c).f5663a.m3554c(this.f5751c, this.f5752d);
        }
        this.f5750b = 0;
    }

    /* renamed from: b */
    public final void m3654b(int i, int i3) {
        int i4;
        int i5;
        int i6;
        if (this.f5750b == 3 && i <= (i5 = this.f5752d + (i4 = this.f5751c)) && (i6 = i + i3) >= i4) {
            this.f5751c = Math.min(i, i4);
            this.f5752d = Math.max(i5, i6) - this.f5751c;
        } else {
            m3653a();
            this.f5751c = i;
            this.f5752d = i3;
            this.f5750b = 3;
        }
    }

    /* renamed from: c */
    public final void m3655c(int i, int i3) {
        m3653a();
        ((AbstractC1582H) this.f5749a.f95c).f5663a.m3553b(i, i3);
    }
}
