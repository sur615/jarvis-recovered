package p162s1;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p151p1.AbstractC1947p;
import p151p1.C1935d;
import p151p1.C1938g;
import p159r1.InterfaceC1988n;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: s1.b */
/* loaded from: classes.dex */
public final class C2024b extends AbstractC1947p {

    /* renamed from: d */
    public static final C2023a f6775d = new C2023a(0);

    /* renamed from: a */
    public final /* synthetic */ int f6776a = 1;

    /* renamed from: b */
    public final Object f6777b;

    /* renamed from: c */
    public final Object f6778c;

    public C2024b(C1935d c1935d, Type type, AbstractC1947p abstractC1947p, InterfaceC1988n interfaceC1988n) {
        this.f6777b = new C2036n(c1935d, abstractC1947p, type);
        this.f6778c = interfaceC1988n;
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        switch (this.f6776a) {
            case 0:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                c2293a.m4804a();
                while (c2293a.m4812o()) {
                    arrayList.add(((AbstractC1947p) ((C2036n) this.f6777b).f6818c).mo4183a(c2293a));
                }
                c2293a.m4808k();
                int size = arrayList.size();
                Class cls = (Class) this.f6778c;
                if (!cls.isPrimitive()) {
                    return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
                }
                Object newInstance = Array.newInstance((Class<?>) cls, size);
                for (int i = 0; i < size; i++) {
                    Array.set(newInstance, i, arrayList.get(i));
                }
                return newInstance;
            case 1:
                if (c2293a.m4796B() == 9) {
                    c2293a.m4821x();
                    return null;
                }
                Collection collection = (Collection) ((InterfaceC1988n) this.f6778c).mo1972i();
                c2293a.m4804a();
                while (c2293a.m4812o()) {
                    collection.add(((AbstractC1947p) ((C2036n) this.f6777b).f6818c).mo4183a(c2293a));
                }
                c2293a.m4808k();
                return collection;
            default:
                Object mo4183a = ((C2037o) this.f6777b).f6822d.mo4183a(c2293a);
                if (mo4183a != null) {
                    Class cls2 = (Class) this.f6778c;
                    if (!cls2.isInstance(mo4183a)) {
                        throw new C1938g("Expected a " + cls2.getName() + " but was " + mo4183a.getClass().getName() + "; at path " + c2293a.m4811n(true));
                    }
                }
                return mo4183a;
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        switch (this.f6776a) {
            case 0:
                if (obj == null) {
                    c2294b.m4832o();
                    break;
                } else {
                    c2294b.m4825b();
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        ((C2036n) this.f6777b).mo4184b(c2294b, Array.get(obj, i));
                    }
                    c2294b.m4828k();
                    break;
                }
            case 1:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    c2294b.m4832o();
                    break;
                } else {
                    c2294b.m4825b();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((C2036n) this.f6777b).mo4184b(c2294b, it.next());
                    }
                    c2294b.m4828k();
                    break;
                }
            default:
                ((C2037o) this.f6777b).f6822d.mo4184b(c2294b, obj);
                break;
        }
    }

    public C2024b(C1935d c1935d, AbstractC1947p abstractC1947p, Class cls) {
        this.f6777b = new C2036n(c1935d, abstractC1947p, cls);
        this.f6778c = cls;
    }

    public C2024b(C2037o c2037o, Class cls) {
        this.f6777b = c2037o;
        this.f6778c = cls;
    }
}
