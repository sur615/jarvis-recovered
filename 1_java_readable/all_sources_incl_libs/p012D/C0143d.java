package p012D;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* renamed from: D.d */
/* loaded from: classes.dex */
public final class C0143d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public Object f603a;

    /* renamed from: b */
    public Activity f604b;

    /* renamed from: c */
    public final int f605c;

    /* renamed from: d */
    public boolean f606d = false;

    /* renamed from: e */
    public boolean f607e = false;

    /* renamed from: f */
    public boolean f608f = false;

    public C0143d(Activity activity) {
        this.f604b = activity;
        this.f605c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f604b == activity) {
            this.f604b = null;
            this.f607e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f607e || this.f608f || this.f606d) {
            return;
        }
        Object obj = this.f603a;
        try {
            Object obj2 = AbstractC0144e.f611c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f605c) {
                AbstractC0144e.f615g.postAtFrontOfQueue(new RunnableC0142c(AbstractC0144e.f610b.get(activity), obj2, 2, false));
                this.f608f = true;
                this.f603a = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f604b == activity) {
            this.f606d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
