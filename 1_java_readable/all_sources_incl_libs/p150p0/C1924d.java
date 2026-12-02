package p150p0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.Build;
import android.os.CancellationSignal;
import android.text.TextUtils;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p019E2.C0197c;
import p040K2.AbstractC0415l;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1905i;
import p146o0.InterfaceC1906j;

/* renamed from: p0.d */
/* loaded from: classes.dex */
public final class C1924d implements InterfaceC1898b {

    /* renamed from: c */
    public static final String[] f6575c = {GeminiConstants.RELEASE_API_KEY, " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: d */
    public static final String[] f6576d = new String[0];

    /* renamed from: b */
    public final SQLiteDatabase f6577b;

    public C1924d(SQLiteDatabase sQLiteDatabase) {
        AbstractC1547i.m3505e("delegate", sQLiteDatabase);
        this.f6577b = sQLiteDatabase;
    }

    @Override // p146o0.InterfaceC1898b
    public final void beginTransaction() {
        this.f6577b.beginTransaction();
    }

    @Override // p146o0.InterfaceC1898b
    public final void beginTransactionNonExclusive() {
        this.f6577b.beginTransactionNonExclusive();
    }

    @Override // p146o0.InterfaceC1898b
    public final void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener) {
        AbstractC1547i.m3505e("transactionListener", sQLiteTransactionListener);
        this.f6577b.beginTransactionWithListener(sQLiteTransactionListener);
    }

