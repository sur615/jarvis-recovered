package p036J;

import android.annotation.SuppressLint;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: J.b */
/* loaded from: classes.dex */
public abstract class AbstractC0360b {

    /* renamed from: a */
    public static Class f1242a;

    /* renamed from: b */
    public static Method f1243b;

    @SuppressLint({"BanUncheckedReflection"})
    /* renamed from: a */
    public static boolean m732a(LocationManager locationManager, String str, C0365g c0365g, InterfaceC0359a interfaceC0359a, Looper looper) {
        try {
            if (f1242a == null) {
                f1242a = Class.forName("android.location.LocationRequest");
            }
            if (f1243b == null) {
                Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f1242a, LocationListener.class, Looper.class);
                f1243b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            LocationRequest m738a = c0365g.m738a(str);
            if (m738a == null) {
                return false;
            }
            f1243b.invoke(locationManager, m738a, interfaceC0359a, looper);
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            return false;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* renamed from: b */
    public static boolean m733b(LocationManager locationManager, String str, C0365g c0365g, AbstractC0362d abstractC0362d) {
        try {
            if (f1242a == null) {
                f1242a = Class.forName("android.location.LocationRequest");
            }
            if (f1243b == null) {
                Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", f1242a, LocationListener.class, Looper.class);
                f1243b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            LocationRequest m738a = c0365g.m738a(str);
            if (m738a == null) {
                return false;
            }
            synchronized (AbstractC0363e.f1244a) {
                f1243b.invoke(locationManager, m738a, abstractC0362d, Looper.getMainLooper());
                throw null;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            return false;
        }
    }
}
