package p036J;

import android.location.LocationRequest;

/* renamed from: J.f */
/* loaded from: classes.dex */
public abstract class AbstractC0364f {
    /* renamed from: a */
    public static LocationRequest m737a(C0365g c0365g) {
        c0365g.getClass();
        LocationRequest.Builder quality = new LocationRequest.Builder(1000L).setQuality(102);
        long j = c0365g.f1245a;
        return quality.setMinUpdateIntervalMillis(j != -1 ? j : 1000L).setDurationMillis(Long.MAX_VALUE).setMaxUpdates(1).setMinUpdateDistanceMeters(0.0f).setMaxUpdateDelayMillis(0L).build();
    }
}
