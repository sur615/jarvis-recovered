package p108d2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC1547i;
import p099b2.C1171e;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1172f;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1175i;
import p167t2.AbstractC2160r;
import p167t2.C2138g;
import p186y2.AbstractC2351a;
import p186y2.C2358h;

/* renamed from: d2.c */
/* loaded from: classes.dex */
public abstract class AbstractC1379c extends AbstractC1377a {
    private final InterfaceC1175i _context;
    private transient InterfaceC1170d intercepted;

    public AbstractC1379c(InterfaceC1170d interfaceC1170d, InterfaceC1175i interfaceC1175i) {
        super(interfaceC1170d);
        this._context = interfaceC1175i;
    }

    @Override // p099b2.InterfaceC1170d
    public InterfaceC1175i getContext() {
        InterfaceC1175i interfaceC1175i = this._context;
        AbstractC1547i.m3502b(interfaceC1175i);
        return interfaceC1175i;
    }

    public final InterfaceC1170d intercepted() {
        InterfaceC1170d interfaceC1170d = this.intercepted;
        if (interfaceC1170d == null) {
            InterfaceC1172f interfaceC1172f = (InterfaceC1172f) getContext().get(C1171e.f4006b);
            interfaceC1170d = interfaceC1172f != null ? new C2358h((AbstractC2160r) interfaceC1172f, this) : this;
            this.intercepted = interfaceC1170d;
        }
        return interfaceC1170d;
    }

    @Override // p108d2.AbstractC1377a
    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC1170d interfaceC1170d = this.intercepted;
        if (interfaceC1170d != null && interfaceC1170d != this) {
            InterfaceC1173g interfaceC1173g = getContext().get(C1171e.f4006b);
            AbstractC1547i.m3502b(interfaceC1173g);
            C2358h c2358h = (C2358h) interfaceC1170d;
            do {
                atomicReferenceFieldUpdater = C2358h.f7791i;
            } while (atomicReferenceFieldUpdater.get(c2358h) == AbstractC2351a.f7781d);
            Object obj = atomicReferenceFieldUpdater.get(c2358h);
            C2138g c2138g = obj instanceof C2138g ? (C2138g) obj : null;
            if (c2138g != null) {
                c2138g.m4454o();
            }
        }
        this.intercepted = C1378b.f5077b;
    }

    public AbstractC1379c(InterfaceC1170d interfaceC1170d) {
        this(interfaceC1170d, interfaceC1170d != null ? interfaceC1170d.getContext() : null);
    }
}
