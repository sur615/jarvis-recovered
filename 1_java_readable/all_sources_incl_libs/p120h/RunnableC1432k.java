package p120h;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p012D.AbstractC0145f;
import p041L.C0425h;
import p041L.C0426i;
import p127j0.AbstractC1503f;
import p127j0.ExecutorC1500c;
import p161s.C2017g;

/* renamed from: h.k */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1432k implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f5332b;

    /* renamed from: c */
    public final /* synthetic */ Context f5333c;

    public /* synthetic */ RunnableC1432k(Context context, int i) {
        this.f5332b = i;
        this.f5333c = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x008b, code lost:
    
        if (r2 != null) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C0425h c0425h;
        Object obj;
        Context context;
        switch (this.f5332b) {
            case 0:
                int i = Build.VERSION.SDK_INT;
                if (i >= 33) {
                    Context context2 = this.f5333c;
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i < 33) {
                            c0425h = AbstractC1437p.f5340d;
                            break;
                        } else {
                            Iterator it = AbstractC1437p.f5344h.iterator();
                            while (true) {
                                C2017g c2017g = (C2017g) it;
                                if (c2017g.hasNext()) {
                                    AbstractC1437p abstractC1437p = (AbstractC1437p) ((WeakReference) c2017g.next()).get();
                                    if (abstractC1437p != null && (context = ((LayoutInflaterFactory2C1409B) abstractC1437p).f5198l) != null) {
                                        obj = context.getSystemService("locale");
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            if (obj != null) {
                                c0425h = new C0425h(new C0426i(AbstractC1434m.m3391a(obj)));
                                if (c0425h.f1496a.f1497a.isEmpty()) {
                                    String m312f = AbstractC0145f.m312f(context2);
                                    Object systemService = context2.getSystemService("locale");
                                    if (systemService != null) {
                                        AbstractC1434m.m3392b(systemService, AbstractC1433l.m3390a(m312f));
                                    }
                                }
                                context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                            }
                            c0425h = C0425h.f1495b;
                            if (c0425h.f1496a.f1497a.isEmpty()) {
                            }
                            context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                        }
                    }
                }
                AbstractC1437p.f5343g = true;
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC1432k(this.f5333c, 2));
                break;
            default:
                AbstractC1503f.m3489s(this.f5333c, new ExecutorC1500c(0), AbstractC1503f.f5497a, false);
                break;
        }
    }
}
