package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$needUpgrade$1 */
/* loaded from: classes.dex */
public final class C1071xfb73a9ca extends AbstractC1548j implements InterfaceC1528l {
    final /* synthetic */ int $newVersion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1071xfb73a9ca(int i) {
        super(1);
        this.$newVersion = i;
    }

    @Override // p133k2.InterfaceC1528l
    public final Boolean invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        return Boolean.valueOf(interfaceC1898b.needUpgrade(this.$newVersion));
    }
}
