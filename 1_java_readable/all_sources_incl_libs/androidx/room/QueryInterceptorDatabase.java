package androidx.room;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.room.RoomDatabase;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC1547i;
import p061Q1.RunnableC0653a;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0935o;
import p088Y1.C0938r;
import p091Z1.C0972c;
import p092a.AbstractC0979a;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1905i;
import p146o0.InterfaceC1906j;

/* loaded from: classes.dex */
public final class QueryInterceptorDatabase implements InterfaceC1898b {
    private final InterfaceC1898b delegate;
    private final RoomDatabase.QueryCallback queryCallback;
    private final Executor queryCallbackExecutor;

    public QueryInterceptorDatabase(InterfaceC1898b interfaceC1898b, Executor executor, RoomDatabase.QueryCallback queryCallback) {
        AbstractC1547i.m3505e("delegate", interfaceC1898b);
        AbstractC1547i.m3505e("queryCallbackExecutor", executor);
        AbstractC1547i.m3505e("queryCallback", queryCallback);
        this.delegate = interfaceC1898b;
        this.queryCallbackExecutor = executor;
        this.queryCallback = queryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginTransaction$lambda$0(QueryInterceptorDatabase queryInterceptorDatabase) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        queryInterceptorDatabase.queryCallback.onQuery("BEGIN EXCLUSIVE TRANSACTION", C0938r.f3124b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginTransactionNonExclusive$lambda$1(QueryInterceptorDatabase queryInterceptorDatabase) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        queryInterceptorDatabase.queryCallback.onQuery("BEGIN DEFERRED TRANSACTION", C0938r.f3124b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginTransactionWithListener$lambda$2(QueryInterceptorDatabase queryInterceptorDatabase) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        queryInterceptorDatabase.queryCallback.onQuery("BEGIN EXCLUSIVE TRANSACTION", C0938r.f3124b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginTransactionWithListenerNonExclusive$lambda$3(QueryInterceptorDatabase queryInterceptorDatabase) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        queryInterceptorDatabase.queryCallback.onQuery("BEGIN DEFERRED TRANSACTION", C0938r.f3124b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endTransaction$lambda$4(QueryInterceptorDatabase queryInterceptorDatabase) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        queryInterceptorDatabase.queryCallback.onQuery("END TRANSACTION", C0938r.f3124b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execSQL$lambda$10(QueryInterceptorDatabase queryInterceptorDatabase, String str) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        AbstractC1547i.m3505e("$sql", str);
        queryInterceptorDatabase.queryCallback.onQuery(str, C0938r.f3124b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execSQL$lambda$12(QueryInterceptorDatabase queryInterceptorDatabase, String str, List list) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        AbstractC1547i.m3505e("$sql", str);
        AbstractC1547i.m3505e("$inputArguments", list);
        queryInterceptorDatabase.queryCallback.onQuery(str, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void query$lambda$6(QueryInterceptorDatabase queryInterceptorDatabase, String str) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        AbstractC1547i.m3505e("$query", str);
        queryInterceptorDatabase.queryCallback.onQuery(str, C0938r.f3124b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void query$lambda$7(QueryInterceptorDatabase queryInterceptorDatabase, String str, Object[] objArr) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        AbstractC1547i.m3505e("$query", str);
        AbstractC1547i.m3505e("$bindArgs", objArr);
        queryInterceptorDatabase.queryCallback.onQuery(str, AbstractC0928h.m1907c0(objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void query$lambda$8(QueryInterceptorDatabase queryInterceptorDatabase, InterfaceC1905i interfaceC1905i, QueryInterceptorProgram queryInterceptorProgram) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        AbstractC1547i.m3505e("$query", interfaceC1905i);
        AbstractC1547i.m3505e("$queryInterceptorProgram", queryInterceptorProgram);
        queryInterceptorDatabase.queryCallback.onQuery(interfaceC1905i.getSql(), queryInterceptorProgram.getBindArgsCache$room_runtime_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void query$lambda$9(QueryInterceptorDatabase queryInterceptorDatabase, InterfaceC1905i interfaceC1905i, QueryInterceptorProgram queryInterceptorProgram) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        AbstractC1547i.m3505e("$query", interfaceC1905i);
        AbstractC1547i.m3505e("$queryInterceptorProgram", queryInterceptorProgram);
        queryInterceptorDatabase.queryCallback.onQuery(interfaceC1905i.getSql(), queryInterceptorProgram.getBindArgsCache$room_runtime_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTransactionSuccessful$lambda$5(QueryInterceptorDatabase queryInterceptorDatabase) {
        AbstractC1547i.m3505e("this$0", queryInterceptorDatabase);
        queryInterceptorDatabase.queryCallback.onQuery("TRANSACTION SUCCESSFUL", C0938r.f3124b);
    }

    @Override // p146o0.InterfaceC1898b
    public void beginTransaction() {
        this.queryCallbackExecutor.execute(new RunnableC1098c(this, 2));
        this.delegate.beginTransaction();
    }

    @Override // p146o0.InterfaceC1898b
    public void beginTransactionNonExclusive() {
        this.queryCallbackExecutor.execute(new RunnableC1098c(this, 4));
        this.delegate.beginTransactionNonExclusive();
    }

    @Override // p146o0.InterfaceC1898b
    public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener) {
        AbstractC1547i.m3505e("transactionListener", sQLiteTransactionListener);
        this.queryCallbackExecutor.execute(new RunnableC1098c(this, 5));
        this.delegate.beginTransactionWithListener(sQLiteTransactionListener);
    }

    @Override // p146o0.InterfaceC1898b
    public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener) {
        AbstractC1547i.m3505e("transactionListener", sQLiteTransactionListener);
        this.queryCallbackExecutor.execute(new RunnableC1098c(this, 1));
        this.delegate.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // p146o0.InterfaceC1898b
    public InterfaceC1906j compileStatement(String str) {
        AbstractC1547i.m3505e("sql", str);
        return new QueryInterceptorStatement(this.delegate.compileStatement(str), str, this.queryCallbackExecutor, this.queryCallback);
    }

    @Override // p146o0.InterfaceC1898b
    public int delete(String str, String str2, Object[] objArr) {
        AbstractC1547i.m3505e("table", str);
        return this.delegate.delete(str, str2, objArr);
    }

    @Override // p146o0.InterfaceC1898b
    public void disableWriteAheadLogging() {
        this.delegate.disableWriteAheadLogging();
    }

    @Override // p146o0.InterfaceC1898b
    public boolean enableWriteAheadLogging() {
        return this.delegate.enableWriteAheadLogging();
    }

    @Override // p146o0.InterfaceC1898b
    public void endTransaction() {
        this.queryCallbackExecutor.execute(new RunnableC1098c(this, 0));
        this.delegate.endTransaction();
    }

    @Override // p146o0.InterfaceC1898b
    public void execPerConnectionSQL(String str, @SuppressLint({"ArrayReturn"}) Object[] objArr) {
        AbstractC1547i.m3505e("sql", str);
        this.delegate.execPerConnectionSQL(str, objArr);
    }

    @Override // p146o0.InterfaceC1898b
    public void execSQL(String str) {
        AbstractC1547i.m3505e("sql", str);
        this.queryCallbackExecutor.execute(new RunnableC1099d(this, str, 1));
        this.delegate.execSQL(str);
    }

    @Override // p146o0.InterfaceC1898b
    public List<Pair<String, String>> getAttachedDbs() {
        return this.delegate.getAttachedDbs();
    }

    @Override // p146o0.InterfaceC1898b
    public long getMaximumSize() {
        return this.delegate.getMaximumSize();
    }

    @Override // p146o0.InterfaceC1898b
    public long getPageSize() {
        return this.delegate.getPageSize();
    }

    @Override // p146o0.InterfaceC1898b
    public String getPath() {
        return this.delegate.getPath();
    }

    @Override // p146o0.InterfaceC1898b
    public int getVersion() {
        return this.delegate.getVersion();
    }

    @Override // p146o0.InterfaceC1898b
    public boolean inTransaction() {
        return this.delegate.inTransaction();
    }

    @Override // p146o0.InterfaceC1898b
    public long insert(String str, int i, ContentValues contentValues) {
        AbstractC1547i.m3505e("table", str);
        AbstractC1547i.m3505e("values", contentValues);
        return this.delegate.insert(str, i, contentValues);
    }

    @Override // p146o0.InterfaceC1898b
    public boolean isDatabaseIntegrityOk() {
        return this.delegate.isDatabaseIntegrityOk();
    }

    @Override // p146o0.InterfaceC1898b
    public boolean isDbLockedByCurrentThread() {
        return this.delegate.isDbLockedByCurrentThread();
    }

    @Override // p146o0.InterfaceC1898b
    public boolean isExecPerConnectionSQLSupported() {
        return this.delegate.isExecPerConnectionSQLSupported();
    }

    @Override // p146o0.InterfaceC1898b
    public boolean isOpen() {
        return this.delegate.isOpen();
    }

    @Override // p146o0.InterfaceC1898b
    public boolean isReadOnly() {
        return this.delegate.isReadOnly();
    }

    @Override // p146o0.InterfaceC1898b
    public boolean isWriteAheadLoggingEnabled() {
        return this.delegate.isWriteAheadLoggingEnabled();
    }

    @Override // p146o0.InterfaceC1898b
    public boolean needUpgrade(int i) {
        return this.delegate.needUpgrade(i);
    }

    @Override // p146o0.InterfaceC1898b
    public Cursor query(String str) {
        AbstractC1547i.m3505e("query", str);
        this.queryCallbackExecutor.execute(new RunnableC1099d(this, str, 0));
        return this.delegate.query(str);
    }

    @Override // p146o0.InterfaceC1898b
    public void setForeignKeyConstraintsEnabled(boolean z2) {
        this.delegate.setForeignKeyConstraintsEnabled(z2);
    }

    @Override // p146o0.InterfaceC1898b
    public void setLocale(Locale locale) {
        AbstractC1547i.m3505e("locale", locale);
        this.delegate.setLocale(locale);
    }

    @Override // p146o0.InterfaceC1898b
    public void setMaxSqlCacheSize(int i) {
        this.delegate.setMaxSqlCacheSize(i);
    }

    @Override // p146o0.InterfaceC1898b
    public long setMaximumSize(long j) {
        return this.delegate.setMaximumSize(j);
    }

    @Override // p146o0.InterfaceC1898b
    public void setPageSize(long j) {
        this.delegate.setPageSize(j);
    }

    @Override // p146o0.InterfaceC1898b
    public void setTransactionSuccessful() {
        this.queryCallbackExecutor.execute(new RunnableC1098c(this, 3));
        this.delegate.setTransactionSuccessful();
    }

    @Override // p146o0.InterfaceC1898b
    public void setVersion(int i) {
        this.delegate.setVersion(i);
    }

    @Override // p146o0.InterfaceC1898b
    public int update(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        AbstractC1547i.m3505e("table", str);
        AbstractC1547i.m3505e("values", contentValues);
        return this.delegate.update(str, i, contentValues, str2, objArr);
    }

    @Override // p146o0.InterfaceC1898b
    public boolean yieldIfContendedSafely() {
        return this.delegate.yieldIfContendedSafely();
    }

    @Override // p146o0.InterfaceC1898b
    public boolean yieldIfContendedSafely(long j) {
        return this.delegate.yieldIfContendedSafely(j);
    }

    @Override // p146o0.InterfaceC1898b
    public void execSQL(String str, Object[] objArr) {
        AbstractC1547i.m3505e("sql", str);
        AbstractC1547i.m3505e("bindArgs", objArr);
        C0972c m2053p = AbstractC0979a.m2053p();
        AbstractC0935o.m1937m0(m2053p, objArr);
        C0972c m2046i = AbstractC0979a.m2046i(m2053p);
        this.queryCallbackExecutor.execute(new RunnableC0653a(this, str, (Serializable) m2046i, 4));
        this.delegate.execSQL(str, m2046i.toArray(new Object[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p146o0.InterfaceC1898b
    public Cursor query(String str, Object[] objArr) {
        AbstractC1547i.m3505e("query", str);
        AbstractC1547i.m3505e("bindArgs", objArr);
        this.queryCallbackExecutor.execute(new RunnableC0653a(this, str, (Serializable) objArr, 3));
        return this.delegate.query(str, objArr);
    }

    @Override // p146o0.InterfaceC1898b
    public Cursor query(InterfaceC1905i interfaceC1905i) {
        AbstractC1547i.m3505e("query", interfaceC1905i);
        QueryInterceptorProgram queryInterceptorProgram = new QueryInterceptorProgram();
        interfaceC1905i.bindTo(queryInterceptorProgram);
        this.queryCallbackExecutor.execute(new RunnableC1100e(this, interfaceC1905i, queryInterceptorProgram, 0));
        return this.delegate.query(interfaceC1905i);
    }

    @Override // p146o0.InterfaceC1898b
    public Cursor query(InterfaceC1905i interfaceC1905i, CancellationSignal cancellationSignal) {
        AbstractC1547i.m3505e("query", interfaceC1905i);
        QueryInterceptorProgram queryInterceptorProgram = new QueryInterceptorProgram();
        interfaceC1905i.bindTo(queryInterceptorProgram);
        this.queryCallbackExecutor.execute(new RunnableC1100e(this, interfaceC1905i, queryInterceptorProgram, 1));
        return this.delegate.query(interfaceC1905i);
    }
}
