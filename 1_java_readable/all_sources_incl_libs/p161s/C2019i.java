package p161s;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p122h1.AbstractC1454d;

/* renamed from: s.i */
/* loaded from: classes.dex */
public final class C2019i implements Iterator, Map.Entry {

    /* renamed from: b */
    public int f6758b;

    /* renamed from: e */
    public final /* synthetic */ AbstractC1454d f6761e;

    /* renamed from: d */
    public boolean f6760d = false;

    /* renamed from: c */
    public int f6759c = -1;

    public C2019i(AbstractC1454d abstractC1454d) {
        this.f6761e = abstractC1454d;
        this.f6758b = abstractC1454d.mo3416d() - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f6760d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i = this.f6759c;
        AbstractC1454d abstractC1454d = this.f6761e;
        Object mo3414b = abstractC1454d.mo3414b(i, 0);
        if (key != mo3414b && (key == null || !key.equals(mo3414b))) {
            return false;
        }
        Object value = entry.getValue();
        Object mo3414b2 = abstractC1454d.mo3414b(this.f6759c, 1);
        return value == mo3414b2 || (value != null && value.equals(mo3414b2));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (!this.f6760d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f6761e.mo3414b(this.f6759c, 0);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (!this.f6760d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.f6761e.mo3414b(this.f6759c, 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6759c < this.f6758b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f6760d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i = this.f6759c;
        AbstractC1454d abstractC1454d = this.f6761e;
        Object mo3414b = abstractC1454d.mo3414b(i, 0);
        Object mo3414b2 = abstractC1454d.mo3414b(this.f6759c, 1);
        return (mo3414b == null ? 0 : mo3414b.hashCode()) ^ (mo3414b2 != null ? mo3414b2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f6759c++;
        this.f6760d = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f6760d) {
            throw new IllegalStateException();
        }
        this.f6761e.mo3420h(this.f6759c);
        this.f6759c--;
        this.f6758b--;
        this.f6760d = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f6760d) {
            return this.f6761e.mo3421i(this.f6759c, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
