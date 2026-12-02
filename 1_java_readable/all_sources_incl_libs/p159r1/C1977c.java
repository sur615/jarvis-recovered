package p159r1;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* renamed from: r1.c */
/* loaded from: classes.dex */
public final class C1977c implements WildcardType, Serializable {

    /* renamed from: b */
    public final Type f6656b;

    /* renamed from: c */
    public final Type f6657c;

    public C1977c(Type[] typeArr, Type[] typeArr2) {
        AbstractC1978d.m4207b(typeArr2.length <= 1);
        AbstractC1978d.m4207b(typeArr.length == 1);
        if (typeArr2.length != 1) {
            Objects.requireNonNull(typeArr[0]);
            AbstractC1978d.m4208c(typeArr[0]);
            this.f6657c = null;
            this.f6656b = AbstractC1978d.m4206a(typeArr[0]);
            return;
        }
        Objects.requireNonNull(typeArr2[0]);
        AbstractC1978d.m4208c(typeArr2[0]);
        AbstractC1978d.m4207b(typeArr[0] == Object.class);
        this.f6657c = AbstractC1978d.m4206a(typeArr2[0]);
        this.f6656b = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && AbstractC1978d.m4209d(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f6657c;
        return type != null ? new Type[]{type} : AbstractC1978d.f6658a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f6656b};
    }

    public final int hashCode() {
        Type type = this.f6657c;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.f6656b.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f6657c;
        if (type != null) {
            return "? super " + AbstractC1978d.m4214i(type);
        }
        Type type2 = this.f6656b;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + AbstractC1978d.m4214i(type2);
    }
}
