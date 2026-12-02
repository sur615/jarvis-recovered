package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1906j;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForLong$1 */
/* loaded from: classes.dex */
public final class C1089x6100e31 extends AbstractC1548j implements InterfaceC1528l {
    public static final C1089x6100e31 INSTANCE = new C1089x6100e31();

    public C1089x6100e31() {
        super(1);
    }

    @Override // p133k2.InterfaceC1528l
    public final Long invoke(InterfaceC1906j interfaceC1906j) {
        AbstractC1547i.m3505e("obj", interfaceC1906j);
        return Long.valueOf(interfaceC1906j.simpleQueryForLong());
    }
}
