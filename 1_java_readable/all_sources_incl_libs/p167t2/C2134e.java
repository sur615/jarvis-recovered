package p167t2;

import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;

/* renamed from: t2.e */
/* loaded from: classes.dex */
public final class C2134e implements InterfaceC2147k0 {

    /* renamed from: a */
    public final /* synthetic */ int f7038a;

    /* renamed from: b */
    public final Object f7039b;

    public /* synthetic */ C2134e(int i, Object obj) {
        this.f7038a = i;
        this.f7039b = obj;
    }

    public final String toString() {
        switch (this.f7038a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f7039b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((AbstractC1548j) this.f7039b).getClass().getSimpleName() + '@' + AbstractC2168v.m4508k(this) + ']';
            default:
                return "DisposeOnCancel[" + ((InterfaceC2105E) this.f7039b) + ']';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2134e(InterfaceC1528l interfaceC1528l) {
        this.f7038a = 1;
        this.f7039b = (AbstractC1548j) interfaceC1528l;
    }
}
