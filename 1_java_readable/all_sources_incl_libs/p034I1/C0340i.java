package p034I1;

import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import com.jarvis.assistant.data.memory.MemoryDatabase_Impl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p146o0.InterfaceC1898b;

/* renamed from: I1.i */
/* loaded from: classes.dex */
public final class C0340i extends RoomOpenHelper.Delegate {

    /* renamed from: a */
    public final /* synthetic */ MemoryDatabase_Impl f1176a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0340i(MemoryDatabase_Impl memoryDatabase_Impl) {
        super(1);
        this.f1176a = memoryDatabase_Impl;
    }

    @Override // androidx.room.RoomOpenHelper.Delegate
    public final void createAllTables(InterfaceC1898b interfaceC1898b) {
        interfaceC1898b.execSQL("CREATE TABLE IF NOT EXISTS `memories` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `category` TEXT NOT NULL, `key` TEXT NOT NULL, `value` TEXT NOT NULL, `rawText` TEXT NOT NULL, `timestamp` INTEGER NOT NULL)");
        interfaceC1898b.execSQL(RoomMasterTable.CREATE_QUERY);
        interfaceC1898b.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '989fb6d60d7d019eeded91a03b01d34c')");
    }

    @Override // androidx.room.RoomOpenHelper.Delegate
    public final void dropAllTables(InterfaceC1898b interfaceC1898b) {
        List list;
        interfaceC1898b.execSQL("DROP TABLE IF EXISTS `memories`");
        list = ((RoomDatabase) this.f1176a).mCallbacks;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((RoomDatabase.Callback) it.next()).onDestructiveMigration(interfaceC1898b);
            }
        }
    }

    @Override // androidx.room.RoomOpenHelper.Delegate
    public final void onCreate(InterfaceC1898b interfaceC1898b) {
        List list;
        list = ((RoomDatabase) this.f1176a).mCallbacks;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((RoomDatabase.Callback) it.next()).onCreate(interfaceC1898b);
            }
        }
    }

    @Override // androidx.room.RoomOpenHelper.Delegate
    public final void onOpen(InterfaceC1898b interfaceC1898b) {
        List list;
        MemoryDatabase_Impl memoryDatabase_Impl = this.f1176a;
        ((RoomDatabase) memoryDatabase_Impl).mDatabase = interfaceC1898b;
        memoryDatabase_Impl.internalInitInvalidationTracker(interfaceC1898b);
        list = ((RoomDatabase) memoryDatabase_Impl).mCallbacks;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((RoomDatabase.Callback) it.next()).onOpen(interfaceC1898b);
            }
        }
    }

    @Override // androidx.room.RoomOpenHelper.Delegate
    public final void onPostMigrate(InterfaceC1898b interfaceC1898b) {
    }

    @Override // androidx.room.RoomOpenHelper.Delegate
    public final void onPreMigrate(InterfaceC1898b interfaceC1898b) {
        DBUtil.dropFtsSyncTriggers(interfaceC1898b);
    }

    @Override // androidx.room.RoomOpenHelper.Delegate
    public final RoomOpenHelper.ValidationResult onValidateSchema(InterfaceC1898b interfaceC1898b) {
        HashMap hashMap = new HashMap(6);
        hashMap.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
        hashMap.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, 1));
        hashMap.put("key", new TableInfo.Column("key", "TEXT", true, 0, null, 1));
        hashMap.put("value", new TableInfo.Column("value", "TEXT", true, 0, null, 1));
        hashMap.put("rawText", new TableInfo.Column("rawText", "TEXT", true, 0, null, 1));
        hashMap.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
        TableInfo tableInfo = new TableInfo("memories", hashMap, new HashSet(0), new HashSet(0));
        TableInfo read = TableInfo.read(interfaceC1898b, "memories");
        if (tableInfo.equals(read)) {
            return new RoomOpenHelper.ValidationResult(true, null);
        }
        return new RoomOpenHelper.ValidationResult(false, "memories(com.jarvis.assistant.data.memory.MemoryEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + read);
    }
}
