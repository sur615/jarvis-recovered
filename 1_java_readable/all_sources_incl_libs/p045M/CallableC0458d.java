package p045M;

import android.content.Context;
import java.util.concurrent.Callable;
import p034I1.C0338g;

/* renamed from: M.d */
/* loaded from: classes.dex */
public final class CallableC0458d implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f1705a;

    /* renamed from: b */
    public final /* synthetic */ String f1706b;

    /* renamed from: c */
    public final /* synthetic */ Context f1707c;

    /* renamed from: d */
    public final /* synthetic */ C0338g f1708d;

    /* renamed from: e */
    public final /* synthetic */ int f1709e;

    public /* synthetic */ CallableC0458d(String str, Context context, C0338g c0338g, int i, int i3) {
        this.f1705a = i3;
        this.f1706b = str;
        this.f1707c = context;
        this.f1708d = c0338g;
        this.f1709e = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f1705a) {
            case 0:
                return AbstractC0461g.m1041a(this.f1706b, this.f1707c, this.f1708d, this.f1709e);
            default:
                try {
                    return AbstractC0461g.m1041a(this.f1706b, this.f1707c, this.f1708d, this.f1709e);
                } catch (Throwable unused) {
                    return new C0460f(-3);
                }
        }
    }
}
