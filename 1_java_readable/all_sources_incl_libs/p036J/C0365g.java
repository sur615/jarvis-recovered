package p036J;

import android.location.LocationRequest;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p017E0.AbstractC0174a;
import p040K2.AbstractC0407d;
import p051O.AbstractC0485e;

/* renamed from: J.g */
/* loaded from: classes.dex */
public final class C0365g {

    /* renamed from: a */
    public final long f1245a;

    public C0365g(long j) {
        this.f1245a = j;
    }

    /* renamed from: a */
    public final LocationRequest m738a(String str) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0364f.m737a(this);
        }
        Object obj = null;
        try {
            if (AbstractC0407d.f1464a == null) {
                AbstractC0407d.f1464a = Class.forName("android.location.LocationRequest");
            }
            if (AbstractC0407d.f1465b == null) {
                Method declaredMethod = AbstractC0407d.f1464a.getDeclaredMethod("createFromDeprecatedProvider", String.class, Long.TYPE, Float.TYPE, Boolean.TYPE);
                AbstractC0407d.f1465b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            long j = 1000;
            Object invoke = AbstractC0407d.f1465b.invoke(null, str, 1000L, Float.valueOf(0.0f), Boolean.FALSE);
            if (invoke != null) {
                if (AbstractC0407d.f1466c == null) {
                    Method declaredMethod2 = AbstractC0407d.f1464a.getDeclaredMethod("setQuality", Integer.TYPE);
                    AbstractC0407d.f1466c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                AbstractC0407d.f1466c.invoke(invoke, 102);
                if (AbstractC0407d.f1467d == null) {
                    Method declaredMethod3 = AbstractC0407d.f1464a.getDeclaredMethod("setFastestInterval", Long.TYPE);
                    AbstractC0407d.f1467d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                Method method = AbstractC0407d.f1467d;
                long j3 = this.f1245a;
                if (j3 != -1) {
                    j = j3;
                }
                method.invoke(invoke, Long.valueOf(j));
                if (AbstractC0407d.f1468e == null) {
                    Method declaredMethod4 = AbstractC0407d.f1464a.getDeclaredMethod("setNumUpdates", Integer.TYPE);
                    AbstractC0407d.f1468e = declaredMethod4;
                    declaredMethod4.setAccessible(true);
                }
                AbstractC0407d.f1468e.invoke(invoke, 1);
                obj = invoke;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return AbstractC0174a.m402e(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0365g)) {
            return false;
        }
        C0365g c0365g = (C0365g) obj;
        c0365g.getClass();
        return this.f1245a == c0365g.f1245a && Float.compare(0.0f, 0.0f) == 0;
    }

    public final int hashCode() {
        long j = this.f1245a;
        return ((3162 + ((int) 1000)) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        sb.append("@");
        AbstractC0485e.m1096e(1000L, sb);
        sb.append(" BALANCED");
        sb.append(", maxUpdates=");
        sb.append(1);
        long j = this.f1245a;
        if (j != -1 && j < 1000) {
            sb.append(", minUpdateInterval=");
            AbstractC0485e.m1096e(j, sb);
        }
        if (0.0f > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(0.0f);
        }
        sb.append(']');
        return sb.toString();
    }
}
