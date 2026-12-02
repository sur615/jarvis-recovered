package p012D;

import android.app.AppOpsManager;
import android.content.Context;

/* renamed from: D.h */
/* loaded from: classes.dex */
public abstract class AbstractC0147h {
    /* renamed from: a */
    public static int m317a(AppOpsManager appOpsManager, String str, int i, String str2) {
        if (appOpsManager == null) {
            return 1;
        }
        return appOpsManager.checkOpNoThrow(str, i, str2);
    }

    /* renamed from: b */
    public static String m318b(Context context) {
        return context.getOpPackageName();
    }

    /* renamed from: c */
    public static AppOpsManager m319c(Context context) {
        return (AppOpsManager) context.getSystemService(AppOpsManager.class);
    }
}
