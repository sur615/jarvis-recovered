package androidx.room;

import java.util.concurrent.Callable;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p108d2.InterfaceC1381e;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

@InterfaceC1381e(m3296c = "androidx.room.CoroutinesRoom$Companion$execute$2", m3297f = "CoroutinesRoom.kt", m3298l = {}, m3299m = "invokeSuspend")
/* loaded from: classes.dex */
public final class CoroutinesRoom$Companion$execute$2 extends AbstractC1384h implements InterfaceC1532p {
    final /* synthetic */ Callable<R> $callable;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesRoom$Companion$execute$2(Callable<R> callable, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.$callable = callable;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new CoroutinesRoom$Companion$execute$2(this.$callable, interfaceC1170d);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0730a.m1569P(obj);
        return this.$callable.call();
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(InterfaceC2164t interfaceC2164t, InterfaceC1170d interfaceC1170d) {
        return ((CoroutinesRoom$Companion$execute$2) create(interfaceC2164t, interfaceC1170d)).invokeSuspend(C0914j.f3069a);
    }
}
