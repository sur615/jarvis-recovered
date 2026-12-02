package p016E;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.File;

/* renamed from: E.a */
/* loaded from: classes.dex */
public abstract class AbstractC0171a {
    /* renamed from: a */
    public static File m390a(Context context) {
        return context.getCodeCacheDir();
    }

    /* renamed from: b */
    public static Drawable m391b(Context context, int i) {
        return context.getDrawable(i);
    }

    /* renamed from: c */
    public static File m392c(Context context) {
        return context.getNoBackupFilesDir();
    }
}
