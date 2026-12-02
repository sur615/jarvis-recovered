package p159r1;

import java.util.Map;

/* renamed from: r1.l */
/* loaded from: classes.dex */
public final class C1986l implements Map.Entry {

    /* renamed from: b */
    public C1986l f6679b;

    /* renamed from: c */
    public C1986l f6680c;

    /* renamed from: d */
    public C1986l f6681d;

    /* renamed from: e */
    public C1986l f6682e;

    /* renamed from: f */
    public C1986l f6683f;

    /* renamed from: g */
    public final Object f6684g;

    /* renamed from: h */
    public final boolean f6685h;

    /* renamed from: i */
    public Object f6686i;

    /* renamed from: j */
    public int f6687j;

    public C1986l(boolean z2) {
        this.f6684g = null;
        this.f6685h = z2;
        this.f6683f = this;
        this.f6682e = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f6684g;
        if (obj2 == null) {
            if (entry.getKey() != null) {
                return false;
            }
        } else if (!obj2.equals(entry.getKey())) {
            return false;
        }
        Object obj3 = this.f6686i;
        if (obj3 == null) {
            if (entry.getValue() != null) {
                return false;
            }
        } else if (!obj3.equals(entry.getValue())) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6684g;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6686i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f6684g;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f6686i;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f6685h) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f6686i;
        this.f6686i = obj;
        return obj2;
    }

    public final String toString() {
        return this.f6684g + "=" + this.f6686i;
    }

    public C1986l(boolean z2, C1986l c1986l, Object obj, C1986l c1986l2, C1986l c1986l3) {
        this.f6679b = c1986l;
        this.f6684g = obj;
        this.f6685h = z2;
        this.f6687j = 1;
        this.f6682e = c1986l2;
        this.f6683f = c1986l3;
        c1986l3.f6682e = this;
        c1986l2.f6683f = this;
    }
}
