package p106d0;

import java.util.ArrayList;

/* renamed from: d0.H */
/* loaded from: classes.dex */
public final class C1336H implements InterfaceC1335G {

    /* renamed from: a */
    public final int f4820a;

    /* renamed from: b */
    public final /* synthetic */ C1337I f4821b;

    public C1336H(C1337I c1337i, int i) {
        this.f4821b = c1337i;
        this.f4820a = i;
    }

    @Override // p106d0.InterfaceC1335G
    /* renamed from: a */
    public final boolean mo3166a(ArrayList arrayList, ArrayList arrayList2) {
        C1337I c1337i = this.f4821b;
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1337i.f4857w;
        int i = this.f4820a;
        if (abstractComponentCallbacksC1369t == null || i >= 0 || !abstractComponentCallbacksC1369t.m3283h().m3181N(-1, 0)) {
            return c1337i.m3182O(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
