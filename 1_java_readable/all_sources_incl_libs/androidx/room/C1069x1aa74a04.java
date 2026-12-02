package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isWriteAheadLoggingEnabled$1 */
/* loaded from: classes.dex */
public final class C1069x1aa74a04 extends AbstractC1548j implements InterfaceC1528l {
    public static final C1069x1aa74a04 INSTANCE = new C1069x1aa74a04();

    public C1069x1aa74a04() {
        super(1);
    }

    @Override // p133k2.InterfaceC1528l
    public final Boolean invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        return Boolean.valueOf(interfaceC1898b.isWriteAheadLoggingEnabled());
    }
}
