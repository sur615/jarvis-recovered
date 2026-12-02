package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC1547i;
import p085X1.C0911g;
import p085X1.InterfaceC0907c;
import p146o0.InterfaceC1906j;

/* loaded from: classes.dex */
public abstract class SharedSQLiteStatement {
    private final RoomDatabase database;
    private final AtomicBoolean lock;
    private final InterfaceC0907c stmt$delegate;

    public SharedSQLiteStatement(RoomDatabase roomDatabase) {
        AbstractC1547i.m3505e("database", roomDatabase);
        this.database = roomDatabase;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = new C0911g(new SharedSQLiteStatement$stmt$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1906j createNewStatement() {
        return this.database.compileStatement(createQuery());
    }

    private final InterfaceC1906j getStmt() {
        return (InterfaceC1906j) this.stmt$delegate.getValue();
    }

    public InterfaceC1906j acquire() {
        assertNotMainThread();
        return getStmt(this.lock.compareAndSet(false, true));
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(InterfaceC1906j interfaceC1906j) {
        AbstractC1547i.m3505e("statement", interfaceC1906j);
        if (interfaceC1906j == getStmt()) {
            this.lock.set(false);
        }
    }

    private final InterfaceC1906j getStmt(boolean z2) {
        return z2 ? getStmt() : createNewStatement();
    }
}
