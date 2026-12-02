package androidx.room;

import android.os.CancellationSignal;
import kotlin.jvm.internal.AbstractC1548j;
import p085X1.C0914j;
import p133k2.InterfaceC1528l;
import p167t2.InterfaceC2123X;

/* loaded from: classes.dex */
public final class CoroutinesRoom$Companion$execute$4$1 extends AbstractC1548j implements InterfaceC1528l {
    final /* synthetic */ CancellationSignal $cancellationSignal;
    final /* synthetic */ InterfaceC2123X $job;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesRoom$Companion$execute$4$1(CancellationSignal cancellationSignal, InterfaceC2123X interfaceC2123X) {
        super(1);
        this.$cancellationSignal = cancellationSignal;
        this.$job = interfaceC2123X;
    }

    @Override // p133k2.InterfaceC1528l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return C0914j.f3069a;
    }

    public final void invoke(Throwable th) {
        CancellationSignal cancellationSignal = this.$cancellationSignal;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        this.$job.mo4431a(null);
    }
}
