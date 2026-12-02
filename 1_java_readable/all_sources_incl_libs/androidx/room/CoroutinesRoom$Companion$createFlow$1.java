package androidx.room;

import androidx.room.InvalidationTracker;
import java.util.Set;
import java.util.concurrent.Callable;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1172f;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p108d2.InterfaceC1381e;
import p133k2.InterfaceC1532p;
import p167t2.AbstractC2168v;
import p167t2.InterfaceC2164t;
import p175v2.AbstractC2221j;
import p175v2.C2213b;
import p175v2.C2216e;
import p175v2.InterfaceC2220i;
import p178w2.AbstractC2265r;
import p178w2.InterfaceC2252e;

@InterfaceC1381e(m3296c = "androidx.room.CoroutinesRoom$Companion$createFlow$1", m3297f = "CoroutinesRoom.kt", m3298l = {111}, m3299m = "invokeSuspend")
/* loaded from: classes.dex */
public final class CoroutinesRoom$Companion$createFlow$1 extends AbstractC1384h implements InterfaceC1532p {
    final /* synthetic */ Callable<R> $callable;
    final /* synthetic */ RoomDatabase $db;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ String[] $tableNames;
    private /* synthetic */ Object L$0;
    int label;

    @InterfaceC1381e(m3296c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1", m3297f = "CoroutinesRoom.kt", m3298l = {137}, m3299m = "invokeSuspend")
    /* renamed from: androidx.room.CoroutinesRoom$Companion$createFlow$1$1 */
    public static final class C10911 extends AbstractC1384h implements InterfaceC1532p {
        final /* synthetic */ InterfaceC2252e $$this$flow;
        final /* synthetic */ Callable<R> $callable;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ String[] $tableNames;
        private /* synthetic */ Object L$0;
        int label;

        @InterfaceC1381e(m3296c = "androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1", m3297f = "CoroutinesRoom.kt", m3298l = {128, 130}, m3299m = "invokeSuspend")
        /* renamed from: androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends AbstractC1384h implements InterfaceC1532p {
            final /* synthetic */ Callable<R> $callable;
            final /* synthetic */ RoomDatabase $db;
            final /* synthetic */ CoroutinesRoom$Companion$createFlow$1$1$observer$1 $observer;
            final /* synthetic */ InterfaceC2220i $observerChannel;
            final /* synthetic */ InterfaceC2220i $resultChannel;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(RoomDatabase roomDatabase, CoroutinesRoom$Companion$createFlow$1$1$observer$1 coroutinesRoom$Companion$createFlow$1$1$observer$1, InterfaceC2220i interfaceC2220i, Callable callable, InterfaceC2220i interfaceC2220i2, InterfaceC1170d interfaceC1170d) {
                super(2, interfaceC1170d);
                this.$db = roomDatabase;
                this.$observer = coroutinesRoom$Companion$createFlow$1$1$observer$1;
                this.$observerChannel = interfaceC2220i;
                this.$callable = callable;
                this.$resultChannel = interfaceC2220i2;
            }

            @Override // p108d2.AbstractC1377a
            public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
                return new AnonymousClass1(this.$db, this.$observer, this.$observerChannel, this.$callable, this.$resultChannel, interfaceC1170d);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0045 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0051 A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:7:0x0010, B:9:0x003b, B:14:0x0049, B:16:0x0051, B:25:0x0023, B:27:0x0035), top: B:2:0x0006 }] */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0064 -> B:8:0x0013). Please report as a decompilation issue!!! */
            @Override // p108d2.AbstractC1377a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                C2213b it;
                C2213b c2213b;
                Object m4601b;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                int i = this.label;
                try {
                    if (i == 0) {
                        AbstractC0730a.m1569P(obj);
                        this.$db.getInvalidationTracker().addObserver(this.$observer);
                        it = this.$observerChannel.iterator();
                        this.L$0 = it;
                        this.label = 1;
                        m4601b = it.m4601b(this);
                        if (m4601b == enumC1187a) {
                        }
                    } else if (i == 1) {
                        c2213b = (C2213b) this.L$0;
                        AbstractC0730a.m1569P(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2213b = (C2213b) this.L$0;
                        AbstractC0730a.m1569P(obj);
                        it = c2213b;
                        this.L$0 = it;
                        this.label = 1;
                        m4601b = it.m4601b(this);
                        if (m4601b == enumC1187a) {
                            return enumC1187a;
                        }
                        c2213b = it;
                        obj = m4601b;
                        if (((Boolean) obj).booleanValue()) {
                            this.$db.getInvalidationTracker().removeObserver(this.$observer);
                            return C0914j.f3069a;
                        }
                        c2213b.m4602c();
                        Object call = this.$callable.call();
                        InterfaceC2220i interfaceC2220i = this.$resultChannel;
                        this.L$0 = c2213b;
                        this.label = 2;
                        if (interfaceC2220i.mo4615c(this, call) == enumC1187a) {
                            return enumC1187a;
                        }
                        it = c2213b;
                        this.L$0 = it;
                        this.label = 1;
                        m4601b = it.m4601b(this);
                        if (m4601b == enumC1187a) {
                        }
                    }
                } catch (Throwable th) {
                    this.$db.getInvalidationTracker().removeObserver(this.$observer);
                    throw th;
                }
            }

            @Override // p133k2.InterfaceC1532p
            public final Object invoke(InterfaceC2164t interfaceC2164t, InterfaceC1170d interfaceC1170d) {
                return ((AnonymousClass1) create(interfaceC2164t, interfaceC1170d)).invokeSuspend(C0914j.f3069a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10911(boolean z2, RoomDatabase roomDatabase, InterfaceC2252e interfaceC2252e, String[] strArr, Callable<R> callable, InterfaceC1170d interfaceC1170d) {
            super(2, interfaceC1170d);
            this.$inTransaction = z2;
            this.$db = roomDatabase;
            this.$$this$flow = interfaceC2252e;
            this.$tableNames = strArr;
            this.$callable = callable;
        }

        @Override // p108d2.AbstractC1377a
        public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
            C10911 c10911 = new C10911(this.$inTransaction, this.$db, this.$$this$flow, this.$tableNames, this.$callable, interfaceC1170d);
            c10911.L$0 = obj;
            return c10911;
        }

        /* JADX WARN: Type inference failed for: r8v0, types: [androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1] */
        @Override // p108d2.AbstractC1377a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1172f transactionDispatcher;
            EnumC1187a enumC1187a = EnumC1187a.f4024b;
            int i = this.label;
            C0914j c0914j = C0914j.f3069a;
            if (i == 0) {
                AbstractC0730a.m1569P(obj);
                InterfaceC2164t interfaceC2164t = (InterfaceC2164t) this.L$0;
                final C2216e m4636a = AbstractC2221j.m4636a(-1, 6, null);
                final String[] strArr = this.$tableNames;
                ?? r8 = new InvalidationTracker.Observer(strArr) { // from class: androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1
                    @Override // androidx.room.InvalidationTracker.Observer
                    public void onInvalidated(Set<String> set) {
                        m4636a.mo4618f(C0914j.f3069a);
                    }
                };
                m4636a.mo4618f(c0914j);
                TransactionElement transactionElement = (TransactionElement) interfaceC2164t.mo2239g().get(TransactionElement.Key);
                if (transactionElement == null || (transactionDispatcher = transactionElement.getTransactionDispatcher$room_ktx_release()) == null) {
                    transactionDispatcher = this.$inTransaction ? CoroutinesRoomKt.getTransactionDispatcher(this.$db) : CoroutinesRoomKt.getQueryDispatcher(this.$db);
                }
                C2216e m4636a2 = AbstractC2221j.m4636a(0, 7, null);
                AbstractC2168v.m4514q(interfaceC2164t, transactionDispatcher, null, new AnonymousClass1(this.$db, r8, m4636a, this.$callable, m4636a2, null), 2);
                InterfaceC2252e interfaceC2252e = this.$$this$flow;
                this.label = 1;
                Object m4746d = AbstractC2265r.m4746d(interfaceC2252e, m4636a2, true, this);
                if (m4746d != enumC1187a) {
                    m4746d = c0914j;
                }
                if (m4746d == enumC1187a) {
                    return enumC1187a;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0730a.m1569P(obj);
            }
            return c0914j;
        }

        @Override // p133k2.InterfaceC1532p
        public final Object invoke(InterfaceC2164t interfaceC2164t, InterfaceC1170d interfaceC1170d) {
            return ((C10911) create(interfaceC2164t, interfaceC1170d)).invokeSuspend(C0914j.f3069a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesRoom$Companion$createFlow$1(boolean z2, RoomDatabase roomDatabase, String[] strArr, Callable<R> callable, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.$inTransaction = z2;
        this.$db = roomDatabase;
        this.$tableNames = strArr;
        this.$callable = callable;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        CoroutinesRoom$Companion$createFlow$1 coroutinesRoom$Companion$createFlow$1 = new CoroutinesRoom$Companion$createFlow$1(this.$inTransaction, this.$db, this.$tableNames, this.$callable, interfaceC1170d);
        coroutinesRoom$Companion$createFlow$1.L$0 = obj;
        return coroutinesRoom$Companion$createFlow$1;
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = this.label;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            C10911 c10911 = new C10911(this.$inTransaction, this.$db, (InterfaceC2252e) this.L$0, this.$tableNames, this.$callable, null);
            this.label = 1;
            if (AbstractC2168v.m4503f(c10911, this) == enumC1187a) {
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
    public final Object invoke(InterfaceC2252e interfaceC2252e, InterfaceC1170d interfaceC1170d) {
        return ((CoroutinesRoom$Companion$createFlow$1) create(interfaceC2252e, interfaceC1170d)).invokeSuspend(C0914j.f3069a);
    }
}
