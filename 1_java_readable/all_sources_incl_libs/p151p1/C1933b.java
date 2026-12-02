package p151p1;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p181x1.C2293a;
import p181x1.C2294b;

/* renamed from: p1.b */
/* loaded from: classes.dex */
public final class C1933b extends AbstractC1947p {

    /* renamed from: a */
    public final /* synthetic */ int f6598a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC1947p f6599b;

    public /* synthetic */ C1933b(AbstractC1947p abstractC1947p, int i) {
        this.f6598a = i;
        this.f6599b = abstractC1947p;
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: a */
    public final Object mo4183a(C2293a c2293a) {
        switch (this.f6598a) {
            case 0:
                return new AtomicLong(((Number) this.f6599b.mo4183a(c2293a)).longValue());
            case 1:
                ArrayList arrayList = new ArrayList();
                c2293a.m4804a();
                while (c2293a.m4812o()) {
                    arrayList.add(Long.valueOf(((Number) this.f6599b.mo4183a(c2293a)).longValue()));
                }
                c2293a.m4808k();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            default:
                if (c2293a.m4796B() != 9) {
                    return this.f6599b.mo4183a(c2293a);
                }
                c2293a.m4821x();
                return null;
        }
    }

    @Override // p151p1.AbstractC1947p
    /* renamed from: b */
    public final void mo4184b(C2294b c2294b, Object obj) {
        switch (this.f6598a) {
            case 0:
                this.f6599b.mo4184b(c2294b, Long.valueOf(((AtomicLong) obj).get()));
                break;
            case 1:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                c2294b.m4825b();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    this.f6599b.mo4184b(c2294b, Long.valueOf(atomicLongArray.get(i)));
                }
                c2294b.m4828k();
                break;
            default:
                if (obj == null) {
                    c2294b.m4832o();
                    break;
                } else {
                    this.f6599b.mo4184b(c2294b, obj);
                    break;
                }
        }
    }
}
