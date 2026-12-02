package p152p2;

/* renamed from: p2.c */
/* loaded from: classes.dex */
public final class C1951c extends C1949a {

    /* renamed from: e */
    public static final C1951c f6620e = new C1951c(1, 0, 1);

    public C1951c() {
        super(0, 1000, 1);
    }

    @Override // p152p2.C1949a
    public final boolean equals(Object obj) {
        if (obj instanceof C1951c) {
            if (!isEmpty() || !((C1951c) obj).isEmpty()) {
                C1951c c1951c = (C1951c) obj;
                if (this.f6613b == c1951c.f6613b) {
                    if (this.f6614c == c1951c.f6614c) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m4195f(int i) {
        return this.f6613b <= i && i <= this.f6614c;
    }

    @Override // p152p2.C1949a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f6613b * 31) + this.f6614c;
    }

    @Override // p152p2.C1949a
    public final boolean isEmpty() {
        return this.f6613b > this.f6614c;
    }

    @Override // p152p2.C1949a
    public final String toString() {
        return this.f6613b + ".." + this.f6614c;
    }
}
