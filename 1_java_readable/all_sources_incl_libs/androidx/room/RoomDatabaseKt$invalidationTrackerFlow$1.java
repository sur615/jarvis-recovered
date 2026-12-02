package androidx.room;

import androidx.room.InvalidationTracker;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC1548j;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1172f;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p108d2.InterfaceC1381e;
import p133k2.InterfaceC1517a;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2126a;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2123X;
import p175v2.AbstractC2230s;
import p175v2.C2231t;
import p175v2.InterfaceC2232u;

@InterfaceC1381e(m3296c = "androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1", m3297f = "RoomDatabaseExt.kt", m3298l = {235}, m3299m = "invokeSuspend")
/* loaded from: classes.dex */
public final class RoomDatabaseKt$invalidationTrackerFlow$1 extends AbstractC1384h implements InterfaceC1532p {
    final /* synthetic */ boolean $emitInitialState;
    final /* synthetic */ String[] $tables;
    final /* synthetic */ RoomDatabase $this_invalidationTrackerFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* renamed from: androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$1 */
    public static final class C10941 extends AbstractC1548j implements InterfaceC1517a {
        final /* synthetic */ InterfaceC2123X $job;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10941(InterfaceC2123X interfaceC2123X) {
            super(0);
            this.$job = interfaceC2123X;
        }

        @Override // p133k2.InterfaceC1517a
        public /* bridge */ /* synthetic */ Object invoke() {
            m4973invoke();
            return C0914j.f3069a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m4973invoke() {
            this.$job.mo4431a(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomDatabaseKt$invalidationTrackerFlow$1(boolean z2, RoomDatabase roomDatabase, String[] strArr, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.$emitInitialState = z2;
        this.$this_invalidationTrackerFlow = roomDatabase;
        this.$tables = strArr;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        RoomDatabaseKt$invalidationTrackerFlow$1 roomDatabaseKt$invalidationTrackerFlow$1 = new RoomDatabaseKt$invalidationTrackerFlow$1(this.$emitInitialState, this.$this_invalidationTrackerFlow, this.$tables, interfaceC1170d);
        roomDatabaseKt$invalidationTrackerFlow$1.L$0 = obj;
        return roomDatabaseKt$invalidationTrackerFlow$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$observer$1] */
    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        InterfaceC1172f queryDispatcher;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.label;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            final InterfaceC2232u interfaceC2232u = (InterfaceC2232u) this.L$0;
            final AtomicBoolean atomicBoolean = new AtomicBoolean(this.$emitInitialState);
            final String[] strArr = this.$tables;
            ?? r5 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.RoomDatabaseKt$invalidationTrackerFlow$1$observer$1
                @Override // androidx.room.InvalidationTracker.Observer
                public void onInvalidated(Set<String> set) {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    ((C2231t) interfaceC2232u).mo4618f(set);
                }
            };
            TransactionElement transactionElement = (TransactionElement) ((AbstractC2126a) interfaceC2232u).f7027d.get(TransactionElement.Key);
            if (transactionElement == null || (queryDispatcher = transactionElement.getTransactionDispatcher$room_ktx_release()) == null) {
                queryDispatcher = CoroutinesRoomKt.getQueryDispatcher(this.$this_invalidationTrackerFlow);
            }
            C10941 c10941 = new C10941(AbstractC2168v.m4514q(interfaceC2232u, queryDispatcher, null, new RoomDatabaseKt$invalidationTrackerFlow$1$job$1(this.$this_invalidationTrackerFlow, r5, this.$emitInitialState, interfaceC2232u, this.$tables, atomicBoolean, null), 2));
            this.label = 1;
            if (AbstractC2230s.m4645a(interfaceC2232u, c10941, this) == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
        }
        return C0914j.f3069a;
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(InterfaceC2232u interfaceC2232u, InterfaceC1170d interfaceC1170d) {
        return ((RoomDatabaseKt$invalidationTrackerFlow$1) create(interfaceC2232u, interfaceC1170d)).invokeSuspend(C0914j.f3069a);
    }
}
