package p036J;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import java.util.List;
import p079V1.C0827s;

/* renamed from: J.a */
/* loaded from: classes.dex */
public interface InterfaceC0359a extends LocationListener {
    @Override // android.location.LocationListener
    default void onFlushComplete(int i) {
    }

    @Override // android.location.LocationListener
    default void onLocationChanged(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((C0827s) this).onLocationChanged((Location) list.get(i));
        }
    }

    @Override // android.location.LocationListener
    default void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    default void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    default void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
