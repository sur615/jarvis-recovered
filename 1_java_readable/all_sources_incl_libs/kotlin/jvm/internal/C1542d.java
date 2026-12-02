package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p030H1.C0282D;
import p040K2.AbstractC0415l;
import p085X1.C0908d;
import p088Y1.AbstractC0930j;
import p088Y1.AbstractC0931k;
import p088Y1.AbstractC0942v;
import p133k2.InterfaceC1517a;
import p133k2.InterfaceC1518b;
import p133k2.InterfaceC1519c;
import p133k2.InterfaceC1520d;
import p133k2.InterfaceC1521e;
import p133k2.InterfaceC1522f;
import p133k2.InterfaceC1523g;
import p133k2.InterfaceC1524h;
import p133k2.InterfaceC1525i;
import p133k2.InterfaceC1526j;
import p133k2.InterfaceC1527k;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1529m;
import p133k2.InterfaceC1530n;
import p133k2.InterfaceC1531o;
import p133k2.InterfaceC1532p;
import p133k2.InterfaceC1533q;
import p133k2.InterfaceC1534r;
import p133k2.InterfaceC1535s;
import p133k2.InterfaceC1536t;
import p133k2.InterfaceC1537u;
import p133k2.InterfaceC1538v;
import p156q2.InterfaceC1958c;
import p163s2.AbstractC2049j;

/* renamed from: kotlin.jvm.internal.d */
/* loaded from: classes.dex */
public final class C1542d implements InterfaceC1958c, InterfaceC1541c {

    /* renamed from: c */
    public static final Map f5527c;

    /* renamed from: d */
    public static final HashMap f5528d;

    /* renamed from: e */
    public static final LinkedHashMap f5529e;

    /* renamed from: b */
    public final Class f5530b;

    static {
        List m1931g0 = AbstractC0930j.m1931g0(InterfaceC1517a.class, InterfaceC1528l.class, InterfaceC1532p.class, InterfaceC1533q.class, InterfaceC1534r.class, C0282D.class, InterfaceC1535s.class, InterfaceC1536t.class, InterfaceC1537u.class, InterfaceC1538v.class, InterfaceC1518b.class, InterfaceC1519c.class, InterfaceC1520d.class, InterfaceC1521e.class, InterfaceC1522f.class, InterfaceC1523g.class, InterfaceC1524h.class, InterfaceC1525i.class, InterfaceC1526j.class, InterfaceC1527k.class, InterfaceC1529m.class, InterfaceC1530n.class, InterfaceC1531o.class);
        ArrayList arrayList = new ArrayList(AbstractC0931k.m1935k0(m1931g0));
        int i = 0;
        for (Object obj : m1931g0) {
            int i3 = i + 1;
            if (i < 0) {
                AbstractC0930j.m1934j0();
                throw null;
            }
            arrayList.add(new C0908d((Class) obj, Integer.valueOf(i)));
            i = i3;
        }
        f5527c = AbstractC0942v.m1940w0(arrayList);
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        HashMap hashMap3 = new HashMap();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        AbstractC1547i.m3504d("<get-values>(...)", values);
        for (String str : values) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            AbstractC1547i.m3502b(str);
            sb.append(AbstractC2049j.m4300e1(str));
            sb.append("CompanionObject");
            hashMap3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f5527c.entrySet()) {
            Class cls = (Class) entry.getKey();
            int intValue = ((Number) entry.getValue()).intValue();
            hashMap3.put(cls.getName(), "kotlin.Function" + intValue);
        }
        f5528d = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC0942v.m1938u0(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), AbstractC2049j.m4300e1((String) entry2.getValue()));
        }
        f5529e = linkedHashMap;
    }

    public C1542d(Class cls) {
        AbstractC1547i.m3505e("jClass", cls);
        this.f5530b = cls;
    }

    @Override // kotlin.jvm.internal.InterfaceC1541c
    /* renamed from: a */
    public final Class mo3500a() {
        return this.f5530b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1542d) && AbstractC0415l.m965g0(this).equals(AbstractC0415l.m965g0((InterfaceC1958c) obj));
    }

    public final int hashCode() {
        return AbstractC0415l.m965g0(this).hashCode();
    }

    public final String toString() {
        return this.f5530b.toString() + " (Kotlin reflection is not available)";
    }
}
