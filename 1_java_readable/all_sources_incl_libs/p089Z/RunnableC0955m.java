package p089Z;

import android.os.Trace;
import p041L.AbstractC0427j;

/* renamed from: Z.m */
/* loaded from: classes.dex */
public final class RunnableC0955m implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i = AbstractC0427j.f1498a;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (C0952j.f3141k != null) {
                C0952j.m1965a().m1967c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            int i3 = AbstractC0427j.f1498a;
            Trace.endSection();
            throw th;
        }
    }
}
