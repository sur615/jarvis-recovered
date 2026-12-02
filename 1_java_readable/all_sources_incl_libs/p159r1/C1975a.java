package p159r1;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* renamed from: r1.a */
/* loaded from: classes.dex */
public final class C1975a implements GenericArrayType, Serializable {

    /* renamed from: b */
    public final Type f6652b;

    public C1975a(Type type) {
        Objects.requireNonNull(type);
        this.f6652b = AbstractC1978d.m4206a(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && AbstractC1978d.m4209d(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f6652b;
    }

    public final int hashCode() {
        return this.f6652b.hashCode();
    }

    public final String toString() {
        return AbstractC1978d.m4214i(this.f6652b) + "[]";
    }
}
