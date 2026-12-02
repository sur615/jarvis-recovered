package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.lifecycle.AbstractC1003D;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p012D.RunnableC0140a;
import p019E2.C0197c;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0935o;
import p088Y1.C0939s;
import p088Y1.C0940t;
import p091Z1.C0972c;
import p091Z1.C0978i;
import p092a.AbstractC0979a;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1906j;
import p149p.C1920f;
import p163s2.AbstractC2057r;

/* loaded from: classes.dex */
public class InvalidationTracker {
    private static final String CREATE_TRACKING_TABLE_SQL = "CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";
    private static final String INVALIDATED_COLUMN_NAME = "invalidated";
    public static final String RESET_UPDATED_TABLES_SQL = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1";
    public static final String SELECT_UPDATED_TABLES_SQL = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;";
    private static final String TABLE_ID_COLUMN_NAME = "table_id";
    private static final String UPDATE_TABLE_NAME = "room_table_modification_log";
    private AutoCloser autoCloser;
    private volatile InterfaceC1906j cleanupStatement;
    private final RoomDatabase database;
    private volatile boolean initialized;
    private final InvalidationLiveDataContainer invalidationLiveDataContainer;
    private MultiInstanceInvalidationClient multiInstanceInvalidationClient;
    private final ObservedTableTracker observedTableTracker;
    private final C1920f observerMap;
    private final AtomicBoolean pendingRefresh;
    public final Runnable refreshRunnable;
    private final Map<String, String> shadowTablesMap;
    private final Object syncTriggersLock;
    private final Map<String, Integer> tableIdLookup;
    private final String[] tablesNames;
    private final Object trackerLock;
    private final Map<String, Set<String>> viewTables;
    public static final Companion Companion = new Companion(null);
    private static final String[] TRIGGERS = {"UPDATE", "DELETE", "INSERT"};

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
            this();
        }

        public static /* synthetic */ void getRESET_UPDATED_TABLES_SQL$room_runtime_release$annotations() {
        }

        public static /* synthetic */ void getSELECT_UPDATED_TABLES_SQL$room_runtime_release$annotations() {
        }

        public final void beginTransactionInternal$room_runtime_release(InterfaceC1898b interfaceC1898b) {
            AbstractC1547i.m3505e("database", interfaceC1898b);
            if (interfaceC1898b.isWriteAheadLoggingEnabled()) {
                interfaceC1898b.beginTransactionNonExclusive();
            } else {
                interfaceC1898b.beginTransaction();
            }
        }

        public final String getTriggerName$room_runtime_release(String str, String str2) {
            AbstractC1547i.m3505e("tableName", str);
            AbstractC1547i.m3505e("triggerType", str2);
            return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
        }

        private Companion() {
        }
    }

    public static final class ObservedTableTracker {
        public static final int ADD = 1;
        public static final Companion Companion = new Companion(null);
        public static final int NO_OP = 0;
        public static final int REMOVE = 2;
        private boolean needsSync;
        private final long[] tableObservers;
        private final int[] triggerStateChanges;
        private final boolean[] triggerStates;

        public static final class Companion {
            public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
                this();
            }

            private Companion() {
            }
        }

        public ObservedTableTracker(int i) {
            this.tableObservers = new long[i];
            this.triggerStates = new boolean[i];
            this.triggerStateChanges = new int[i];
        }

        public final boolean getNeedsSync() {
            return this.needsSync;
        }

        public final long[] getTableObservers() {
            return this.tableObservers;
        }

        public final int[] getTablesToSync() {
            synchronized (this) {
                try {
                    if (!this.needsSync) {
                        return null;
                    }
                    long[] jArr = this.tableObservers;
                    int length = jArr.length;
                    int i = 0;
                    int i3 = 0;
                    while (i < length) {
                        int i4 = i3 + 1;
                        int i5 = 1;
                        boolean z2 = jArr[i] > 0;
                        boolean[] zArr = this.triggerStates;
                        if (z2 != zArr[i3]) {
                            int[] iArr = this.triggerStateChanges;
                            if (!z2) {
                                i5 = 2;
                            }
                            iArr[i3] = i5;
                        } else {
                            this.triggerStateChanges[i3] = 0;
                        }
                        zArr[i3] = z2;
                        i++;
                        i3 = i4;
                    }
                    this.needsSync = false;
                    return (int[]) this.triggerStateChanges.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean onAdded(int... iArr) {
            boolean z2;
            AbstractC1547i.m3505e("tableIds", iArr);
            synchronized (this) {
                z2 = false;
                for (int i : iArr) {
                    long[] jArr = this.tableObservers;
                    long j = jArr[i];
                    jArr[i] = 1 + j;
                    if (j == 0) {
                        z2 = true;
                        this.needsSync = true;
                    }
                }
            }
            return z2;
        }

        public final boolean onRemoved(int... iArr) {
            boolean z2;
            AbstractC1547i.m3505e("tableIds", iArr);
            synchronized (this) {
                z2 = false;
                for (int i : iArr) {
                    long[] jArr = this.tableObservers;
                    long j = jArr[i];
                    jArr[i] = j - 1;
                    if (j == 1) {
                        z2 = true;
                        this.needsSync = true;
                    }
                }
            }
            return z2;
        }

        public final void resetTriggerState() {
            synchronized (this) {
                Arrays.fill(this.triggerStates, false);
                this.needsSync = true;
            }
        }

        public final void setNeedsSync(boolean z2) {
            this.needsSync = z2;
        }
    }

    public static abstract class Observer {
        private final String[] tables;

        public Observer(String[] strArr) {
            AbstractC1547i.m3505e("tables", strArr);
            this.tables = strArr;
        }

        public final String[] getTables$room_runtime_release() {
            return this.tables;
        }

        public boolean isRemote$room_runtime_release() {
            return false;
        }

        public abstract void onInvalidated(Set<String> set);

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Observer(String str, String... strArr) {
            this((String[]) AbstractC0979a.m2046i(r0).toArray(new String[0]));
            AbstractC1547i.m3505e("firstTable", str);
            AbstractC1547i.m3505e("rest", strArr);
            C0972c m2053p = AbstractC0979a.m2053p();
            AbstractC0935o.m1937m0(m2053p, strArr);
            m2053p.add(str);
        }
    }

    public static final class ObserverWrapper {
        private final Observer observer;
        private final Set<String> singleTableSet;
        private final int[] tableIds;
        private final String[] tableNames;

        public ObserverWrapper(Observer observer, int[] iArr, String[] strArr) {
            AbstractC1547i.m3505e("observer", observer);
            AbstractC1547i.m3505e("tableIds", iArr);
            AbstractC1547i.m3505e("tableNames", strArr);
            this.observer = observer;
            this.tableIds = iArr;
            this.tableNames = strArr;
            this.singleTableSet = !(strArr.length == 0) ? AbstractC0415l.m933E0(strArr[0]) : C0940t.f3126b;
            if (iArr.length != strArr.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        public final Observer getObserver$room_runtime_release() {
            return this.observer;
        }

        public final int[] getTableIds$room_runtime_release() {
            return this.tableIds;
        }

        public final void notifyByTableInvalidStatus$room_runtime_release(Set<Integer> set) {
            AbstractC1547i.m3505e("invalidatedTablesIds", set);
            int[] iArr = this.tableIds;
            int length = iArr.length;
            Set<String> set2 = C0940t.f3126b;
            if (length != 0) {
                int i = 0;
                if (length != 1) {
                    C0978i c0978i = new C0978i();
                    int[] iArr2 = this.tableIds;
                    int length2 = iArr2.length;
                    int i3 = 0;
                    while (i < length2) {
                        int i4 = i3 + 1;
                        if (set.contains(Integer.valueOf(iArr2[i]))) {
                            c0978i.add(this.tableNames[i3]);
                        }
                        i++;
                        i3 = i4;
                    }
                    set2 = AbstractC0415l.m960c(c0978i);
                } else if (set.contains(Integer.valueOf(iArr[0]))) {
                    set2 = this.singleTableSet;
                }
            }
            if (set2.isEmpty()) {
                return;
            }
            this.observer.onInvalidated(set2);
        }

        public final void notifyByTableNames$room_runtime_release(String[] strArr) {
            AbstractC1547i.m3505e("tables", strArr);
            int length = this.tableNames.length;
            Set<String> set = C0940t.f3126b;
            if (length != 0) {
                if (length != 1) {
                    C0978i c0978i = new C0978i();
                    for (String str : strArr) {
                        for (String str2 : this.tableNames) {
                            if (AbstractC2057r.m4316z0(str2, str)) {
                                c0978i.add(str2);
                            }
                        }
                    }
                    set = AbstractC0415l.m960c(c0978i);
                } else {
                    int length2 = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length2) {
                            break;
                        }
                        if (AbstractC2057r.m4316z0(strArr[i], this.tableNames[0])) {
                            set = this.singleTableSet;
                            break;
                        }
                        i++;
                    }
                }
            }
            if (set.isEmpty()) {
                return;
            }
            this.observer.onInvalidated(set);
        }
    }

    public static final class WeakObserver extends Observer {
        private final WeakReference<Observer> delegateRef;
        private final InvalidationTracker tracker;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WeakObserver(InvalidationTracker invalidationTracker, Observer observer) {
            super(observer.getTables$room_runtime_release());
            AbstractC1547i.m3505e("tracker", invalidationTracker);
            AbstractC1547i.m3505e("delegate", observer);
            this.tracker = invalidationTracker;
            this.delegateRef = new WeakReference<>(observer);
        }

        public final WeakReference<Observer> getDelegateRef() {
            return this.delegateRef;
        }

        public final InvalidationTracker getTracker() {
            return this.tracker;
        }

        @Override // androidx.room.InvalidationTracker.Observer
        public void onInvalidated(Set<String> set) {
            AbstractC1547i.m3505e("tables", set);
            Observer observer = this.delegateRef.get();
            if (observer == null) {
                this.tracker.removeObserver(this);
            } else {
                observer.onInvalidated(set);
            }
        }
    }

    public InvalidationTracker(RoomDatabase roomDatabase, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        String str;
        AbstractC1547i.m3505e("database", roomDatabase);
        AbstractC1547i.m3505e("shadowTablesMap", map);
        AbstractC1547i.m3505e("viewTables", map2);
        AbstractC1547i.m3505e("tableNames", strArr);
        this.database = roomDatabase;
        this.shadowTablesMap = map;
        this.viewTables = map2;
        this.pendingRefresh = new AtomicBoolean(false);
        this.observedTableTracker = new ObservedTableTracker(strArr.length);
        this.invalidationLiveDataContainer = new InvalidationLiveDataContainer(roomDatabase);
        this.observerMap = new C1920f();
        this.syncTriggersLock = new Object();
        this.trackerLock = new Object();
        this.tableIdLookup = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr[i];
            Locale locale = Locale.US;
            String m244q = AbstractC0087a.m244q(locale, "US", str2, locale, "this as java.lang.String).toLowerCase(locale)");
            this.tableIdLookup.put(m244q, Integer.valueOf(i));
            String str3 = this.shadowTablesMap.get(strArr[i]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                AbstractC1547i.m3504d("this as java.lang.String).toLowerCase(locale)", str);
            } else {
                str = null;
            }
            if (str != null) {
                m244q = str;
            }
            strArr2[i] = m244q;
        }
        this.tablesNames = strArr2;
        for (Map.Entry<String, String> entry : this.shadowTablesMap.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            String m244q2 = AbstractC0087a.m244q(locale2, "US", value, locale2, "this as java.lang.String).toLowerCase(locale)");
            if (this.tableIdLookup.containsKey(m244q2)) {
                String lowerCase = entry.getKey().toLowerCase(locale2);
                AbstractC1547i.m3504d("this as java.lang.String).toLowerCase(locale)", lowerCase);
                Map<String, Integer> map3 = this.tableIdLookup;
                AbstractC1547i.m3505e("<this>", map3);
                Integer num = map3.get(m244q2);
                if (num == null && !map3.containsKey(m244q2)) {
                    throw new NoSuchElementException("Key " + ((Object) m244q2) + " is missing in the map.");
                }
                map3.put(lowerCase, num);
            }
        }
        this.refreshRunnable = new Runnable() { // from class: androidx.room.InvalidationTracker$refreshRunnable$1
            private final Set<Integer> checkUpdatedTable() {
                InvalidationTracker invalidationTracker = InvalidationTracker.this;
                C0978i c0978i = new C0978i();
                Cursor query$default = RoomDatabase.query$default(invalidationTracker.getDatabase$room_runtime_release(), new C0197c(InvalidationTracker.SELECT_UPDATED_TABLES_SQL), null, 2, null);
                while (query$default.moveToNext()) {
                    try {
                        c0978i.add(Integer.valueOf(query$default.getInt(0)));
                    } finally {
                    }
                }
                AbstractC0730a.m1584l(query$default, null);
                C0978i m960c = AbstractC0415l.m960c(c0978i);
                if (!m960c.f3226b.isEmpty()) {
                    if (InvalidationTracker.this.getCleanupStatement$room_runtime_release() == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    InterfaceC1906j cleanupStatement$room_runtime_release = InvalidationTracker.this.getCleanupStatement$room_runtime_release();
                    if (cleanupStatement$room_runtime_release == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    cleanupStatement$room_runtime_release.executeUpdateDelete();
                }
                return m960c;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
            
                if (r0 != null) goto L26;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
            
                r0.decrementCountAndScheduleClose();
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00bf, code lost:
            
                if (r2.isEmpty() != false) goto L59;
             */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x00c1, code lost:
            
                r0 = r4.this$0.getObserverMap$room_runtime_release();
                r1 = r4.this$0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
            
                monitor-enter(r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00ca, code lost:
            
                r1 = r1.getObserverMap$room_runtime_release().iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00d6, code lost:
            
                if (r1.hasNext() == false) goto L69;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00d8, code lost:
            
                ((androidx.room.InvalidationTracker.ObserverWrapper) ((java.util.Map.Entry) r1.next()).getValue()).notifyByTableInvalidStatus$room_runtime_release(r2);
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00ea, code lost:
            
                monitor-exit(r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x00ee, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:60:0x00a3, code lost:
            
                if (r0 == null) goto L44;
             */
            /* JADX WARN: Code restructure failed: missing block: B:64:0x00b8, code lost:
            
                if (r0 == null) goto L44;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                Set<Integer> set;
                AutoCloser autoCloser;
                AutoCloser autoCloser2;
                AutoCloser autoCloser3;
                AutoCloser autoCloser4;
                Lock closeLock$room_runtime_release = InvalidationTracker.this.getDatabase$room_runtime_release().getCloseLock$room_runtime_release();
                closeLock$room_runtime_release.lock();
                try {
                    try {
                        if (!InvalidationTracker.this.ensureInitialization$room_runtime_release()) {
                            if (autoCloser2 != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (!InvalidationTracker.this.getPendingRefresh().compareAndSet(true, false)) {
                            closeLock$room_runtime_release.unlock();
                            autoCloser4 = InvalidationTracker.this.autoCloser;
                            if (autoCloser4 != null) {
                                autoCloser4.decrementCountAndScheduleClose();
                                return;
                            }
                            return;
                        }
                        if (InvalidationTracker.this.getDatabase$room_runtime_release().inTransaction()) {
                            closeLock$room_runtime_release.unlock();
                            autoCloser3 = InvalidationTracker.this.autoCloser;
                            if (autoCloser3 != null) {
                                autoCloser3.decrementCountAndScheduleClose();
                                return;
                            }
                            return;
                        }
                        InterfaceC1898b writableDatabase = InvalidationTracker.this.getDatabase$room_runtime_release().getOpenHelper().getWritableDatabase();
                        writableDatabase.beginTransactionNonExclusive();
                        try {
                            set = checkUpdatedTable();
                            writableDatabase.setTransactionSuccessful();
                            closeLock$room_runtime_release.unlock();
                            autoCloser = InvalidationTracker.this.autoCloser;
                        } finally {
                            writableDatabase.endTransaction();
                        }
                    } finally {
                        closeLock$room_runtime_release.unlock();
                        autoCloser2 = InvalidationTracker.this.autoCloser;
                        if (autoCloser2 != null) {
                            autoCloser2.decrementCountAndScheduleClose();
                        }
                    }
                } catch (SQLiteException e) {
                    Log.e(Room.LOG_TAG, "Cannot run invalidation tracker. Is the db closed?", e);
                    set = C0940t.f3126b;
                    closeLock$room_runtime_release.unlock();
                    autoCloser = InvalidationTracker.this.autoCloser;
                } catch (IllegalStateException e3) {
                    Log.e(Room.LOG_TAG, "Cannot run invalidation tracker. Is the db closed?", e3);
                    set = C0940t.f3126b;
                    closeLock$room_runtime_release.unlock();
                    autoCloser = InvalidationTracker.this.autoCloser;
                }
            }
        };
    }

    public static /* synthetic */ void getRefreshRunnable$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAutoCloseCallback() {
        synchronized (this.trackerLock) {
            this.initialized = false;
            this.observedTableTracker.resetTriggerState();
            InterfaceC1906j interfaceC1906j = this.cleanupStatement;
            if (interfaceC1906j != null) {
                interfaceC1906j.close();
            }
        }
    }

    private final String[] resolveViews(String[] strArr) {
        C0978i c0978i = new C0978i();
        for (String str : strArr) {
            Map<String, Set<String>> map = this.viewTables;
            Locale locale = Locale.US;
            if (map.containsKey(AbstractC0087a.m244q(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)"))) {
                Map<String, Set<String>> map2 = this.viewTables;
                String lowerCase = str.toLowerCase(locale);
                AbstractC1547i.m3504d("this as java.lang.String).toLowerCase(locale)", lowerCase);
                Set<String> set = map2.get(lowerCase);
                AbstractC1547i.m3502b(set);
                c0978i.addAll(set);
            } else {
                c0978i.add(str);
            }
        }
        return (String[]) AbstractC0415l.m960c(c0978i).toArray(new String[0]);
    }

    private final void startTrackingTable(InterfaceC1898b interfaceC1898b, int i) {
        interfaceC1898b.execSQL("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.tablesNames[i];
        for (String str2 : TRIGGERS) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + Companion.getTriggerName$room_runtime_release(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i + " AND invalidated = 0; END";
            AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", str3);
            interfaceC1898b.execSQL(str3);
        }
    }

    private final void stopTrackingTable(InterfaceC1898b interfaceC1898b, int i) {
        String str = this.tablesNames[i];
        for (String str2 : TRIGGERS) {
            String str3 = "DROP TRIGGER IF EXISTS " + Companion.getTriggerName$room_runtime_release(str, str2);
            AbstractC1547i.m3504d("StringBuilder().apply(builderAction).toString()", str3);
            interfaceC1898b.execSQL(str3);
        }
    }

    private final String[] validateAndResolveTableNames(String[] strArr) {
        String[] resolveViews = resolveViews(strArr);
        for (String str : resolveViews) {
            Map<String, Integer> map = this.tableIdLookup;
            Locale locale = Locale.US;
            if (!map.containsKey(AbstractC0087a.m244q(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)"))) {
                throw new IllegalArgumentException("There is no table with name ".concat(str).toString());
            }
        }
        return resolveViews;
    }

    @SuppressLint({"RestrictedApi"})
    public void addObserver(Observer observer) {
        ObserverWrapper observerWrapper;
        AbstractC1547i.m3505e("observer", observer);
        String[] resolveViews = resolveViews(observer.getTables$room_runtime_release());
        ArrayList arrayList = new ArrayList(resolveViews.length);
        for (String str : resolveViews) {
            Map<String, Integer> map = this.tableIdLookup;
            Locale locale = Locale.US;
            Integer num = map.get(AbstractC0087a.m244q(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)"));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str));
            }
            arrayList.add(num);
        }
        int[] m1912D0 = AbstractC0929i.m1912D0(arrayList);
        ObserverWrapper observerWrapper2 = new ObserverWrapper(observer, m1912D0, resolveViews);
        synchronized (this.observerMap) {
            observerWrapper = (ObserverWrapper) this.observerMap.mo4174g(observer, observerWrapper2);
        }
        if (observerWrapper == null && this.observedTableTracker.onAdded(Arrays.copyOf(m1912D0, m1912D0.length))) {
            syncTriggers$room_runtime_release();
        }
    }

    public void addWeakObserver(Observer observer) {
        AbstractC1547i.m3505e("observer", observer);
        addObserver(new WeakObserver(this, observer));
    }

    public <T> AbstractC1003D createLiveData(String[] strArr, Callable<T> callable) {
        AbstractC1547i.m3505e("tableNames", strArr);
        AbstractC1547i.m3505e("computeFunction", callable);
        return createLiveData(strArr, false, callable);
    }

    public final boolean ensureInitialization$room_runtime_release() {
        if (!this.database.isOpenInternal()) {
            return false;
        }
        if (!this.initialized) {
            this.database.getOpenHelper().getWritableDatabase();
        }
        if (this.initialized) {
            return true;
        }
        Log.e(Room.LOG_TAG, "database is not initialized even though it is open");
        return false;
    }

    public final InterfaceC1906j getCleanupStatement$room_runtime_release() {
        return this.cleanupStatement;
    }

    public final RoomDatabase getDatabase$room_runtime_release() {
        return this.database;
    }

    public final C1920f getObserverMap$room_runtime_release() {
        return this.observerMap;
    }

    public final AtomicBoolean getPendingRefresh() {
        return this.pendingRefresh;
    }

    public final Map<String, Integer> getTableIdLookup$room_runtime_release() {
        return this.tableIdLookup;
    }

    public final String[] getTablesNames$room_runtime_release() {
        return this.tablesNames;
    }

    public final void internalInit$room_runtime_release(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("database", interfaceC1898b);
        synchronized (this.trackerLock) {
            if (this.initialized) {
                Log.e(Room.LOG_TAG, "Invalidation tracker is initialized twice :/.");
                return;
            }
            interfaceC1898b.execSQL("PRAGMA temp_store = MEMORY;");
            interfaceC1898b.execSQL("PRAGMA recursive_triggers='ON';");
            interfaceC1898b.execSQL(CREATE_TRACKING_TABLE_SQL);
            syncTriggers$room_runtime_release(interfaceC1898b);
            this.cleanupStatement = interfaceC1898b.compileStatement(RESET_UPDATED_TABLES_SQL);
            this.initialized = true;
        }
    }

    public final void notifyObserversByTableNames(String... strArr) {
        AbstractC1547i.m3505e("tables", strArr);
        synchronized (this.observerMap) {
            for (Map.Entry entry : this.observerMap) {
                AbstractC1547i.m3504d("(observer, wrapper)", entry);
                Observer observer = (Observer) entry.getKey();
                ObserverWrapper observerWrapper = (ObserverWrapper) entry.getValue();
                if (!observer.isRemote$room_runtime_release()) {
                    observerWrapper.notifyByTableNames$room_runtime_release(strArr);
                }
            }
        }
    }

    public void refreshVersionsAsync() {
        if (this.pendingRefresh.compareAndSet(false, true)) {
            AutoCloser autoCloser = this.autoCloser;
            if (autoCloser != null) {
                autoCloser.incrementCountAndEnsureDbIsOpen();
            }
            this.database.getQueryExecutor().execute(this.refreshRunnable);
        }
    }

    public void refreshVersionsSync() {
        AutoCloser autoCloser = this.autoCloser;
        if (autoCloser != null) {
            autoCloser.incrementCountAndEnsureDbIsOpen();
        }
        syncTriggers$room_runtime_release();
        this.refreshRunnable.run();
    }

    @SuppressLint({"RestrictedApi"})
    public void removeObserver(Observer observer) {
        ObserverWrapper observerWrapper;
        AbstractC1547i.m3505e("observer", observer);
        synchronized (this.observerMap) {
            observerWrapper = (ObserverWrapper) this.observerMap.mo4175h(observer);
        }
        if (observerWrapper != null) {
            ObservedTableTracker observedTableTracker = this.observedTableTracker;
            int[] tableIds$room_runtime_release = observerWrapper.getTableIds$room_runtime_release();
            if (observedTableTracker.onRemoved(Arrays.copyOf(tableIds$room_runtime_release, tableIds$room_runtime_release.length))) {
                syncTriggers$room_runtime_release();
            }
        }
    }

    public final void setAutoCloser$room_runtime_release(AutoCloser autoCloser) {
        AbstractC1547i.m3505e("autoCloser", autoCloser);
        this.autoCloser = autoCloser;
        autoCloser.setAutoCloseCallback(new RunnableC0140a(13, this));
    }

    public final void setCleanupStatement$room_runtime_release(InterfaceC1906j interfaceC1906j) {
        this.cleanupStatement = interfaceC1906j;
    }

    public final void startMultiInstanceInvalidation$room_runtime_release(Context context, String str, Intent intent) {
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("name", str);
        AbstractC1547i.m3505e("serviceIntent", intent);
        this.multiInstanceInvalidationClient = new MultiInstanceInvalidationClient(context, str, intent, this, this.database.getQueryExecutor());
    }

    public final void stopMultiInstanceInvalidation$room_runtime_release() {
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.multiInstanceInvalidationClient;
        if (multiInstanceInvalidationClient != null) {
            multiInstanceInvalidationClient.stop();
        }
        this.multiInstanceInvalidationClient = null;
    }

    public final void syncTriggers$room_runtime_release(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("database", interfaceC1898b);
        if (interfaceC1898b.inTransaction()) {
            return;
        }
        try {
            Lock closeLock$room_runtime_release = this.database.getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                synchronized (this.syncTriggersLock) {
                    int[] tablesToSync = this.observedTableTracker.getTablesToSync();
                    if (tablesToSync == null) {
                        return;
                    }
                    Companion.beginTransactionInternal$room_runtime_release(interfaceC1898b);
                    try {
                        int length = tablesToSync.length;
                        int i = 0;
                        int i3 = 0;
                        while (i < length) {
                            int i4 = tablesToSync[i];
                            int i5 = i3 + 1;
                            if (i4 == 1) {
                                startTrackingTable(interfaceC1898b, i3);
                            } else if (i4 == 2) {
                                stopTrackingTable(interfaceC1898b, i3);
                            }
                            i++;
                            i3 = i5;
                        }
                        interfaceC1898b.setTransactionSuccessful();
                        interfaceC1898b.endTransaction();
                    } catch (Throwable th) {
                        interfaceC1898b.endTransaction();
                        throw th;
                    }
                }
            } finally {
                closeLock$room_runtime_release.unlock();
            }
        } catch (SQLiteException e) {
            Log.e(Room.LOG_TAG, "Cannot run invalidation tracker. Is the db closed?", e);
        } catch (IllegalStateException e3) {
            Log.e(Room.LOG_TAG, "Cannot run invalidation tracker. Is the db closed?", e3);
        }
    }

    public <T> AbstractC1003D createLiveData(String[] strArr, boolean z2, Callable<T> callable) {
        AbstractC1547i.m3505e("tableNames", strArr);
        AbstractC1547i.m3505e("computeFunction", callable);
        return this.invalidationLiveDataContainer.create(validateAndResolveTableNames(strArr), z2, callable);
    }

    public final void syncTriggers$room_runtime_release() {
        if (this.database.isOpenInternal()) {
            syncTriggers$room_runtime_release(this.database.getOpenHelper().getWritableDatabase());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InvalidationTracker(RoomDatabase roomDatabase, String... strArr) {
        this(roomDatabase, r0, r0, (String[]) Arrays.copyOf(strArr, strArr.length));
        AbstractC1547i.m3505e("database", roomDatabase);
        AbstractC1547i.m3505e("tableNames", strArr);
        C0939s c0939s = C0939s.f3125b;
    }
}
