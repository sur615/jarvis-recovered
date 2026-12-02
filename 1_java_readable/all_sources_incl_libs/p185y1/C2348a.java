package p185y1;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.jarvis.assistant.JarvisApp;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: y1.a */
/* loaded from: classes.dex */
public final class C2348a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public int f7770a;

    /* renamed from: b */
    public final /* synthetic */ JarvisApp f7771b;

    public C2348a(JarvisApp jarvisApp) {
        this.f7771b = jarvisApp;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC1547i.m3505e("activity", activity);
        AbstractC0730a.m1577d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        AbstractC1547i.m3505e("activity", activity);
        JarvisApp jarvisApp = this.f7771b;
        if (jarvisApp.f4594m == activity) {
            jarvisApp.f4594m = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        AbstractC1547i.m3505e("activity", activity);
        JarvisApp jarvisApp = this.f7771b;
        if (jarvisApp.f4594m == activity) {
            jarvisApp.f4594m = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AbstractC1547i.m3505e("activity", activity);
        this.f7771b.f4594m = activity;
        AbstractC0730a.m1577d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        AbstractC1547i.m3505e("activity", activity);
        AbstractC1547i.m3505e("outState", bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        AbstractC1547i.m3505e("activity", activity);
        int i = this.f7770a + 1;
        this.f7770a = i;
        if (i == 1) {
            JarvisApp.f4580n.m4751g(Boolean.TRUE);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        AbstractC1547i.m3505e("activity", activity);
        int i = this.f7770a - 1;
        if (i < 0) {
            i = 0;
        }
        this.f7770a = i;
        if (i == 0) {
            JarvisApp.f4580n.m4751g(Boolean.FALSE);
        }
    }
}
