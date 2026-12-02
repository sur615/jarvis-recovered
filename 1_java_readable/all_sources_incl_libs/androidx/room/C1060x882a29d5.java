package androidx.room;

import android.util.Pair;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$attachedDbs$1 */
/* loaded from: classes.dex */
public final class C1060x882a29d5 extends AbstractC1548j implements InterfaceC1528l {
    public static final C1060x882a29d5 INSTANCE = new C1060x882a29d5();

    public C1060x882a29d5() {
        super(1);
    }

    @Override // p133k2.InterfaceC1528l
    public final List<Pair<String, String>> invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("obj", interfaceC1898b);
        return interfaceC1898b.getAttachedDbs();
    }
}
