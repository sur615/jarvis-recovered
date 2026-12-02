package p150p0;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.AbstractC1547i;
import p146o0.InterfaceC1904h;

/* renamed from: p0.j */
/* loaded from: classes.dex */
public class C1930j implements InterfaceC1904h {

    /* renamed from: b */
    public final SQLiteProgram f6595b;

    public C1930j(SQLiteProgram sQLiteProgram) {
        AbstractC1547i.m3505e("delegate", sQLiteProgram);
        this.f6595b = sQLiteProgram;
    }

    @Override // p146o0.InterfaceC1904h
    public final void bindBlob(int i, byte[] bArr) {
        AbstractC1547i.m3505e("value", bArr);
        this.f6595b.bindBlob(i, bArr);
    }

    @Override // p146o0.InterfaceC1904h
    public final void bindDouble(int i, double d3) {
        this.f6595b.bindDouble(i, d3);
    }

    @Override // p146o0.InterfaceC1904h
    public final void bindLong(int i, long j) {
        this.f6595b.bindLong(i, j);
    }

    @Override // p146o0.InterfaceC1904h
    public final void bindNull(int i) {
        this.f6595b.bindNull(i);
    }

    @Override // p146o0.InterfaceC1904h
    public final void bindString(int i, String str) {
        AbstractC1547i.m3505e("value", str);
        this.f6595b.bindString(i, str);
    }

    @Override // p146o0.InterfaceC1904h
    public final void clearBindings() {
        this.f6595b.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6595b.close();
    }
}
