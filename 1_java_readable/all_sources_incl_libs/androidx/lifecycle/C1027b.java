package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b */
/* loaded from: classes.dex */
public final class C1027b {

    /* renamed from: a */
    public final HashMap f3631a = new HashMap();

    /* renamed from: b */
    public final HashMap f3632b;

    public C1027b(HashMap hashMap) {
        this.f3632b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC1047n enumC1047n = (EnumC1047n) entry.getValue();
            List list = (List) this.f3631a.get(enumC1047n);
            if (list == null) {
                list = new ArrayList();
                this.f3631a.put(enumC1047n, list);
            }
            list.add((C1029c) entry.getKey());
        }
    }

    /* renamed from: a */
    public static void m2221a(List list, InterfaceC1055v interfaceC1055v, EnumC1047n enumC1047n, InterfaceC1054u interfaceC1054u) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C1029c c1029c = (C1029c) list.get(size);
                c1029c.getClass();
                try {
                    int i = c1029c.f3638a;
                    Method method = c1029c.f3639b;
                    if (i == 0) {
                        method.invoke(interfaceC1054u, null);
                    } else if (i == 1) {
                        method.invoke(interfaceC1054u, interfaceC1055v);
                    } else if (i == 2) {
                        method.invoke(interfaceC1054u, interfaceC1055v, enumC1047n);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e3) {
                    throw new RuntimeException("Failed to call observer method", e3.getCause());
                }
            }
        }
    }
}
