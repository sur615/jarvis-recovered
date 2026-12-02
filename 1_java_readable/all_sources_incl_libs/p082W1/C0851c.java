package p082W1;

import android.media.projection.MediaProjection;
import android.util.Log;
import p026G1.C0241b;

/* renamed from: W1.c */
/* loaded from: classes.dex */
public final class C0851c extends MediaProjection.Callback {

    /* renamed from: a */
    public final /* synthetic */ C0852d f2748a;

    public C0851c(C0852d c0852d) {
        this.f2748a = c0852d;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public final void onStop() {
        Log.i("ScreenCaptureManager", "MediaProjection stopped by system");
        C0852d c0852d = this.f2748a;
        c0852d.m1764d();
        C0241b c0241b = c0852d.f2762l;
        if (c0241b != null) {
            c0241b.invoke();
        }
    }
}
