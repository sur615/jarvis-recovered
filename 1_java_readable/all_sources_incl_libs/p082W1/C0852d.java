package p082W1;

import android.graphics.Bitmap;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0044a;
import p026G1.C0241b;
import p075U0.C0752e;
import p135l0.C1606d;
import p164t.AbstractC2059a;
import p178w2.AbstractC2265r;
import p178w2.C2269v;

/* renamed from: W1.d */
/* loaded from: classes.dex */
public final class C0852d {

    /* renamed from: s */
    public static final C0752e f2749s = new C0752e();

    /* renamed from: t */
    public static volatile C0852d f2750t;

    /* renamed from: a */
    public MediaProjection f2751a;

    /* renamed from: b */
    public VirtualDisplay f2752b;

    /* renamed from: c */
    public ImageReader f2753c;

    /* renamed from: d */
    public HandlerThread f2754d;

    /* renamed from: e */
    public Handler f2755e;

    /* renamed from: f */
    public C0851c f2756f;

    /* renamed from: g */
    public final C2269v f2757g;

    /* renamed from: h */
    public final C1606d f2758h;

    /* renamed from: i */
    public final C2269v f2759i;

    /* renamed from: j */
    public final C1606d f2760j;

    /* renamed from: k */
    public C0044a f2761k;

    /* renamed from: l */
    public C0241b f2762l;

    /* renamed from: m */
    public long f2763m;

    /* renamed from: n */
    public volatile long f2764n;

    /* renamed from: o */
    public final long f2765o;

    /* renamed from: p */
    public int f2766p;

    /* renamed from: q */
    public volatile Bitmap f2767q;

    /* renamed from: r */
    public final Object f2768r;

    public C0852d() {
        Boolean bool = Boolean.FALSE;
        C2269v m4744b = AbstractC2265r.m4744b(bool);
        this.f2757g = m4744b;
        this.f2758h = new C1606d(11, m4744b);
        C2269v m4744b2 = AbstractC2265r.m4744b(bool);
        this.f2759i = m4744b2;
        this.f2760j = new C1606d(11, m4744b2);
        this.f2765o = 1000L;
        this.f2768r = new Object();
    }

    /* renamed from: b */
    public static boolean m1761b(C0852d c0852d) {
        return ((Boolean) c0852d.f2757g.m4750f()).booleanValue() && ((Boolean) c0852d.f2759i.m4750f()).booleanValue() && c0852d.f2764n > 0 && System.currentTimeMillis() - c0852d.f2764n <= 2000;
    }

    /* renamed from: a */
    public final byte[] m1762a(int i) {
        synchronized (this.f2768r) {
            Bitmap bitmap = this.f2767q;
            if (bitmap == null) {
                return null;
            }
            if (bitmap.isRecycled()) {
                return null;
            }
            this.f2763m = System.currentTimeMillis();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            AbstractC1547i.m3504d("toByteArray(...)", byteArray);
            return byteArray;
        }
    }

    /* renamed from: c */
    public final C1606d m1763c() {
        return this.f2758h;
    }

    /* renamed from: d */
    public final void m1764d() {
        MediaProjection mediaProjection;
        Log.i("ScreenCaptureManager", "Stopping screen capture...");
        C2269v c2269v = this.f2757g;
        Boolean bool = Boolean.FALSE;
        c2269v.m4751g(bool);
        this.f2759i.m4751g(bool);
        this.f2761k = null;
        this.f2766p = 0;
        try {
            VirtualDisplay virtualDisplay = this.f2752b;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
        } catch (Exception e) {
            AbstractC2059a.m4319c("Error releasing virtual display: ", e.getMessage(), "ScreenCaptureManager");
        }
        this.f2752b = null;
        try {
            ImageReader imageReader = this.f2753c;
            if (imageReader != null) {
                imageReader.close();
            }
        } catch (Exception e3) {
            AbstractC2059a.m4319c("Error closing image reader: ", e3.getMessage(), "ScreenCaptureManager");
        }
        this.f2753c = null;
        try {
            C0851c c0851c = this.f2756f;
            if (c0851c != null && (mediaProjection = this.f2751a) != null) {
                mediaProjection.unregisterCallback(c0851c);
            }
        } catch (Exception e4) {
            AbstractC2059a.m4319c("Error unregistering projection callback: ", e4.getMessage(), "ScreenCaptureManager");
        }
        this.f2756f = null;
        try {
            MediaProjection mediaProjection2 = this.f2751a;
            if (mediaProjection2 != null) {
                mediaProjection2.stop();
            }
        } catch (Exception e5) {
            AbstractC2059a.m4319c("Error stopping media projection: ", e5.getMessage(), "ScreenCaptureManager");
        }
        this.f2751a = null;
        HandlerThread handlerThread = this.f2754d;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.f2754d = null;
        this.f2755e = null;
        synchronized (this.f2768r) {
            try {
                Bitmap bitmap = this.f2767q;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.f2767q = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        Log.i("ScreenCaptureManager", "Screen capture stopped cleanly");
    }
}
