package p162s1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import p019E2.C0197c;
import p151p1.AbstractC1947p;
import p151p1.C1933b;
import p151p1.C1935d;
import p151p1.InterfaceC1948q;
import p155q1.InterfaceC1954a;
import p159r1.AbstractC1978d;
import p177w1.C2247a;

/* renamed from: s1.c */
/* loaded from: classes.dex */
public final class C2025c implements InterfaceC1948q {

    /* renamed from: b */
    public final /* synthetic */ int f6779b;

    /* renamed from: c */
    public final C0197c f6780c;

    public /* synthetic */ C2025c(C0197c c0197c, int i) {
        this.f6779b = i;
        this.f6780c = c0197c;
    }

    /* renamed from: b */
    public static AbstractC1947p m4262b(C0197c c0197c, C1935d c1935d, C2247a c2247a, InterfaceC1954a interfaceC1954a) {
        AbstractC1947p mo4193a;
        Object mo1972i = c0197c.m491x(new C2247a(interfaceC1954a.value())).mo1972i();
        boolean nullSafe = interfaceC1954a.nullSafe();
        if (mo1972i instanceof AbstractC1947p) {
            mo4193a = (AbstractC1947p) mo1972i;
        } else {
            if (!(mo1972i instanceof InterfaceC1948q)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + mo1972i.getClass().getName() + " as a @JsonAdapter for " + AbstractC1978d.m4214i(c2247a.f7514b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            mo4193a = ((InterfaceC1948q) mo1972i).mo4193a(c1935d, c2247a);
        }
        return (mo4193a == null || !nullSafe) ? mo4193a : new C1933b(mo4193a, 2);
    }

    @Override // p151p1.InterfaceC1948q
    /* renamed from: a */
    public final AbstractC1947p mo4193a(C1935d c1935d, C2247a c2247a) {
        Class cls;
        Type[] actualTypeArguments;
        cls = Object.class;
        C0197c c0197c = this.f6780c;
        switch (this.f6779b) {
            case 0:
                Class cls2 = c2247a.f7513a;
                if (!Collection.class.isAssignableFrom(cls2)) {
                    return null;
                }
                Type type = c2247a.f7514b;
                if (type instanceof WildcardType) {
                    type = ((WildcardType) type).getUpperBounds()[0];
                }
                AbstractC1978d.m4207b(Collection.class.isAssignableFrom(cls2));
                Type m4213h = AbstractC1978d.m4213h(type, cls2, AbstractC1978d.m4211f(type, cls2, Collection.class), new HashMap());
                cls = m4213h instanceof ParameterizedType ? ((ParameterizedType) m4213h).getActualTypeArguments()[0] : Object.class;
                return new C2024b(c1935d, cls, c1935d.m4187c(new C2247a(cls)), c0197c.m491x(c2247a));
            case 1:
                InterfaceC1954a interfaceC1954a = (InterfaceC1954a) c2247a.f7513a.getAnnotation(InterfaceC1954a.class);
                if (interfaceC1954a == null) {
                    return null;
                }
                return m4262b(c0197c, c1935d, c2247a, interfaceC1954a);
            default:
                Class cls3 = c2247a.f7513a;
                if (!Map.class.isAssignableFrom(cls3)) {
                    return null;
                }
                Type type2 = c2247a.f7514b;
                if (type2 == Properties.class) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (type2 instanceof WildcardType) {
                        type2 = ((WildcardType) type2).getUpperBounds()[0];
                    }
                    AbstractC1978d.m4207b(Map.class.isAssignableFrom(cls3));
                    Type m4213h2 = AbstractC1978d.m4213h(type2, cls3, AbstractC1978d.m4211f(type2, cls3, Map.class), new HashMap());
                    actualTypeArguments = m4213h2 instanceof ParameterizedType ? ((ParameterizedType) m4213h2).getActualTypeArguments() : new Type[]{cls, cls};
                }
                Type type3 = actualTypeArguments[0];
                return new C2027e(this, c1935d, actualTypeArguments[0], (type3 == Boolean.TYPE || type3 == Boolean.class) ? AbstractC2039q.f6827c : c1935d.m4187c(new C2247a(type3)), actualTypeArguments[1], c1935d.m4187c(new C2247a(actualTypeArguments[1])), c0197c.m491x(c2247a));
        }
    }
}
