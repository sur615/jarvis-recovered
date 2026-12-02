package androidx.room;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p146o0.InterfaceC1904h;
import p146o0.InterfaceC1905i;

/* loaded from: classes.dex */
public final class RoomSQLiteQuery implements InterfaceC1905i, InterfaceC1904h {
    private static final int BLOB = 5;
    public static final int DESIRED_POOL_SIZE = 10;
    private static final int DOUBLE = 3;
    private static final int LONG = 2;
    private static final int NULL = 1;
    public static final int POOL_LIMIT = 15;
    private static final int STRING = 4;
    private int argCount;
    private final int[] bindingTypes;
    public final byte[][] blobBindings;
    private final int capacity;
    public final double[] doubleBindings;
    public final long[] longBindings;
    private volatile String query;
    public final String[] stringBindings;
    public static final Companion Companion = new Companion(null);
    public static final TreeMap<Integer, RoomSQLiteQuery> queryPool = new TreeMap<>();

    @Retention(RetentionPolicy.SOURCE)
    public @interface Binding {
    }

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
            this();
        }

        public static /* synthetic */ void getDESIRED_POOL_SIZE$annotations() {
        }

        public static /* synthetic */ void getPOOL_LIMIT$annotations() {
        }

        public static /* synthetic */ void getQueryPool$annotations() {
        }

        public final RoomSQLiteQuery acquire(String str, int i) {
            AbstractC1547i.m3505e("query", str);
            TreeMap<Integer, RoomSQLiteQuery> treeMap = RoomSQLiteQuery.queryPool;
            synchronized (treeMap) {
                Map.Entry<Integer, RoomSQLiteQuery> ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
                if (ceilingEntry == null) {
                    RoomSQLiteQuery roomSQLiteQuery = new RoomSQLiteQuery(i, null);
                    roomSQLiteQuery.init(str, i);
                    return roomSQLiteQuery;
                }
                treeMap.remove(ceilingEntry.getKey());
                RoomSQLiteQuery value = ceilingEntry.getValue();
                value.init(str, i);
                return value;
            }
        }

        public final RoomSQLiteQuery copyFrom(InterfaceC1905i interfaceC1905i) {
            AbstractC1547i.m3505e("supportSQLiteQuery", interfaceC1905i);
            final RoomSQLiteQuery acquire = acquire(interfaceC1905i.getSql(), interfaceC1905i.getArgCount());
            interfaceC1905i.bindTo(new InterfaceC1904h() { // from class: androidx.room.RoomSQLiteQuery$Companion$copyFrom$1
                @Override // p146o0.InterfaceC1904h
                public void bindBlob(int i, byte[] bArr) {
                    AbstractC1547i.m3505e("value", bArr);
                    RoomSQLiteQuery.this.bindBlob(i, bArr);
                }

                @Override // p146o0.InterfaceC1904h
                public void bindDouble(int i, double d3) {
                    RoomSQLiteQuery.this.bindDouble(i, d3);
                }

                @Override // p146o0.InterfaceC1904h
                public void bindLong(int i, long j) {
                    RoomSQLiteQuery.this.bindLong(i, j);
                }

                @Override // p146o0.InterfaceC1904h
                public void bindNull(int i) {
                    RoomSQLiteQuery.this.bindNull(i);
                }

                @Override // p146o0.InterfaceC1904h
                public void bindString(int i, String str) {
                    AbstractC1547i.m3505e("value", str);
                    RoomSQLiteQuery.this.bindString(i, str);
                }

                @Override // p146o0.InterfaceC1904h
                public void clearBindings() {
                    RoomSQLiteQuery.this.clearBindings();
                }

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    RoomSQLiteQuery.this.close();
                }
            });
            return acquire;
        }

        public final void prunePoolLocked$room_runtime_release() {
            TreeMap<Integer, RoomSQLiteQuery> treeMap = RoomSQLiteQuery.queryPool;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator<Integer> it = treeMap.descendingKeySet().iterator();
            AbstractC1547i.m3504d("queryPool.descendingKeySet().iterator()", it);
            while (true) {
                int i = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i;
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ RoomSQLiteQuery(int i, AbstractC1543e abstractC1543e) {
        this(i);
    }

    public static final RoomSQLiteQuery acquire(String str, int i) {
        return Companion.acquire(str, i);
    }

    public static final RoomSQLiteQuery copyFrom(InterfaceC1905i interfaceC1905i) {
        return Companion.copyFrom(interfaceC1905i);
    }

    private static /* synthetic */ void getBindingTypes$annotations() {
    }

    public static /* synthetic */ void getBlobBindings$annotations() {
    }

    public static /* synthetic */ void getDoubleBindings$annotations() {
    }

    public static /* synthetic */ void getLongBindings$annotations() {
    }

    public static /* synthetic */ void getStringBindings$annotations() {
    }

    @Override // p146o0.InterfaceC1904h
    public void bindBlob(int i, byte[] bArr) {
        AbstractC1547i.m3505e("value", bArr);
        this.bindingTypes[i] = 5;
        this.blobBindings[i] = bArr;
    }

    @Override // p146o0.InterfaceC1904h
    public void bindDouble(int i, double d3) {
        this.bindingTypes[i] = 3;
        this.doubleBindings[i] = d3;
    }

    @Override // p146o0.InterfaceC1904h
    public void bindLong(int i, long j) {
        this.bindingTypes[i] = 2;
        this.longBindings[i] = j;
    }

    @Override // p146o0.InterfaceC1904h
    public void bindNull(int i) {
        this.bindingTypes[i] = 1;
    }

    @Override // p146o0.InterfaceC1904h
    public void bindString(int i, String str) {
        AbstractC1547i.m3505e("value", str);
        this.bindingTypes[i] = 4;
        this.stringBindings[i] = str;
    }

    @Override // p146o0.InterfaceC1905i
    public void bindTo(InterfaceC1904h interfaceC1904h) {
        AbstractC1547i.m3505e("statement", interfaceC1904h);
        int argCount = getArgCount();
        if (1 > argCount) {
            return;
        }
        int i = 1;
        while (true) {
            int i3 = this.bindingTypes[i];
            if (i3 == 1) {
                interfaceC1904h.bindNull(i);
            } else if (i3 == 2) {
                interfaceC1904h.bindLong(i, this.longBindings[i]);
            } else if (i3 == 3) {
                interfaceC1904h.bindDouble(i, this.doubleBindings[i]);
            } else if (i3 == 4) {
                String str = this.stringBindings[i];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC1904h.bindString(i, str);
            } else if (i3 == 5) {
                byte[] bArr = this.blobBindings[i];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC1904h.bindBlob(i, bArr);
            }
            if (i == argCount) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // p146o0.InterfaceC1904h
    public void clearBindings() {
        Arrays.fill(this.bindingTypes, 1);
        Arrays.fill(this.stringBindings, (Object) null);
        Arrays.fill(this.blobBindings, (Object) null);
        this.query = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final void copyArgumentsFrom(RoomSQLiteQuery roomSQLiteQuery) {
        AbstractC1547i.m3505e("other", roomSQLiteQuery);
        int argCount = roomSQLiteQuery.getArgCount() + 1;
        System.arraycopy(roomSQLiteQuery.bindingTypes, 0, this.bindingTypes, 0, argCount);
        System.arraycopy(roomSQLiteQuery.longBindings, 0, this.longBindings, 0, argCount);
        System.arraycopy(roomSQLiteQuery.stringBindings, 0, this.stringBindings, 0, argCount);
        System.arraycopy(roomSQLiteQuery.blobBindings, 0, this.blobBindings, 0, argCount);
        System.arraycopy(roomSQLiteQuery.doubleBindings, 0, this.doubleBindings, 0, argCount);
    }

    @Override // p146o0.InterfaceC1905i
    public int getArgCount() {
        return this.argCount;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    @Override // p146o0.InterfaceC1905i
    public String getSql() {
        String str = this.query;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void init(String str, int i) {
        AbstractC1547i.m3505e("query", str);
        this.query = str;
        this.argCount = i;
    }

    public final void release() {
        TreeMap<Integer, RoomSQLiteQuery> treeMap = queryPool;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.capacity), this);
            Companion.prunePoolLocked$room_runtime_release();
        }
    }

    private RoomSQLiteQuery(int i) {
        this.capacity = i;
        int i3 = i + 1;
        this.bindingTypes = new int[i3];
        this.longBindings = new long[i3];
        this.doubleBindings = new double[i3];
        this.stringBindings = new String[i3];
        this.blobBindings = new byte[i3][];
    }
}
