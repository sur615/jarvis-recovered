package androidx.room;

import android.database.Cursor;
import androidx.room.migration.Migration;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1543e;
import kotlin.jvm.internal.AbstractC1547i;
import p019E2.C0197c;
import p070S2.AbstractC0730a;
import p146o0.AbstractC1900d;
import p146o0.InterfaceC1898b;

/* loaded from: classes.dex */
public class RoomOpenHelper extends AbstractC1900d {
    public static final Companion Companion = new Companion(null);
    private DatabaseConfiguration configuration;
    private final Delegate delegate;
    private final String identityHash;
    private final String legacyHash;

    public static final class Companion {
        public /* synthetic */ Companion(AbstractC1543e abstractC1543e) {
            this();
        }

        public final boolean hasEmptySchema$room_runtime_release(InterfaceC1898b interfaceC1898b) {
            AbstractC1547i.m3505e("db", interfaceC1898b);
            Cursor query = interfaceC1898b.query("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z2 = false;
                if (query.moveToFirst()) {
                    if (query.getInt(0) == 0) {
                        z2 = true;
                    }
                }
                AbstractC0730a.m1584l(query, null);
                return z2;
            } finally {
            }
        }

        public final boolean hasRoomMasterTable$room_runtime_release(InterfaceC1898b interfaceC1898b) {
            AbstractC1547i.m3505e("db", interfaceC1898b);
            Cursor query = interfaceC1898b.query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z2 = false;
                if (query.moveToFirst()) {
                    if (query.getInt(0) != 0) {
                        z2 = true;
                    }
                }
                AbstractC0730a.m1584l(query, null);
                return z2;
            } finally {
            }
        }

