package androidx.room;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.sqlite.SQLiteTransactionListener;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1550l;
import kotlin.jvm.internal.AbstractC1553o;
import p085X1.C0914j;
import p088Y1.AbstractC0930j;
import p133k2.InterfaceC1528l;
import p146o0.AbstractC1897a;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1903g;
import p146o0.InterfaceC1905i;
import p146o0.InterfaceC1906j;

/* loaded from: classes.dex */
public final class AutoClosingRoomOpenHelper implements InterfaceC1903g, DelegatingOpenHelper {
    public final AutoCloser autoCloser;
    private final AutoClosingSupportSQLiteDatabase autoClosingDb;
    private final InterfaceC1903g delegate;

    public static final class AutoClosingSupportSQLiteDatabase implements InterfaceC1898b {
        private final AutoCloser autoCloser;

        public AutoClosingSupportSQLiteDatabase(AutoCloser autoCloser) {
            AbstractC1547i.m3505e("autoCloser", autoCloser);
            this.autoCloser = autoCloser;
        }

        @Override // p146o0.InterfaceC1898b
        public void beginTransaction() {
            try {
                this.autoCloser.incrementCountAndEnsureDbIsOpen().beginTransaction();
            } catch (Throwable th) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // p146o0.InterfaceC1898b
        public void beginTransactionNonExclusive() {
            try {
                this.autoCloser.incrementCountAndEnsureDbIsOpen().beginTransactionNonExclusive();
            } catch (Throwable th) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // p146o0.InterfaceC1898b
        public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener) {
            AbstractC1547i.m3505e("transactionListener", sQLiteTransactionListener);
            try {
                this.autoCloser.incrementCountAndEnsureDbIsOpen().beginTransactionWithListener(sQLiteTransactionListener);
            } catch (Throwable th) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // p146o0.InterfaceC1898b
        public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener) {
            AbstractC1547i.m3505e("transactionListener", sQLiteTransactionListener);
            try {
                this.autoCloser.incrementCountAndEnsureDbIsOpen().beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
            } catch (Throwable th) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.autoCloser.closeDatabaseIfOpen();
        }

        @Override // p146o0.InterfaceC1898b
        public InterfaceC1906j compileStatement(String str) {
            AbstractC1547i.m3505e("sql", str);
            return new AutoClosingSupportSqliteStatement(str, this.autoCloser);
        }

        @Override // p146o0.InterfaceC1898b
        public int delete(String str, String str2, Object[] objArr) {
            AbstractC1547i.m3505e("table", str);
            return ((Number) this.autoCloser.executeRefCountingFunction(new C1061xa7295701(str, str2, objArr))).intValue();
        }

        @Override // p146o0.InterfaceC1898b
        public void disableWriteAheadLogging() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // p146o0.InterfaceC1898b
        public boolean enableWriteAheadLogging() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // p146o0.InterfaceC1898b
        public void endTransaction() {
            if (this.autoCloser.getDelegateDatabase$room_runtime_release() == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                InterfaceC1898b delegateDatabase$room_runtime_release = this.autoCloser.getDelegateDatabase$room_runtime_release();
                AbstractC1547i.m3502b(delegateDatabase$room_runtime_release);
                delegateDatabase$room_runtime_release.endTransaction();
            } finally {
                this.autoCloser.decrementCountAndScheduleClose();
            }
        }

        @Override // p146o0.InterfaceC1898b
        public void execPerConnectionSQL(String str, @SuppressLint({"ArrayReturn"}) Object[] objArr) {
            AbstractC1547i.m3505e("sql", str);
            throw new UnsupportedOperationException();
        }

        @Override // p146o0.InterfaceC1898b
        public void execSQL(String str) {
            AbstractC1547i.m3505e("sql", str);
            this.autoCloser.executeRefCountingFunction(new C1062x106d7261(str));
        }

        @Override // p146o0.InterfaceC1898b
        public List<Pair<String, String>> getAttachedDbs() {
            return (List) this.autoCloser.executeRefCountingFunction(C1060x882a29d5.INSTANCE);
        }

        @Override // p146o0.InterfaceC1898b
        public long getMaximumSize() {
            return ((Number) this.autoCloser.executeRefCountingFunction(new AbstractC1553o() { // from class: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$maximumSize$1
                @Override // p156q2.InterfaceC1966k
                public Object get(Object obj) {
                    return Long.valueOf(((InterfaceC1898b) obj).getMaximumSize());
                }
            })).longValue();
        }

        @Override // p146o0.InterfaceC1898b
        public long getPageSize() {
            return ((Number) this.autoCloser.executeRefCountingFunction(new AbstractC1550l() { // from class: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1
                @Override // p156q2.InterfaceC1966k
                public Object get(Object obj) {
                    return Long.valueOf(((InterfaceC1898b) obj).getPageSize());
                }

                public void set(Object obj, Object obj2) {
                    ((InterfaceC1898b) obj).setPageSize(((Number) obj2).longValue());
                }
            })).longValue();
        }

        @Override // p146o0.InterfaceC1898b
        public String getPath() {
            return (String) this.autoCloser.executeRefCountingFunction(C1074x4ec8cd3b.INSTANCE);
        }

        @Override // p146o0.InterfaceC1898b
        public int getVersion() {
            return ((Number) this.autoCloser.executeRefCountingFunction(new AbstractC1550l() { // from class: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1
                @Override // p156q2.InterfaceC1966k
                public Object get(Object obj) {
                    return Integer.valueOf(((InterfaceC1898b) obj).getVersion());
                }

                public void set(Object obj, Object obj2) {
                    ((InterfaceC1898b) obj).setVersion(((Number) obj2).intValue());
                }
            })).intValue();
        }

        @Override // p146o0.InterfaceC1898b
        public boolean inTransaction() {
            if (this.autoCloser.getDelegateDatabase$room_runtime_release() == null) {
                return false;
            }
            return ((Boolean) this.autoCloser.executeRefCountingFunction(C1064x5693171d.INSTANCE)).booleanValue();
        }

        @Override // p146o0.InterfaceC1898b
        public long insert(String str, int i, ContentValues contentValues) {
            AbstractC1547i.m3505e("table", str);
            AbstractC1547i.m3505e("values", contentValues);
            return ((Number) this.autoCloser.executeRefCountingFunction(new C1065x9698888f(str, i, contentValues))).longValue();
        }

        @Override // p146o0.InterfaceC1898b
        public boolean isDatabaseIntegrityOk() {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(C1066x7d1b80e8.INSTANCE)).booleanValue();
        }

