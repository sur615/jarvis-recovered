package p088Y1;

import java.util.Iterator;
import java.util.List;
import p160r2.InterfaceC2003g;

/* renamed from: Y1.p */
/* loaded from: classes.dex */
public final class C0936p implements InterfaceC2003g {

    /* renamed from: a */
    public final /* synthetic */ int f3121a;

    /* renamed from: b */
    public final /* synthetic */ Object f3122b;

    public /* synthetic */ C0936p(int i, Object obj) {
        this.f3121a = i;
        this.f3122b = obj;
    }

    @Override // p160r2.InterfaceC2003g
    public final Iterator iterator() {
        switch (this.f3121a) {
            case 0:
                return ((List) this.f3122b).iterator();
            default:
                return (Iterator) this.f3122b;
        }
    }
}
