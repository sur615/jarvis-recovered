package p079V1;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import p011C2.C0132s;
import p011C2.C0133t;
import p070S2.AbstractC0730a;
import p088Y1.AbstractC0930j;
import p103c2.EnumC1187a;
import p108d2.AbstractC1379c;
import p108d2.AbstractC1382f;
import p167t2.AbstractC2168v;

/* renamed from: V1.u */
/* loaded from: classes.dex */
public final class C0829u {

    /* renamed from: a */
    public static final C0133t f2665a;

    static {
        C0132s c0132s = new C0132s();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0132s.m292a(5L, timeUnit);
        c0132s.m293b(5L, timeUnit);
        f2665a = new C0133t(c0132s);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1723a(Context context, AbstractC1379c abstractC1379c) {
        C0826r c0826r;
        int i;
        Location location;
        Location lastKnownLocation;
        if (abstractC1379c instanceof C0826r) {
            c0826r = (C0826r) abstractC1379c;
            int i3 = c0826r.f2660d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0826r.f2660d = i3 - Integer.MIN_VALUE;
                Object obj = c0826r.f2659c;
                EnumC1187a enumC1187a = EnumC1187a.f4024b;
                i = c0826r.f2660d;
                if (i != 0) {
                    AbstractC0730a.m1569P(obj);
                    Object systemService = context.getSystemService("location");
                    LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
                    if (locationManager == null) {
                        return null;
                    }
                    Location location2 = null;
                    for (String str : AbstractC0930j.m1931g0("gps", "network", "passive")) {
                        try {
                            if (locationManager.isProviderEnabled(str) && (lastKnownLocation = locationManager.getLastKnownLocation(str)) != null && (location2 == null || lastKnownLocation.getTime() > location2.getTime())) {
                                location2 = lastKnownLocation;
                            }
                        } catch (Exception e) {
                            AbstractC1382f.m3302b(Log.w("LocationWeatherHelper", "Error querying provider " + str + ": " + e.getMessage()));
                        }
                    }
                    long currentTimeMillis = System.currentTimeMillis() - 900000;
                    if (location2 != null && location2.getTime() > currentTimeMillis) {
                        return location2;
                    }
                    C0828t c0828t = new C0828t(locationManager, null);
                    c0826r.f2658b = location2;
                    c0826r.f2660d = 1;
                    obj = AbstractC2168v.m4497A(4000L, c0828t, c0826r);
                    if (obj == enumC1187a) {
                        return enumC1187a;
                    }
                    location = location2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    location = c0826r.f2658b;
                    AbstractC0730a.m1569P(obj);
                }
                Location location3 = (Location) obj;
                return location3 != null ? location : location3;
            }
        }
        c0826r = new C0826r(abstractC1379c);
        Object obj2 = c0826r.f2659c;
        EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
        i = c0826r.f2660d;
        if (i != 0) {
        }
        Location location32 = (Location) obj2;
        if (location32 != null) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:202)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:100)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* renamed from: b */
    public static p085X1.C0908d m1724b(int r3) {
        /*
            r0 = 2131230972(0x7f0800fc, float:1.8078012E38)
            if (r3 == 0) goto Ld4
            r1 = 1
            if (r3 == r1) goto Lc8
            r1 = 2
            r2 = 2131230969(0x7f0800f9, float:1.8078006E38)
            if (r3 == r1) goto Lbc
            r1 = 3
            if (r3 == r1) goto Lb0
            r1 = 85
            if (r3 == r1) goto La4
            r1 = 86
            if (r3 == r1) goto La4
            r1 = 95
            if (r3 == r1) goto L95
            r1 = 96
            if (r3 == r1) goto L95
            r1 = 2131230971(0x7f0800fb, float:1.807801E38)
            switch(r3) {
                case 45: goto L89;
                case 48: goto L89;
                case 51: goto L7d;
                case 53: goto L7d;
                case 61: goto L71;
                case 63: goto L71;
                case 71: goto L64;
                case 73: goto L64;
                case 75: goto L64;
                case 77: goto L64;
                case 99: goto L95;
                default: goto L27;
            }
        L27:
            switch(r3) {
                case 55: goto L7d;
                case 56: goto L57;
                case 57: goto L57;
                default: goto L2a;
            }
        L2a:
            switch(r3) {
                case 65: goto L71;
                case 66: goto L4a;
                case 67: goto L4a;
                default: goto L2d;
            }
        L2d:
            switch(r3) {
                case 80: goto L3d;
                case 81: goto L3d;
                case 82: goto L3d;
                default: goto L30;
            }
        L30:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Clear"
            r0.<init>(r1, r3)
            goto Ldf
        L3d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Rain Showers"
            r0.<init>(r1, r3)
            goto Ldf
        L4a:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Freezing Rain"
            r0.<init>(r1, r3)
            goto Ldf
        L57:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Freezing Drizzle"
            r0.<init>(r1, r3)
            goto Ldf
        L64:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Snow"
            r0.<init>(r1, r3)
            goto Ldf
        L71:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Rain"
            r0.<init>(r1, r3)
            goto Ldf
        L7d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Drizzle"
            r0.<init>(r1, r3)
            goto Ldf
        L89:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Foggy"
            r0.<init>(r1, r3)
            goto Ldf
        L95:
            r3 = 2131230973(0x7f0800fd, float:1.8078014E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Thunderstorm"
            r0.<init>(r1, r3)
            goto Ldf
        La4:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Snow Showers"
            r0.<init>(r1, r3)
            goto Ldf
        Lb0:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Overcast"
            r0.<init>(r1, r3)
            goto Ldf
        Lbc:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Partly Cloudy"
            r0.<init>(r1, r3)
            goto Ldf
        Lc8:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Mainly Clear"
            r0.<init>(r1, r3)
            goto Ldf
        Ld4:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            X1.d r0 = new X1.d
            java.lang.String r1 = "Clear Sky"
            r0.<init>(r1, r3)
        Ldf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p079V1.C0829u.m1724b(int):X1.d");
    }
}
