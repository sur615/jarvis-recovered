package androidx.room;

import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AbstractC1547i;
import p146o0.C1901e;
import p146o0.InterfaceC1902f;
import p146o0.InterfaceC1903g;

/* loaded from: classes.dex */
public final class SQLiteCopyOpenHelperFactory implements InterfaceC1902f {
    private final String mCopyFromAssetPath;
    private final File mCopyFromFile;
    private final Callable<InputStream> mCopyFromInputStream;
    private final InterfaceC1902f mDelegate;

    public SQLiteCopyOpenHelperFactory(String str, File file, Callable<InputStream> callable, InterfaceC1902f interfaceC1902f) {
        AbstractC1547i.m3505e("mDelegate", interfaceC1902f);
        this.mCopyFromAssetPath = str;
        this.mCopyFromFile = file;
        this.mCopyFromInputStream = callable;
        this.mDelegate = interfaceC1902f;
    }

    @Override // p146o0.InterfaceC1902f
    public InterfaceC1903g create(C1901e c1901e) {
        AbstractC1547i.m3505e("configuration", c1901e);
        return new SQLiteCopyOpenHelper(c1901e.f6528a, this.mCopyFromAssetPath, this.mCopyFromFile, this.mCopyFromInputStream, c1901e.f6530c.version, this.mDelegate.create(c1901e));
    }
}
