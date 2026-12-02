package p162s1;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.EnumC1946o;
import p159r1.C1987m;
import p164t.AbstractC2059a;
import p168u.AbstractC2179e;
import p177w1.C2247a;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: s1.h */
/* loaded from: classes.dex */
public final class C2030h extends AbstractC1947p {

    /* renamed from: b */
    public static final C2023a f6791b = new C2023a(2);

    /* renamed from: a */
    public final C1935d f6792a;

    public C2030h(C1935d c1935d) {
        this.f6792a = c1935d;
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        Object arrayList;
        Serializable arrayList2;
        int m4796B = c2293a.m4796B();
        int m4564a = AbstractC2179e.m4564a(m4796B);
        if (m4564a == 0) {
            c2293a.m4804a();
            arrayList = new ArrayList();
        } else if (m4564a != 2) {
            arrayList = null;
        } else {
            c2293a.m4805b();
            arrayList = new C1987m(true);
        }
        if (arrayList == null) {
            return m4265c(c2293a, m4796B);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c2293a.m4812o()) {
                String m4819v = arrayList instanceof Map ? c2293a.m4819v() : null;
                int m4796B2 = c2293a.m4796B();
                int m4564a2 = AbstractC2179e.m4564a(m4796B2);
                if (m4564a2 == 0) {
                    c2293a.m4804a();
                    arrayList2 = new ArrayList();
                } else if (m4564a2 != 2) {
                    arrayList2 = null;
                } else {
                    c2293a.m4805b();
                    arrayList2 = new C1987m(true);
                }
                boolean z2 = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = m4265c(c2293a, m4796B2);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(m4819v, arrayList2);
                }
                if (z2) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    c2293a.m4808k();
                } else {
                    c2293a.m4809l();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        if (obj == null) {
            c2294b.m4832o();
            return;
        }
        Class<?> cls = obj.getClass();
        C1935d c1935d = this.f6792a;
        c1935d.getClass();
        AbstractC1947p m4187c = c1935d.m4187c(new C2247a(cls));
        if (!(m4187c instanceof C2030h)) {
            m4187c.mo4184b(c2294b, obj);
        } else {
            c2294b.m4826f();
            c2294b.m4829l();
        }
    }

    /* renamed from: c */
    public final Serializable m4265c(C2293a c2293a, int i) {
        int m4564a = AbstractC2179e.m4564a(i);
        if (m4564a == 5) {
            return c2293a.m4823z();
        }
        if (m4564a == 6) {
            EnumC1946o.f6611b.getClass();
            return Double.valueOf(c2293a.m4816s());
        }
        if (m4564a == 7) {
            return Boolean.valueOf(c2293a.m4815r());
        }
        if (m4564a != 8) {
            throw new IllegalStateException("Unexpected token: ".concat(AbstractC2059a.m4323g(i)));
        }
        c2293a.m4821x();
        return null;
    }
}
