package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import com.sun.jna.Callback;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: androidx.lifecycle.H */
/* loaded from: classes.dex */
public abstract class AbstractC1007H {
    /* renamed from: a */
    public static final void m2200a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        AbstractC1547i.m3505e("activity", activity);
        AbstractC1547i.m3505e(Callback.METHOD_NAME, activityLifecycleCallbacks);
        activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }
}
