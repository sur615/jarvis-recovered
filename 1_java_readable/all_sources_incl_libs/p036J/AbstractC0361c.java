package p036J;

import android.location.GnssMeasurementsEvent;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import java.util.concurrent.Executor;

/* renamed from: J.c */
/* loaded from: classes.dex */
public abstract class AbstractC0361c {
    /* renamed from: a */
    public static boolean m734a(LocationManager locationManager, String str) {
        return locationManager.hasProvider(str);
    }

    /* renamed from: b */
    public static boolean m735b(LocationManager locationManager, Executor executor, GnssMeasurementsEvent.Callback callback) {
        return locationManager.registerGnssMeasurementsCallback(executor, callback);
    }

    /* renamed from: c */
    public static void m736c(LocationManager locationManager, String str, LocationRequest locationRequest, Executor executor, LocationListener locationListener) {
        locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
    }
}
