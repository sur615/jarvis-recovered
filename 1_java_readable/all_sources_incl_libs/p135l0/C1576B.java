package p135l0;

import android.view.View;
import p089Z.AbstractC0949g;

/* renamed from: l0.B */
/* loaded from: classes.dex */
public final class C1576B {

    /* renamed from: a */
    public AbstractC0949g f5613a;

    /* renamed from: b */
    public int f5614b;

    /* renamed from: c */
    public int f5615c;

    /* renamed from: d */
    public boolean f5616d;

    /* renamed from: e */
    public boolean f5617e;

    public C1576B() {
        m3532d();
    }

    /* renamed from: a */
    public final void m3529a() {
        this.f5615c = this.f5616d ? this.f5613a.mo1953i() : this.f5613a.mo1957m();
    }

    /* renamed from: b */
    public final void m3530b(View view, int i) {
        if (this.f5616d) {
            this.f5615c = this.f5613a.m1959o() + this.f5613a.mo1947c(view);
        } else {
            this.f5615c = this.f5613a.mo1950f(view);
        }
        this.f5614b = i;
    }

    /* renamed from: c */
    public final void m3531c(View view, int i) {
        int m1959o = this.f5613a.m1959o();
        if (m1959o >= 0) {
            m3530b(view, i);
            return;
        }
        this.f5614b = i;
        if (!this.f5616d) {
            int mo1950f = this.f5613a.mo1950f(view);
            int mo1957m = mo1950f - this.f5613a.mo1957m();
            this.f5615c = mo1950f;
            if (mo1957m > 0) {
                int mo1953i = (this.f5613a.mo1953i() - Math.min(0, (this.f5613a.mo1953i() - m1959o) - this.f5613a.mo1947c(view))) - (this.f5613a.mo1948d(view) + mo1950f);
                if (mo1953i < 0) {
                    this.f5615c -= Math.min(mo1957m, -mo1953i);
                    return;
                }
                return;
            }
            return;
        }
        int mo1953i2 = (this.f5613a.mo1953i() - m1959o) - this.f5613a.mo1947c(view);
        this.f5615c = this.f5613a.mo1953i() - mo1953i2;
        if (mo1953i2 > 0) {
            int mo1948d = this.f5615c - this.f5613a.mo1948d(view);
            int mo1957m2 = this.f5613a.mo1957m();
            int min = mo1948d - (Math.min(this.f5613a.mo1950f(view) - mo1957m2, 0) + mo1957m2);
            if (min < 0) {
                this.f5615c = Math.min(mo1953i2, -min) + this.f5615c;
            }
        }
    }

    /* renamed from: d */
    public final void m3532d() {
        this.f5614b = -1;
        this.f5615c = Integer.MIN_VALUE;
        this.f5616d = false;
        this.f5617e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f5614b + ", mCoordinate=" + this.f5615c + ", mLayoutFromEnd=" + this.f5616d + ", mValid=" + this.f5617e + '}';
    }
}
