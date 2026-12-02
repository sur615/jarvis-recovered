package p177w1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import p159r1.AbstractC1978d;

/* renamed from: w1.a */
/* loaded from: classes.dex */
public class C2247a {

    /* renamed from: a */
    public final Class f7513a;

    /* renamed from: b */
    public final Type f7514b;

    /* renamed from: c */
    public final int f7515c;

    public C2247a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == C2247a.class) {
                Type m4206a = AbstractC1978d.m4206a(parameterizedType.getActualTypeArguments()[0]);
                this.f7514b = m4206a;
                this.f7513a = AbstractC1978d.m4212g(m4206a);
                this.f7515c = m4206a.hashCode();
                return;
            }
        } else if (genericSuperclass == C2247a.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2247a) {
            if (AbstractC1978d.m4209d(this.f7514b, ((C2247a) obj).f7514b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7515c;
    }

    public final String toString() {
        return AbstractC1978d.m4214i(this.f7514b);
    }

    public C2247a(Type type) {
        Objects.requireNonNull(type);
        Type m4206a = AbstractC1978d.m4206a(type);
        this.f7514b = m4206a;
        this.f7513a = AbstractC1978d.m4212g(m4206a);
        this.f7515c = m4206a.hashCode();
    }
}
