package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1906j;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeUpdateDelete$1 */
/* loaded from: classes.dex */
public final class C1088x7fb2e741 extends AbstractC1548j implements InterfaceC1528l {
    public static final C1088x7fb2e741 INSTANCE = new C1088x7fb2e741();

    public C1088x7fb2e741() {
        super(1);
    }

    @Override // p133k2.InterfaceC1528l
    public final Integer invoke(InterfaceC1906j interfaceC1906j) {
        AbstractC1547i.m3505e("obj", interfaceC1906j);
        return Integer.valueOf(interfaceC1906j.executeUpdateDelete());
    }
}
