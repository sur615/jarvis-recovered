package p149p;

import java.util.HashMap;

/* renamed from: p.a */
/* loaded from: classes.dex */
public final class C1915a extends C1920f {

    /* renamed from: f */
    public final HashMap f6556f = new HashMap();

    @Override // p149p.C1920f
    /* renamed from: f */
    public final C1917c mo4173f(Object obj) {
        return (C1917c) this.f6556f.get(obj);
    }

    @Override // p149p.C1920f
    /* renamed from: g */
    public final Object mo4174g(Object obj, Object obj2) {
        C1917c mo4173f = mo4173f(obj);
        if (mo4173f != null) {
            return mo4173f.f6561c;
        }
        HashMap hashMap = this.f6556f;
        C1917c c1917c = new C1917c(obj, obj2);
        this.f6570e++;
        C1917c c1917c2 = this.f6568c;
        if (c1917c2 == null) {
            this.f6567b = c1917c;
            this.f6568c = c1917c;
        } else {
            c1917c2.f6562d = c1917c;
            c1917c.f6563e = c1917c2;
            this.f6568c = c1917c;
        }
        hashMap.put(obj, c1917c);
        return null;
    }

    @Override // p149p.C1920f
    /* renamed from: h */
    public final Object mo4175h(Object obj) {
        Object mo4175h = super.mo4175h(obj);
        this.f6556f.remove(obj);
        return mo4175h;
    }
}
