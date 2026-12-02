package p079V1;

import android.location.Location;
import android.location.LocationManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC1547i;
import p036J.AbstractC0363e;
import p036J.InterfaceC0359a;
import p099b2.C1177k;

/* renamed from: V1.s */
/* loaded from: classes.dex */
public final class C0827s implements InterfaceC0359a {

    /* renamed from: a */
    public final /* synthetic */ LocationManager f2661a;

    /* renamed from: b */
    public final /* synthetic */ C1177k f2662b;

    public C0827s(LocationManager locationManager, C1177k c1177k) {
        this.f2661a = locationManager;
        this.f2662b = c1177k;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        AbstractC1547i.m3505e("loc", location);
        try {
            LocationManager locationManager = this.f2661a;
            WeakHashMap weakHashMap = AbstractC0363e.f1244a;
            synchronized (weakHashMap) {
                try {
                    Iterator it = weakHashMap.values().iterator();
                    while (it.hasNext()) {
                        if (((WeakReference) it.next()).get() != null) {
                            throw new ClassCastException();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            locationManager.removeUpdates(this);
        } catch (Exception unused) {
        }
        this.f2662b.resumeWith(location);
    }
}
