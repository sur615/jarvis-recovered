package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$path$1 */
/* loaded from: classes.dex */
public final class C1074x4ec8cd3b extends AbstractC1548j implements InterfaceC1528l {
    public static final C1074x4ec8cd3b INSTANCE = new C1074x4ec8cd3b();

    public C1074x4ec8cd3b() {
        super(1);
    }

    @Override // p133k2.InterfaceC1528l
    public final String invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("obj", interfaceC1898b);
        return interfaceC1898b.getPath();
    }
}
