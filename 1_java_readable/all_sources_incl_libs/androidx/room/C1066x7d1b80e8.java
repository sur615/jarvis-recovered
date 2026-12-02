package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDatabaseIntegrityOk$1 */
/* loaded from: classes.dex */
public final class C1066x7d1b80e8 extends AbstractC1548j implements InterfaceC1528l {
    public static final C1066x7d1b80e8 INSTANCE = new C1066x7d1b80e8();

    public C1066x7d1b80e8() {
        super(1);
    }

    @Override // p133k2.InterfaceC1528l
    public final Boolean invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("obj", interfaceC1898b);
        return Boolean.valueOf(interfaceC1898b.isDatabaseIntegrityOk());
    }
}
