package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1906j;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1 */
/* loaded from: classes.dex */
public final class C1085xc356304d extends AbstractC1548j implements InterfaceC1528l {
    public static final C1085xc356304d INSTANCE = new C1085xc356304d();

    public C1085xc356304d() {
        super(1);
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(InterfaceC1906j interfaceC1906j) {
        AbstractC1547i.m3505e("statement", interfaceC1906j);
        interfaceC1906j.execute();
        return null;
    }
}
