package p120h;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p041L.C0425h;
import p161s.C2013c;
import p161s.C2017g;

/* renamed from: h.p */
/* loaded from: classes.dex */
public abstract class AbstractC1437p {

    /* renamed from: b */
    public static final ExecutorC1435n f5338b = new ExecutorC1435n(new ExecutorC1436o());

    /* renamed from: c */
    public static final int f5339c = -100;

    /* renamed from: d */
    public static C0425h f5340d = null;

    /* renamed from: e */
    public static C0425h f5341e = null;

    /* renamed from: f */
    public static Boolean f5342f = null;

    /* renamed from: g */
    public static boolean f5343g = false;

    /* renamed from: h */
    public static final C2013c f5344h = new C2013c(0);

    /* renamed from: i */
    public static final Object f5345i = new Object();

    /* renamed from: j */
    public static final Object f5346j = new Object();

    /* renamed from: b */
    public static boolean m3394b(Context context) {
        if (f5342f == null) {
            try {
                int i = AbstractServiceC1416I.f5228b;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AbstractServiceC1416I.class), AbstractC1415H.m3355a() | 128).metaData;
                if (bundle != null) {
                    f5342f = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f5342f = Boolean.FALSE;
            }
        }
        return f5342f.booleanValue();
    }

    /* renamed from: f */
    public static void m3395f(LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B) {
        synchronized (f5345i) {
            try {
                Iterator it = f5344h.iterator();
                while (true) {
                    C2017g c2017g = (C2017g) it;
                    if (c2017g.hasNext()) {
                        AbstractC1437p abstractC1437p = (AbstractC1437p) ((WeakReference) c2017g.next()).get();
                        if (abstractC1437p == layoutInflaterFactory2C1409B || abstractC1437p == null) {
                            c2017g.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public abstract void mo3329a();

    /* renamed from: d */
    public abstract void mo3331d();

    /* renamed from: e */
    public abstract void mo3332e();

    /* renamed from: g */
    public abstract boolean mo3333g(int i);

    /* renamed from: h */
    public abstract void mo3334h(int i);

    /* renamed from: i */
    public abstract void mo3335i(View view);

    /* renamed from: j */
    public abstract void mo3336j(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: l */
    public abstract void mo3338l(CharSequence charSequence);
}
