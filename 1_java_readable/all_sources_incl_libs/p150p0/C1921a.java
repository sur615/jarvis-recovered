package p150p0;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import kotlin.jvm.internal.AbstractC1547i;
import p146o0.InterfaceC1905i;

/* renamed from: p0.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1921a implements SQLiteDatabase.CursorFactory {

    /* renamed from: a */
    public final /* synthetic */ int f6571a;

    /* renamed from: b */
    public final /* synthetic */ Object f6572b;

    public /* synthetic */ C1921a(int i, Object obj) {
        this.f6571a = i;
        this.f6572b = obj;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        switch (this.f6571a) {
            case 0:
                InterfaceC1905i interfaceC1905i = (InterfaceC1905i) this.f6572b;
                AbstractC1547i.m3505e("$query", interfaceC1905i);
                AbstractC1547i.m3502b(sQLiteQuery);
                interfaceC1905i.bindTo(new C1930j(sQLiteQuery));
                break;
            default:
                C1923c c1923c = (C1923c) this.f6572b;
                c1923c.getClass();
                AbstractC1547i.m3502b(sQLiteQuery);
                c1923c.f6574b.bindTo(new C1930j(sQLiteQuery));
                break;
        }
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }
}
