package androidx.room;

import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1517a;
import p146o0.InterfaceC1906j;

/* loaded from: classes.dex */
public final class SharedSQLiteStatement$stmt$2 extends AbstractC1548j implements InterfaceC1517a {
    final /* synthetic */ SharedSQLiteStatement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedSQLiteStatement$stmt$2(SharedSQLiteStatement sharedSQLiteStatement) {
        super(0);
        this.this$0 = sharedSQLiteStatement;
    }

    @Override // p133k2.InterfaceC1517a
    public final InterfaceC1906j invoke() {
        InterfaceC1906j createNewStatement;
        createNewStatement = this.this$0.createNewStatement();
        return createNewStatement;
    }
}
