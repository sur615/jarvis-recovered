package p055P;

import android.view.WindowInsets;
import p002A1.AbstractC0015l;
import p024G.C0228c;

/* renamed from: P.l0 */
/* loaded from: classes.dex */
public class C0554l0 extends AbstractC0558n0 {

    /* renamed from: c */
    public final WindowInsets.Builder f1989c;

    public C0554l0() {
        this.f1989c = AbstractC0015l.m45f();
    }

    @Override // p055P.AbstractC0558n0
    /* renamed from: b */
    public C0574v0 mo1285b() {
        WindowInsets build;
        m1306a();
        build = this.f1989c.build();
        C0574v0 m1338g = C0574v0.m1338g(null, build);
        m1338g.f2018a.mo1317o(this.f1991b);
        return m1338g;
    }

    @Override // p055P.AbstractC0558n0
    /* renamed from: d */
    public void mo1296d(C0228c c0228c) {
        this.f1989c.setMandatorySystemGestureInsets(c0228c.m550d());
    }

    @Override // p055P.AbstractC0558n0
    /* renamed from: e */
    public void mo1286e(C0228c c0228c) {
        this.f1989c.setStableInsets(c0228c.m550d());
    }

    @Override // p055P.AbstractC0558n0
    /* renamed from: f */
    public void mo1297f(C0228c c0228c) {
        this.f1989c.setSystemGestureInsets(c0228c.m550d());
    }

    @Override // p055P.AbstractC0558n0
    /* renamed from: g */
    public void mo1287g(C0228c c0228c) {
        this.f1989c.setSystemWindowInsets(c0228c.m550d());
    }

    @Override // p055P.AbstractC0558n0
    /* renamed from: h */
    public void mo1298h(C0228c c0228c) {
        this.f1989c.setTappableElementInsets(c0228c.m550d());
    }

    public C0554l0(C0574v0 c0574v0) {
        super(c0574v0);
        WindowInsets.Builder m45f;
        WindowInsets m1343f = c0574v0.m1343f();
        if (m1343f != null) {
            m45f = AbstractC0015l.m46g(m1343f);
        } else {
            m45f = AbstractC0015l.m45f();
        }
        this.f1989c = m45f;
    }
}
