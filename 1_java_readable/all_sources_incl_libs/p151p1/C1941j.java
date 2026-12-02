package p151p1;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;
import p159r1.C1983i;

/* renamed from: p1.j */
/* loaded from: classes.dex */
public final class C1941j extends AbstractC1937f {

    /* renamed from: b */
    public final Serializable f6610b;

    public C1941j(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f6610b = bool;
    }

    /* renamed from: h */
    public static boolean m4190h(C1941j c1941j) {
        Serializable serializable = c1941j.f6610b;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1941j.class != obj.getClass()) {
            return false;
        }
        C1941j c1941j = (C1941j) obj;
        Serializable serializable = this.f6610b;
        Serializable serializable2 = c1941j.f6610b;
        if (serializable == null) {
            return serializable2 == null;
        }
        if (m4190h(this) && m4190h(c1941j)) {
            return m4191f().longValue() == c1941j.m4191f().longValue();
        }
        if (!(serializable instanceof Number) || !(serializable2 instanceof Number)) {
            return serializable.equals(serializable2);
        }
        double doubleValue = m4191f().doubleValue();
        double doubleValue2 = c1941j.m4191f().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    /* renamed from: f */
    public final Number m4191f() {
        Serializable serializable = this.f6610b;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new C1983i((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    /* renamed from: g */
    public final String m4192g() {
        Serializable serializable = this.f6610b;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return m4191f().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.f6610b;
        if (serializable == null) {
            return 31;
        }
        if (m4190h(this)) {
            doubleToLongBits = m4191f().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(m4191f().doubleValue());
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public C1941j(Number number) {
        Objects.requireNonNull(number);
        this.f6610b = number;
    }

    public C1941j(String str) {
        Objects.requireNonNull(str);
        this.f6610b = str;
    }
}
