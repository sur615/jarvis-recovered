package androidx.room;

import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.AbstractC1547i;
import p040K2.AbstractC0407d;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.AbstractC1167a;
import p099b2.C1171e;
import p099b2.C1176j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1172f;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1175i;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p108d2.InterfaceC1381e;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.C2138g;
import p167t2.InterfaceC2136f;
import p167t2.InterfaceC2164t;
import p175v2.EnumC2212a;
import p178w2.C2250c;
import p178w2.InterfaceC2251d;
import p186y2.C2375y;

/* loaded from: classes.dex */
public final class RoomDatabaseKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC1175i createTransactionContext(RoomDatabase roomDatabase, InterfaceC1172f interfaceC1172f) {
        TransactionElement transactionElement = new TransactionElement(interfaceC1172f);
        C2375y c2375y = new C2375y(Integer.valueOf(System.identityHashCode(transactionElement)), roomDatabase.getSuspendingTransactionId());
        AbstractC1167a abstractC1167a = (AbstractC1167a) interfaceC1172f;
        abstractC1167a.getClass();
        return AbstractC0730a.m1566M(abstractC1167a, transactionElement).plus(c2375y);
    }

    public static final InterfaceC2251d invalidationTrackerFlow(RoomDatabase roomDatabase, String[] strArr, boolean z2) {
        return new C2250c(new RoomDatabaseKt$invalidationTrackerFlow$1(z2, roomDatabase, strArr, null), C1176j.f4007b, -2, EnumC2212a.f7271b);
    }

    public static /* synthetic */ InterfaceC2251d invalidationTrackerFlow$default(RoomDatabase roomDatabase, String[] strArr, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        return invalidationTrackerFlow(roomDatabase, strArr, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <R> Object startTransactionCoroutine(final RoomDatabase roomDatabase, final InterfaceC1175i interfaceC1175i, final InterfaceC1532p interfaceC1532p, InterfaceC1170d interfaceC1170d) {
        final C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(interfaceC1170d));
        c2138g.m4457r();
        try {
            roomDatabase.getTransactionExecutor().execute(new Runnable() { // from class: androidx.room.RoomDatabaseKt$startTransactionCoroutine$2$1

                @InterfaceC1381e(m3296c = "androidx.room.RoomDatabaseKt$startTransactionCoroutine$2$1$1", m3297f = "RoomDatabaseExt.kt", m3298l = {103}, m3299m = "invokeSuspend")
                /* renamed from: androidx.room.RoomDatabaseKt$startTransactionCoroutine$2$1$1 */
                public static final class C10951 extends AbstractC1384h implements InterfaceC1532p {
                    final /* synthetic */ InterfaceC2136f $continuation;
                    final /* synthetic */ RoomDatabase $this_startTransactionCoroutine;
                    final /* synthetic */ InterfaceC1532p $transactionBlock;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C10951(RoomDatabase roomDatabase, InterfaceC2136f interfaceC2136f, InterfaceC1532p interfaceC1532p, InterfaceC1170d interfaceC1170d) {
                        super(2, interfaceC1170d);
                        this.$this_startTransactionCoroutine = roomDatabase;
                        this.$continuation = interfaceC2136f;
                        this.$transactionBlock = interfaceC1532p;
                    }

                    @Override // p108d2.AbstractC1377a
                    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
                        C10951 c10951 = new C10951(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, interfaceC1170d);
                        c10951.L$0 = obj;
                        return c10951;
                    }

                    @Override // p108d2.AbstractC1377a
                    public final Object invokeSuspend(Object obj) {
                        InterfaceC1175i createTransactionContext;
                        InterfaceC1170d interfaceC1170d;
                        EnumC1187a enumC1187a = EnumC1187a.f4024b;
                        int i = this.label;
                        if (i == 0) {
                            AbstractC0730a.m1569P(obj);
                            InterfaceC1173g interfaceC1173g = ((InterfaceC2164t) this.L$0).mo2239g().get(C1171e.f4006b);
                            AbstractC1547i.m3502b(interfaceC1173g);
                            createTransactionContext = RoomDatabaseKt.createTransactionContext(this.$this_startTransactionCoroutine, (InterfaceC1172f) interfaceC1173g);
                            InterfaceC2136f interfaceC2136f = this.$continuation;
                            InterfaceC1532p interfaceC1532p = this.$transactionBlock;
                            this.L$0 = interfaceC2136f;
                            this.label = 1;
                            obj = AbstractC2168v.m4522y(createTransactionContext, interfaceC1532p, this);
                            if (obj == enumC1187a) {
                                return enumC1187a;
                            }
                            interfaceC1170d = interfaceC2136f;
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC1170d = (InterfaceC1170d) this.L$0;
                            AbstractC0730a.m1569P(obj);
                        }
                        interfaceC1170d.resumeWith(obj);
                        return C0914j.f3069a;
                    }

                    @Override // p133k2.InterfaceC1532p
                    public final Object invoke(InterfaceC2164t interfaceC2164t, InterfaceC1170d interfaceC1170d) {
                        return ((C10951) create(interfaceC2164t, interfaceC1170d)).invokeSuspend(C0914j.f3069a);
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        AbstractC2168v.m4517t(InterfaceC1175i.this.minusKey(C1171e.f4006b), new C10951(roomDatabase, c2138g, interfaceC1532p, null));
                    } catch (Throwable th) {
                        c2138g.mo206k(th);
                    }
                }
            });
        } catch (RejectedExecutionException e) {
            c2138g.mo206k(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        Object m4456q = c2138g.m4456q();
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        return m4456q;
    }

    public static final <R> Object withTransaction(RoomDatabase roomDatabase, InterfaceC1528l interfaceC1528l, InterfaceC1170d interfaceC1170d) {
        RoomDatabaseKt$withTransaction$transactionBlock$1 roomDatabaseKt$withTransaction$transactionBlock$1 = new RoomDatabaseKt$withTransaction$transactionBlock$1(roomDatabase, interfaceC1528l, null);
        TransactionElement transactionElement = (TransactionElement) interfaceC1170d.getContext().get(TransactionElement.Key);
        InterfaceC1172f transactionDispatcher$room_ktx_release = transactionElement != null ? transactionElement.getTransactionDispatcher$room_ktx_release() : null;
        return transactionDispatcher$room_ktx_release != null ? AbstractC2168v.m4522y(transactionDispatcher$room_ktx_release, roomDatabaseKt$withTransaction$transactionBlock$1, interfaceC1170d) : startTransactionCoroutine(roomDatabase, interfaceC1170d.getContext(), roomDatabaseKt$withTransaction$transactionBlock$1, interfaceC1170d);
    }
}
