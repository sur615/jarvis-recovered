package p120h;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;
import p026G1.C0247h;
import p070S2.AbstractC0730a;
import p102c1.AbstractC1186f;

/* renamed from: h.x */
/* loaded from: classes.dex */
public final class C1445x extends AbstractC1186f {

    /* renamed from: c */
    public final /* synthetic */ int f5358c = 1;

    /* renamed from: d */
    public final /* synthetic */ LayoutInflaterFactory2C1409B f5359d;

    /* renamed from: e */
    public final Object f5360e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1445x(LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B, C0247h c0247h) {
        super(layoutInflaterFactory2C1409B);
        this.f5359d = layoutInflaterFactory2C1409B;
        this.f5360e = c0247h;
    }

    @Override // p102c1.AbstractC1186f
    /* renamed from: e */
    public final IntentFilter mo2546e() {
        switch (this.f5358c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // p102c1.AbstractC1186f
    /* renamed from: h */
    public final int mo2549h() {
        Location location;
        boolean z2;
        long j;
        Location location2;
        switch (this.f5358c) {
            case 0:
                return AbstractC1441t.m3398a((PowerManager) this.f5360e) ? 2 : 1;
            default:
                C0247h c0247h = (C0247h) this.f5360e;
                C1418K c1418k = (C1418K) c0247h.f887d;
                if (c1418k.f5234b > System.currentTimeMillis()) {
                    z2 = c1418k.f5233a;
                } else {
                    Context context = (Context) c0247h.f885b;
                    int m1582i = AbstractC0730a.m1582i(context, "android.permission.ACCESS_COARSE_LOCATION");
                    Location location3 = null;
                    LocationManager locationManager = (LocationManager) c0247h.f886c;
                    if (m1582i == 0) {
                        try {
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (AbstractC0730a.m1582i(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e3) {
                            Log.d("TwilightManager", "Failed to get last known location", e3);
                        }
                    }
                    if (location3 == null || location == null ? location3 != null : location3.getTime() > location.getTime()) {
                        location = location3;
                    }
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (C1417J.f5229d == null) {
                            C1417J.f5229d = new C1417J();
                        }
                        C1417J c1417j = C1417J.f5229d;
                        c1417j.m3356a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        c1417j.m3356a(currentTimeMillis, location.getLatitude(), location.getLongitude());
                        z2 = c1417j.f5232c == 1;
                        long j3 = c1417j.f5231b;
                        long j4 = c1417j.f5230a;
                        c1417j.m3356a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
                        long j5 = c1417j.f5231b;
                        if (j3 == -1 || j4 == -1) {
                            j = currentTimeMillis + 43200000;
                        } else {
                            if (currentTimeMillis <= j4) {
                                j5 = currentTimeMillis > j3 ? j4 : j3;
                            }
                            j = j5 + 60000;
                        }
                        c1418k.f5233a = z2;
                        c1418k.f5234b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z2 = true;
                        }
                    }
                }
                return z2 ? 2 : 1;
        }
    }

    @Override // p102c1.AbstractC1186f
    /* renamed from: l */
    public final void mo2551l() {
        switch (this.f5358c) {
            case 0:
                this.f5359d.m3339m(true, true);
                break;
            default:
                this.f5359d.m3339m(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1445x(LayoutInflaterFactory2C1409B layoutInflaterFactory2C1409B, Context context) {
        super(layoutInflaterFactory2C1409B);
        this.f5359d = layoutInflaterFactory2C1409B;
        this.f5360e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
