package p045M;

import java.util.ArrayList;
import p019E2.C0197c;
import p051O.InterfaceC0481a;
import p161s.C2021k;

/* renamed from: M.e */
/* loaded from: classes.dex */
public final class C0459e implements InterfaceC0481a {

    /* renamed from: a */
    public final /* synthetic */ int f1710a;

    /* renamed from: b */
    public final /* synthetic */ Object f1711b;

    public /* synthetic */ C0459e(int i, Object obj) {
        this.f1710a = i;
        this.f1711b = obj;
    }

    @Override // p051O.InterfaceC0481a
    /* renamed from: a */
    public final void mo1040a(Object obj) {
        switch (this.f1710a) {
            case 0:
                C0460f c0460f = (C0460f) obj;
                if (c0460f == null) {
                    c0460f = new C0460f(-3);
                }
                ((C0197c) this.f1711b).m463H(c0460f);
                return;
            default:
                C0460f c0460f2 = (C0460f) obj;
                synchronized (AbstractC0461g.f1716c) {
                    try {
                        C2021k c2021k = AbstractC0461g.f1717d;
                        ArrayList arrayList = (ArrayList) c2021k.getOrDefault((String) this.f1711b, null);
                        if (arrayList == null) {
                            return;
                        }
                        c2021k.remove((String) this.f1711b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((InterfaceC0481a) arrayList.get(i)).mo1040a(c0460f2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
