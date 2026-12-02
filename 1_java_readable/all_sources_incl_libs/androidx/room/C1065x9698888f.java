package androidx.room;

import android.content.ContentValues;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$insert$1 */
/* loaded from: classes.dex */
public final class C1065x9698888f extends AbstractC1548j implements InterfaceC1528l {
    final /* synthetic */ int $conflictAlgorithm;
    final /* synthetic */ String $table;
    final /* synthetic */ ContentValues $values;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1065x9698888f(String str, int i, ContentValues contentValues) {
        super(1);
        this.$table = str;
        this.$conflictAlgorithm = i;
        this.$values = contentValues;
    }

    @Override // p133k2.InterfaceC1528l
    public final Long invoke(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        return Long.valueOf(interfaceC1898b.insert(this.$table, this.$conflictAlgorithm, this.$values));
    }
}
