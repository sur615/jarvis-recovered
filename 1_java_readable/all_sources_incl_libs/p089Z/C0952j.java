package p089Z;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p019E2.C0197c;
import p026G1.C0247h;
import p045M.RunnableC0455a;
import p051O.AbstractC0485e;
import p075U0.C0752e;
import p161s.C2013c;

/* renamed from: Z.j */
/* loaded from: classes.dex */
public final class C0952j {

    /* renamed from: j */
    public static final Object f3140j = new Object();

    /* renamed from: k */
    public static volatile C0952j f3141k;

    /* renamed from: a */
    public final ReentrantReadWriteLock f3142a;

    /* renamed from: b */
    public final C2013c f3143b;

    /* renamed from: c */
    public volatile int f3144c;

    /* renamed from: d */
    public final Handler f3145d;

    /* renamed from: e */
    public final C0948f f3146e;

    /* renamed from: f */
    public final InterfaceC0951i f3147f;

    /* renamed from: g */
    public final C0752e f3148g;

    /* renamed from: h */
    public final int f3149h;

    /* renamed from: i */
    public final C0946d f3150i;

    public C0952j(C0961s c0961s) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f3142a = reentrantReadWriteLock;
        this.f3144c = 3;
        InterfaceC0951i interfaceC0951i = (InterfaceC0951i) c0961s.f3138d;
        this.f3147f = interfaceC0951i;
        int i = c0961s.f3137c;
        this.f3149h = i;
        this.f3150i = (C0946d) c0961s.f3139e;
        this.f3145d = new Handler(Looper.getMainLooper());
        this.f3143b = new C2013c(0);
        this.f3148g = new C0752e();
        C0948f c0948f = new C0948f(this);
        this.f3146e = c0948f;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.f3144c = 0;
            } catch (Throwable th) {
                this.f3142a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m1966b() == 0) {
            try {
                interfaceC0951i.mo86a(new C0947e(c0948f));
            } catch (Throwable th2) {
                m1968d(th2);
            }
        }
    }

    /* renamed from: a */
    public static C0952j m1965a() {
        C0952j c0952j;
        synchronized (f3140j) {
            try {
                c0952j = f3141k;
                if (!(c0952j != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return c0952j;
    }

    /* renamed from: b */
    public final int m1966b() {
        this.f3142a.readLock().lock();
        try {
            return this.f3144c;
        } finally {
            this.f3142a.readLock().unlock();
        }
    }

    /* renamed from: c */
    public final void m1967c() {
        if (!(this.f3149h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (m1966b() == 1) {
            return;
        }
        this.f3142a.writeLock().lock();
        try {
            if (this.f3144c == 0) {
                return;
            }
            this.f3144c = 0;
            this.f3142a.writeLock().unlock();
            C0948f c0948f = this.f3146e;
            C0952j c0952j = c0948f.f3133a;
            try {
                c0952j.f3147f.mo86a(new C0947e(c0948f));
            } catch (Throwable th) {
                c0952j.m1968d(th);
            }
        } finally {
            this.f3142a.writeLock().unlock();
        }
    }

    /* renamed from: d */
    public final void m1968d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f3142a.writeLock().lock();
        try {
            this.f3144c = 2;
            arrayList.addAll(this.f3143b);
            this.f3143b.clear();
            this.f3142a.writeLock().unlock();
            this.f3145d.post(new RunnableC0455a(arrayList, this.f3144c, th));
        } catch (Throwable th2) {
            this.f3142a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009b A[Catch: all -> 0x007e, TryCatch #0 {all -> 0x007e, blocks: (B:67:0x0059, B:70:0x005e, B:72:0x0062, B:74:0x006f, B:29:0x008b, B:31:0x0095, B:33:0x0098, B:35:0x009b, B:37:0x00ab, B:39:0x00ae, B:44:0x00bd, B:47:0x00c4, B:49:0x00dc, B:27:0x0081), top: B:66:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dc A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #0 {all -> 0x007e, blocks: (B:67:0x0059, B:70:0x005e, B:72:0x0062, B:74:0x006f, B:29:0x008b, B:31:0x0095, B:33:0x0098, B:35:0x009b, B:37:0x00ab, B:39:0x00ae, B:44:0x00bd, B:47:0x00c4, B:49:0x00dc, B:27:0x0081), top: B:66:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence m1969e(CharSequence charSequence, int i, int i3) {
        int i4;
        int i5;
        C0968z c0968z;
        C0966x[] c0966xArr;
        if (!(m1966b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        AbstractC0485e.m1092a("start should be <= than end", i <= i3);
        C0968z c0968z2 = null;
        if (charSequence == null) {
            return null;
        }
        AbstractC0485e.m1092a("start should be < than charSequence length", i <= charSequence.length());
        AbstractC0485e.m1092a("end should be < than charSequence length", i3 <= charSequence.length());
        if (charSequence.length() == 0 || i == i3) {
            return charSequence;
        }
        C0247h c0247h = this.f3146e.f3134b;
        c0247h.getClass();
        boolean z2 = charSequence instanceof C0964v;
        if (z2) {
            ((C0964v) charSequence).m1978a();
        }
        if (!z2) {
            try {
                if (!(charSequence instanceof Spannable)) {
                    if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i3 + 1, C0966x.class) <= i3) {
                        c0968z2 = new C0968z();
                        c0968z2.f3187b = false;
                        c0968z2.f3188c = new SpannableString(charSequence);
                    }
                    if (c0968z2 != null && (c0966xArr = (C0966x[]) c0968z2.f3188c.getSpans(i, i3, C0966x.class)) != null && c0966xArr.length > 0) {
                        for (C0966x c0966x : c0966xArr) {
                            int spanStart = c0968z2.f3188c.getSpanStart(c0966x);
                            int spanEnd = c0968z2.f3188c.getSpanEnd(c0966x);
                            if (spanStart != i3) {
                                c0968z2.removeSpan(c0966x);
                            }
                            i = Math.min(spanStart, i);
                            i3 = Math.max(spanEnd, i3);
                        }
                    }
                    i4 = i;
                    i5 = i3;
                    if (i4 != i5 && i4 < charSequence.length()) {
                        c0968z = (C0968z) c0247h.m609u(charSequence, i4, i5, Integer.MAX_VALUE, false, new C0197c(c0968z2, 8, (C0752e) c0247h.f885b));
                        if (c0968z != null) {
                            if (!z2) {
                                return charSequence;
                            }
                            return charSequence;
                        }
                        Spannable spannable = c0968z.f3188c;
                        if (z2) {
                            ((C0964v) charSequence).m1979b();
                        }
                        return spannable;
                    }
                    return charSequence;
                }
            } finally {
                if (z2) {
                    ((C0964v) charSequence).m1979b();
                }
            }
        }
        c0968z2 = new C0968z((Spannable) charSequence);
        if (c0968z2 != null) {
            while (r1 < r5) {
            }
        }
        i4 = i;
        i5 = i3;
        if (i4 != i5) {
            c0968z = (C0968z) c0247h.m609u(charSequence, i4, i5, Integer.MAX_VALUE, false, new C0197c(c0968z2, 8, (C0752e) c0247h.f885b));
            if (c0968z != null) {
            }
        }
        return charSequence;
    }

    /* renamed from: f */
    public final void m1970f(AbstractC0950h abstractC0950h) {
        AbstractC0485e.m1095d("initCallback cannot be null", abstractC0950h);
        this.f3142a.writeLock().lock();
        try {
            if (this.f3144c != 1 && this.f3144c != 2) {
                this.f3143b.add(abstractC0950h);
                this.f3142a.writeLock().unlock();
            }
            this.f3145d.post(new RunnableC0455a(Arrays.asList(abstractC0950h), this.f3144c, (Throwable) null));
            this.f3142a.writeLock().unlock();
        } catch (Throwable th) {
            this.f3142a.writeLock().unlock();
            throw th;
        }
    }
}
