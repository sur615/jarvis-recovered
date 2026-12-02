package p079V1;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Build;
import android.util.Log;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import p004B.C0040j;
import p011C2.C0133t;
import p011C2.C0136w;
import p011C2.C0137x;
import p027G2.C0258j;
import p034I1.C0338g;
import p040K2.AbstractC0415l;
import p070S2.AbstractC0730a;
import p085X1.C0908d;
import p085X1.C0914j;
import p088Y1.AbstractC0929i;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p164t.AbstractC2059a;
import p167t2.InterfaceC2164t;

/* renamed from: V1.q */
/* loaded from: classes.dex */
public final class C0825q extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public int f2656b;

    /* renamed from: c */
    public final /* synthetic */ Context f2657c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0825q(Context context, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2657c = context;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0825q(this.f2657c, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0825q) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x00b3, code lost:
    
        if (r0 == null) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111 A[Catch: Exception -> 0x0116, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0116, blocks: (B:33:0x00fc, B:37:0x0111), top: B:32:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011a A[Catch: all -> 0x01fd, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x01fd, blocks: (B:35:0x010b, B:40:0x011a), top: B:34:0x010b }] */
    @Override // p108d2.AbstractC1377a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m1723a;
        double d3;
        C0136w m637e;
        Throwable th;
        double optDouble;
        JSONArray optJSONArray;
        Geocoder geocoder;
        Address address;
        String locality;
        String adminArea;
        Address address2;
        C0825q c0825q = this;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        int i = c0825q.f2656b;
        Context context = c0825q.f2657c;
        if (i == 0) {
            AbstractC0730a.m1569P(obj);
            if (AbstractC0415l.m966h(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                Log.w("LocationWeatherHelper", "Location permission not granted");
                return null;
            }
            C0133t c0133t = C0829u.f2665a;
            c0825q.f2656b = 1;
            m1723a = C0829u.m1723a(context, c0825q);
            if (m1723a == enumC1187a) {
                return enumC1187a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0730a.m1569P(obj);
            m1723a = obj;
        }
        Location location = (Location) m1723a;
        if (location == null) {
            Log.w("LocationWeatherHelper", "No device location available; refusing to show weather for a hard-coded location");
            return null;
        }
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        C0133t c0133t2 = C0829u.f2665a;
        String str = "My Location";
        try {
            geocoder = new Geocoder(context, Locale.getDefault());
            try {
            } catch (Exception e) {
                e = e;
                Log.w("LocationWeatherHelper", "Geocoder failed: " + e.getMessage());
                String str2 = str;
                C0133t c0133t3 = C0829u.f2665a;
                C0040j c0040j = new C0040j(3);
                c0040j.m136J("https://api.open-meteo.com/v1/forecast?latitude=" + latitude + "&longitude=" + d3 + "&current=temperature_2m,relative_humidity_2m,apparent_temperature,weather_code&daily=temperature_2m_max,temperature_2m_min&timezone=auto");
                C0338g m139c = c0040j.m139c();
                try {
                    try {
                        C0133t c0133t4 = C0829u.f2665a;
                        c0133t4.getClass();
                        m637e = new C0258j(c0133t4, m139c, false).m637e();
                        try {
                            if (!m637e.m298b()) {
                            }
                        } catch (Throwable th2) {
                            c0825q = null;
                            th = th2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        AbstractC2059a.m4319c("Failed to fetch weather from Open-Meteo: ", e.getMessage(), "LocationWeatherHelper");
                        return c0825q;
                    }
                } catch (Exception e4) {
                    e = e4;
                    c0825q = null;
                }
            }
        } catch (Exception e5) {
            e = e5;
            d3 = longitude;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            d3 = longitude;
            List<Address> fromLocation = geocoder.getFromLocation(latitude, longitude, 1);
            if (fromLocation != null && (address2 = (Address) AbstractC0929i.m1919q0(fromLocation)) != null) {
                locality = address2.getLocality();
                if (locality == null && (locality = address2.getSubAdminArea()) == null) {
                    adminArea = address2.getAdminArea();
                    if (adminArea == null) {
                    }
                    str = adminArea;
                }
                str = locality;
            }
            String str22 = str;
            C0133t c0133t32 = C0829u.f2665a;
            C0040j c0040j2 = new C0040j(3);
            c0040j2.m136J("https://api.open-meteo.com/v1/forecast?latitude=" + latitude + "&longitude=" + d3 + "&current=temperature_2m,relative_humidity_2m,apparent_temperature,weather_code&daily=temperature_2m_max,temperature_2m_min&timezone=auto");
            C0338g m139c2 = c0040j2.m139c();
            C0133t c0133t42 = C0829u.f2665a;
            c0133t42.getClass();
            m637e = new C0258j(c0133t42, m139c2, false).m637e();
            if (!m637e.m298b()) {
                AbstractC0730a.m1584l(m637e, null);
                return null;
            }
            C0137x c0137x = m637e.f577h;
            if (c0137x == null) {
                c0825q = null;
                AbstractC0730a.m1584l(m637e, null);
                return c0825q;
            }
            try {
                JSONObject jSONObject = new JSONObject(c0137x.m302f());
                JSONObject jSONObject2 = jSONObject.getJSONObject("current");
                double d4 = jSONObject2.getDouble("temperature_2m");
                double d5 = jSONObject2.getDouble("apparent_temperature");
                int i3 = jSONObject2.getInt("relative_humidity_2m");
                int i4 = jSONObject2.getInt("weather_code");
                JSONObject optJSONObject = jSONObject.optJSONObject("daily");
                try {
                    if (optJSONObject != null) {
                        try {
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray("temperature_2m_max");
                            if (optJSONArray2 != null) {
                                optDouble = optJSONArray2.optDouble(0, d4);
                                double optDouble2 = (optJSONObject != null || (optJSONArray = optJSONObject.optJSONArray("temperature_2m_min")) == null) ? d4 : optJSONArray.optDouble(0, d4);
                                C0908d m1724b = C0829u.m1724b(i4);
                                String str3 = (String) m1724b.f3059b;
                                int intValue = ((Number) m1724b.f3060c).intValue();
                                C0830v c0830v = new C0830v(Math.round(d4) + "°C", str3 + " • " + str22, "Feels " + Math.round(d5) + "° • H " + Math.round(optDouble) + "° L " + Math.round(optDouble2) + "° • " + i3 + "% humidity", intValue, str22);
                                AbstractC0730a.m1584l(m637e, null);
                                return c0830v;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c0825q = null;
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                AbstractC0730a.m1584l(m637e, th);
                                throw th4;
                            }
                        }
                    }
                    AbstractC0730a.m1584l(m637e, null);
                    return c0830v;
                } catch (Exception e6) {
                    e = e6;
                    c0825q = null;
                    AbstractC2059a.m4319c("Failed to fetch weather from Open-Meteo: ", e.getMessage(), "LocationWeatherHelper");
                    return c0825q;
                }
                optDouble = d4;
                if (optJSONObject != null) {
                }
                C0908d m1724b2 = C0829u.m1724b(i4);
                String str32 = (String) m1724b2.f3059b;
                int intValue2 = ((Number) m1724b2.f3060c).intValue();
                C0830v c0830v2 = new C0830v(Math.round(d4) + "°C", str32 + " • " + str22, "Feels " + Math.round(d5) + "° • H " + Math.round(optDouble) + "° L " + Math.round(optDouble2) + "° • " + i3 + "% humidity", intValue2, str22);
            } catch (Throwable th5) {
                th = th5;
                c0825q = null;
            }
        } else {
            d3 = longitude;
            List<Address> fromLocation2 = geocoder.getFromLocation(latitude, longitude, 1);
            if (fromLocation2 != null && (address = (Address) AbstractC0929i.m1919q0(fromLocation2)) != null) {
                locality = address.getLocality();
                if (locality == null && (locality = address.getSubAdminArea()) == null) {
                    adminArea = address.getAdminArea();
                }
                str = locality;
            }
            String str222 = str;
            C0133t c0133t322 = C0829u.f2665a;
            C0040j c0040j22 = new C0040j(3);
            c0040j22.m136J("https://api.open-meteo.com/v1/forecast?latitude=" + latitude + "&longitude=" + d3 + "&current=temperature_2m,relative_humidity_2m,apparent_temperature,weather_code&daily=temperature_2m_max,temperature_2m_min&timezone=auto");
            C0338g m139c22 = c0040j22.m139c();
            C0133t c0133t422 = C0829u.f2665a;
            c0133t422.getClass();
            m637e = new C0258j(c0133t422, m139c22, false).m637e();
            if (!m637e.m298b()) {
            }
        }
    }
}
