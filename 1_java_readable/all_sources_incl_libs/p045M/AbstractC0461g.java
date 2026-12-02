package p045M;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p017E0.C0178e;
import p024G.AbstractC0232g;
import p034I1.C0338g;
import p161s.C2016f;
import p161s.C2021k;

/* renamed from: M.g */
/* loaded from: classes.dex */
public abstract class AbstractC0461g {

    /* renamed from: a */
    public static final C2016f f1714a = new C2016f(16);

    /* renamed from: b */
    public static final ThreadPoolExecutor f1715b;

    /* renamed from: c */
    public static final Object f1716c;

    /* renamed from: d */
    public static final C2021k f1717d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0464j());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f1715b = threadPoolExecutor;
        f1716c = new Object();
        f1717d = new C2021k();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0460f m1041a(String str, Context context, C0338g c0338g, int i) {
        C2016f c2016f = f1714a;
        Typeface typeface = (Typeface) c2016f.m4247a(str);
        if (typeface != null) {
            return new C0460f(typeface);
        }
        try {
            C0178e m1039a = AbstractC0457c.m1039a(context, c0338g);
            int i3 = 1;
            C0462h[] c0462hArr = (C0462h[]) m1039a.f654c;
            int i4 = m1039a.f653b;
            if (i4 != 0) {
                if (i4 == 1) {
                    i3 = -2;
                    if (i3 != 0) {
                        return new C0460f(i3);
                    }
                    Typeface mo567l = AbstractC0232g.f828a.mo567l(context, c0462hArr, i);
                    if (mo567l == null) {
                        return new C0460f(-3);
                    }
                    c2016f.m4248b(str, mo567l);
                    return new C0460f(mo567l);
                }
                i3 = -3;
                if (i3 != 0) {
                }
            } else {
                if (c0462hArr != null && c0462hArr.length != 0) {
                    int length = c0462hArr.length;
                    i3 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        int i6 = c0462hArr[i5].f1722e;
                        if (i6 == 0) {
                            i5++;
                        } else if (i6 >= 0) {
                            i3 = i6;
                        }
                    }
                }
                if (i3 != 0) {
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0460f(-1);
        }
    }
}
