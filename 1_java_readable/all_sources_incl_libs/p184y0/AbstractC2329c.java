package p184y0;

import android.os.Build;
import java.util.HashSet;

/* renamed from: y0.c */
/* loaded from: classes.dex */
public abstract class AbstractC2329c implements InterfaceC2339m {

    /* renamed from: c */
    public static final HashSet f7757c = new HashSet();

    /* renamed from: a */
    public final String f7758a;

    /* renamed from: b */
    public final String f7759b;

    public AbstractC2329c(String str, String str2) {
        this.f7758a = str;
        this.f7759b = str2;
        f7757c.add(this);
    }

    /* renamed from: a */
    public abstract boolean mo4847a();

    /* renamed from: b */
    public boolean mo4848b() {
        HashSet hashSet = AbstractC2327a.f7755a;
        String str = this.f7759b;
        if (!hashSet.contains(str)) {
            String str2 = Build.TYPE;
            if ((!"eng".equals(str2) && !"userdebug".equals(str2)) || !hashSet.contains(str.concat(":dev"))) {
                return false;
            }
        }
        return true;
    }
}
