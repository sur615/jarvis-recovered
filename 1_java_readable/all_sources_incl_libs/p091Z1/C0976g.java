package p091Z1;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.AbstractC0925e;

/* renamed from: Z1.g */
/* loaded from: classes.dex */
public final class C0976g extends AbstractC0925e {

    /* renamed from: b */
    public final /* synthetic */ int f3222b;

    /* renamed from: c */
    public final C0975f f3223c;

    public C0976g(C0975f c0975f, int i) {
        this.f3222b = i;
        switch (i) {
            case 1:
                AbstractC1547i.m3505e("backing", c0975f);
                this.f3223c = c0975f;
                break;
            default:
                AbstractC1547i.m3505e("backing", c0975f);
                this.f3223c = c0975f;
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f3222b) {
            case 0:
                AbstractC1547i.m3505e("element", (Map.Entry) obj);
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f3222b) {
            case 0:
                AbstractC1547i.m3505e("elements", collection);
                throw new UnsupportedOperationException();
            default:
                AbstractC1547i.m3505e("elements", collection);
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f3222b) {
            case 0:
                this.f3223c.clear();
                break;
            default:
                this.f3223c.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f3222b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                AbstractC1547i.m3505e("element", entry);
                return this.f3223c.m2011f(entry);
            default:
                return this.f3223c.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f3222b) {
            case 0:
                AbstractC1547i.m3505e("elements", collection);
                return this.f3223c.m2010e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // p088Y1.AbstractC0925e
    /* renamed from: f */
    public final int mo1889f() {
        switch (this.f3222b) {
        }
        return this.f3223c.f3217j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f3222b) {
        }
        return this.f3223c.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f3222b) {
            case 0:
                C0975f c0975f = this.f3223c;
                c0975f.getClass();
                return new C0973d(c0975f, 0);
            default:
                C0975f c0975f2 = this.f3223c;
                c0975f2.getClass();
                return new C0973d(c0975f2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f3222b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    AbstractC1547i.m3505e("element", entry);
                    C0975f c0975f = this.f3223c;
                    c0975f.getClass();
                    c0975f.m2008c();
                    int m2013h = c0975f.m2013h(entry.getKey());
                    if (m2013h >= 0) {
                        Object[] objArr = c0975f.f3210c;
                        AbstractC1547i.m3502b(objArr);
                        if (AbstractC1547i.m3501a(objArr[m2013h], entry.getValue())) {
                            c0975f.m2017l(m2013h);
                            break;
                        }
                    }
                }
                break;
            default:
                C0975f c0975f2 = this.f3223c;
                c0975f2.m2008c();
                int m2013h2 = c0975f2.m2013h(obj);
                if (m2013h2 >= 0) {
                    c0975f2.m2017l(m2013h2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f3222b) {
            case 0:
                AbstractC1547i.m3505e("elements", collection);
                this.f3223c.m2008c();
                break;
            default:
                AbstractC1547i.m3505e("elements", collection);
                this.f3223c.m2008c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f3222b) {
            case 0:
                AbstractC1547i.m3505e("elements", collection);
                this.f3223c.m2008c();
                break;
            default:
                AbstractC1547i.m3505e("elements", collection);
                this.f3223c.m2008c();
                break;
        }
        return super.retainAll(collection);
    }
}
