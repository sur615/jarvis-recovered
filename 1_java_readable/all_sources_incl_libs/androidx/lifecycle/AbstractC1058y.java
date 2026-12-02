package androidx.lifecycle;

import com.jarvis.assistant.data.model.GeminiConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p092a.AbstractC0979a;
import p163s2.AbstractC2057r;

/* renamed from: androidx.lifecycle.y */
/* loaded from: classes.dex */
public abstract class AbstractC1058y {

    /* renamed from: a */
    public static final HashMap f3681a = new HashMap();

    /* renamed from: b */
    public static final HashMap f3682b = new HashMap();

    /* renamed from: a */
    public static void m2249a(Constructor constructor, InterfaceC1054u interfaceC1054u) {
        try {
            AbstractC1547i.m3504d("{\n            constructo…tance(`object`)\n        }", constructor.newInstance(interfaceC1054u));
            throw new ClassCastException();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    /* renamed from: b */
    public static int m2250b(Class cls) {
        Constructor<?> constructor;
        boolean z2;
        HashMap hashMap = f3681a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r3 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r3 != null ? r3.getName() : GeminiConstants.RELEASE_API_KEY;
                AbstractC1547i.m3504d("fullPackage", name);
                if (name.length() != 0) {
                    AbstractC1547i.m3504d("name", canonicalName);
                    canonicalName = canonicalName.substring(name.length() + 1);
                    AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", canonicalName);
                }
                AbstractC1547i.m3504d("if (fullPackage.isEmpty(…g(fullPackage.length + 1)", canonicalName);
                String concat = AbstractC2057r.m4311C0(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    concat = name + '.' + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
            HashMap hashMap2 = f3682b;
            if (constructor != null) {
                hashMap2.put(cls, AbstractC0979a.m2020C(constructor));
            } else {
                C1031d c1031d = C1031d.f3642c;
                HashMap hashMap3 = c1031d.f3644b;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    z2 = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                hashMap3.put(cls, Boolean.FALSE);
                                z2 = false;
                                break;
                            }
                            if (((InterfaceC1006G) declaredMethods[i3].getAnnotation(InterfaceC1006G.class)) != null) {
                                c1031d.m2227a(cls, declaredMethods);
                                z2 = true;
                                break;
                            }
                            i3++;
                        }
                    } catch (NoClassDefFoundError e3) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e3);
                    }
                }
                if (!z2) {
                    Class superclass = cls.getSuperclass();
                    if (superclass != null && InterfaceC1054u.class.isAssignableFrom(superclass)) {
                        AbstractC1547i.m3504d("superclass", superclass);
                        if (m2250b(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            AbstractC1547i.m3502b(obj);
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    Class<?>[] interfaces = cls.getInterfaces();
                    AbstractC1547i.m3504d("klass.interfaces", interfaces);
                    int length2 = interfaces.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 < length2) {
                            Class<?> cls2 = interfaces[i4];
                            if (cls2 != null && InterfaceC1054u.class.isAssignableFrom(cls2)) {
                                AbstractC1547i.m3504d("intrface", cls2);
                                if (m2250b(cls2) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls2);
                                AbstractC1547i.m3502b(obj2);
                                arrayList.addAll((Collection) obj2);
                            }
                            i4++;
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i = 2;
        }
        hashMap.put(cls, Integer.valueOf(i));
        return i;
    }
}
