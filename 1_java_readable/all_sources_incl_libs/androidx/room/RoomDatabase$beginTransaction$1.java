package androidx.room;

import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* loaded from: classes.dex */
public final class RoomDatabase$beginTransaction$1 extends AbstractC1548j implements InterfaceC1528l {
    final /* synthetic */ RoomDatabase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomDatabase$beginTransaction$1(RoomDatabase roomDatabase) {
        super(1);
        this.this$0 = roomDatabase;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("it", interfaceC1898b);
        this.this$0.internalBeginTransaction();
        return null;
    }
}
