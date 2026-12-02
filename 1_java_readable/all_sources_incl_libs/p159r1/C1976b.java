package p159r1;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* renamed from: r1.b */
/* loaded from: classes.dex */
public final class C1976b implements ParameterizedType, Serializable {

    /* renamed from: b */
    public final Type f6653b;

    /* renamed from: c */
    public final Type f6654c;

    /* renamed from: d */
    public final Type[] f6655d;

    public C1976b(Type type, Type type2, Type... typeArr) {
        Objects.requireNonNull(type2);
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z2 = true;
            boolean z3 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
            if (type == null && !z3) {
                z2 = false;
            }
            AbstractC1978d.m4207b(z2);
        }
        this.f6653b = type == null ? null : AbstractC1978d.m4206a(type);
        this.f6654c = AbstractC1978d.m4206a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f6655d = typeArr2;
        int length = typeArr2.length;
        for (int i = 0; i < length; i++) {
            Objects.requireNonNull(this.f6655d[i]);
            AbstractC1978d.m4208c(this.f6655d[i]);
            Type[] typeArr3 = this.f6655d;
            typeArr3[i] = AbstractC1978d.m4206a(typeArr3[i]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && AbstractC1978d.m4209d(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f6655d.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f6653b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f6654c;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f6655d) ^ this.f6654c.hashCode();
        Type type = this.f6653b;
        return hashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.f6655d;
        int length = typeArr.length;
        Type type = this.f6654c;
        if (length == 0) {
            return AbstractC1978d.m4214i(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(AbstractC1978d.m4214i(type));
        sb.append("<");
        sb.append(AbstractC1978d.m4214i(typeArr[0]));
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            sb.append(AbstractC1978d.m4214i(typeArr[i]));
        }
        sb.append(">");
        return sb.toString();
    }
}
