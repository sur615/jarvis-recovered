package p127j0;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

/* renamed from: j0.k */
/* loaded from: classes.dex */
public final class C1508k {

    /* renamed from: a */
    public final int f5508a;

    /* renamed from: b */
    public final int f5509b;

    /* renamed from: c */
    public final long f5510c;

    /* renamed from: d */
    public final long f5511d;

    public C1508k(int i, int i3, long j, long j3) {
        this.f5508a = i;
        this.f5509b = i3;
        this.f5510c = j;
        this.f5511d = j3;
    }

    /* renamed from: a */
    public static C1508k m3495a(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            C1508k c1508k = new C1508k(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return c1508k;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: b */
    public final void m3496b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f5508a);
            dataOutputStream.writeInt(this.f5509b);
            dataOutputStream.writeLong(this.f5510c);
            dataOutputStream.writeLong(this.f5511d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1508k)) {
            return false;
        }
        C1508k c1508k = (C1508k) obj;
        return this.f5509b == c1508k.f5509b && this.f5510c == c1508k.f5510c && this.f5508a == c1508k.f5508a && this.f5511d == c1508k.f5511d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f5509b), Long.valueOf(this.f5510c), Integer.valueOf(this.f5508a), Long.valueOf(this.f5511d));
    }
}
