package p034I1;

import androidx.room.EntityInsertionAdapter;
import p146o0.InterfaceC1906j;

/* renamed from: I1.c */
/* loaded from: classes.dex */
public final class C0334c extends EntityInsertionAdapter {
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(InterfaceC1906j interfaceC1906j, Object obj) {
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
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `memories` (`id`,`category`,`key`,`value`,`rawText`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?)";
    }
}
