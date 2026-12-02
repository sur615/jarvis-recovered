package p075U0;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* renamed from: U0.t */
/* loaded from: classes.dex */
public final class C0767t {

    /* renamed from: a */
    public float f2546a;

    /* renamed from: b */
    public float f2547b;

    /* renamed from: c */
    public float f2548c;

    /* renamed from: d */
    public float f2549d;

    /* renamed from: e */
    public float f2550e;

    /* renamed from: f */
    public final ArrayList f2551f = new ArrayList();

    /* renamed from: g */
    public final ArrayList f2552g = new ArrayList();

    public C0767t() {
        m1665d(0.0f, 270.0f, 0.0f);
    }

    /* renamed from: a */
    public final void m1662a(float f3) {
        float f4 = this.f2549d;
        if (f4 == f3) {
            return;
        }
        float f5 = ((f3 - f4) + 360.0f) % 360.0f;
        if (f5 > 180.0f) {
            return;
        }
        float f6 = this.f2547b;
        float f7 = this.f2548c;
        C0763p c0763p = new C0763p(f6, f7, f6, f7);
        c0763p.f2539f = this.f2549d;
        c0763p.f2540g = f5;
        this.f2552g.add(new C0761n(c0763p));
        this.f2549d = f3;
    }

    /* renamed from: b */
    public final void m1663b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f2551f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC0765r) arrayList.get(i)).mo1661a(matrix, path);
        }
    }

    /* renamed from: c */
    public final void m1664c(float f3, float f4) {
        C0764q c0764q = new C0764q();
        c0764q.f2541b = f3;
        c0764q.f2542c = f4;
        this.f2551f.add(c0764q);
        C0762o c0762o = new C0762o(c0764q, this.f2547b, this.f2548c);
        float m1660b = c0762o.m1660b() + 270.0f;
        float m1660b2 = c0762o.m1660b() + 270.0f;
        m1662a(m1660b);
        this.f2552g.add(c0762o);
        this.f2549d = m1660b2;
        this.f2547b = f3;
        this.f2548c = f4;
    }

    /* renamed from: d */
    public final void m1665d(float f3, float f4, float f5) {
        this.f2546a = f3;
        this.f2547b = 0.0f;
        this.f2548c = f3;
        this.f2549d = f4;
        this.f2550e = (f4 + f5) % 360.0f;
        this.f2551f.clear();
        this.f2552g.clear();
    }
}
