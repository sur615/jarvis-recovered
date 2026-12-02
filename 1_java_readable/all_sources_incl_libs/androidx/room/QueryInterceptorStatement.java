package androidx.room;

import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC1547i;
import p146o0.InterfaceC1906j;

/* loaded from: classes.dex */
public final class QueryInterceptorStatement implements InterfaceC1906j {
    private final List<Object> bindArgsCache;
    private final InterfaceC1906j delegate;
    private final RoomDatabase.QueryCallback queryCallback;
    private final Executor queryCallbackExecutor;
    private final String sqlStatement;

    public QueryInterceptorStatement(InterfaceC1906j interfaceC1906j, String str, Executor executor, RoomDatabase.QueryCallback queryCallback) {
        AbstractC1547i.m3505e("delegate", interfaceC1906j);
        AbstractC1547i.m3505e("sqlStatement", str);
        AbstractC1547i.m3505e("queryCallbackExecutor", executor);
        AbstractC1547i.m3505e("queryCallback", queryCallback);
        this.delegate = interfaceC1906j;
        this.sqlStatement = str;
        this.queryCallbackExecutor = executor;
        this.queryCallback = queryCallback;
        this.bindArgsCache = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execute$lambda$0(QueryInterceptorStatement queryInterceptorStatement) {
        AbstractC1547i.m3505e("this$0", queryInterceptorStatement);
        queryInterceptorStatement.queryCallback.onQuery(queryInterceptorStatement.sqlStatement, queryInterceptorStatement.bindArgsCache);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeInsert$lambda$2(QueryInterceptorStatement queryInterceptorStatement) {
        AbstractC1547i.m3505e("this$0", queryInterceptorStatement);
        queryInterceptorStatement.queryCallback.onQuery(queryInterceptorStatement.sqlStatement, queryInterceptorStatement.bindArgsCache);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeUpdateDelete$lambda$1(QueryInterceptorStatement queryInterceptorStatement) {
        AbstractC1547i.m3505e("this$0", queryInterceptorStatement);
        queryInterceptorStatement.queryCallback.onQuery(queryInterceptorStatement.sqlStatement, queryInterceptorStatement.bindArgsCache);
    }

    private final void saveArgsToCache(int i, Object obj) {
        int i3 = i - 1;
        if (i3 >= this.bindArgsCache.size()) {
            int size = (i3 - this.bindArgsCache.size()) + 1;
            for (int i4 = 0; i4 < size; i4++) {
                this.bindArgsCache.add(null);
            }
        }
        this.bindArgsCache.set(i3, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void simpleQueryForLong$lambda$3(QueryInterceptorStatement queryInterceptorStatement) {
        AbstractC1547i.m3505e("this$0", queryInterceptorStatement);
        queryInterceptorStatement.queryCallback.onQuery(queryInterceptorStatement.sqlStatement, queryInterceptorStatement.bindArgsCache);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void simpleQueryForString$lambda$4(QueryInterceptorStatement queryInterceptorStatement) {
        AbstractC1547i.m3505e("this$0", queryInterceptorStatement);
        queryInterceptorStatement.queryCallback.onQuery(queryInterceptorStatement.sqlStatement, queryInterceptorStatement.bindArgsCache);
    }

    @Override // p146o0.InterfaceC1904h
    public void bindBlob(int i, byte[] bArr) {
        AbstractC1547i.m3505e("value", bArr);
        saveArgsToCache(i, bArr);
        this.delegate.bindBlob(i, bArr);
    }

    @Override // p146o0.InterfaceC1904h
    public void bindDouble(int i, double d3) {
        saveArgsToCache(i, Double.valueOf(d3));
        this.delegate.bindDouble(i, d3);
    }

    @Override // p146o0.InterfaceC1904h
    public void bindLong(int i, long j) {
        saveArgsToCache(i, Long.valueOf(j));
        this.delegate.bindLong(i, j);
    }

    @Override // p146o0.InterfaceC1904h
    public void bindNull(int i) {
        saveArgsToCache(i, null);
        this.delegate.bindNull(i);
    }

    @Override // p146o0.InterfaceC1904h
    public void bindString(int i, String str) {
        AbstractC1547i.m3505e("value", str);
        saveArgsToCache(i, str);
        this.delegate.bindString(i, str);
    }

    @Override // p146o0.InterfaceC1904h
    public void clearBindings() {
        this.bindArgsCache.clear();
        this.delegate.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // p146o0.InterfaceC1906j
    public void execute() {
        this.queryCallbackExecutor.execute(new RunnableC1101f(this, 3));
        this.delegate.execute();
    }

    @Override // p146o0.InterfaceC1906j
    public long executeInsert() {
        this.queryCallbackExecutor.execute(new RunnableC1101f(this, 1));
        return this.delegate.executeInsert();
    }

    @Override // p146o0.InterfaceC1906j
    public int executeUpdateDelete() {
        this.queryCallbackExecutor.execute(new RunnableC1101f(this, 4));
        return this.delegate.executeUpdateDelete();
    }

    @Override // p146o0.InterfaceC1906j
    public long simpleQueryForLong() {
        this.queryCallbackExecutor.execute(new RunnableC1101f(this, 0));
        return this.delegate.simpleQueryForLong();
    }

    @Override // p146o0.InterfaceC1906j
    public String simpleQueryForString() {
        this.queryCallbackExecutor.execute(new RunnableC1101f(this, 2));
        return this.delegate.simpleQueryForString();
    }
}
