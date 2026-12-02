package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1173g;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p108d2.InterfaceC1381e;
import p133k2.InterfaceC1528l;
import p133k2.InterfaceC1532p;
import p167t2.InterfaceC2164t;

@InterfaceC1381e(m3296c = "androidx.room.RoomDatabaseKt$withTransaction$transactionBlock$1", m3297f = "RoomDatabaseExt.kt", m3298l = {62}, m3299m = "invokeSuspend")
/* loaded from: classes.dex */
public final class RoomDatabaseKt$withTransaction$transactionBlock$1 extends AbstractC1384h implements InterfaceC1532p {
    final /* synthetic */ InterfaceC1528l $block;
    final /* synthetic */ RoomDatabase $this_withTransaction;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomDatabaseKt$withTransaction$transactionBlock$1(RoomDatabase roomDatabase, InterfaceC1528l interfaceC1528l, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.$this_withTransaction = roomDatabase;
        this.$block = interfaceC1528l;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        RoomDatabaseKt$withTransaction$transactionBlock$1 roomDatabaseKt$withTransaction$transactionBlock$1 = new RoomDatabaseKt$withTransaction$transactionBlock$1(this.$this_withTransaction, this.$block, interfaceC1170d);
        roomDatabaseKt$withTransaction$transactionBlock$1.L$0 = obj;
        return roomDatabaseKt$withTransaction$transactionBlock$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [c2.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        TransactionElement transactionElement;
        TransactionElement transactionElement2 = EnumC1187a.f4024b;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC0730a.m1569P(obj);
                InterfaceC1173g interfaceC1173g = ((InterfaceC2164t) this.L$0).mo2239g().get(TransactionElement.Key);
                AbstractC1547i.m3502b(interfaceC1173g);
                TransactionElement transactionElement3 = (TransactionElement) interfaceC1173g;
                transactionElement3.acquire();
                try {
                    this.$this_withTransaction.beginTransaction();
                    try {
                        InterfaceC1528l interfaceC1528l = this.$block;
                        this.L$0 = transactionElement3;
                        this.label = 1;
                        Object invoke = interfaceC1528l.invoke(this);
                        if (invoke == transactionElement2) {
                            return transactionElement2;
                        }
                        transactionElement = transactionElement3;
                        obj = invoke;
                    } catch (Throwable th2) {
                        th = th2;
                        this.$this_withTransaction.endTransaction();
                        throw th;
                    }
                } catch (Throwable th3) {
                    transactionElement2 = transactionElement3;
                    th = th3;
                    transactionElement2.release();
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                transactionElement = (TransactionElement) this.L$0;
                try {
                    AbstractC0730a.m1569P(obj);
                } catch (Throwable th4) {
                    th = th4;
                    this.$this_withTransaction.endTransaction();
                    throw th;
                }
            }
            this.$this_withTransaction.setTransactionSuccessful();
            this.$this_withTransaction.endTransaction();
            transactionElement.release();
            return obj;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(InterfaceC2164t interfaceC2164t, InterfaceC1170d interfaceC1170d) {
        return ((RoomDatabaseKt$withTransaction$transactionBlock$1) create(interfaceC2164t, interfaceC1170d)).invokeSuspend(C0914j.f3069a);
    }
}
