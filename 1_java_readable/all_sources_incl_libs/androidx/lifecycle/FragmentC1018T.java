package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: androidx.lifecycle.T */
/* loaded from: classes.dex */
public class FragmentC1018T extends Fragment {

    /* renamed from: c */
    public static final /* synthetic */ int f3608c = 0;

    /* renamed from: b */
    public C1009J f3609b;

    /* renamed from: androidx.lifecycle.T$a */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final C1017S Companion = new C1017S();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            AbstractC1547i.m3505e("activity", activity);
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            AbstractC1547i.m3505e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            AbstractC1547i.m3505e("activity", activity);
            int i = FragmentC1018T.f3608c;
            AbstractC1016Q.m2204a(activity, EnumC1047n.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
            int i = FragmentC1018T.f3608c;
            AbstractC1016Q.m2204a(activity, EnumC1047n.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
            int i = FragmentC1018T.f3608c;
            AbstractC1016Q.m2204a(activity, EnumC1047n.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
            int i = FragmentC1018T.f3608c;
            AbstractC1016Q.m2204a(activity, EnumC1047n.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
            int i = FragmentC1018T.f3608c;
            AbstractC1016Q.m2204a(activity, EnumC1047n.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
            int i = FragmentC1018T.f3608c;
            AbstractC1016Q.m2204a(activity, EnumC1047n.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            AbstractC1547i.m3505e("activity", activity);
            AbstractC1547i.m3505e("bundle", bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AbstractC1547i.m3505e("activity", activity);
        }
    }

    /* renamed from: a */
    public final void m2206a(EnumC1047n enumC1047n) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            AbstractC1547i.m3504d("activity", activity);
            AbstractC1016Q.m2204a(activity, enumC1047n);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m2206a(EnumC1047n.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m2206a(EnumC1047n.ON_DESTROY);
        this.f3609b = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m2206a(EnumC1047n.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C1009J c1009j = this.f3609b;
        if (c1009j != null) {
            ((C1010K) c1009j.f3573a).m2202a();
        }
        m2206a(EnumC1047n.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C1009J c1009j = this.f3609b;
        if (c1009j != null) {
            C1010K c1010k = (C1010K) c1009j.f3573a;
            int i = c1010k.f3575b + 1;
            c1010k.f3575b = i;
            if (i == 1 && c1010k.f3578e) {
                c1010k.f3580g.m2244d(EnumC1047n.ON_START);
                c1010k.f3578e = false;
            }
        }
        m2206a(EnumC1047n.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m2206a(EnumC1047n.ON_STOP);
    }
}
