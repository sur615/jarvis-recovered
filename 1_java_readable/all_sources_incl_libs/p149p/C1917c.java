package p149p;

import java.util.Map;

/* renamed from: p.c */
/* loaded from: classes.dex */
public final class C1917c implements Map.Entry {

    /* renamed from: b */
    public final Object f6560b;

    /* renamed from: c */
    public final Object f6561c;

    /* renamed from: d */
    public C1917c f6562d;

    /* renamed from: e */
    public C1917c f6563e;

    public C1917c(Object obj, Object obj2) {
        this.f6560b = obj;
        this.f6561c = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1917c)) {
            return false;
        }
        C1917c c1917c = (C1917c) obj;
        return this.f6560b.equals(c1917c.f6560b) && this.f6561c.equals(c1917c.f6561c);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6560b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6561c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f6560b.hashCode() ^ this.f6561c.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f6560b + "=" + this.f6561c;
    }
}
