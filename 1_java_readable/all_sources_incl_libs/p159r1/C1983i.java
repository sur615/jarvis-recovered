package p159r1;

import java.math.BigDecimal;

/* renamed from: r1.i */
/* loaded from: classes.dex */
public final class C1983i extends Number {

    /* renamed from: b */
    public final String f6671b;

    public C1983i(String str) {
        this.f6671b = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f6671b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1983i)) {
            return false;
        }
        Object obj2 = ((C1983i) obj).f6671b;
        String str = this.f6671b;
        return str == obj2 || str.equals(obj2);
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f6671b);
    }

    public final int hashCode() {
        return this.f6671b.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f6671b;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f6671b;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return new BigDecimal(str).longValue();
        }
    }

    public final String toString() {
        return this.f6671b;
    }
}
