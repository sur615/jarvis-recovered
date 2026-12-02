package androidx.room;

import kotlin.jvm.internal.AbstractC1546h;
import kotlin.jvm.internal.AbstractC1547i;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$2 */
/* loaded from: classes.dex */
public /* synthetic */ class C1084x2da6dfef extends AbstractC1546h implements InterfaceC1528l {
    public static final C1084x2da6dfef INSTANCE = new C1084x2da6dfef();

    public C1084x2da6dfef() {
        super(1, InterfaceC1898b.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
    }

    @Override // p133k2.InterfaceC1528l
    public final Boolean invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("p0", interfaceC1898b);
        return Boolean.valueOf(interfaceC1898b.yieldIfContendedSafely());
    }
}
