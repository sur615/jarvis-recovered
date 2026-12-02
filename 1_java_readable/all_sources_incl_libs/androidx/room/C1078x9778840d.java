package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaxSqlCacheSize$1 */
/* loaded from: classes.dex */
public final class C1078x9778840d extends AbstractC1548j implements InterfaceC1528l {
    final /* synthetic */ int $cacheSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1078x9778840d(int i) {
        super(1);
        this.$cacheSize = i;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        interfaceC1898b.setMaxSqlCacheSize(this.$cacheSize);
        return null;
    }
}
