package p162s1;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p010C1.AbstractC0087a;
import p019E2.C0197c;
import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.C1938g;
import p151p1.InterfaceC1948q;
import p155q1.InterfaceC1954a;
import p155q1.InterfaceC1955b;
import p159r1.AbstractC1978d;
import p159r1.AbstractC1991q;
import p159r1.C1981g;
import p164t.AbstractC2059a;
import p170u1.AbstractC2200d;
import p177w1.C2247a;

/* renamed from: s1.m */
/* loaded from: classes.dex */
public final class C2035m implements InterfaceC1948q {

    /* renamed from: b */
    public final /* synthetic */ int f6812b = 0;

    /* renamed from: c */
    public final Object f6813c;

    /* renamed from: d */
    public final Object f6814d;

    /* renamed from: e */
    public final Object f6815e;

    public C2035m(C0197c c0197c, C1981g c1981g, C2025c c2025c, List list) {
        this.f6813c = c0197c;
        this.f6814d = c1981g;
        this.f6815e = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m4270b(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!AbstractC1991q.f6698a.mo4225a(obj, accessibleObject)) {
            throw new C1938g(AbstractC2059a.m4317a(AbstractC2200d.m4586d(accessibleObject, true), " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    @Override // p151p1.InterfaceC1948q
    /* renamed from: a */
    public final AbstractC1947p mo4193a(C1935d c1935d, C2247a c2247a) {
        switch (this.f6812b) {
            case 0:
                Class cls = c2247a.f7513a;
                if (!Object.class.isAssignableFrom(cls)) {
                    return null;
                }
                AbstractC1978d.m4210e((List) this.f6815e);
                return AbstractC2200d.f7243a.mo4582g(cls) ? new C2034l(cls, m4271c(c1935d, c2247a, cls, true)) : new C2033k(((C0197c) this.f6813c).m491x(c2247a), m4271c(c1935d, c2247a, cls, false));
            default:
                Class cls2 = (Class) this.f6813c;
                Class cls3 = c2247a.f7513a;
                if (cls3 == cls2 || cls3 == ((Class) this.f6814d)) {
                    return (AbstractC1947p) this.f6815e;
                }
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x020b, code lost:
    
        r36 = r12;
        r13 = new p177w1.C2247a(p159r1.AbstractC1978d.m4213h(r1, r36, r36.getGenericSuperclass(), new java.util.HashMap()));
        r12 = r13.f7513a;
        r0 = r34;
        r14 = r35;
        r15 = r15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ba  */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LinkedHashMap m4271c(C1935d c1935d, C2247a c2247a, Class cls, boolean z2) {
        boolean z3;
        Method method;
        InterfaceC1955b interfaceC1955b;
        boolean z4;
        ArrayList arrayList;
        int size;
        int i;
        C2031i c2031i;
        int i3;
        int i4;
        Field[] fieldArr;
        Class cls2;
        C2247a c2247a2;
        LinkedHashMap linkedHashMap;
        boolean z5;
        ArrayList arrayList2;
        C2035m c2035m = this;
        C1935d c1935d2 = c1935d;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap2;
        }
        C2247a c2247a3 = c2247a;
        Class cls3 = cls;
        while (cls3 != Object.class) {
            Field[] declaredFields = cls3.getDeclaredFields();
            if (cls3 != cls && declaredFields.length > 0) {
                AbstractC1978d.m4210e((List) c2035m.f6815e);
            }
            int length = declaredFields.length;
            boolean z6 = false;
            int i5 = 0;
            while (true) {
                Type type = c2247a3.f7514b;
                if (i5 < length) {
                    Field field = declaredFields[i5];
                    boolean m4272d = c2035m.m4272d(field, true);
                    boolean m4272d2 = c2035m.m4272d(field, z6);
                    if (m4272d || m4272d2) {
                        if (!z2) {
                            z3 = m4272d2;
                        } else if (Modifier.isStatic(field.getModifiers())) {
                            z3 = z6;
                        } else {
                            Method mo4579d = AbstractC2200d.f7243a.mo4579d(field, cls3);
                            AbstractC2200d.m4587e(mo4579d);
                            if (mo4579d.getAnnotation(InterfaceC1955b.class) != null && field.getAnnotation(InterfaceC1955b.class) == null) {
                                throw new C1938g(AbstractC0087a.m241n("@SerializedName on ", AbstractC2200d.m4586d(mo4579d, z6), " is not supported"));
                            }
                            z3 = m4272d2;
                            method = mo4579d;
                            if (method == null) {
                                AbstractC2200d.m4587e(field);
                            }
                            Type m4213h = AbstractC1978d.m4213h(type, cls3, field.getGenericType(), new HashMap());
                            interfaceC1955b = (InterfaceC1955b) field.getAnnotation(InterfaceC1955b.class);
                            if (interfaceC1955b != null) {
                                arrayList2 = Collections.singletonList(field.getName());
                            } else {
                                String value = interfaceC1955b.value();
                                String[] alternate = interfaceC1955b.alternate();
                                if (alternate.length == 0) {
                                    arrayList2 = Collections.singletonList(value);
                                } else {
                                    z4 = true;
                                    ArrayList arrayList3 = new ArrayList(alternate.length + 1);
                                    arrayList3.add(value);
                                    Collections.addAll(arrayList3, alternate);
                                    arrayList = arrayList3;
                                    size = arrayList.size();
                                    C2031i c2031i2 = null;
                                    i = 0;
                                    while (i < size) {
                                        LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                        String str = (String) arrayList.get(i);
                                        boolean z7 = i != 0 ? false : m4272d;
                                        C2247a c2247a4 = new C2247a(m4213h);
                                        C2031i c2031i3 = c2031i2;
                                        Class cls4 = c2247a4.f7513a;
                                        boolean z8 = (cls4 == null || !cls4.isPrimitive()) ? false : z4;
                                        int modifiers = field.getModifiers();
                                        boolean z9 = (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) ? z4 : false;
                                        InterfaceC1954a interfaceC1954a = (InterfaceC1954a) field.getAnnotation(InterfaceC1954a.class);
                                        int i6 = i;
                                        AbstractC1947p m4262b = interfaceC1954a != null ? C2025c.m4262b((C0197c) c2035m.f6813c, c1935d2, c2247a4, interfaceC1954a) : null;
                                        boolean z10 = m4262b != null ? z4 : false;
                                        if (m4262b == null) {
                                            m4262b = c1935d2.m4187c(c2247a4);
                                        }
                                        int i7 = size;
                                        Type type2 = m4213h;
                                        Field field2 = field;
                                        int i8 = i5;
                                        ArrayList arrayList4 = arrayList;
                                        boolean z11 = z10;
                                        int i9 = length;
                                        Field[] fieldArr2 = declaredFields;
                                        Class cls5 = cls3;
                                        boolean z12 = z8;
                                        C2247a c2247a5 = c2247a3;
                                        c2031i2 = (C2031i) linkedHashMap3.put(str, new C2031i(str, field, z7, z3, false, method, z11, m4262b, c1935d, c2247a4, z12, z9));
                                        if (c2031i3 != null) {
                                            c2031i2 = c2031i3;
                                        }
                                        i = i6 + 1;
                                        c2035m = this;
                                        c1935d2 = c1935d;
                                        cls3 = cls5;
                                        linkedHashMap2 = linkedHashMap3;
                                        m4272d = z7;
                                        c2247a3 = c2247a5;
                                        length = i9;
                                        declaredFields = fieldArr2;
                                        i5 = i8;
                                        size = i7;
                                        m4213h = type2;
                                        field = field2;
                                        arrayList = arrayList4;
                                    }
                                    c2031i = c2031i2;
                                    Field field3 = field;
                                    i3 = i5;
                                    i4 = length;
                                    fieldArr = declaredFields;
                                    cls2 = cls3;
                                    c2247a2 = c2247a3;
                                    linkedHashMap = linkedHashMap2;
                                    z5 = false;
                                    if (c2031i != null) {
                                        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + c2031i.f6793a + "'; conflict is caused by fields " + AbstractC2200d.m4585c(c2031i.f6794b) + " and " + AbstractC2200d.m4585c(field3));
                                    }
                                }
                            }
                            arrayList = arrayList2;
                            z4 = true;
                            size = arrayList.size();
                            C2031i c2031i22 = null;
                            i = 0;
                            while (i < size) {
                            }
                            c2031i = c2031i22;
                            Field field32 = field;
                            i3 = i5;
                            i4 = length;
                            fieldArr = declaredFields;
                            cls2 = cls3;
                            c2247a2 = c2247a3;
                            linkedHashMap = linkedHashMap2;
                            z5 = false;
                            if (c2031i != null) {
                            }
                        }
                        method = null;
                        if (method == null) {
                        }
                        Type m4213h2 = AbstractC1978d.m4213h(type, cls3, field.getGenericType(), new HashMap());
                        interfaceC1955b = (InterfaceC1955b) field.getAnnotation(InterfaceC1955b.class);
                        if (interfaceC1955b != null) {
                        }
                        arrayList = arrayList2;
                        z4 = true;
                        size = arrayList.size();
                        C2031i c2031i222 = null;
                        i = 0;
                        while (i < size) {
                        }
                        c2031i = c2031i222;
                        Field field322 = field;
                        i3 = i5;
                        i4 = length;
                        fieldArr = declaredFields;
                        cls2 = cls3;
                        c2247a2 = c2247a3;
                        linkedHashMap = linkedHashMap2;
                        z5 = false;
                        if (c2031i != null) {
                        }
                    } else {
                        i3 = i5;
                        z5 = z6;
                        i4 = length;
                        fieldArr = declaredFields;
                        cls2 = cls3;
                        c2247a2 = c2247a3;
                        linkedHashMap = linkedHashMap2;
                    }
                    i5 = i3 + 1;
                    c2035m = this;
                    c1935d2 = c1935d;
                    cls3 = cls2;
                    linkedHashMap2 = linkedHashMap;
                    z6 = z5;
                    c2247a3 = c2247a2;
                    length = i4;
                    declaredFields = fieldArr;
                }
            }
        }
        return linkedHashMap2;
    }

    /* renamed from: d */
    public boolean m4272d(Field field, boolean z2) {
        Class<?> type = field.getType();
        C1981g c1981g = (C1981g) this.f6814d;
        c1981g.getClass();
        if (!C1981g.m4215c(type)) {
            c1981g.m4216b(z2);
            if ((field.getModifiers() & 136) == 0 && !field.isSynthetic() && !C1981g.m4215c(field.getType())) {
                List list = z2 ? c1981g.f6668b : c1981g.f6669c;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                }
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.f6812b) {
            case 1:
                return "Factory[type=" + ((Class) this.f6814d).getName() + "+" + ((Class) this.f6813c).getName() + ",adapter=" + ((AbstractC1947p) this.f6815e) + "]";
            default:
                return super.toString();
        }
    }

    public C2035m(Class cls, Class cls2, AbstractC1947p abstractC1947p) {
        this.f6813c = cls;
        this.f6814d = cls2;
        this.f6815e = abstractC1947p;
    }
}
