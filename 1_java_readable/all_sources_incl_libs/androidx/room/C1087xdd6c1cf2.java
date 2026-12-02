package androidx.room;

import androidx.room.AutoClosingRoomOpenHelper;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1906j;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeSqliteStatementWithRefCount$1 */
/* loaded from: classes.dex */
public final class C1087xdd6c1cf2 extends AbstractC1548j implements InterfaceC1528l {
    final /* synthetic */ InterfaceC1528l $block;
    final /* synthetic */ AutoClosingRoomOpenHelper.AutoClosingSupportSqliteStatement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1087xdd6c1cf2(AutoClosingRoomOpenHelper.AutoClosingSupportSqliteStatement autoClosingSupportSqliteStatement, InterfaceC1528l interfaceC1528l) {
        super(1);
        this.this$0 = autoClosingSupportSqliteStatement;
        this.$block = interfaceC1528l;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
    @Override // p133k2.InterfaceC1528l
    public final T invoke(InterfaceC1898b interfaceC1898b) {
        String str;
        AbstractC1547i.m3505e("db", interfaceC1898b);
        str = this.this$0.sql;
        InterfaceC1906j compileStatement = interfaceC1898b.compileStatement(str);
        this.this$0.doBinds(compileStatement);
        return this.$block.invoke(compileStatement);
    }
}
