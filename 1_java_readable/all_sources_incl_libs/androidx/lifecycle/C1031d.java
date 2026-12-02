package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d */
/* loaded from: classes.dex */
public final class C1031d {

    /* renamed from: c */
    public static final C1031d f3642c = new C1031d();

    /* renamed from: a */
    public final HashMap f3643a = new HashMap();

    /* renamed from: b */
    public final HashMap f3644b = new HashMap();

    /* renamed from: b */
    public static void m2226b(HashMap hashMap, C1029c c1029c, EnumC1047n enumC1047n, Class cls) {
        EnumC1047n enumC1047n2 = (EnumC1047n) hashMap.get(c1029c);
        if (enumC1047n2 == null || enumC1047n == enumC1047n2) {
            if (enumC1047n2 == null) {
                hashMap.put(c1029c, enumC1047n);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c1029c.f3639b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC1047n2 + ", new value " + enumC1047n);
    }

    /* renamed from: a */
    public final C1027b m2227a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f3643a;
        if (superclass != null) {
            C1027b c1027b = (C1027b) hashMap2.get(superclass);
            if (c1027b == null) {
                c1027b = m2227a(superclass, null);
            }
            hashMap.putAll(c1027b.f3632b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C1027b c1027b2 = (C1027b) hashMap2.get(cls2);
            if (c1027b2 == null) {
                c1027b2 = m2227a(cls2, null);
            }
            for (Map.Entry entry : c1027b2.f3632b.entrySet()) {
                m2226b(hashMap, (C1029c) entry.getKey(), (EnumC1047n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            InterfaceC1006G interfaceC1006G = (InterfaceC1006G) method.getAnnotation(InterfaceC1006G.class);
            if (interfaceC1006G != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!InterfaceC1055v.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                EnumC1047n value = interfaceC1006G.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC1047n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != EnumC1047n.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m2226b(hashMap, new C1029c(i, method), value, cls);
                z2 = true;
            }
        }
        C1027b c1027b3 = new C1027b(hashMap);
        hashMap2.put(cls, c1027b3);
        this.f3644b.put(cls, Boolean.valueOf(z2));
        return c1027b3;
    }
}
