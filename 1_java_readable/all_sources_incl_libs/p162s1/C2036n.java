package p162s1;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.security.AccessController;
import java.util.HashMap;
import p151p1.AbstractC1947p;
import p151p1.C1934c;
import p151p1.C1935d;
import p155q1.InterfaceC1955b;
import p177w1.C2247a;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: s1.n */
/* loaded from: classes.dex */
public final class C2036n extends AbstractC1947p {

    /* renamed from: a */
    public final /* synthetic */ int f6816a;

    /* renamed from: b */
    public final Object f6817b;

    /* renamed from: c */
    public final Object f6818c;

    /* renamed from: d */
    public final Object f6819d;

    public C2036n(Class cls) {
        this.f6816a = 1;
        this.f6817b = new HashMap();
        this.f6818c = new HashMap();
        this.f6819d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new C2038p(cls))) {
                Enum r4 = (Enum) field.get(null);
                String name = r4.name();
                String str = r4.toString();
                InterfaceC1955b interfaceC1955b = (InterfaceC1955b) field.getAnnotation(InterfaceC1955b.class);
                if (interfaceC1955b != null) {
                    name = interfaceC1955b.value();
                    for (String str2 : interfaceC1955b.alternate()) {
                        ((HashMap) this.f6817b).put(str2, r4);
                    }
                }
                ((HashMap) this.f6817b).put(name, r4);
                ((HashMap) this.f6818c).put(str, r4);
                ((HashMap) this.f6819d).put(r4, name);
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        switch (this.f6816a) {
            case 0:
                return ((AbstractC1947p) this.f6818c).mo4183a(c2293a);
            default:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                String m4823z = c2293a.m4823z();
                Enum r02 = (Enum) ((HashMap) this.f6817b).get(m4823z);
                return r02 == null ? (Enum) ((HashMap) this.f6818c).get(m4823z) : r02;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        if ((r1 instanceof p162s1.AbstractC2032j) != false) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.reflect.Type] */
    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo4184b(C2294b c2294b, Object obj) {
        switch (this.f6816a) {
            case 0:
                ?? r02 = (Type) this.f6819d;
                Class<?> cls = (obj == null || !((r02 instanceof Class) || (r02 instanceof TypeVariable))) ? r02 : obj.getClass();
                AbstractC1947p abstractC1947p = (AbstractC1947p) this.f6818c;
                if (cls != r02) {
                    AbstractC1947p m4187c = ((C1935d) this.f6817b).m4187c(new C2247a(cls));
                    if (m4187c instanceof AbstractC2032j) {
                        AbstractC1947p abstractC1947p2 = abstractC1947p;
                        while (abstractC1947p2 instanceof C1934c) {
                            AbstractC1947p abstractC1947p3 = ((C1934c) abstractC1947p2).f6600a;
                            if (abstractC1947p3 == null) {
                                throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
                            }
                            if (abstractC1947p3 == abstractC1947p2) {
                                break;
                            } else {
                                abstractC1947p2 = abstractC1947p3;
                            }
                        }
                    }
                    abstractC1947p = m4187c;
                }
                abstractC1947p.mo4184b(c2294b, obj);
                return;
            default:
                Enum r6 = (Enum) obj;
                c2294b.m4838u(r6 == null ? null : (String) ((HashMap) this.f6819d).get(r6));
                return;
        }
    }

    public C2036n(C1935d c1935d, AbstractC1947p abstractC1947p, Type type) {
        this.f6816a = 0;
        this.f6817b = c1935d;
        this.f6818c = abstractC1947p;
        this.f6819d = type;
    }
}
