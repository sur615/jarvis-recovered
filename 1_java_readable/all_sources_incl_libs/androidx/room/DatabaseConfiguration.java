package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.room.RoomDatabase;
import androidx.room.migration.AutoMigrationSpec;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC1547i;
import p088Y1.C0938r;
import p146o0.InterfaceC1902f;

/* loaded from: classes.dex */
public class DatabaseConfiguration {
    public final boolean allowDestructiveMigrationOnDowngrade;
    public final boolean allowMainThreadQueries;
    public final List<AutoMigrationSpec> autoMigrationSpecs;
    public final List<RoomDatabase.Callback> callbacks;
    public final Context context;
    public final String copyFromAssetPath;
    public final File copyFromFile;
    public final Callable<InputStream> copyFromInputStream;
    public final RoomDatabase.JournalMode journalMode;
    public final RoomDatabase.MigrationContainer migrationContainer;
    private final Set<Integer> migrationNotRequiredFrom;
    public final boolean multiInstanceInvalidation;
    public final Intent multiInstanceInvalidationServiceIntent;
    public final String name;
    public final RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback;
    public final Executor queryExecutor;
    public final boolean requireMigration;
    public final InterfaceC1902f sqliteOpenHelperFactory;
    public final Executor transactionExecutor;
    public final List<Object> typeConverters;

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"LambdaLast"})
    public DatabaseConfiguration(Context context, String str, InterfaceC1902f interfaceC1902f, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z2, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, Intent intent, boolean z3, boolean z4, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, List<? extends Object> list2, List<? extends AutoMigrationSpec> list3) {
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("sqliteOpenHelperFactory", interfaceC1902f);
        AbstractC1547i.m3505e("migrationContainer", migrationContainer);
        AbstractC1547i.m3505e("journalMode", journalMode);
        AbstractC1547i.m3505e("queryExecutor", executor);
        AbstractC1547i.m3505e("transactionExecutor", executor2);
        AbstractC1547i.m3505e("typeConverters", list2);
        AbstractC1547i.m3505e("autoMigrationSpecs", list3);
        this.context = context;
        this.name = str;
        this.sqliteOpenHelperFactory = interfaceC1902f;
        this.migrationContainer = migrationContainer;
        this.callbacks = list;
        this.allowMainThreadQueries = z2;
        this.journalMode = journalMode;
        this.queryExecutor = executor;
        this.transactionExecutor = executor2;
        this.multiInstanceInvalidationServiceIntent = intent;
        this.requireMigration = z3;
        this.allowDestructiveMigrationOnDowngrade = z4;
        this.migrationNotRequiredFrom = set;
        this.copyFromAssetPath = str2;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.prepackagedDatabaseCallback = prepackagedDatabaseCallback;
        this.typeConverters = list2;
        this.autoMigrationSpecs = list3;
        this.multiInstanceInvalidation = intent != null;
    }

    public boolean isMigrationRequired(int i, int i3) {
        if ((i > i3 && this.allowDestructiveMigrationOnDowngrade) || !this.requireMigration) {
            return false;
        }
        Set<Integer> set = this.migrationNotRequiredFrom;
        return set == null || !set.contains(Integer.valueOf(i));
    }

    public boolean isMigrationRequiredFrom(int i) {
        return isMigrationRequired(i, i + 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DatabaseConfiguration(Context context, String str, InterfaceC1902f interfaceC1902f, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z2, RoomDatabase.JournalMode journalMode, Executor executor, boolean z3, Set<Integer> set) {
        this(context, str, interfaceC1902f, migrationContainer, list, z2, journalMode, executor, executor, (Intent) null, z3, false, set, (String) null, (File) null, (Callable<InputStream>) null, (RoomDatabase.PrepackagedDatabaseCallback) null, (List<? extends Object>) r18, (List<? extends AutoMigrationSpec>) r18);
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("sqliteOpenHelperFactory", interfaceC1902f);
        AbstractC1547i.m3505e("migrationContainer", migrationContainer);
        AbstractC1547i.m3505e("journalMode", journalMode);
        AbstractC1547i.m3505e("queryExecutor", executor);
        C0938r c0938r = C0938r.f3124b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DatabaseConfiguration(Context context, String str, InterfaceC1902f interfaceC1902f, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z2, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z3, boolean z4, boolean z5, Set<Integer> set) {
        this(context, str, interfaceC1902f, migrationContainer, list, z2, journalMode, executor, executor2, r10, z4, z5, set, (String) null, (File) null, (Callable<InputStream>) null, (RoomDatabase.PrepackagedDatabaseCallback) null, r19, r19);
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("sqliteOpenHelperFactory", interfaceC1902f);
        AbstractC1547i.m3505e("migrationContainer", migrationContainer);
        AbstractC1547i.m3505e("journalMode", journalMode);
        AbstractC1547i.m3505e("queryExecutor", executor);
        AbstractC1547i.m3505e("transactionExecutor", executor2);
        Intent intent = z3 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        C0938r c0938r = C0938r.f3124b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DatabaseConfiguration(Context context, String str, InterfaceC1902f interfaceC1902f, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z2, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z3, boolean z4, boolean z5, Set<Integer> set, String str2, File file) {
        this(context, str, interfaceC1902f, migrationContainer, list, z2, journalMode, executor, executor2, r10, z4, z5, set, str2, file, (Callable<InputStream>) null, (RoomDatabase.PrepackagedDatabaseCallback) null, r19, r19);
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("sqliteOpenHelperFactory", interfaceC1902f);
        AbstractC1547i.m3505e("migrationContainer", migrationContainer);
        AbstractC1547i.m3505e("journalMode", journalMode);
        AbstractC1547i.m3505e("queryExecutor", executor);
        AbstractC1547i.m3505e("transactionExecutor", executor2);
        Intent intent = z3 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        C0938r c0938r = C0938r.f3124b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DatabaseConfiguration(Context context, String str, InterfaceC1902f interfaceC1902f, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z2, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z3, boolean z4, boolean z5, Set<Integer> set, String str2, File file, Callable<InputStream> callable) {
        this(context, str, interfaceC1902f, migrationContainer, list, z2, journalMode, executor, executor2, r10, z4, z5, set, str2, file, callable, (RoomDatabase.PrepackagedDatabaseCallback) null, r19, r19);
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("sqliteOpenHelperFactory", interfaceC1902f);
        AbstractC1547i.m3505e("migrationContainer", migrationContainer);
        AbstractC1547i.m3505e("journalMode", journalMode);
        AbstractC1547i.m3505e("queryExecutor", executor);
        AbstractC1547i.m3505e("transactionExecutor", executor2);
        Intent intent = z3 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        C0938r c0938r = C0938r.f3124b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @SuppressLint({"LambdaLast"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DatabaseConfiguration(Context context, String str, InterfaceC1902f interfaceC1902f, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z2, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z3, boolean z4, boolean z5, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback) {
        this(context, str, interfaceC1902f, migrationContainer, list, z2, journalMode, executor, executor2, r10, z4, z5, set, str2, file, callable, prepackagedDatabaseCallback, r19, r19);
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("sqliteOpenHelperFactory", interfaceC1902f);
        AbstractC1547i.m3505e("migrationContainer", migrationContainer);
        AbstractC1547i.m3505e("journalMode", journalMode);
        AbstractC1547i.m3505e("queryExecutor", executor);
        AbstractC1547i.m3505e("transactionExecutor", executor2);
        Intent intent = z3 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        C0938r c0938r = C0938r.f3124b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"LambdaLast"})
    public DatabaseConfiguration(Context context, String str, InterfaceC1902f interfaceC1902f, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z2, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z3, boolean z4, boolean z5, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, List<? extends Object> list2) {
        this(context, str, interfaceC1902f, migrationContainer, list, z2, journalMode, executor, executor2, z3 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z4, z5, set, str2, file, callable, prepackagedDatabaseCallback, list2, C0938r.f3124b);
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("sqliteOpenHelperFactory", interfaceC1902f);
        AbstractC1547i.m3505e("migrationContainer", migrationContainer);
        AbstractC1547i.m3505e("journalMode", journalMode);
        AbstractC1547i.m3505e("queryExecutor", executor);
        AbstractC1547i.m3505e("transactionExecutor", executor2);
        AbstractC1547i.m3505e("typeConverters", list2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"LambdaLast"})
    public DatabaseConfiguration(Context context, String str, InterfaceC1902f interfaceC1902f, RoomDatabase.MigrationContainer migrationContainer, List<? extends RoomDatabase.Callback> list, boolean z2, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z3, boolean z4, boolean z5, Set<Integer> set, String str2, File file, Callable<InputStream> callable, RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, List<? extends Object> list2, List<? extends AutoMigrationSpec> list3) {
        this(context, str, interfaceC1902f, migrationContainer, list, z2, journalMode, executor, executor2, z3 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z4, z5, set, str2, file, callable, (RoomDatabase.PrepackagedDatabaseCallback) null, list2, list3);
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("sqliteOpenHelperFactory", interfaceC1902f);
        AbstractC1547i.m3505e("migrationContainer", migrationContainer);
        AbstractC1547i.m3505e("journalMode", journalMode);
        AbstractC1547i.m3505e("queryExecutor", executor);
        AbstractC1547i.m3505e("transactionExecutor", executor2);
        AbstractC1547i.m3505e("typeConverters", list2);
        AbstractC1547i.m3505e("autoMigrationSpecs", list3);
    }
}
