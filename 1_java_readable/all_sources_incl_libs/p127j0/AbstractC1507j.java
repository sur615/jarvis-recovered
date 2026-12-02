package p127j0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* renamed from: j0.j */
/* loaded from: classes.dex */
public abstract class AbstractC1507j {
    /* renamed from: a */
    public static PackageInfo m3494a(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }
}