    @Override // p146o0.InterfaceC1898b
    public final void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener) {
        AbstractC1547i.m3505e("transactionListener", sQLiteTransactionListener);
        this.f6577b.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6577b.close();
    }

    @Override // p146o0.InterfaceC1898b
    public final InterfaceC1906j compileStatement(String str) {
        AbstractC1547i.m3505e("sql", str);
        SQLiteStatement compileStatement = this.f6577b.compileStatement(str);
        AbstractC1547i.m3504d("delegate.compileStatement(sql)", compileStatement);
        return new C1931k(compileStatement);
    }

    @Override // p146o0.InterfaceC1898b
    public final int delete(String str, String str2, Object[] objArr) {
        AbstractC1547i.m3505e("table", str);
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str);
        if (str2 != null && str2.length() != 0) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", sb2);
        InterfaceC1906j compileStatement = compileStatement(sb2);
        AbstractC0415l.m958b(compileStatement, objArr);
        return ((C1931k) compileStatement).f6596c.executeUpdateDelete();
    }

    @Override // p146o0.InterfaceC1898b
    public final void disableWriteAheadLogging() {
        SQLiteDatabase sQLiteDatabase = this.f6577b;
        AbstractC1547i.m3505e("sQLiteDatabase", sQLiteDatabase);
        sQLiteDatabase.disableWriteAheadLogging();
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean enableWriteAheadLogging() {
        return this.f6577b.enableWriteAheadLogging();
    }

    @Override // p146o0.InterfaceC1898b
    public final void endTransaction() {
        this.f6577b.endTransaction();
    }

    @Override // p146o0.InterfaceC1898b
    public final void execPerConnectionSQL(String str, Object[] objArr) {
        AbstractC1547i.m3505e("sql", str);
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            throw new UnsupportedOperationException(AbstractC0087a.m237j(i, "execPerConnectionSQL is not supported on a SDK version lower than 30, current version is: "));
        }
        C1922b.f6573a.m4178a(this.f6577b, str, objArr);
    }

    @Override // p146o0.InterfaceC1898b
    public final void execSQL(String str) {
        AbstractC1547i.m3505e("sql", str);
        this.f6577b.execSQL(str);
    }

    @Override // p146o0.InterfaceC1898b
    public final List getAttachedDbs() {
        return this.f6577b.getAttachedDbs();
    }

    @Override // p146o0.InterfaceC1898b
    public final long getMaximumSize() {
        return this.f6577b.getMaximumSize();
    }

    @Override // p146o0.InterfaceC1898b
    public final long getPageSize() {
        return this.f6577b.getPageSize();
    }

    @Override // p146o0.InterfaceC1898b
    public final String getPath() {
        return this.f6577b.getPath();
    }

    @Override // p146o0.InterfaceC1898b
    public final int getVersion() {
        return this.f6577b.getVersion();
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean inTransaction() {
        return this.f6577b.inTransaction();
    }

    @Override // p146o0.InterfaceC1898b
    public final long insert(String str, int i, ContentValues contentValues) {
        AbstractC1547i.m3505e("table", str);
        AbstractC1547i.m3505e("values", contentValues);
        return this.f6577b.insertWithOnConflict(str, null, contentValues, i);
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean isDatabaseIntegrityOk() {
        return this.f6577b.isDatabaseIntegrityOk();
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean isDbLockedByCurrentThread() {
        return this.f6577b.isDbLockedByCurrentThread();
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean isExecPerConnectionSQLSupported() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean isOpen() {
        return this.f6577b.isOpen();
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean isReadOnly() {
        return this.f6577b.isReadOnly();
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean isWriteAheadLoggingEnabled() {
        SQLiteDatabase sQLiteDatabase = this.f6577b;
        AbstractC1547i.m3505e("sQLiteDatabase", sQLiteDatabase);
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean needUpgrade(int i) {
        return this.f6577b.needUpgrade(i);
    }

    @Override // p146o0.InterfaceC1898b
    public final Cursor query(String str) {
        AbstractC1547i.m3505e("query", str);
        return query(new C0197c(str));
    }

    @Override // p146o0.InterfaceC1898b
    public final void setForeignKeyConstraintsEnabled(boolean z2) {
        SQLiteDatabase sQLiteDatabase = this.f6577b;
        AbstractC1547i.m3505e("sQLiteDatabase", sQLiteDatabase);
        sQLiteDatabase.setForeignKeyConstraintsEnabled(z2);
    }

    @Override // p146o0.InterfaceC1898b
    public final void setLocale(Locale locale) {
        AbstractC1547i.m3505e("locale", locale);
        this.f6577b.setLocale(locale);
    }

    @Override // p146o0.InterfaceC1898b
    public final void setMaxSqlCacheSize(int i) {
        this.f6577b.setMaxSqlCacheSize(i);
    }

    @Override // p146o0.InterfaceC1898b
    public final long setMaximumSize(long j) {
        SQLiteDatabase sQLiteDatabase = this.f6577b;
        sQLiteDatabase.setMaximumSize(j);
        return sQLiteDatabase.getMaximumSize();
    }

    @Override // p146o0.InterfaceC1898b
    public final void setPageSize(long j) {
        this.f6577b.setPageSize(j);
    }

    @Override // p146o0.InterfaceC1898b
    public final void setTransactionSuccessful() {
        this.f6577b.setTransactionSuccessful();
    }

    @Override // p146o0.InterfaceC1898b
    public final void setVersion(int i) {
        this.f6577b.setVersion(i);
    }

    @Override // p146o0.InterfaceC1898b
    public final int update(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
        AbstractC1547i.m3505e("table", str);
        AbstractC1547i.m3505e("values", contentValues);
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(f6575c[i]);
        sb.append(str);
        sb.append(" SET ");
        int i3 = 0;
        for (String str3 : contentValues.keySet()) {
            sb.append(i3 > 0 ? "," : GeminiConstants.RELEASE_API_KEY);
            sb.append(str3);
            objArr2[i3] = contentValues.get(str3);
            sb.append("=?");
            i3++;
        }
        if (objArr != null) {
            for (int i4 = size; i4 < length; i4++) {
                objArr2[i4] = objArr[i4 - size];
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", sb2);
        InterfaceC1906j compileStatement = compileStatement(sb2);
        AbstractC0415l.m958b(compileStatement, objArr2);
        return ((C1931k) compileStatement).f6596c.executeUpdateDelete();
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean yieldIfContendedSafely() {
        return this.f6577b.yieldIfContendedSafely();
    }

    @Override // p146o0.InterfaceC1898b
    public final void execSQL(String str, Object[] objArr) {
        AbstractC1547i.m3505e("sql", str);
        AbstractC1547i.m3505e("bindArgs", objArr);
        this.f6577b.execSQL(str, objArr);
    }

    @Override // p146o0.InterfaceC1898b
    public final Cursor query(String str, Object[] objArr) {
        AbstractC1547i.m3505e("query", str);
        AbstractC1547i.m3505e("bindArgs", objArr);
        return query(new C0197c(str, objArr));
    }

    @Override // p146o0.InterfaceC1898b
    public final boolean yieldIfContendedSafely(long j) {
        return this.f6577b.yieldIfContendedSafely(j);
    }

    @Override // p146o0.InterfaceC1898b
    public final Cursor query(InterfaceC1905i interfaceC1905i) {
        AbstractC1547i.m3505e("query", interfaceC1905i);
        Cursor rawQueryWithFactory = this.f6577b.rawQueryWithFactory(new C1921a(1, new C1923c(interfaceC1905i)), interfaceC1905i.getSql(), f6576d, null);
        AbstractC1547i.m3504d("delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)", rawQueryWithFactory);
        return rawQueryWithFactory;
    }

    @Override // p146o0.InterfaceC1898b
    public final Cursor query(InterfaceC1905i interfaceC1905i, CancellationSignal cancellationSignal) {
        AbstractC1547i.m3505e("query", interfaceC1905i);
        String sql = interfaceC1905i.getSql();
        String[] strArr = f6576d;
        AbstractC1547i.m3502b(cancellationSignal);
        C1921a c1921a = new C1921a(0, interfaceC1905i);
        SQLiteDatabase sQLiteDatabase = this.f6577b;
        AbstractC1547i.m3505e("sQLiteDatabase", sQLiteDatabase);
        AbstractC1547i.m3505e("sql", sql);
        Cursor rawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(c1921a, sql, strArr, null, cancellationSignal);
        AbstractC1547i.m3504d("sQLiteDatabase.rawQueryW…ationSignal\n            )", rawQueryWithFactory);
        return rawQueryWithFactory;
    }
}
