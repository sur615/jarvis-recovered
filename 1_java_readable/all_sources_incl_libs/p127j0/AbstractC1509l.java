package p127j0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import p164t.AbstractFutureC2066h;
import p164t.C2067i;

/* renamed from: j0.l */
/* loaded from: classes.dex */
public abstract class AbstractC1509l {

    /* renamed from: a */
    public static final C2067i f5512a = new C2067i();

    /* renamed from: b */
    public static final Object f5513b = new Object();

    /* renamed from: c */
    public static C1501d f5514c = null;

    /* renamed from: a */
    public static long m3497a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC1507j.m3494a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* renamed from: b */
    public static C1501d m3498b() {
        C1501d c1501d = new C1501d(2);
        f5514c = c1501d;
        C2067i c2067i = f5512a;
        c2067i.getClass();
        if (AbstractFutureC2066h.f6892f.mo1001e(c2067i, null, c1501d)) {
            AbstractFutureC2066h.m4324b(c2067i);
        }
        return f5514c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:14|(1:79)(1:18)|19|(1:78)(1:23)|24|25|26|(2:64|65)(1:28)|29|(8:36|(1:40)|(1:59)(1:47)|48|(2:55|56)|52|53|54)|(1:63)|(1:40)|(1:42)|59|48|(1:50)|55|56|52|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009d, code lost:
    
        r4 = 1;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m3499c(Context context, boolean z2) {
        C1508k m3495a;
        C1508k c1508k;
        int i;
        if (z2 || f5514c == null) {
            synchronized (f5513b) {
                if (!z2) {
                    try {
                        if (f5514c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 28 && i3 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i4 = 0;
                    boolean z3 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z4 = file2.exists() && length2 > 0;
                    try {
                        long m3497a = m3497a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                m3495a = C1508k.m3495a(file3);
                            } catch (IOException unused) {
                                m3498b();
                                return;
                            }
                        } else {
                            m3495a = null;
                        }
                        if (m3495a != null && m3495a.f5510c == m3497a && (i = m3495a.f5509b) != 2) {
                            i4 = i;
                            if (z2 && z4 && i4 != 1) {
                                i4 = 2;
                            }
                            c1508k = new C1508k(1, (m3495a == null && m3495a.f5509b == 2 && i4 == 1 && length < m3495a.f5511d) ? 3 : i4, m3497a, length2);
                            if (m3495a != null || !m3495a.equals(c1508k)) {
                                c1508k.m3496b(file3);
                            }
                            m3498b();
                            return;
                        }
                        if (z4) {
                            i4 = 2;
                        }
                        if (z2) {
                            i4 = 2;
                        }
                        c1508k = new C1508k(1, (m3495a == null && m3495a.f5509b == 2 && i4 == 1 && length < m3495a.f5511d) ? 3 : i4, m3497a, length2);
                        if (m3495a != null) {
                        }
                        c1508k.m3496b(file3);
                        m3498b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        m3498b();
                        return;
                    }
                }
                m3498b();
            }
        }
    }
}
