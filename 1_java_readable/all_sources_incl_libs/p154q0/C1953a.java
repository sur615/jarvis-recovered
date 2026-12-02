package p154q0;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: q0.a */
/* loaded from: classes.dex */
public final class C1953a {

    /* renamed from: e */
    public static final HashMap f6622e = new HashMap();

    /* renamed from: a */
    public final boolean f6623a;

    /* renamed from: b */
    public final File f6624b;

    /* renamed from: c */
    public final Lock f6625c;

    /* renamed from: d */
    public FileChannel f6626d;

    public C1953a(String str, File file, boolean z2) {
        Lock lock;
        this.f6623a = z2;
        this.f6624b = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap hashMap = f6622e;
        synchronized (hashMap) {
            try {
                Object obj = hashMap.get(str);
                if (obj == null) {
                    obj = new ReentrantLock();
                    hashMap.put(str, obj);
                }
                lock = (Lock) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6625c = lock;
    }

    /* renamed from: a */
    public final void m4196a(boolean z2) {
        this.f6625c.lock();
        if (z2) {
            File file = this.f6624b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f6626d = channel;
            } catch (IOException e) {
                this.f6626d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e);
            }
        }
    }

    /* renamed from: b */
    public final void m4197b() {
        try {
            FileChannel fileChannel = this.f6626d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f6625c.unlock();
    }
}
