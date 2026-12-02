package p175v2;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1559u;
import kotlin.jvm.internal.C1542d;
import p010C1.AbstractC0087a;
import p040K2.AbstractC0415l;
import p085X1.C0906b;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p133k2.InterfaceC1528l;
import p163s2.AbstractC2049j;
import p167t2.InterfaceC2169v0;
import p186y2.AbstractC2351a;

/* renamed from: v2.q */
/* loaded from: classes.dex */
public final class C2228q extends C2216e {

    /* renamed from: m */
    public final EnumC2212a f7323m;

    public C2228q(int i, EnumC2212a enumC2212a, InterfaceC1528l interfaceC1528l) {
        super(i, interfaceC1528l);
        String str;
        this.f7323m = enumC2212a;
        if (enumC2212a != EnumC2212a.f7271b) {
            if (i < 1) {
                throw new IllegalArgumentException(AbstractC0087a.m238k(i, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
            return;
        }
        StringBuilder sb = new StringBuilder("This implementation does not support suspension for senders, use ");
        Class cls = AbstractC1559u.m3511a(C2216e.class).f5530b;
        AbstractC1547i.m3505e("jClass", cls);
        String str2 = null;
        if (!cls.isAnonymousClass()) {
            if (cls.isLocalClass()) {
                String simpleName = cls.getSimpleName();
                Method enclosingMethod = cls.getEnclosingMethod();
                if (enclosingMethod == null) {
                    Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
                    if (enclosingConstructor == null) {
                        int m4283N0 = AbstractC2049j.m4283N0(simpleName, '$', 0, false, 6);
                        if (m4283N0 == -1) {
                            str2 = simpleName;
                        } else {
                            String substring = simpleName.substring(m4283N0 + 1, simpleName.length());
                            AbstractC1547i.m3504d("substring(...)", substring);
                            str2 = substring;
                        }
                    } else {
                        str2 = AbstractC2049j.m4299d1(simpleName, enclosingConstructor.getName() + '$');
                    }
                } else {
                    str2 = AbstractC2049j.m4299d1(simpleName, enclosingMethod.getName() + '$');
                }
            } else {
                boolean isArray = cls.isArray();
                LinkedHashMap linkedHashMap = C1542d.f5529e;
                if (isArray) {
                    Class<?> componentType = cls.getComponentType();
                    if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                        str2 = str.concat("Array");
                    }
                    if (str2 == null) {
                        str2 = "Array";
                    }
                } else {
                    str2 = (String) linkedHashMap.get(cls.getName());
                    if (str2 == null) {
                        str2 = cls.getSimpleName();
                    }
                }
            }
        }
        throw new IllegalArgumentException(AbstractC0087a.m243p(sb, str2, " instead").toString());
    }

    /* renamed from: G */
    public final Object m4644G(Object obj, boolean z2) {
        C2225n c2225n;
        InterfaceC1528l interfaceC1528l;
        C0906b m4895a;
        EnumC2212a enumC2212a = EnumC2212a.f7273d;
        C0914j c0914j = C0914j.f3069a;
        if (this.f7323m == enumC2212a) {
            Object mo4618f = super.mo4618f(obj);
            if (!(mo4618f instanceof C2223l) || (mo4618f instanceof C2222k)) {
                return mo4618f;
            }
            if (!z2 || (interfaceC1528l = this.f7294c) == null || (m4895a = AbstractC2351a.m4895a(interfaceC1528l, obj, null)) == null) {
                return c0914j;
            }
            throw m4895a;
        }
        Object obj2 = AbstractC2218g.f7299d;
        C2225n c2225n2 = (C2225n) C2216e.f7288h.get(this);
        while (true) {
            long andIncrement = C2216e.f7284d.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean m4628s = m4628s(andIncrement, false);
            int i = AbstractC2218g.f7297b;
            long j3 = i;
            long j4 = j / j3;
            int i3 = (int) (j % j3);
            if (c2225n2.f7821c != j4) {
                C2225n m4604b = C2216e.m4604b(this, j4, c2225n2);
                if (m4604b != null) {
                    c2225n = m4604b;
                } else if (m4628s) {
                    return new C2222k(m4626p());
                }
            } else {
                c2225n = c2225n2;
            }
            int m4606h = C2216e.m4606h(this, c2225n, i3, obj, j, obj2, m4628s);
            if (m4606h == 0) {
                c2225n.m4909a();
                return c0914j;
            }
            if (m4606h == 1) {
                return c0914j;
            }
            if (m4606h == 2) {
                if (m4628s) {
                    c2225n.m4931h();
                    return new C2222k(m4626p());
                }
                InterfaceC2169v0 interfaceC2169v0 = obj2 instanceof InterfaceC2169v0 ? (InterfaceC2169v0) obj2 : null;
                if (interfaceC2169v0 != null) {
                    interfaceC2169v0.mo202a(c2225n, i3 + i);
                }
                m4622l((c2225n.f7821c * j3) + i3);
                return c0914j;
            }
            if (m4606h == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (m4606h == 4) {
                if (j < C2216e.f7285e.get(this)) {
                    c2225n.m4909a();
                }
                return new C2222k(m4626p());
            }
            if (m4606h == 5) {
                c2225n.m4909a();
            }
            c2225n2 = c2225n;
        }
    }

    @Override // p175v2.C2216e, p175v2.InterfaceC2235x
    /* renamed from: c */
    public final Object mo4615c(InterfaceC1170d interfaceC1170d, Object obj) {
        C0906b m4895a;
        if (!(m4644G(obj, true) instanceof C2222k)) {
            return C0914j.f3069a;
        }
        InterfaceC1528l interfaceC1528l = this.f7294c;
        if (interfaceC1528l == null || (m4895a = AbstractC2351a.m4895a(interfaceC1528l, obj, null)) == null) {
            throw m4626p();
        }
        AbstractC0415l.m956a(m4895a, m4626p());
        throw m4895a;
    }

    @Override // p175v2.C2216e, p175v2.InterfaceC2235x
    /* renamed from: f */
    public final Object mo4618f(Object obj) {
        return m4644G(obj, false);
    }

    @Override // p175v2.C2216e
    /* renamed from: u */
    public final boolean mo4630u() {
        return this.f7323m == EnumC2212a.f7272c;
    }
}
