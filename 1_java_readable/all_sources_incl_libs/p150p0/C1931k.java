package p150p0;

import android.database.sqlite.SQLiteStatement;
import p146o0.InterfaceC1906j;

/* renamed from: p0.k */
/* loaded from: classes.dex */
public final class C1931k extends C1930j implements InterfaceC1906j {

    /* renamed from: c */
    public final SQLiteStatement f6596c;

    public C1931k(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f6596c = sQLiteStatement;
    }

    @Override // p146o0.InterfaceC1906j
    public final void execute() {
        this.f6596c.execute();
    }

    @Override // p146o0.InterfaceC1906j
    public final long executeInsert() {
        return this.f6596c.executeInsert();
    }

    @Override // p146o0.InterfaceC1906j
    public final int executeUpdateDelete() {
        return this.f6596c.executeUpdateDelete();
    }

    @Override // p146o0.InterfaceC1906j
    public final long simpleQueryForLong() {
        return this.f6596c.simpleQueryForLong();
    }

    @Override // p146o0.InterfaceC1906j
    public final String simpleQueryForString() {
        return this.f6596c.simpleQueryForString();
    }
}
