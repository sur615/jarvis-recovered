package p186y2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p099b2.InterfaceC1175i;
import p167t2.InterfaceC2147k0;

/* renamed from: y2.u */
/* loaded from: classes.dex */
public abstract class AbstractC2371u extends AbstractC2354d implements InterfaceC2147k0 {

    /* renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7820d = AtomicIntegerFieldUpdater.newUpdater(AbstractC2371u.class, "cleanedAndPointers$volatile");

    /* renamed from: c */
    public final long f7821c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC2371u(long j, AbstractC2371u abstractC2371u, int i) {
        super(abstractC2371u);
        this.f7821c = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // p186y2.AbstractC2354d
    /* renamed from: c */
    public final boolean mo4911c() {
        return f7820d.get(this) == mo213f() && m4910b() != null;
    }

    /* renamed from: e */
    public final boolean m4930e() {
        return f7820d.addAndGet(this, -65536) == mo213f() && m4910b() != null;
    }

    /* renamed from: f */
    public abstract int mo213f();

    /* renamed from: g */
    public abstract void mo214g(int i, InterfaceC1175i interfaceC1175i);

    /* renamed from: h */
    public final void m4931h() {
        if (f7820d.incrementAndGet(this) == mo213f()) {
            m4912d();
        }
    }

    /* renamed from: i */
    public final boolean m4932i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = f7820d;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == mo213f() && m4910b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
