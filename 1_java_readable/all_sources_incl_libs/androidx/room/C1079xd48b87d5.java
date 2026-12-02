package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaximumSize$1 */
/* loaded from: classes.dex */
public final class C1079xd48b87d5 extends AbstractC1548j implements InterfaceC1528l {
    final /* synthetic */ long $numBytes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1079xd48b87d5(long j) {
        super(1);
        this.$numBytes = j;
    }

    @Override // p133k2.InterfaceC1528l
    public final Long invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        return Long.valueOf(interfaceC1898b.setMaximumSize(this.$numBytes));
    }
}
