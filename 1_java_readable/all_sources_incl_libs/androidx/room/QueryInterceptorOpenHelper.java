package androidx.room;

import androidx.room.RoomDatabase;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC1547i;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1903g;

/* loaded from: classes.dex */
public final class QueryInterceptorOpenHelper implements InterfaceC1903g, DelegatingOpenHelper {
    private final InterfaceC1903g delegate;
    private final RoomDatabase.QueryCallback queryCallback;
    private final Executor queryCallbackExecutor;

    public QueryInterceptorOpenHelper(InterfaceC1903g interfaceC1903g, Executor executor, RoomDatabase.QueryCallback queryCallback) {
        AbstractC1547i.m3505e("delegate", interfaceC1903g);
        AbstractC1547i.m3505e("queryCallbackExecutor", executor);
        AbstractC1547i.m3505e("queryCallback", queryCallback);
        this.delegate = interfaceC1903g;
        this.queryCallbackExecutor = executor;
        this.queryCallback = queryCallback;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // p146o0.InterfaceC1903g
    public String getDatabaseName() {
        return this.delegate.getDatabaseName();
    }

    @Override // androidx.room.DelegatingOpenHelper
    public InterfaceC1903g getDelegate() {
        return this.delegate;
    }

    @Override // p146o0.InterfaceC1903g
    public InterfaceC1898b getReadableDatabase() {
        return new QueryInterceptorDatabase(getDelegate().getReadableDatabase(), this.queryCallbackExecutor, this.queryCallback);
    }

    @Override // p146o0.InterfaceC1903g
    public InterfaceC1898b getWritableDatabase() {
        return new QueryInterceptorDatabase(getDelegate().getWritableDatabase(), this.queryCallbackExecutor, this.queryCallback);
    }

    @Override // p146o0.InterfaceC1903g
    public void setWriteAheadLoggingEnabled(boolean z2) {
        this.delegate.setWriteAheadLoggingEnabled(z2);
    }
}
