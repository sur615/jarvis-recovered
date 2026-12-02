package p179x;

import java.util.Iterator;

/* renamed from: x.g */
/* loaded from: classes.dex */
public class C2277g extends C2276f {

    /* renamed from: m */
    public int f7621m;

    public C2277g(AbstractC2285o abstractC2285o) {
        super(abstractC2285o);
        if (abstractC2285o instanceof C2281k) {
            this.f7613e = 2;
        } else {
            this.f7613e = 3;
        }
    }

    @Override // p179x.C2276f
    /* renamed from: d */
    public final void mo4769d(int i) {
        if (this.f7618j) {
            return;
        }
        this.f7618j = true;
        this.f7615g = i;
        Iterator it = this.f7619k.iterator();
        while (it.hasNext()) {
            InterfaceC2274d interfaceC2274d = (InterfaceC2274d) it.next();
            interfaceC2274d.mo4752a(interfaceC2274d);
        }
    }
}