        private Companion() {
        }
    }

    public static abstract class Delegate {
        public final int version;

        public Delegate(int i) {
            this.version = i;
        }

        public abstract void createAllTables(InterfaceC1898b interfaceC1898b);

        public abstract void dropAllTables(InterfaceC1898b interfaceC1898b);

        public abstract void onCreate(InterfaceC1898b interfaceC1898b);

        public abstract void onOpen(InterfaceC1898b interfaceC1898b);

        public void onPostMigrate(InterfaceC1898b interfaceC1898b) {
            AbstractC1547i.m3505e("db", interfaceC1898b);
        }

        public void onPreMigrate(InterfaceC1898b interfaceC1898b) {
            AbstractC1547i.m3505e("db", interfaceC1898b);
        }

        public ValidationResult onValidateSchema(InterfaceC1898b interfaceC1898b) {
            AbstractC1547i.m3505e("db", interfaceC1898b);
            validateMigration(interfaceC1898b);
            return new ValidationResult(true, null);
        }

        public void validateMigration(InterfaceC1898b interfaceC1898b) {
            AbstractC1547i.m3505e("db", interfaceC1898b);
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    public static class ValidationResult {
        public final String expectedFoundMsg;
        public final boolean isValid;

        public ValidationResult(boolean z2, String str) {
            this.isValid = z2;
            this.expectedFoundMsg = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomOpenHelper(DatabaseConfiguration databaseConfiguration, Delegate delegate, String str, String str2) {
        super(delegate.version);
        AbstractC1547i.m3505e("configuration", databaseConfiguration);
        AbstractC1547i.m3505e("delegate", delegate);
        AbstractC1547i.m3505e("identityHash", str);
        AbstractC1547i.m3505e("legacyHash", str2);
        this.configuration = databaseConfiguration;
        this.delegate = delegate;
        this.identityHash = str;
        this.legacyHash = str2;
    }

    private final void checkIdentity(InterfaceC1898b interfaceC1898b) {
        if (!Companion.hasRoomMasterTable$room_runtime_release(interfaceC1898b)) {
            ValidationResult onValidateSchema = this.delegate.onValidateSchema(interfaceC1898b);
            if (onValidateSchema.isValid) {
                this.delegate.onPostMigrate(interfaceC1898b);
                updateIdentity(interfaceC1898b);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + onValidateSchema.expectedFoundMsg);
            }
        }
        Cursor query = interfaceC1898b.query(new C0197c(RoomMasterTable.READ_QUERY));
        try {
            String string = query.moveToFirst() ? query.getString(0) : null;
            AbstractC0730a.m1584l(query, null);
            if (AbstractC1547i.m3501a(this.identityHash, string) || AbstractC1547i.m3501a(this.legacyHash, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.identityHash + ", found: " + string);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0730a.m1584l(query, th);
                throw th2;
            }
        }
    }

    private final void createMasterTableIfNotExists(InterfaceC1898b interfaceC1898b) {
        interfaceC1898b.execSQL(RoomMasterTable.CREATE_QUERY);
    }

    private final void updateIdentity(InterfaceC1898b interfaceC1898b) {
        createMasterTableIfNotExists(interfaceC1898b);
        interfaceC1898b.execSQL(RoomMasterTable.createInsertQuery(this.identityHash));
    }

    @Override // p146o0.AbstractC1900d
    public void onConfigure(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        super.onConfigure(interfaceC1898b);
    }

    @Override // p146o0.AbstractC1900d
    public void onCreate(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        boolean hasEmptySchema$room_runtime_release = Companion.hasEmptySchema$room_runtime_release(interfaceC1898b);
        this.delegate.createAllTables(interfaceC1898b);
        if (!hasEmptySchema$room_runtime_release) {
            ValidationResult onValidateSchema = this.delegate.onValidateSchema(interfaceC1898b);
            if (!onValidateSchema.isValid) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + onValidateSchema.expectedFoundMsg);
            }
        }
        updateIdentity(interfaceC1898b);
        this.delegate.onCreate(interfaceC1898b);
    }

    @Override // p146o0.AbstractC1900d
    public void onDowngrade(InterfaceC1898b interfaceC1898b, int i, int i3) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        onUpgrade(interfaceC1898b, i, i3);
    }

    @Override // p146o0.AbstractC1900d
    public void onOpen(InterfaceC1898b interfaceC1898b) {
        AbstractC1547i.m3505e("db", interfaceC1898b);
        checkIdentity(interfaceC1898b);
        this.delegate.onOpen(interfaceC1898b);
        this.configuration = null;
    }

    @Override // p146o0.AbstractC1900d
    public void onUpgrade(InterfaceC1898b interfaceC1898b, int i, int i3) {
        List<Migration> findMigrationPath;
        AbstractC1547i.m3505e("db", interfaceC1898b);
        DatabaseConfiguration databaseConfiguration = this.configuration;
        if (databaseConfiguration == null || (findMigrationPath = databaseConfiguration.migrationContainer.findMigrationPath(i, i3)) == null) {
            DatabaseConfiguration databaseConfiguration2 = this.configuration;
            if (databaseConfiguration2 != null && !databaseConfiguration2.isMigrationRequired(i, i3)) {
                this.delegate.dropAllTables(interfaceC1898b);
                this.delegate.createAllTables(interfaceC1898b);
                return;
            }
            throw new IllegalStateException("A migration from " + i + " to " + i3 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.delegate.onPreMigrate(interfaceC1898b);
        Iterator<T> it = findMigrationPath.iterator();
        while (it.hasNext()) {
            ((Migration) it.next()).migrate(interfaceC1898b);
        }
        ValidationResult onValidateSchema = this.delegate.onValidateSchema(interfaceC1898b);
        if (onValidateSchema.isValid) {
            this.delegate.onPostMigrate(interfaceC1898b);
            updateIdentity(interfaceC1898b);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + onValidateSchema.expectedFoundMsg);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomOpenHelper(DatabaseConfiguration databaseConfiguration, Delegate delegate, String str) {
        this(databaseConfiguration, delegate, GeminiConstants.RELEASE_API_KEY, str);
        AbstractC1547i.m3505e("configuration", databaseConfiguration);
        AbstractC1547i.m3505e("delegate", delegate);
        AbstractC1547i.m3505e("legacyHash", str);
    }
}
