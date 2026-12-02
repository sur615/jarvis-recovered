package p106d0;

import android.util.Log;
import java.io.Writer;

/* renamed from: d0.S */
/* loaded from: classes.dex */
public final class C1346S extends Writer {

    /* renamed from: c */
    public final StringBuilder f4909c = new StringBuilder(128);

    /* renamed from: b */
    public final String f4908b = "FragmentManager";

    /* renamed from: a */
    public final void m3243a() {
        StringBuilder sb = this.f4909c;
        if (sb.length() > 0) {
            Log.d(this.f4908b, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m3243a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m3243a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            char c3 = cArr[i + i4];
            if (c3 == '\n') {
                m3243a();
            } else {
                this.f4909c.append(c3);
            }
        }
    }
}
