package p151p1;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: p1.e */
/* loaded from: classes.dex */
public final class C1936e extends AbstractC1937f implements Iterable {

    /* renamed from: b */
    public final ArrayList f6607b = new ArrayList();

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof C1936e) && ((C1936e) obj).f6607b.equals(this.f6607b));
    }

    public final int hashCode() {
        return this.f6607b.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f6607b.iterator();
    }
}
