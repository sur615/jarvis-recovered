package p159r1;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.InterfaceC1948q;
import p177w1.C2247a;

/* renamed from: r1.g */
/* loaded from: classes.dex */
public final class C1981g implements InterfaceC1948q, Cloneable {

    /* renamed from: d */
    public static final C1981g f6667d;

    /* renamed from: b */
    public List f6668b;

    /* renamed from: c */
    public List f6669c;

    static {
        C1981g c1981g = new C1981g();
        c1981g.f6668b = Collections.emptyList();
        c1981g.f6669c = Collections.emptyList();
        f6667d = c1981g;
    }

    /* renamed from: c */
    public static boolean m4215c(Class cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.getModifiers() & 8) == 0 && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    @Override // p151p1.InterfaceC1948q
    /* renamed from: a */
    public final AbstractC1947p mo4193a(C1935d c1935d, C2247a c2247a) {
        boolean z2;
        boolean z3;
        boolean m4215c = m4215c(c2247a.f7513a);
        if (m4215c) {
            z2 = true;
        } else {
            m4216b(true);
            z2 = false;
        }
        if (m4215c) {
            z3 = true;
        } else {
            m4216b(false);
            z3 = false;
        }
        if (z2 || z3) {
            return new C1980f(this, z3, z2, c1935d, c2247a);
        }
        return null;
    }

    /* renamed from: b */
    public final void m4216b(boolean z2) {
        Iterator it = (z2 ? this.f6668b : this.f6669c).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final Object clone() {
        try {
            return (C1981g) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
