package p162s1;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import p010C1.AbstractC0087a;
import p085X1.C0906b;
import p170u1.AbstractC2197a;
import p170u1.AbstractC2200d;
import p181x1.C2293a;

/* renamed from: s1.l */
/* loaded from: classes.dex */
public final class C2034l extends AbstractC2032j {

    /* renamed from: e */
    public static final HashMap f6808e;

    /* renamed from: b */
    public final Constructor f6809b;

    /* renamed from: c */
    public final Object[] f6810c;

    /* renamed from: d */
    public final HashMap f6811d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Byte.TYPE, (byte) 0);
        hashMap.put(Short.TYPE, (short) 0);
        hashMap.put(Integer.TYPE, 0);
        hashMap.put(Long.TYPE, 0L);
        hashMap.put(Float.TYPE, Float.valueOf(0.0f));
        hashMap.put(Double.TYPE, Double.valueOf(0.0d));
        hashMap.put(Character.TYPE, (char) 0);
        hashMap.put(Boolean.TYPE, Boolean.FALSE);
        f6808e = hashMap;
    }

    public C2034l(Class cls, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.f6811d = new HashMap();
        AbstractC2197a abstractC2197a = AbstractC2200d.f7243a;
        Constructor mo4580e = abstractC2197a.mo4580e(cls);
        this.f6809b = mo4580e;
        AbstractC2200d.m4587e(mo4580e);
        String[] mo4581f = abstractC2197a.mo4581f(cls);
        for (int i = 0; i < mo4581f.length; i++) {
            this.f6811d.put(mo4581f[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.f6809b.getParameterTypes();
        this.f6810c = new Object[parameterTypes.length];
        for (int i3 = 0; i3 < parameterTypes.length; i3++) {
            this.f6810c[i3] = f6808e.get(parameterTypes[i3]);
        }
    }

    @Override // p162s1.AbstractC2032j
    /* renamed from: c */
    public final Object mo4267c() {
        return (Object[]) this.f6810c.clone();
    }

    @Override // p162s1.AbstractC2032j
    /* renamed from: d */
    public final Object mo4268d(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f6809b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e) {
            AbstractC2197a abstractC2197a = AbstractC2200d.f7243a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC2200d.m4584b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InstantiationException e4) {
            e = e4;
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC2200d.m4584b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC2200d.m4584b(constructor) + "' with args " + Arrays.toString(objArr), e5.getCause());
        }
    }

    @Override // p162s1.AbstractC2032j
    /* renamed from: e */
    public final void mo4269e(Object obj, C2293a c2293a, C2031i c2031i) {
        Object[] objArr = (Object[]) obj;
        HashMap hashMap = this.f6811d;
        String str = c2031i.f6795c;
        Integer num = (Integer) hashMap.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + AbstractC2200d.m4584b(this.f6809b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int intValue = num.intValue();
        Object mo4183a = c2031i.f6801i.mo4183a(c2293a);
        if (mo4183a != null || !c2031i.f6804l) {
            objArr[intValue] = mo4183a;
        } else {
            StringBuilder m246s = AbstractC0087a.m246s("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            m246s.append(c2293a.m4811n(false));
            throw new C0906b(m246s.toString());
        }
    }
}
