package p161s;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p122h1.AbstractC1454d;

/* renamed from: s.h */
/* loaded from: classes.dex */
public final class C2018h implements Set {

    /* renamed from: b */
    public final /* synthetic */ int f6756b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC1454d f6757c;

    public /* synthetic */ C2018h(AbstractC1454d abstractC1454d, int i) {
        this.f6756b = i;
        this.f6757c = abstractC1454d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f6756b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f6756b) {
            case 0:
                AbstractC1454d abstractC1454d = this.f6757c;
                int mo3416d = abstractC1454d.mo3416d();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    abstractC1454d.mo3419g(entry.getKey(), entry.getValue());
                }
                return mo3416d != abstractC1454d.mo3416d();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.f6756b) {
            case 0:
                this.f6757c.mo3413a();
                break;
            default:
                this.f6757c.mo3413a();
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f6756b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                AbstractC1454d abstractC1454d = this.f6757c;
                int mo3417e = abstractC1454d.mo3417e(key);
                if (mo3417e < 0) {
                    return false;
                }
                Object mo3414b = abstractC1454d.mo3414b(mo3417e, 1);
                Object value = entry.getValue();
                return mo3414b == value || (mo3414b != null && mo3414b.equals(value));
            default:
                return this.f6757c.mo3417e(obj) >= 0;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f6756b) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Map mo3415c = this.f6757c.mo3415c();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!mo3415c.containsKey(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.f6756b) {
        }
        return AbstractC1454d.m3412j(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        switch (this.f6756b) {
            case 0:
                AbstractC1454d abstractC1454d = this.f6757c;
                int i = 0;
                for (int mo3416d = abstractC1454d.mo3416d() - 1; mo3416d >= 0; mo3416d--) {
                    Object mo3414b = abstractC1454d.mo3414b(mo3416d, 0);
                    Object mo3414b2 = abstractC1454d.mo3414b(mo3416d, 1);
                    i += (mo3414b == null ? 0 : mo3414b.hashCode()) ^ (mo3414b2 == null ? 0 : mo3414b2.hashCode());
                }
                return i;
            default:
                AbstractC1454d abstractC1454d2 = this.f6757c;
                int i3 = 0;
                for (int mo3416d2 = abstractC1454d2.mo3416d() - 1; mo3416d2 >= 0; mo3416d2--) {
                    Object mo3414b3 = abstractC1454d2.mo3414b(mo3416d2, 0);
                    i3 += mo3414b3 == null ? 0 : mo3414b3.hashCode();
                }
                return i3;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f6756b) {
            case 0:
                if (this.f6757c.mo3416d() == 0) {
                }
                break;
            default:
                if (this.f6757c.mo3416d() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f6756b) {
            case 0:
                return new C2019i(this.f6757c);
            default:
                return new C2017g(this.f6757c, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f6756b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                AbstractC1454d abstractC1454d = this.f6757c;
                int mo3417e = abstractC1454d.mo3417e(obj);
                if (mo3417e < 0) {
                    return false;
                }
                abstractC1454d.mo3420h(mo3417e);
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f6756b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mo3415c = this.f6757c.mo3415c();
                int size = mo3415c.size();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    mo3415c.remove(it.next());
                }
                return size != mo3415c.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f6756b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                Map mo3415c = this.f6757c.mo3415c();
                int size = mo3415c.size();
                Iterator it = mo3415c.keySet().iterator();
                while (it.hasNext()) {
                    if (!collection.contains(it.next())) {
                        it.remove();
                    }
                }
                return size != mo3415c.size();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        switch (this.f6756b) {
        }
        return this.f6757c.mo3416d();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f6756b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f6757c.m3423q(0, objArr);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.f6756b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                AbstractC1454d abstractC1454d = this.f6757c;
                int mo3416d = abstractC1454d.mo3416d();
                Object[] objArr = new Object[mo3416d];
                for (int i = 0; i < mo3416d; i++) {
                    objArr[i] = abstractC1454d.mo3414b(i, 0);
                }
                return objArr;
        }
    }
}
