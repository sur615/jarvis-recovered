package androidx.room;

import android.os.CancellationSignal;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AbstractC1543e;
import p040K2.AbstractC0407d;
import p099b2.InterfaceC1170d;
import p099b2.InterfaceC1172f;
import p103c2.EnumC1187a;
import p135l0.C1606d;
import p167t2.AbstractC2168v;
import p167t2.C2116P;
import p167t2.C2138g;
import p178w2.InterfaceC2251d;

/* loaded from: classes.dex */
public final class CoroutinesRoom {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
            this();
        }

        public final <R> InterfaceC2251d createFlow(RoomDatabase roomDatabase, boolean z2, String[] strArr, Callable<R> callable) {
            return new C1606d(12, new CoroutinesRoom$Companion$createFlow$1(z2, roomDatabase, strArr, callable, null));
        }

        public final <R> Object execute(RoomDatabase roomDatabase, boolean z2, Callable<R> callable, InterfaceC1170d interfaceC1170d) {
            InterfaceC1172f transactionDispatcher;
            if (roomDatabase.isOpenInternal() && roomDatabase.inTransaction()) {
                return callable.call();
            }
            TransactionElement transactionElement = (TransactionElement) interfaceC1170d.getContext().get(TransactionElement.Key);
            if (transactionElement == null || (transactionDispatcher = transactionElement.getTransactionDispatcher$room_ktx_release()) == null) {
                transactionDispatcher = z2 ? CoroutinesRoomKt.getTransactionDispatcher(roomDatabase) : CoroutinesRoomKt.getQueryDispatcher(roomDatabase);
            }
            return AbstractC2168v.m4522y(transactionDispatcher, new CoroutinesRoom$Companion$execute$2(callable, null), interfaceC1170d);
        }

        private Companion() {
        }

        public final <R> Object execute(RoomDatabase roomDatabase, boolean z2, CancellationSignal cancellationSignal, Callable<R> callable, InterfaceC1170d interfaceC1170d) {
            InterfaceC1172f transactionDispatcher;
            if (roomDatabase.isOpenInternal() && roomDatabase.inTransaction()) {
                return callable.call();
            }
            TransactionElement transactionElement = (TransactionElement) interfaceC1170d.getContext().get(TransactionElement.Key);
            if (transactionElement == null || (transactionDispatcher = transactionElement.getTransactionDispatcher$room_ktx_release()) == null) {
                transactionDispatcher = z2 ? CoroutinesRoomKt.getTransactionDispatcher(roomDatabase) : CoroutinesRoomKt.getQueryDispatcher(roomDatabase);
            }
            C2138g c2138g = new C2138g(1, AbstractC0407d.m864S(interfaceC1170d));
            c2138g.m4457r();
            c2138g.m4459t(new CoroutinesRoom$Companion$execute$4$1(cancellationSignal, AbstractC2168v.m4514q(C2116P.f7020b, transactionDispatcher, null, new CoroutinesRoom$Companion$execute$4$job$1(callable, c2138g, null), 2)));
            Object m4456q = c2138g.m4456q();
            EnumC1187a enumC1187a = EnumC1187a.f4024b;
            return m4456q;
        }
    }

    private CoroutinesRoom() {
    }

    public static final <R> InterfaceC2251d createFlow(RoomDatabase roomDatabase, boolean z2, String[] strArr, Callable<R> callable) {
        return Companion.createFlow(roomDatabase, z2, strArr, callable);
    }

    public static final <R> Object execute(RoomDatabase roomDatabase, boolean z2, CancellationSignal cancellationSignal, Callable<R> callable, InterfaceC1170d interfaceC1170d) {
        return Companion.execute(roomDatabase, z2, cancellationSignal, callable, interfaceC1170d);
    }

    public static final <R> Object execute(RoomDatabase roomDatabase, boolean z2, Callable<R> callable, InterfaceC1170d interfaceC1170d) {
        return Companion.execute(roomDatabase, z2, callable, interfaceC1170d);
    }
}
