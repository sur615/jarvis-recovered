package p106d0;

import java.util.ArrayList;
import p010C1.AbstractC0087a;

/* renamed from: d0.T */
/* loaded from: classes.dex */
public final class RunnableC1347T implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f4910b;

    /* renamed from: c */
    public final /* synthetic */ C1348U f4911c;

    /* renamed from: d */
    public final /* synthetic */ C1357h f4912d;

    public /* synthetic */ RunnableC1347T(C1357h c1357h, C1348U c1348u, int i) {
        this.f4910b = i;
        this.f4912d = c1357h;
        this.f4911c = c1348u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4910b) {
            case 0:
                ArrayList arrayList = this.f4912d.f4968b;
                C1348U c1348u = this.f4911c;
                if (arrayList.contains(c1348u)) {
                    AbstractC0087a.m228a(c1348u.f4915c.f5018F, c1348u.f4913a);
                    break;
                }
                break;
            default:
                C1357h c1357h = this.f4912d;
                ArrayList arrayList2 = c1357h.f4968b;
                C1348U c1348u2 = this.f4911c;
                arrayList2.remove(c1348u2);
                c1357h.f4969c.remove(c1348u2);
                break;
        }
    }
}
