package p151p1;

import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: p1.c */
/* loaded from: classes.dex */
public final class C1934c extends AbstractC1947p {

    /* renamed from: a */
    public AbstractC1947p f6600a;

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        AbstractC1947p abstractC1947p = this.f6600a;
        if (abstractC1947p != null) {
            return abstractC1947p.mo4183a(c2293a);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        AbstractC1947p abstractC1947p = this.f6600a;
        if (abstractC1947p == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        abstractC1947p.mo4184b(c2294b, obj);
    }
}
