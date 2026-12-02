package p012D;

import android.app.Activity;
import android.app.SharedElementCallback;

/* renamed from: D.b */
/* loaded from: classes.dex */
public abstract class AbstractC0141b {
    /* renamed from: a */
    public static void m304a(Object obj) {
        ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
    }

    /* renamed from: b */
    public static void m305b(Activity activity, String[] strArr, int i) {
        activity.requestPermissions(strArr, i);
    }

    /* renamed from: c */
    public static boolean m306c(Activity activity, String str) {
        return activity.shouldShowRequestPermissionRationale(str);
    }
}
