package p184y0;

import android.os.Build;

/* renamed from: y0.b */
/* loaded from: classes.dex */
public class C2328b extends AbstractC2329c {

    /* renamed from: d */
    public final /* synthetic */ int f7756d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2328b(int i, String str, String str2) {
        super(str, str2);
        this.f7756d = i;
    }

    @Override // p184y0.AbstractC2329c
    /* renamed from: a */
    public final boolean mo4847a() {
        switch (this.f7756d) {
            case 0:
                return true;
            case 1:
                return true;
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                return Build.VERSION.SDK_INT >= 27;
            case 5:
                return Build.VERSION.SDK_INT >= 28;
            default:
                return Build.VERSION.SDK_INT >= 29;
        }
    }
}
