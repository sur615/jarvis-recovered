package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1906j;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForString$1 */
/* loaded from: classes.dex */
public final class C1090xa8feac86 extends AbstractC1548j implements InterfaceC1528l {
    public static final C1090xa8feac86 INSTANCE = new C1090xa8feac86();

    public C1090xa8feac86() {
        super(1);
    }

    @Override // p133k2.InterfaceC1528l
    public final String invoke(InterfaceC1906j interfaceC1906j) {
        AbstractC1547i.m3505e("obj", interfaceC1906j);
        return interfaceC1906j.simpleQueryForString();
    }
}
