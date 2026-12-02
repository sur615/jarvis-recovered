package androidx.room;

import android.content.Context;
import android.util.Log;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.FileUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p146o0.AbstractC1900d;
import p146o0.InterfaceC1898b;
import p146o0.InterfaceC1903g;
import p150p0.C1929i;
import p154q0.C1953a;

/* loaded from: classes.dex */
public final class SQLiteCopyOpenHelper implements InterfaceC1903g, DelegatingOpenHelper {
    private final Context context;
    private final String copyFromAssetPath;
    private final File copyFromFile;
    private final Callable<InputStream> copyFromInputStream;
    private DatabaseConfiguration databaseConfiguration;
    private final int databaseVersion;
    private final InterfaceC1903g delegate;
    private boolean verified;

    public SQLiteCopyOpenHelper(Context context, String str, File file, Callable<InputStream> callable, int i, InterfaceC1903g interfaceC1903g) {
        AbstractC1547i.m3505e("context", context);
        AbstractC1547i.m3505e("delegate", interfaceC1903g);
        this.context = context;
        this.copyFromAssetPath = str;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.databaseVersion = i;
        this.delegate = interfaceC1903g;
    }

    private final void copyDatabaseFile(File file, boolean z2) {
        ReadableByteChannel newChannel;
        if (this.copyFromAssetPath != null) {
            newChannel = Channels.newChannel(this.context.getAssets().open(this.copyFromAssetPath));
            AbstractC1547i.m3504d("newChannel(context.assets.open(copyFromAssetPath))", newChannel);
        } else if (this.copyFromFile != null) {
            newChannel = new FileInputStream(this.copyFromFile).getChannel();
            AbstractC1547i.m3504d("FileInputStream(copyFromFile).channel", newChannel);
        } else {
            Callable<InputStream> callable = this.copyFromInputStream;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                newChannel = Channels.newChannel(callable.call());
                AbstractC1547i.m3504d("newChannel(inputStream)", newChannel);
            } catch (Exception e) {
                throw new IOException("inputStreamCallable exception on call", e);
            }
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.context.getCacheDir());
        createTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(createTempFile).getChannel();
        AbstractC1547i.m3504d("output", channel);
        FileUtil.copy(newChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        dispatchOnOpenPrepackagedDatabase(createTempFile, z2);
        if (createTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final InterfaceC1903g createFrameworkOpenHelper(File file) {
        try {
            final int readVersion = DBUtil.readVersion(file);
            Context context = this.context;
            AbstractC1547i.m3505e("context", context);
            String absolutePath = file.getAbsolutePath();
            final int i = readVersion >= 1 ? readVersion : 1;
            return new C1929i(context, absolutePath, new AbstractC1900d(i) { // from class: androidx.room.SQLiteCopyOpenHelper$createFrameworkOpenHelper$configuration$1
                @Override // p146o0.AbstractC1900d
                public void onCreate(InterfaceC1898b interfaceC1898b) {
                    AbstractC1547i.m3505e("db", interfaceC1898b);
                }

                @Override // p146o0.AbstractC1900d
                public void onOpen(InterfaceC1898b interfaceC1898b) {
                    AbstractC1547i.m3505e("db", interfaceC1898b);
                    int i3 = readVersion;
                    if (i3 < 1) {
                        interfaceC1898b.setVersion(i3);
                    }
                }

                @Override // p146o0.AbstractC1900d
                public void onUpgrade(InterfaceC1898b interfaceC1898b, int i3, int i4) {
                    AbstractC1547i.m3505e("db", interfaceC1898b);
                }
            });
        } catch (IOException e) {
            throw new RuntimeException("Malformed database file, unable to read version.", e);
        }
    }

    private final void dispatchOnOpenPrepackagedDatabase(File file, boolean z2) {
        DatabaseConfiguration databaseConfiguration = this.databaseConfiguration;
        if (databaseConfiguration == null) {
            AbstractC1547i.m3508h("databaseConfiguration");
            throw null;
        }
        if (databaseConfiguration.prepackagedDatabaseCallback == null) {
            return;
        }
        InterfaceC1903g createFrameworkOpenHelper = createFrameworkOpenHelper(file);
        try {
            InterfaceC1898b writableDatabase = z2 ? createFrameworkOpenHelper.getWritableDatabase() : createFrameworkOpenHelper.getReadableDatabase();
            DatabaseConfiguration databaseConfiguration2 = this.databaseConfiguration;
            if (databaseConfiguration2 == null) {
                AbstractC1547i.m3508h("databaseConfiguration");
                throw null;
            }
            RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback = databaseConfiguration2.prepackagedDatabaseCallback;
            AbstractC1547i.m3502b(prepackagedDatabaseCallback);
            prepackagedDatabaseCallback.onOpenPrepackagedDatabase(writableDatabase);
            AbstractC0730a.m1584l(createFrameworkOpenHelper, null);
        } finally {
        }
    }

    private final void verifyDatabaseFile(boolean z2) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.context.getDatabasePath(databaseName);
        DatabaseConfiguration databaseConfiguration = this.databaseConfiguration;
        if (databaseConfiguration == null) {
            AbstractC1547i.m3508h("databaseConfiguration");
            throw null;
        }
        boolean z3 = databaseConfiguration.multiInstanceInvalidation;
        C1953a c1953a = new C1953a(databaseName, this.context.getFilesDir(), z3);
        try {
            c1953a.m4196a(z3);
            if (!databasePath.exists()) {
                try {
                    copyDatabaseFile(databasePath, z2);
                    c1953a.m4197b();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            }
            try {
                int readVersion = DBUtil.readVersion(databasePath);
                int i = this.databaseVersion;
                if (readVersion == i) {
                    c1953a.m4197b();
                    return;
                }
                DatabaseConfiguration databaseConfiguration2 = this.databaseConfiguration;
                if (databaseConfiguration2 == null) {
                    AbstractC1547i.m3508h("databaseConfiguration");
                    throw null;
                }
                if (databaseConfiguration2.isMigrationRequired(readVersion, i)) {
                    c1953a.m4197b();
                    return;
                }
                if (this.context.deleteDatabase(databaseName)) {
                    try {
                        copyDatabaseFile(databasePath, z2);
                    } catch (IOException e3) {
                        Log.w(Room.LOG_TAG, "Unable to copy database file.", e3);
                    }
                } else {
                    Log.w(Room.LOG_TAG, "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                c1953a.m4197b();
                return;
            } catch (IOException e4) {
                Log.w(Room.LOG_TAG, "Unable to read database version.", e4);
                c1953a.m4197b();
                return;
            }
        } catch (Throwable th) {
            c1953a.m4197b();
            throw th;
        }
        c1953a.m4197b();
        throw th;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        getDelegate().close();
        this.verified = false;
    }

    @Override // p146o0.InterfaceC1903g
    public String getDatabaseName() {
        return getDelegate().getDatabaseName();
    }

    @Override // androidx.room.DelegatingOpenHelper
    public InterfaceC1903g getDelegate() {
        return this.delegate;
    }

    @Override // p146o0.InterfaceC1903g
    public InterfaceC1898b getReadableDatabase() {
        if (!this.verified) {
            verifyDatabaseFile(false);
            this.verified = true;
        }
        return getDelegate().getReadableDatabase();
    }

    @Override // p146o0.InterfaceC1903g
    public InterfaceC1898b getWritableDatabase() {
        if (!this.verified) {
            verifyDatabaseFile(true);
            this.verified = true;
        }
        return getDelegate().getWritableDatabase();
    }

    public final void setDatabaseConfiguration(DatabaseConfiguration databaseConfiguration) {
        AbstractC1547i.m3505e("databaseConfiguration", databaseConfiguration);
        this.databaseConfiguration = databaseConfiguration;
    }

    @Override // p146o0.InterfaceC1903g
    public void setWriteAheadLoggingEnabled(boolean z2) {
        getDelegate().setWriteAheadLoggingEnabled(z2);
    }
}
