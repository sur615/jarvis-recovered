package p034I1;

import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;

/* renamed from: I1.e */
/* loaded from: classes.dex */
public final class C0336e extends SharedSQLiteStatement {

    /* renamed from: a */
    public final /* synthetic */ int f1166a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0336e(RoomDatabase roomDatabase, int i) {
        super(roomDatabase);
        this.f1166a = i;
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        switch (this.f1166a) {
            case 0:
                return "DELETE FROM memories WHERE id = ?";
            case 1:
                return "DELETE FROM memories WHERE rawText LIKE '%' || ? || '%' OR `key` LIKE '%' || ? || '%' OR `value` LIKE '%' || ? || '%'";
            default:
                return "DELETE FROM memories";
        }
    }
}
