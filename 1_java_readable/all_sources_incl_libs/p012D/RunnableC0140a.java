package p012D;

import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C1010K;
import androidx.lifecycle.C1057x;
import androidx.lifecycle.EnumC1047n;
import androidx.room.InvalidationTracker;
import androidx.room.RoomSQLiteQuery;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.AbstractC1221e;
import com.jarvis.assistant.p104ui.settings.OverlayAvatarActivity;
import com.jarvis.assistant.p104ui.settings.PersonaActivity;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1555q;
import p004B.C0040j;
import p006B1.C0044a;
import p016E.AbstractC0172b;
import p017E0.C0182i;
import p024G.AbstractC0232g;
import p030H1.C0296c;
import p040K2.AbstractC0415l;
import p041L.AbstractC0427j;
import p043L1.C0435f;
import p043L1.C0437h;
import p045M.C0462h;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p084X0.C0882d;
import p084X0.C0887i;
import p086Y.C0919e;
import p089Z.C0960r;
import p092a.AbstractC0979a;
import p096b.DialogC1121p;
import p096b.ViewTreeObserverOnDrawListenerC1116k;
import p164t.AbstractC2059a;
import p170u1.AbstractC2197a;

/* renamed from: D.a */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0140a implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f598b;

    /* renamed from: c */
    public final /* synthetic */ Object f599c;

    public /* synthetic */ RunnableC0140a(int i, Object obj) {
        this.f598b = i;
        this.f599c = obj;
    }

    /* renamed from: a */
    private final void m303a() {
        int i;
        Exception e;
        C0437h c0437h = (C0437h) this.f599c;
        try {
            Process.setThreadPriority(-19);
        } catch (Exception unused) {
        }
        while (true) {
            int i3 = 0;
            while (((AtomicBoolean) c0437h.f1620a).get()) {
                try {
                    try {
                    } catch (InterruptedException unused2) {
                        return;
                    }
                } catch (Exception e3) {
                    i = i3;
                    e = e3;
                }
                if (((AtomicBoolean) c0437h.f1621b).get()) {
                    byte[] bArr = (byte[]) ((LinkedBlockingQueue) c0437h.f1626g).poll(20L, TimeUnit.MILLISECONDS);
                    if (bArr == null || bArr.length == 0) {
                        i3++;
                        if ((((AtomicBoolean) c0437h.f1628i).get() && i3 >= 8) || i3 >= 40) {
                            if (((AtomicBoolean) c0437h.f1621b).get()) {
                                ((AtomicBoolean) c0437h.f1621b).set(false);
                                ((C0296c) c0437h.f1622c).invoke(Boolean.FALSE);
                                ((C0044a) c0437h.f1623d).invoke(Float.valueOf(0.0f));
                            }
                        }
                    } else {
                        ((C0044a) c0437h.f1623d).invoke(Float.valueOf(AbstractC2197a.m4577b(bArr.length, bArr)));
                        c0437h.m1030e(bArr);
                    }
                } else {
                    byte[] bArr2 = (byte[]) ((LinkedBlockingQueue) c0437h.f1626g).poll(30L, TimeUnit.MILLISECONDS);
                    if (bArr2 != null && bArr2.length != 0) {
                        ((AtomicBoolean) c0437h.f1628i).set(false);
                        ((AtomicBoolean) c0437h.f1621b).set(true);
                        try {
                            ((C0296c) c0437h.f1622c).invoke(Boolean.TRUE);
                            synchronized (c0437h.f1625f) {
                                AudioTrack audioTrack = (AudioTrack) c0437h.f1624e;
                                if (audioTrack != null && audioTrack.getState() == 1 && audioTrack.getPlayState() != 3) {
                                    try {
                                        audioTrack.play();
                                    } catch (Exception e4) {
                                        Log.e("AudioPlayer", "Error calling play(): " + e4.getMessage());
                                    }
                                }
                            }
                            c0437h.m1030e(bArr2);
                            ((C0044a) c0437h.f1623d).invoke(Float.valueOf(AbstractC2197a.m4577b(bArr2.length, bArr2)));
                        } catch (Exception e5) {
                            e = e5;
                            i = 0;
                            AbstractC2059a.m4319c("Error in playback worker: ", e.getMessage(), "AudioPlayer");
                            i3 = i;
                        }
                    }
                }
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Application application;
        C0143d c0143d;
        switch (this.f598b) {
            case 0:
                Activity activity = (Activity) this.f599c;
                if (activity.isFinishing()) {
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 28) {
                    Class cls = AbstractC0144e.f609a;
                    activity.recreate();
                    return;
                }
                Class cls2 = AbstractC0144e.f609a;
                ?? r6 = 26;
                boolean z2 = i == 26 || i == 27;
                Method method = AbstractC0144e.f614f;
                if ((!z2 || method != null) && (AbstractC0144e.f613e != null || AbstractC0144e.f612d != null)) {
                    try {
                        Object obj2 = AbstractC0144e.f611c.get(activity);
                        if (obj2 != null && (obj = AbstractC0144e.f610b.get(activity)) != null) {
                            Application application2 = activity.getApplication();
                            C0143d c0143d2 = new C0143d(activity);
                            application2.registerActivityLifecycleCallbacks(c0143d2);
                            Handler handler = AbstractC0144e.f615g;
                            handler.post(new RunnableC0142c(c0143d2, 0, obj2));
                            try {
                                if (i == 26 || i == 27) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        r6 = handler;
                                        c0143d = c0143d2;
                                        application = application2;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        r6 = handler;
                                        c0143d = c0143d2;
                                        application = application2;
                                        r6.post(new RunnableC0142c(application, c0143d, 1, false));
                                        throw th;
                                    }
                                } else {
                                    r6 = handler;
                                    c0143d = c0143d2;
                                    application = application2;
                                    activity.recreate();
                                }
                                r6.post(new RunnableC0142c(application, c0143d, 1, false));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 1:
                ((CarouselLayoutManager) this.f599c).m3589n0();
                return;
            case 2:
                View view = (View) this.f599c;
                ((InputMethodManager) AbstractC0172b.m394b(view.getContext(), InputMethodManager.class)).showSoftInput(view, 1);
                return;
            case 3:
                int i3 = OverlayAvatarActivity.f4763E;
                ((C1555q) this.f599c).f5533b = true;
                return;
            case 4:
                int i4 = OverlayAvatarActivity.f4763E;
                OverlayAvatarActivity overlayAvatarActivity = (OverlayAvatarActivity) this.f599c;
                overlayAvatarActivity.getClass();
                OverlayAvatarActivity.m3142v(overlayAvatarActivity, OverlayAvatarActivity.m3144x().m788k());
                return;
            case 5:
                C0435f c0435f = ((PersonaActivity) this.f599c).f4768B;
                if (c0435f != null) {
                    c0435f.f1599r.scrollTo(0, 0);
                    return;
                } else {
                    AbstractC1547i.m3508h("binding");
                    throw null;
                }
            case 6:
                C0182i c0182i = (C0182i) this.f599c;
                c0182i.f664c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) c0182i.f666e;
                C0919e c0919e = sideSheetBehavior.f4302i;
                if (c0919e != null && c0919e.m1874f()) {
                    c0182i.m427a(c0182i.f663b);
                    return;
                } else {
                    if (sideSheetBehavior.f4301h == 2) {
                        sideSheetBehavior.m2631w(c0182i.f663b);
                        return;
                    }
                    return;
                }
            case Platform.AIX /* 7 */:
                try {
                    ((NotificationManager) this.f599c).cancel(8899);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case Platform.ANDROID /* 8 */:
                ((C0882d) this.f599c).m1794t(true);
                return;
            case Platform.GNU /* 9 */:
                C0887i c0887i = (C0887i) this.f599c;
                boolean isPopupShowing = c0887i.f2950h.isPopupShowing();
                c0887i.m1803t(isPopupShowing);
                c0887i.f2955m = isPopupShowing;
                return;
            case 10:
                ((TextInputLayout) this.f599c).f4358e.requestLayout();
                return;
            case Platform.NETBSD /* 11 */:
                C0960r c0960r = (C0960r) this.f599c;
                synchronized (c0960r.f3166e) {
                    try {
                        if (c0960r.f3170i == null) {
                            return;
                        }
                        try {
                            C0462h m1976c = c0960r.m1976c();
                            int i5 = m1976c.f1722e;
                            if (i5 == 2) {
                                synchronized (c0960r.f3166e) {
                                }
                            }
                            if (i5 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i5 + ")");
                            }
                            try {
                                int i6 = AbstractC0427j.f1498a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                C0752e c0752e = c0960r.f3165d;
                                Context context = c0960r.f3163b;
                                c0752e.getClass();
                                Typeface mo567l = AbstractC0232g.f828a.mo567l(context, new C0462h[]{m1976c}, 0);
                                MappedByteBuffer m1562I = AbstractC0730a.m1562I(c0960r.f3163b, m1976c.f1718a);
                                if (m1562I == null || mo567l == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    C0040j c0040j = new C0040j(mo567l, AbstractC0415l.m990x0(m1562I));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (c0960r.f3166e) {
                                        try {
                                            AbstractC0979a abstractC0979a = c0960r.f3170i;
                                            if (abstractC0979a != null) {
                                                abstractC0979a.mo1944J(c0040j);
                                            }
                                        } finally {
                                        }
                                    }
                                    c0960r.m1975b();
                                    return;
                                } finally {
                                    int i7 = AbstractC0427j.f1498a;
                                    Trace.endSection();
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            synchronized (c0960r.f3166e) {
                                try {
                                    AbstractC0979a abstractC0979a2 = c0960r.f3170i;
                                    if (abstractC0979a2 != null) {
                                        abstractC0979a2.mo1943G(th4);
                                    }
                                    c0960r.m1975b();
                                    return;
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
            case 12:
                C1010K c1010k = (C1010K) this.f599c;
                AbstractC1547i.m3505e("this$0", c1010k);
                int i8 = c1010k.f3576c;
                C1057x c1057x = c1010k.f3580g;
                if (i8 == 0) {
                    c1010k.f3577d = true;
                    c1057x.m2244d(EnumC1047n.ON_PAUSE);
                }
                if (c1010k.f3575b == 0 && c1010k.f3577d) {
                    c1057x.m2244d(EnumC1047n.ON_STOP);
                    c1010k.f3578e = true;
                    return;
                }
                return;
            case 13:
                ((InvalidationTracker) this.f599c).onAutoCloseCallback();
                return;
            case 14:
                ViewTreeObserverOnDrawListenerC1116k viewTreeObserverOnDrawListenerC1116k = (ViewTreeObserverOnDrawListenerC1116k) this.f599c;
                AbstractC1547i.m3505e("this$0", viewTreeObserverOnDrawListenerC1116k);
                Runnable runnable = viewTreeObserverOnDrawListenerC1116k.f3852c;
                if (runnable != null) {
                    runnable.run();
                    viewTreeObserverOnDrawListenerC1116k.f3852c = null;
                    return;
                }
                return;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                DialogC1121p.m2476a((DialogC1121p) this.f599c);
                return;
            case DLLCallback.DLL_FPTRS /* 16 */:
                ((AbstractC1221e) this.f599c).mo2666l();
                return;
            case 17:
                m303a();
                return;
            default:
                byte[] bArr = (byte[]) this.f599c;
                try {
                    AudioTrack build = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(16).setContentType(4).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(44100).setChannelMask(4).setEncoding(2).build()).setBufferSizeInBytes(bArr.length).setTransferMode(0).build();
                    AbstractC1547i.m3504d("build(...)", build);
                    build.write(bArr, 0, bArr.length);
                    build.play();
                    Thread.sleep((((bArr.length / 2) * 1000) / 44100) + 60);
                    try {
                        build.stop();
                        build.release();
                        return;
                    } catch (Exception unused3) {
                        return;
                    }
                } catch (Exception e) {
                    AbstractC2059a.m4319c("Error playing sound effect: ", e.getMessage(), "JarvisSoundEffects");
                    return;
                }
        }
    }
}
