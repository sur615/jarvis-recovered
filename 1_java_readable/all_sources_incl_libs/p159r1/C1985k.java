package p159r1;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: r1.k */
/* loaded from: classes.dex */
public final class C1985k extends AbstractSet {

    /* renamed from: b */
    public final /* synthetic */ int f6677b;

    /* renamed from: c */
    public final /* synthetic */ C1987m f6678c;

    public /* synthetic */ C1985k(C1987m c1987m, int i) {
        this.f6677b = i;
        this.f6678c = c1987m;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f6677b) {
            case 0:
                this.f6678c.clear();
                break;
            default:
                this.f6678c.clear();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean contains(Object obj) {
        C1986l m4219a;
        switch (this.f6677b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                C1987m c1987m = this.f6678c;
                c1987m.getClass();
                Object key = entry.getKey();
                C1986l c1986l = null;
                if (key != null) {
                    try {
                        m4219a = c1987m.m4219a(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (m4219a != null && Objects.equals(m4219a.f6686i, entry.getValue())) {
                        c1986l = m4219a;
                    }
                    return c1986l == null;
                }
                m4219a = null;
                if (m4219a != null) {
                    c1986l = m4219a;
                }
                if (c1986l == null) {
                }
            default:
                return this.f6678c.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f6677b) {
            case 0:
                return new C1984j(this.f6678c, 0);
            default:
                return new C1984j(this.f6678c, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj) {
        C1986l m4219a;
        switch (this.f6677b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    C1987m c1987m = this.f6678c;
                    c1987m.getClass();
                    Object key = entry.getKey();
                    C1986l c1986l = null;
                    if (key != null) {
                        try {
                            m4219a = c1987m.m4219a(key, false);
                        } catch (ClassCastException unused) {
                        }
                        if (m4219a != null && Objects.equals(m4219a.f6686i, entry.getValue())) {
                            c1986l = m4219a;
                        }
                        if (c1986l == null) {
                            c1987m.m4221c(c1986l, true);
                            break;
                        }
                    }
                    m4219a = null;
                    if (m4219a != null) {
                        c1986l = m4219a;
                    }
                    if (c1986l == null) {
                    }
                }
                break;
            default:
                C1987m c1987m2 = this.f6678c;
                c1987m2.getClass();
                C1986l c1986l2 = null;
                if (obj != null) {
                    try {
                        c1986l2 = c1987m2.m4219a(obj, false);
                    } catch (ClassCastException unused2) {
                    }
                }
                if (c1986l2 != null) {
                    c1987m2.m4221c(c1986l2, true);
                }
                if (c1986l2 != null) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f6677b) {
        }
        return this.f6678c.f6692e;
    }
}