        @Override // p146o0.InterfaceC1898b
        public boolean isDbLockedByCurrentThread() {
            if (this.autoCloser.getDelegateDatabase$room_runtime_release() == null) {
                return false;
            }
            return ((Boolean) this.autoCloser.executeRefCountingFunction(new AbstractC1553o() { // from class: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDbLockedByCurrentThread$1
                @Override // p156q2.InterfaceC1966k
                public Object get(Object obj) {
                    return Boolean.valueOf(((InterfaceC1898b) obj).isDbLockedByCurrentThread());
                }
            })).booleanValue();
        }

        @Override // p146o0.InterfaceC1898b
        public /* bridge */ /* synthetic */ boolean isExecPerConnectionSQLSupported() {
            return false;
        }

        @Override // p146o0.InterfaceC1898b
        public boolean isOpen() {
            InterfaceC1898b delegateDatabase$room_runtime_release = this.autoCloser.getDelegateDatabase$room_runtime_release();
            if (delegateDatabase$room_runtime_release == null) {
                return false;
            }
            return delegateDatabase$room_runtime_release.isOpen();
        }

        @Override // p146o0.InterfaceC1898b
        public boolean isReadOnly() {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(C1068x928ac242.INSTANCE)).booleanValue();
        }

        @Override // p146o0.InterfaceC1898b
        public boolean isWriteAheadLoggingEnabled() {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(C1069x1aa74a04.INSTANCE)).booleanValue();
        }

        @Override // p146o0.InterfaceC1898b
        public boolean needUpgrade(int i) {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(new C1071xfb73a9ca(i))).booleanValue();
        }

        public final void pokeOpen() {
            this.autoCloser.executeRefCountingFunction(C1075x1a023a99.INSTANCE);
        }

        @Override // p146o0.InterfaceC1898b
        public Cursor query(String str) {
            AbstractC1547i.m3505e("query", str);
            try {
                return new KeepAliveCursor(this.autoCloser.incrementCountAndEnsureDbIsOpen().query(str), this.autoCloser);
            } catch (Throwable th) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // p146o0.InterfaceC1898b
        public void setForeignKeyConstraintsEnabled(boolean z2) {
            this.autoCloser.executeRefCountingFunction(new C1076xeb7db11c(z2));
        }

        @Override // p146o0.InterfaceC1898b
        public void setLocale(Locale locale) {
            AbstractC1547i.m3505e("locale", locale);
            this.autoCloser.executeRefCountingFunction(new C1077xf1df5ec0(locale));
        }

        @Override // p146o0.InterfaceC1898b
        public void setMaxSqlCacheSize(int i) {
            this.autoCloser.executeRefCountingFunction(new C1078x9778840d(i));
        }

        @Override // p146o0.InterfaceC1898b
        public long setMaximumSize(long j) {
            return ((Number) this.autoCloser.executeRefCountingFunction(new C1079xd48b87d5(j))).longValue();
        }

        @Override // p146o0.InterfaceC1898b
        public void setPageSize(long j) {
            this.autoCloser.executeRefCountingFunction(new C1073x65399d07(j));
        }

        @Override // p146o0.InterfaceC1898b
        public void setTransactionSuccessful() {
            C0914j c0914j;
            InterfaceC1898b delegateDatabase$room_runtime_release = this.autoCloser.getDelegateDatabase$room_runtime_release();
            if (delegateDatabase$room_runtime_release != null) {
                delegateDatabase$room_runtime_release.setTransactionSuccessful();
                c0914j = C0914j.f3069a;
            } else {
                c0914j = null;
            }
            if (c0914j == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // p146o0.InterfaceC1898b
        public void setVersion(int i) {
            this.autoCloser.executeRefCountingFunction(new C1082xff8530fd(i));
        }

        @Override // p146o0.InterfaceC1898b
        public int update(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
            AbstractC1547i.m3505e("table", str);
            AbstractC1547i.m3505e("values", contentValues);
            return ((Number) this.autoCloser.executeRefCountingFunction(new C1080xc522ba9f(str, i, contentValues, str2, objArr))).intValue();
        }

        @Override // p146o0.InterfaceC1898b
        public boolean yieldIfContendedSafely() {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(C1083x2da6dfee.INSTANCE)).booleanValue();
        }

        @Override // p146o0.InterfaceC1898b
        public void execSQL(String str, Object[] objArr) {
            AbstractC1547i.m3505e("sql", str);
            AbstractC1547i.m3505e("bindArgs", objArr);
            this.autoCloser.executeRefCountingFunction(new C1063x106d7262(str, objArr));
        }

        @Override // p146o0.InterfaceC1898b
        public boolean yieldIfContendedSafely(long j) {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(C1084x2da6dfef.INSTANCE)).booleanValue();
        }

        @Override // p146o0.InterfaceC1898b
        public Cursor query(String str, Object[] objArr) {
            AbstractC1547i.m3505e("query", str);
            AbstractC1547i.m3505e("bindArgs", objArr);
            try {
                return new KeepAliveCursor(this.autoCloser.incrementCountAndEnsureDbIsOpen().query(str, objArr), this.autoCloser);
            } catch (Throwable th) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // p146o0.InterfaceC1898b
        public Cursor query(InterfaceC1905i interfaceC1905i) {
            AbstractC1547i.m3505e("query", interfaceC1905i);
            try {
                return new KeepAliveCursor(this.autoCloser.incrementCountAndEnsureDbIsOpen().query(interfaceC1905i), this.autoCloser);
            } catch (Throwable th) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // p146o0.InterfaceC1898b
        public Cursor query(InterfaceC1905i interfaceC1905i, CancellationSignal cancellationSignal) {
            AbstractC1547i.m3505e("query", interfaceC1905i);
            try {
                return new KeepAliveCursor(this.autoCloser.incrementCountAndEnsureDbIsOpen().query(interfaceC1905i, cancellationSignal), this.autoCloser);
            } catch (Throwable th) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th;
            }
        }
    }

    public static final class AutoClosingSupportSqliteStatement implements InterfaceC1906j {
        private final AutoCloser autoCloser;
        private final ArrayList<Object> binds;
        private final String sql;

        public AutoClosingSupportSqliteStatement(String str, AutoCloser autoCloser) {
            AbstractC1547i.m3505e("sql", str);
            AbstractC1547i.m3505e("autoCloser", autoCloser);
            this.sql = str;
            this.autoCloser = autoCloser;
            this.binds = new ArrayList<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void doBinds(InterfaceC1906j interfaceC1906j) {
            Iterator<T> it = this.binds.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i3 = i + 1;
                if (i < 0) {
                    AbstractC0930j.m1934j0();
                    throw null;
                }
                Object obj = this.binds.get(i);
                if (obj == null) {
                    interfaceC1906j.bindNull(i3);
                } else if (obj instanceof Long) {
                    interfaceC1906j.bindLong(i3, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    interfaceC1906j.bindDouble(i3, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    interfaceC1906j.bindString(i3, (String) obj);
                } else if (obj instanceof byte[]) {
                    interfaceC1906j.bindBlob(i3, (byte[]) obj);
                }
                i = i3;
            }
        }

        private final <T> T executeSqliteStatementWithRefCount(InterfaceC1528l interfaceC1528l) {
            return (T) this.autoCloser.executeRefCountingFunction(new C1087xdd6c1cf2(this, interfaceC1528l));
        }

        private final void saveBinds(int i, Object obj) {
            int size;
            int i3 = i - 1;
            if (i3 >= this.binds.size() && (size = this.binds.size()) <= i3) {
                while (true) {
                    this.binds.add(null);
                    if (size == i3) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            this.binds.set(i3, obj);
        }

        @Override // p146o0.InterfaceC1904h
        public void bindBlob(int i, byte[] bArr) {
            AbstractC1547i.m3505e("value", bArr);
            saveBinds(i, bArr);
        }

        @Override // p146o0.InterfaceC1904h
        public void bindDouble(int i, double d3) {
            saveBinds(i, Double.valueOf(d3));
        }

        @Override // p146o0.InterfaceC1904h
        public void bindLong(int i, long j) {
            saveBinds(i, Long.valueOf(j));
        }

        @Override // p146o0.InterfaceC1904h
        public void bindNull(int i) {
            saveBinds(i, null);
        }

        @Override // p146o0.InterfaceC1904h
        public void bindString(int i, String str) {
            AbstractC1547i.m3505e("value", str);
            saveBinds(i, str);
        }

        @Override // p146o0.InterfaceC1904h
        public void clearBindings() {
            this.binds.clear();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // p146o0.InterfaceC1906j
        public void execute() {
            executeSqliteStatementWithRefCount(C1085xc356304d.INSTANCE);
        }

        @Override // p146o0.InterfaceC1906j
        public long executeInsert() {
            return ((Number) executeSqliteStatementWithRefCount(C1086xe79bbce6.INSTANCE)).longValue();
        }

        @Override // p146o0.InterfaceC1906j
        public int executeUpdateDelete() {
            return ((Number) executeSqliteStatementWithRefCount(C1088x7fb2e741.INSTANCE)).intValue();
        }

        @Override // p146o0.InterfaceC1906j
        public long simpleQueryForLong() {
            return ((Number) executeSqliteStatementWithRefCount(C1089x6100e31.INSTANCE)).longValue();
        }

        @Override // p146o0.InterfaceC1906j
        public String simpleQueryForString() {
            return (String) executeSqliteStatementWithRefCount(C1090xa8feac86.INSTANCE);
        }
    }

    public static final class KeepAliveCursor implements Cursor {
        private final AutoCloser autoCloser;
        private final Cursor delegate;

        public KeepAliveCursor(Cursor cursor, AutoCloser autoCloser) {
            AbstractC1547i.m3505e("delegate", cursor);
            AbstractC1547i.m3505e("autoCloser", autoCloser);
            this.delegate = cursor;
            this.autoCloser = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
            this.autoCloser.decrementCountAndScheduleClose();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
            this.delegate.copyStringToBuffer(i, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.delegate.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i) {
            return this.delegate.getBlob(i);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.delegate.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.delegate.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.delegate.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i) {
            return this.delegate.getColumnName(i);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.delegate.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.delegate.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i) {
            return this.delegate.getDouble(i);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.delegate.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i) {
            return this.delegate.getFloat(i);
        }

        @Override // android.database.Cursor
        public int getInt(int i) {
            return this.delegate.getInt(i);
        }

        @Override // android.database.Cursor
        public long getLong(int i) {
            return this.delegate.getLong(i);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            Cursor cursor = this.delegate;
            AbstractC1547i.m3505e("cursor", cursor);
            Uri notificationUri = cursor.getNotificationUri();
            AbstractC1547i.m3504d("cursor.notificationUri", notificationUri);
            return notificationUri;
        }

        @Override // android.database.Cursor
        public List<Uri> getNotificationUris() {
            return AbstractC1897a.m4153a(this.delegate);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.delegate.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i) {
            return this.delegate.getShort(i);
        }

        @Override // android.database.Cursor
        public String getString(int i) {
            return this.delegate.getString(i);
        }

        @Override // android.database.Cursor
        public int getType(int i) {
            return this.delegate.getType(i);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.delegate.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.delegate.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.delegate.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.delegate.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.delegate.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.delegate.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i) {
            return this.delegate.isNull(i);
        }

        @Override // android.database.Cursor
        public boolean move(int i) {
            return this.delegate.move(i);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.delegate.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.delegate.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.delegate.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i) {
            return this.delegate.moveToPosition(i);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.delegate.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.delegate.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.delegate.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.delegate.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.delegate.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            AbstractC1547i.m3505e("extras", bundle);
            Cursor cursor = this.delegate;
            AbstractC1547i.m3505e("cursor", cursor);
            cursor.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.delegate.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(ContentResolver contentResolver, List<? extends Uri> list) {
            AbstractC1547i.m3505e("cr", contentResolver);
            AbstractC1547i.m3505e("uris", list);
            AbstractC1897a.m4154b(this.delegate, contentResolver, list);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.delegate.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.delegate.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public AutoClosingRoomOpenHelper(InterfaceC1903g interfaceC1903g, AutoCloser autoCloser) {
        AbstractC1547i.m3505e("delegate", interfaceC1903g);
        AbstractC1547i.m3505e("autoCloser", autoCloser);
        this.delegate = interfaceC1903g;
        this.autoCloser = autoCloser;
        autoCloser.init(getDelegate());
        this.autoClosingDb = new AutoClosingSupportSQLiteDatabase(autoCloser);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.autoClosingDb.close();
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
        this.autoClosingDb.pokeOpen();
        return this.autoClosingDb;
    }

    @Override // p146o0.InterfaceC1903g
    public InterfaceC1898b getWritableDatabase() {
        this.autoClosingDb.pokeOpen();
        return this.autoClosingDb;
    }

    @Override // p146o0.InterfaceC1903g
    public void setWriteAheadLoggingEnabled(boolean z2) {
        this.delegate.setWriteAheadLoggingEnabled(z2);
    }
}
