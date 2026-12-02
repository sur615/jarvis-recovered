package p150p0;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.sun.jna.Callback;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p146o0.AbstractC1900d;
import p146o0.InterfaceC1898b;
import p154q0.C1953a;
import p168u.AbstractC2179e;

/* renamed from: p0.h */
/* loaded from: classes.dex */
public final class C1928h extends SQLiteOpenHelper {

    /* renamed from: h */
    public static final /* synthetic */ int f6583h = 0;

    /* renamed from: b */
    public final Context f6584b;

    /* renamed from: c */
    public final C1925e f6585c;

    /* renamed from: d */
    public final AbstractC1900d f6586d;

    /* renamed from: e */
    public boolean f6587e;

    /* renamed from: f */
    public final C1953a f6588f;

    /* renamed from: g */
    public boolean f6589g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1928h(Context context, String str, final C1925e c1925e, final AbstractC1900d abstractC1900d) {
        super(context, str, null, abstractC1900d.version, new DatabaseErrorHandler() { // from class: p0.f
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                AbstractC1900d abstractC1900d2 = AbstractC1900d.this;
                AbstractC1547i.m3505e("$callback", abstractC1900d2);
                C1925e c1925e2 = c1925e;
                int i = C1928h.f6583h;
                AbstractC1547i.m3504d("dbObj", sQLiteDatabase);
                abstractC1900d2.onCorruption(AbstractC0730a.m1555B(c1925e2, sQLiteDatabase));
            }
        });
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e(Callback.METHOD_NAME, abstractC1900d);
        this.f6584b = context;
        this.f6585c = c1925e;
        this.f6586d = abstractC1900d;
        if (str == null) {
            str = UUID.randomUUID().toString();
            AbstractC1547i.m3504d("randomUUID().toString()", str);
        }
        this.f6588f = new C1953a(str, context.getCacheDir(), false);
    }

    /* renamed from: a */
    public final InterfaceC1898b m4179a(boolean z2) {
        C1953a c1953a = this.f6588f;
        try {
            c1953a.m4196a((this.f6589g || getDatabaseName() == null) ? false : true);
            this.f6587e = false;
            SQLiteDatabase m4182g = m4182g(z2);
            if (!this.f6587e) {
                C1924d m4180b = m4180b(m4182g);
                c1953a.m4197b();
                return m4180b;
            }
            close();
            InterfaceC1898b m4179a = m4179a(z2);
            c1953a.m4197b();
            return m4179a;
        } catch (Throwable th) {
            c1953a.m4197b();
            throw th;
        }
    }

    /* renamed from: b */
    public final C1924d m4180b(SQLiteDatabase sQLiteDatabase) {
        AbstractC1547i.m3505e("sqLiteDatabase", sQLiteDatabase);
        return AbstractC0730a.m1555B(this.f6585c, sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        C1953a c1953a = this.f6588f;
        try {
            c1953a.m4196a(c1953a.f6623a);
            super.close();
            this.f6585c.f6578a = null;
            this.f6589g = false;
        } finally {
            c1953a.m4197b();
        }
    }

    /* renamed from: f */
    public final SQLiteDatabase m4181f(boolean z2) {
        if (z2) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            AbstractC1547i.m3504d("{\n                super.…eDatabase()\n            }", writableDatabase);
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        AbstractC1547i.m3504d("{\n                super.…eDatabase()\n            }", readableDatabase);
        return readableDatabase;
    }

    /* renamed from: g */
    public final SQLiteDatabase m4182g(boolean z2) {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z3 = this.f6589g;
        Context context = this.f6584b;
        if (databaseName != null && !z3 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return m4181f(z2);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return m4181f(z2);
            } catch (Throwable th) {
                super.close();
                if (!(th instanceof C1927g)) {
                    if (th instanceof SQLiteException) {
                        throw th;
                    }
                    throw th;
                }
                C1927g c1927g = th;
                int m4564a = AbstractC2179e.m4564a(c1927g.f6581b);
                Throwable th2 = c1927g.f6582c;
                if (m4564a == 0 || m4564a == 1 || m4564a == 2 || m4564a == 3) {
                    throw th2;
                }
                if (!(th2 instanceof SQLiteException)) {
                    throw th2;
                }
                context.deleteDatabase(databaseName);
                try {
                    return m4181f(z2);
                } catch (C1927g e) {
                    throw e.f6582c;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        AbstractC1547i.m3505e("db", sQLiteDatabase);
        boolean z2 = this.f6587e;
        AbstractC1900d abstractC1900d = this.f6586d;
        if (!z2 && abstractC1900d.version != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            abstractC1900d.onConfigure(m4180b(sQLiteDatabase));
        } catch (Throwable th) {
            throw new C1927g(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        AbstractC1547i.m3505e("sqLiteDatabase", sQLiteDatabase);
        try {
            this.f6586d.onCreate(m4180b(sQLiteDatabase));
        } catch (Throwable th) {
            throw new C1927g(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i3) {
        AbstractC1547i.m3505e("db", sQLiteDatabase);
        this.f6587e = true;
        try {
            this.f6586d.onDowngrade(m4180b(sQLiteDatabase), i, i3);
        } catch (Throwable th) {
            throw new C1927g(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        AbstractC1547i.m3505e("db", sQLiteDatabase);
        if (!this.f6587e) {
            try {
                this.f6586d.onOpen(m4180b(sQLiteDatabase));
            } catch (Throwable th) {
                throw new C1927g(5, th);
            }
        }
        this.f6589g = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i3) {
        AbstractC1547i.m3505e("sqLiteDatabase", sQLiteDatabase);
        this.f6587e = true;
        try {
            this.f6586d.onUpgrade(m4180b(sQLiteDatabase), i, i3);
        } catch (Throwable th) {
            throw new C1927g(3, th);
        }
    }
}
