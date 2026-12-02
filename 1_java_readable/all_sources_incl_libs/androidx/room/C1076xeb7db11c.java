package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setForeignKeyConstraintsEnabled$1 */
/* loaded from: classes.dex */
public final class C1076xeb7db11c extends AbstractC1548j implements InterfaceC1528l {
    final /* synthetic */ boolean $enabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1076xeb7db11c(boolean z2) {
        super(1);
        this.$enabled = z2;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        interfaceC1898b.setForeignKeyConstraintsEnabled(this.$enabled);
        return null;
    }
}
