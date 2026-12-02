package androidx.room.migration;

import p133k2.InterfaceC1528l;
import p146o0.InterfaceC1898b;

/* loaded from: classes.dex */
final class MigrationImpl extends Migration {
    private final InterfaceC1528l migrateCallback;

    public MigrationImpl(int i, int i3, InterfaceC1528l interfaceC1528l) {
        super(i, i3);
        this.migrateCallback = interfaceC1528l;
    }

    public final InterfaceC1528l getMigrateCallback() {
        return this.migrateCallback;
    }

    @Override // androidx.room.migration.Migration
    public void migrate(InterfaceC1898b interfaceC1898b) {
        this.migrateCallback.invoke(interfaceC1898b);
    }
}
