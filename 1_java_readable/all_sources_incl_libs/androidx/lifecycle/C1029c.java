package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.c */
/* loaded from: classes.dex */
public final class C1029c {

    /* renamed from: a */
    public final int f3638a;

    /* renamed from: b */
    public final Method f3639b;

    public C1029c(int i, Method method) {
        this.f3638a = i;
        this.f3639b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1029c)) {
            return false;
        }
        C1029c c1029c = (C1029c) obj;
        return this.f3638a == c1029c.f3638a && this.f3639b.getName().equals(c1029c.f3639b.getName());
    }

    public final int hashCode() {
        return this.f3639b.getName().hashCode() + (this.f3638a * 31);
    }
}
