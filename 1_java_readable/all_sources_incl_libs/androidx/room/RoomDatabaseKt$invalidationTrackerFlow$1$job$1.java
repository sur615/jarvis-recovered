package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;
import p070S2.AbstractC0730a;
import p085X1.C0906b;
import p085X1.C0914j;
import p088Y1.AbstractC0928h;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p108d2.InterfaceC1381e;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p175v2.C2231t;
import p175v2.InterfaceC2232u;

@InterfaceC1381e(m3296c = "androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$job$1", m3297f = "RoomDatabaseExt.kt", m3298l = {230}, m3299m = "invokeSuspend")
/* loaded from: classes.dex */
public final class RoomDatabaseKt$invalidationTrackerFlow$1$job$1 extends AbstractC1384h implements InterfaceC1532p {
    final /* synthetic */ InterfaceC2232u $$this$callbackFlow;
    final /* synthetic */ boolean $emitInitialState;
    final /* synthetic */ AtomicBoolean $ignoreInvalidation;
    final /* synthetic */ RoomDatabaseKt$invalidationTrackerFlow$1$observer$1 $observer;
    final /* synthetic */ String[] $tables;
    final /* synthetic */ RoomDatabase $this_invalidationTrackerFlow;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomDatabaseKt$invalidationTrackerFlow$1$job$1(RoomDatabase roomDatabase, RoomDatabaseKt$invalidationTrackerFlow$1$observer$1 roomDatabaseKt$invalidationTrackerFlow$1$observer$1, boolean z2, InterfaceC2232u interfaceC2232u, String[] strArr, AtomicBoolean atomicBoolean, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.$this_invalidationTrackerFlow = roomDatabase;
        this.$observer = roomDatabaseKt$invalidationTrackerFlow$1$observer$1;
        this.$emitInitialState = z2;
        this.$$this$callbackFlow = interfaceC2232u;
        this.$tables = strArr;
        this.$ignoreInvalidation = atomicBoolean;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new RoomDatabaseKt$invalidationTrackerFlow$1$job$1(this.$this_invalidationTrackerFlow, this.$observer, this.$emitInitialState, this.$$this$callbackFlow, this.$tables, this.$ignoreInvalidation, interfaceC1170d);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0730a.m1569P(obj);
                throw new C0906b();
            }
            AbstractC0730a.m1569P(obj);
            this.$this_invalidationTrackerFlow.getInvalidationTracker().addObserver(this.$observer);
            if (this.$emitInitialState) {
                ((C2231t) this.$$this$callbackFlow).mo4618f(AbstractC0928h.m1908d0(this.$tables));
            }
            this.$ignoreInvalidation.set(false);
            this.label = 1;
            AbstractC2168v.m4500c(this);
            return enumC1187a;
        } catch (Throwable th) {
            this.$this_invalidationTrackerFlow.getInvalidationTracker().removeObserver(this.$observer);
            throw th;
        }
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(InterfaceC2164t interfaceC2164t, InterfaceC1170d interfaceC1170d) {
        return ((RoomDatabaseKt$invalidationTrackerFlow$1$job$1) create(interfaceC2164t, interfaceC1170d)).invokeSuspend(C0914j.f3069a);
    }
}
