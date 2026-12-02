package p170u1;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: u1.c */
/* loaded from: classes.dex */
public final class C2199c extends AbstractC2197a {

    /* renamed from: a */
    public final Method f7239a = Class.class.getMethod("isRecord", null);

    /* renamed from: b */
    public final Method f7240b;

    /* renamed from: c */
    public final Method f7241c;

    /* renamed from: d */
    public final Method f7242d;

    public C2199c() {
        Method method = Class.class.getMethod("getRecordComponents", null);
        this.f7240b = method;
        Class<?> componentType = method.getReturnType().getComponentType();
        this.f7241c = componentType.getMethod("getName", null);
        this.f7242d = componentType.getMethod("getType", null);
    }

    @Override // p170u1.AbstractC2197a
    /* renamed from: d */
    public final Method mo4579d(Field field, Class cls) {
        try {
            return cls.getMethod(field.getName(), null);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // p170u1.AbstractC2197a
    /* renamed from: e */
    public final Constructor mo4580e(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f7240b.invoke(cls, null);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = (Class) this.f7242d.invoke(objArr[i], null);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // p170u1.AbstractC2197a
    /* renamed from: f */
    public final String[] mo4581f(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f7240b.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                strArr[i] = (String) this.f7241c.invoke(objArr[i], null);
            }
            return strArr;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // p170u1.AbstractC2197a
    /* renamed from: g */
    public final boolean mo4582g(Class cls) {
        try {
            return ((Boolean) this.f7239a.invoke(cls, null)).booleanValue();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }
}
