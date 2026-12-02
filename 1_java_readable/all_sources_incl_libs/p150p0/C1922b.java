package p150p0;

import android.database.sqlite.SQLiteDatabase;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: p0.b */
/* loaded from: classes.dex */
public final class C1922b {

    /* renamed from: a */
    public static final C1922b f6573a = new C1922b();

    /* renamed from: a */
    public final void m4178a(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        AbstractC1547i.m3505e("sQLiteDatabase", sQLiteDatabase);
        AbstractC1547i.m3505e("sql", str);
        sQLiteDatabase.execPerConnectionSQL(str, objArr);
    }
}
