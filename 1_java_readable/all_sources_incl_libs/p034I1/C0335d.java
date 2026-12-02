package p034I1;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.RoomDatabase;
import p146o0.InterfaceC1906j;

/* renamed from: I1.d */
/* loaded from: classes.dex */
public final class C0335d extends EntityDeletionOrUpdateAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f1165a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0335d(RoomDatabase roomDatabase, int i) {
        super(roomDatabase);
        this.f1165a = i;
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(InterfaceC1906j interfaceC1906j, Object obj) {
        switch (this.f1165a) {
            case 0:
                interfaceC1906j.bindLong(1, ((C0341j) obj).f1178a);
                break;
            default:
                C0341j c0341j = (C0341j) obj;
                interfaceC1906j.bindLong(1, c0341j.f1178a);
                String str = c0341j.f1179b;
                if (str == null) {
                    interfaceC1906j.bindNull(2);
                } else {
                    interfaceC1906j.bindString(2, str);
                }
                String str2 = c0341j.f1180c;
                if (str2 == null) {
                    interfaceC1906j.bindNull(3);
                } else {
                    interfaceC1906j.bindString(3, str2);
                }
                String str3 = c0341j.f1181d;
                if (str3 == null) {
                    interfaceC1906j.bindNull(4);
                } else {
                    interfaceC1906j.bindString(4, str3);
                }
                String str4 = c0341j.f1182e;
                if (str4 == null) {
                    interfaceC1906j.bindNull(5);
                } else {
                    interfaceC1906j.bindString(5, str4);
                }
                interfaceC1906j.bindLong(6, c0341j.f1183f);
                interfaceC1906j.bindLong(7, c0341j.f1178a);
                break;
        }
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        switch (this.f1165a) {
            case 0:
                return "DELETE FROM `memories` WHERE `id` = ?";
            default:
                return "UPDATE OR ABORT `memories` SET `id` = ?,`category` = ?,`key` = ?,`value` = ?,`rawText` = ?,`timestamp` = ? WHERE `id` = ?";
        }
    }
}
