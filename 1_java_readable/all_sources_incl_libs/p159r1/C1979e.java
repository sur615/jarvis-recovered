package p159r1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.EnumSet;
import p151p1.C1938g;

/* renamed from: r1.e */
/* loaded from: classes.dex */
public final class C1979e implements InterfaceC1988n {

    /* renamed from: b */
    public final /* synthetic */ int f6659b;

    /* renamed from: c */
    public final /* synthetic */ Type f6660c;

    public /* synthetic */ C1979e(Type type, int i) {
        this.f6659b = i;
        this.f6660c = type;
    }

    @Override // p159r1.InterfaceC1988n
    /* renamed from: i */
    public final Object mo1972i() {
        switch (this.f6659b) {
            case 0:
                Type type = this.f6660c;
                if (!(type instanceof ParameterizedType)) {
                    throw new C1938g("Invalid EnumSet type: " + type.toString());
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new C1938g("Invalid EnumSet type: " + type.toString());
            default:
                Type type3 = this.f6660c;
                if (!(type3 instanceof ParameterizedType)) {
                    throw new C1938g("Invalid EnumMap type: " + type3.toString());
                }
                Type type4 = ((ParameterizedType) type3).getActualTypeArguments()[0];
                if (type4 instanceof Class) {
                    return new EnumMap((Class) type4);
                }
                throw new C1938g("Invalid EnumMap type: " + type3.toString());
        }
    }
}
