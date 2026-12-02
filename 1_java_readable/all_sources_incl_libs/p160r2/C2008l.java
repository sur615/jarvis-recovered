package p160r2;

import java.util.Iterator;
import p137l2.InterfaceC1649a;
import p163s2.C2041b;
import p163s2.C2042c;

/* renamed from: r2.l */
/* loaded from: classes.dex */
public final class C2008l implements Iterable, InterfaceC1649a {

    /* renamed from: b */
    public final /* synthetic */ C2042c f6720b;

    public C2008l(C2042c c2042c) {
        this.f6720b = c2042c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2041b(this.f6720b);
    }
}
