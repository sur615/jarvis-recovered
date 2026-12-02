package androidx.room;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p099b2.InterfaceC1172f;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1174h;
import p099b2.InterfaceC1175i;
import p133k2.InterfaceC1532p;

/* loaded from: classes.dex */
public final class TransactionElement implements InterfaceC1173g {
    public static final Key Key = new Key(null);
    private final AtomicInteger referenceCount = new AtomicInteger(0);
    private final InterfaceC1172f transactionDispatcher;

    public static final class Key implements InterfaceC1174h {
        public /* synthetic */ Key(AbstractC1543e abstractC1543e) {
            this();
        }

        private Key() {
        }
    }

    public TransactionElement(InterfaceC1172f interfaceC1172f) {
        this.transactionDispatcher = interfaceC1172f;
    }

    public final void acquire() {
        this.referenceCount.incrementAndGet();
    }

    @Override // p099b2.InterfaceC1175i
    public <R> R fold(R r3, InterfaceC1532p interfaceC1532p) {
        AbstractC1547i.m3505e("operation", interfaceC1532p);
        return (R) interfaceC1532p.invoke(r3, this);
    }

    @Override // p099b2.InterfaceC1175i
    public <E extends InterfaceC1173g> E get(InterfaceC1174h interfaceC1174h) {
        return (E) AbstractC0730a.m1594v(this, interfaceC1174h);
    }

    @Override // p099b2.InterfaceC1173g
    public InterfaceC1174h getKey() {
        return Key;
    }

    public final InterfaceC1172f getTransactionDispatcher$room_ktx_release() {
        return this.transactionDispatcher;
    }

    @Override // p099b2.InterfaceC1175i
    public InterfaceC1175i minusKey(InterfaceC1174h interfaceC1174h) {
        return AbstractC0730a.m1561H(this, interfaceC1174h);
    }

    @Override // p099b2.InterfaceC1175i
    public InterfaceC1175i plus(InterfaceC1175i interfaceC1175i) {
        return AbstractC0730a.m1566M(this, interfaceC1175i);
    }

    public final void release() {
        if (this.referenceCount.decrementAndGet() < 0) {
            throw new IllegalStateException("Transaction was never started or was already released.");
        }
    }
}
