package p135l0;

/* renamed from: l0.a */
/* loaded from: classes.dex */
public final class C1600a {

    /* renamed from: a */
    public int f5701a;

    /* renamed from: b */
    public int f5702b;

    /* renamed from: c */
    public Object f5703c;

    /* renamed from: d */
    public int f5704d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1600a)) {
            return false;
        }
        C1600a c1600a = (C1600a) obj;
        int i = this.f5701a;
        if (i != c1600a.f5701a) {
            return false;
        }
        if (i == 8 && Math.abs(this.f5704d - this.f5702b) == 1 && this.f5704d == c1600a.f5702b && this.f5702b == c1600a.f5704d) {
            return true;
        }
        if (this.f5704d != c1600a.f5704d || this.f5702b != c1600a.f5702b) {
            return false;
        }
        Object obj2 = this.f5703c;
        if (obj2 != null) {
            if (!obj2.equals(c1600a.f5703c)) {
                return false;
            }
        } else if (c1600a.f5703c != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f5701a * 31) + this.f5702b) * 31) + this.f5704d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i = this.f5701a;
        sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb.append(",s:");
        sb.append(this.f5702b);
        sb.append("c:");
        sb.append(this.f5704d);
        sb.append(",p:");
        sb.append(this.f5703c);
        sb.append("]");
        return sb.toString();
    }
}
