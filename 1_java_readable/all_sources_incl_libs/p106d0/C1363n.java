package p106d0;

import java.util.concurrent.atomic.AtomicReference;
import p105d.AbstractC1322c;

/* renamed from: d0.n */
/* loaded from: classes.dex */
public final class C1363n extends AbstractC1322c {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f4993a;

    public C1363n(AtomicReference atomicReference) {
        this.f4993a = atomicReference;
    }

    @Override // p105d.AbstractC1322c
    /* renamed from: a */
    public final void mo3160a(Object obj) {
        AbstractC1322c abstractC1322c = (AbstractC1322c) this.f4993a.get();
        if (abstractC1322c == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        abstractC1322c.mo3160a(obj);
    }
}
