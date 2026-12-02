package androidx.room;

import kotlin.jvm.internal.AbstractC1546h;
import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$inTransaction$1 */
/* loaded from: classes.dex */
public /* synthetic */ class C1064x5693171d extends AbstractC1546h implements InterfaceC1528l {
    public static final C1064x5693171d INSTANCE = new C1064x5693171d();

    public C1064x5693171d() {
        super(1, InterfaceC1898b.class, "inTransaction", "inTransaction()Z", 0);
    }

    @Override // p133k2.InterfaceC1528l
    public final Boolean invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("p0", interfaceC1898b);
        return Boolean.valueOf(interfaceC1898b.inTransaction());
    }
}
