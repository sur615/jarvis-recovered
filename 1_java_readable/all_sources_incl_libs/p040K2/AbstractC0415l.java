package p040K2;

import android.R;
import android.app.ActivityOptions;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.Trace;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.graphics.drawable.IconCompat;
import androidx.room.RoomDatabase;
import com.google.crypto.tink.shaded.protobuf.AbstractC1226A;
import com.google.crypto.tink.shaded.protobuf.AbstractC1229D;
import com.google.crypto.tink.shaded.protobuf.AbstractC1238M;
import com.google.crypto.tink.shaded.protobuf.AbstractC1259e;
import com.google.crypto.tink.shaded.protobuf.AbstractC1269j;
import com.google.crypto.tink.shaded.protobuf.AbstractC1281p;
import com.google.crypto.tink.shaded.protobuf.AbstractC1292u0;
import com.google.crypto.tink.shaded.protobuf.AbstractC1293v;
import com.google.crypto.tink.shaded.protobuf.C1231F;
import com.google.crypto.tink.shaded.protobuf.C1247W;
import com.google.crypto.tink.shaded.protobuf.C1257d;
import com.google.crypto.tink.shaded.protobuf.C1268i0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1228C;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1262f0;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1542d;
import kotlin.jvm.internal.InterfaceC1541c;
import p002A1.RunnableC0013j;
import p002A1.RunnableC0014k;
import p006B1.C0044a;
import p006B1.C0063t;
import p010C1.AbstractC0087a;
import p011C2.C0120g;
import p011C2.C0124k;
import p011C2.C0125l;
import p011C2.EnumC0139z;
import p012D.AbstractC0145f;
import p012D.AbstractC0150k;
import p012D.AbstractC0151l;
import p012D.AbstractC0152m;
import p012D.AbstractC0153n;
import p012D.AbstractC0154o;
import p012D.AbstractC0155p;
import p012D.AbstractC0156q;
import p012D.AbstractC0157r;
import p012D.AbstractC0158s;
import p012D.C0149j;
import p012D.C0159t;
import p012D.RunnableC0140a;
import p015D2.AbstractC0170c;
import p020F.AbstractC0200c;
import p020F.AbstractC0208k;
import p020F.AbstractC0214q;
import p020F.C0204g;
import p020F.C0209l;
import p020F.C0210m;
import p026G1.C0241b;
import p028H.AbstractC0267c;
import p045M.C0462h;
import p047M1.C0470c;
import p050N0.C0480a;
import p055P.AbstractC0510E;
import p055P.AbstractC0521P;
import p055P.AbstractC0532a0;
import p062Q2.C0685g;
import p062Q2.C0686h;
import p070S2.AbstractC0730a;
import p075U0.C0751d;
import p075U0.C0752e;
import p075U0.C0753f;
import p075U0.C0754g;
import p075U0.C0756i;
import p079V1.AbstractC0815g;
import p079V1.C0799A;
import p079V1.C0800B;
import p079V1.C0801C;
import p079V1.C0802D;
import p079V1.C0803E;
import p079V1.C0804F;
import p079V1.C0805G;
import p079V1.C0806H;
import p079V1.C0807I;
import p079V1.C0808J;
import p079V1.C0810b;
import p079V1.C0824p;
import p079V1.C0831w;
import p079V1.C0832x;
import p079V1.C0833y;
import p079V1.C0834z;
import p082W1.C0850b;
import p082W1.C0851c;
import p082W1.C0852d;
import p085X1.C0909e;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0931k;
import p088Y1.C0938r;
import p091Z1.C0975f;
import p091Z1.C0978i;
import p092a.AbstractC0979a;
import p093a0.C0981b;
import p102c1.AbstractC1184d;
import p111e2.C1391b;
import p115f2.AbstractC1398a;
import p119g2.AbstractC1407a;
import p141n.C1784L0;
import p146o0.InterfaceC1904h;
import p156q2.InterfaceC1958c;
import p161s.C2013c;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p164t.AbstractC2059a;
import p164t.AbstractFutureC2066h;
import p164t.C2062d;
import p164t.C2065g;
import p178w2.C2269v;

/* renamed from: K2.l */
/* loaded from: classes.dex */
public abstract class AbstractC0415l {

    /* renamed from: a */
    public static long f1483a;

    /* renamed from: b */
    public static Method f1484b;

    public AbstractC0415l() {
        new ConcurrentHashMap();
    }

    /* renamed from: A */
    public static int m926A(InterfaceC1262f0 interfaceC1262f0, int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        Object mo2761h = interfaceC1262f0.mo2761h();
        int m979p0 = m979p0(mo2761h, interfaceC1262f0, bArr, i3, i4, c1257d);
        interfaceC1262f0.mo2763j(mo2761h);
        c1257d.f4499c = mo2761h;
        interfaceC1228C.add(mo2761h);
        while (m979p0 < i4) {
            int m951T = m951T(bArr, m979p0, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            Object mo2761h2 = interfaceC1262f0.mo2761h();
            int m979p02 = m979p0(mo2761h2, interfaceC1262f0, bArr, m951T, i4, c1257d);
            interfaceC1262f0.mo2763j(mo2761h2);
            c1257d.f4499c = mo2761h2;
            interfaceC1228C.add(mo2761h2);
            m979p0 = m979p02;
        }
        return m979p0;
    }

    /* renamed from: A0 */
    public static AbstractC0407d m927A0(Context context, String str, String str2, Integer num, boolean z2) {
        AbstractC0407d c0803e;
        String str3;
        Object obj;
        AbstractC1547i.m3505e("recipientName", str);
        AbstractC1547i.m3505e("message", str2);
        if (m966h(context, "android.permission.READ_CONTACTS") != 0) {
            return C0804F.f2623f;
        }
        List<C0824p> m895x = AbstractC0407d.m895x(context, str);
        if (m895x.isEmpty()) {
            return new C0802D(str);
        }
        if (m895x.size() > 1) {
            Iterator it = m895x.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC2057r.m4316z0(((C0824p) obj).f2654a, AbstractC2049j.m4303h1(str).toString())) {
                    break;
                }
            }
            if (((C0824p) obj) == null) {
                ArrayList arrayList = new ArrayList(AbstractC0931k.m1935k0(m895x));
                for (C0824p c0824p : m895x) {
                    arrayList.add(c0824p.f2654a + " (" + c0824p.f2655b + ")");
                }
                return new C0806H(str, arrayList);
            }
        }
        C0824p c0824p2 = (C0824p) AbstractC0929i.m1918p0(m895x);
        String str4 = c0824p2.f2655b;
        StringBuilder sb = new StringBuilder();
        int length = str4.length();
        for (int i = 0; i < length; i++) {
            char charAt = str4.charAt(i);
            if (Character.isDigit(charAt) || charAt == '+') {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        StringBuilder sb3 = new StringBuilder();
        int length2 = sb2.length();
        for (int i3 = 0; i3 < length2; i3++) {
            char charAt2 = sb2.charAt(i3);
            if (Character.isDigit(charAt2)) {
                sb3.append(charAt2);
            }
        }
        String sb4 = sb3.toString();
        AbstractC1547i.m3504d("toString(...)", sb4);
        if (sb4.length() == 0) {
            return new C0803E(AbstractC0087a.m241n("No valid phone number digits for ", c0824p2.f2654a, "."));
        }
        if (sb4.length() == 10) {
            sb4 = "91".concat(sb4);
        } else if (AbstractC2057r.m4312D0(sb4, "0", false) && sb4.length() == 11) {
            String substring = sb4.substring(1);
            AbstractC1547i.m3504d("substring(...)", substring);
            sb4 = "91".concat(substring);
        }
        List m1714a = AbstractC0815g.m1714a(context, "WhatsApp");
        if ((m1714a.size() >= 2 || (!m1714a.isEmpty() && AbstractC0815g.m1715b(context, ((C0810b) m1714a.get(0)).f2635b))) && num == null) {
            return new C0805G(c0824p2.f2654a, m1714a.size() >= 2 ? m1714a.size() : 2);
        }
        if (!z2) {
            return new C0807I(c0824p2.f2654a, sb4, str2);
        }
        String str5 = "https://api.whatsapp.com/send?phone=" + sb4 + "&text=" + Uri.encode(str2);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str5));
        intent.addFlags(335544320);
        int intValue = (num != null ? num.intValue() : 1) - 1;
        C0810b c0810b = (m1714a.isEmpty() || intValue < 0 || intValue >= m1714a.size()) ? (C0810b) AbstractC0929i.m1919q0(m1714a) : (C0810b) m1714a.get(intValue);
        String str6 = c0810b != null ? c0810b.f2635b : (num != null && num.intValue() == 2) ? "com.whatsapp.w4b" : "com.whatsapp";
        intent.setPackage(str6);
        if ((num != null ? num.intValue() : 1) == 2 || (c0810b != null && c0810b.f2638e)) {
            intent.putExtra("multi_user_id", RoomDatabase.MAX_BIND_PARAMETER_CNT);
            intent.putExtra("userId", RoomDatabase.MAX_BIND_PARAMETER_CNT);
            intent.putExtra("clone_id", 1);
            intent.putExtra("vivo_clone_id", 1);
            intent.putExtra("is_clone_app", true);
            intent.putExtra("is_clone", true);
            intent.putExtra("clone_app", true);
        }
        try {
            try {
                m937G0(context, intent);
                C0752e c0752e = JarvisAccessibilityService.f4595v;
                JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
                if (jarvisAccessibilityService != null) {
                    Handler handler = new Handler(Looper.getMainLooper());
                    handler.postDelayed(new RunnableC0013j(jarvisAccessibilityService, handler), 500L);
                }
                if (c0810b == null || (str3 = c0810b.f2634a) == null) {
                    str3 = AbstractC2049j.m4276G0(str6, "w4b", false) ? "WhatsApp Business" : "WhatsApp";
                }
                return new C0808J(c0824p2.f2654a, sb4, str3);
            } catch (Exception unused) {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str5));
                intent2.addFlags(335544320);
                m937G0(context, intent2);
                C0752e c0752e2 = JarvisAccessibilityService.f4595v;
                JarvisAccessibilityService jarvisAccessibilityService2 = JarvisAccessibilityService.f4598y;
                if (jarvisAccessibilityService2 != null) {
                    Handler handler2 = new Handler(Looper.getMainLooper());
                    handler2.postDelayed(new RunnableC0013j(jarvisAccessibilityService2, handler2), 500L);
                }
                c0803e = new C0808J(c0824p2.f2654a, sb4, "WhatsApp");
                return c0803e;
            }
        } catch (Exception unused2) {
            c0803e = new C0803E("Could not launch WhatsApp. Is WhatsApp installed on your device?");
            return c0803e;
        }
    }

    /* renamed from: B */
    public static int m928B(byte[] bArr, int i, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1259e abstractC1259e = (AbstractC1259e) interfaceC1228C;
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a + m951T;
        while (m951T < i3) {
            m951T = m953V(bArr, m951T, c1257d);
            abstractC1259e.m2787h(c1257d.f4498b != 0);
        }
        if (m951T == i3) {
            return m951T;
        }
        throw C1231F.m2682g();
    }

    /* renamed from: C */
    public static int m929C(byte[] bArr, int i, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1281p abstractC1281p = (AbstractC1281p) interfaceC1228C;
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a + m951T;
        while (m951T < i3) {
            abstractC1281p.m2942h(Double.longBitsToDouble(m987v(m951T, bArr)));
            m951T += 8;
        }
        if (m951T == i3) {
            return m951T;
        }
        throw C1231F.m2682g();
    }

    /* renamed from: C0 */
    public static void m930C0(Window window, boolean z2) {
        if (Build.VERSION.SDK_INT >= 30) {
            AbstractC0532a0.m1245a(window, z2);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z2 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    /* renamed from: D */
    public static int m931D(byte[] bArr, int i, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1226A abstractC1226A = (AbstractC1226A) interfaceC1228C;
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a + m951T;
        while (m951T < i3) {
            abstractC1226A.m2671h(m984t(m951T, bArr));
            m951T += 4;
        }
        if (m951T == i3) {
            return m951T;
        }
        throw C1231F.m2682g();
    }

    /* renamed from: E */
    public static int m932E(byte[] bArr, int i, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1238M abstractC1238M = (AbstractC1238M) interfaceC1228C;
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a + m951T;
        while (m951T < i3) {
            abstractC1238M.m2691h(m987v(m951T, bArr));
            m951T += 8;
        }
        if (m951T == i3) {
            return m951T;
        }
        throw C1231F.m2682g();
    }

    /* renamed from: E0 */
    public static Set m933E0(Object obj) {
        Set singleton = Collections.singleton(obj);
        AbstractC1547i.m3504d("singleton(...)", singleton);
        return singleton;
    }

    /* renamed from: F */
    public static int m934F(byte[] bArr, int i, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1293v abstractC1293v = (AbstractC1293v) interfaceC1228C;
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a + m951T;
        while (m951T < i3) {
            abstractC1293v.m2983h(Float.intBitsToFloat(m984t(m951T, bArr)));
            m951T += 4;
        }
        if (m951T == i3) {
            return m951T;
        }
        throw C1231F.m2682g();
    }

    /* renamed from: F0 */
    public static void m935F0(View view, C0754g c0754g) {
        C0480a c0480a = c0754g.f2480b.f2464b;
        if (c0480a == null || !c0480a.f1770a) {
            return;
        }
        float f3 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            f3 += AbstractC0510E.m1150i((View) parent);
        }
        C0753f c0753f = c0754g.f2480b;
        if (c0753f.f2474l != f3) {
            c0753f.f2474l = f3;
            c0754g.m1651q();
        }
    }

    /* renamed from: G */
    public static int m936G(byte[] bArr, int i, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1226A abstractC1226A = (AbstractC1226A) interfaceC1228C;
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a + m951T;
        while (m951T < i3) {
            m951T = m951T(bArr, m951T, c1257d);
            abstractC1226A.m2671h(AbstractC1184d.m2514d(c1257d.f4497a));
        }
        if (m951T == i3) {
            return m951T;
        }
        throw C1231F.m2682g();
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0496 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0497 A[Catch: Exception -> 0x04b5, TryCatch #6 {Exception -> 0x04b5, blocks: (B:88:0x048d, B:91:0x04a2, B:95:0x0497, B:98:0x049e), top: B:87:0x048d }] */
    /* renamed from: G0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m937G0(Context context, Intent intent) {
        boolean z2;
        boolean z3;
        String str;
        String str2;
        Object component;
        NotificationManager notificationManager;
        ArrayList arrayList;
        CharSequence m310d;
        CharSequence m310d2;
        Bundle bundle;
        Notification.Builder m344a;
        int i;
        NotificationManager notificationManager2;
        Bundle bundle2;
        NotificationManager notificationManager3;
        int i3;
        AbstractC1547i.m3505e("context", context);
        intent.addFlags(335544320);
        C0752e c0752e = JarvisAccessibilityService.f4595v;
        JarvisAccessibilityService jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
        if (jarvisAccessibilityService != null) {
            try {
                jarvisAccessibilityService.startActivity(intent);
                Object component2 = intent.getComponent();
                if (component2 == null && (component2 = intent.getPackage()) == null) {
                    component2 = intent.getAction();
                }
                Log.d("ActivityLauncherHelper", "Launched activity via AccessibilityService: " + component2);
                return true;
            } catch (Exception e) {
                Log.w("ActivityLauncherHelper", "AccessibilityService.startActivity failed: " + e.getMessage());
            }
        }
        if (Settings.canDrawOverlays(context)) {
            try {
                context.startActivity(intent);
                Object component3 = intent.getComponent();
                if (component3 == null && (component3 = intent.getPackage()) == null) {
                    component3 = intent.getAction();
                }
                Log.d("ActivityLauncherHelper", "Launched activity via Overlay exemption: " + component3);
                return true;
            } catch (Exception e3) {
                Log.w("ActivityLauncherHelper", "Overlay-exempt context.startActivity failed: " + e3.getMessage());
            }
        }
        try {
            PendingIntent activity = PendingIntent.getActivity(context, (int) (System.currentTimeMillis() % 10000), intent, 201326592);
            if (Build.VERSION.SDK_INT >= 34) {
                ActivityOptions makeBasic = ActivityOptions.makeBasic();
                makeBasic.setPendingIntentBackgroundActivityStartMode(1);
                activity.send(context, 0, null, null, null, null, makeBasic.toBundle());
            } else {
                activity.send();
            }
            Object component4 = intent.getComponent();
            if (component4 == null && (component4 = intent.getPackage()) == null) {
                component4 = intent.getAction();
            }
            Log.d("ActivityLauncherHelper", "Launched activity via PendingIntent: " + component4);
            return true;
        } catch (Exception e4) {
            Log.w("ActivityLauncherHelper", "PendingIntent.send failed: " + e4.getMessage());
            try {
                Object systemService = context.getSystemService("notification");
                notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            } catch (Exception e5) {
                e = e5;
                z2 = false;
                z3 = true;
                str = "Launched activity via context.startActivity fallback: ";
                str2 = "ActivityLauncherHelper";
            }
            if (notificationManager == null) {
                z2 = false;
                z3 = true;
                str = "Launched activity via context.startActivity fallback: ";
                str2 = "ActivityLauncherHelper";
                context.startActivity(intent);
                component = intent.getComponent();
                if (component != null) {
                }
                Log.d(str2, str + component);
                return z3;
            }
            NotificationChannel notificationChannel = new NotificationChannel("jarvis_activity_launcher", "Jarvis Action Launcher", 4);
            notificationChannel.setSound(null, null);
            notificationChannel.enableVibration(false);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
            PendingIntent activity2 = PendingIntent.getActivity(context, (int) (System.currentTimeMillis() % 10000), intent, 201326592);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Notification notification = new Notification();
            try {
                notification.when = System.currentTimeMillis();
                notification.audioStreamType = -1;
                arrayList = new ArrayList();
                notification.icon = R.drawable.ic_btn_speak_now;
                m310d = AbstractC0145f.m310d("Opening App");
                m310d2 = AbstractC0145f.m310d("Jarvis executing action...");
                try {
                    notification.flags |= 128;
                    notification.flags |= 16;
                    new ArrayList();
                    bundle = new Bundle();
                    m344a = AbstractC0154o.m344a(context, "jarvis_activity_launcher");
                    str = "Launched activity via context.startActivity fallback: ";
                } catch (Exception e6) {
                    e = e6;
                    str = "Launched activity via context.startActivity fallback: ";
                }
            } catch (Exception e7) {
                e = e7;
                z3 = true;
                str = "Launched activity via context.startActivity fallback: ";
                str2 = "ActivityLauncherHelper";
            }
            try {
                try {
                    try {
                        m344a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(m310d).setContentText(m310d2).setContentInfo(null).setContentIntent(null).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(activity2, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
                        AbstractC0152m.m337b(m344a, null);
                        m344a.setSubText(null).setUsesChronometer(false).setPriority(2);
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            C0149j c0149j = (C0149j) it.next();
                            IconCompat iconCompat = c0149j.f619b;
                            IconCompat iconCompat2 = c0149j.f619b;
                            Notification.Action.Builder m336a = AbstractC0152m.m336a(iconCompat2 != null ? AbstractC0267c.m681c(iconCompat2, null) : null, c0149j.f622e, c0149j.f623f);
                            Bundle bundle3 = c0149j.f618a;
                            Bundle bundle4 = bundle3 != null ? new Bundle(bundle3) : new Bundle();
                            boolean z4 = c0149j.f620c;
                            bundle4.putBoolean("android.support.allowGeneratedReplies", z4);
                            int i4 = Build.VERSION.SDK_INT;
                            AbstractC0153n.m339a(m336a, z4);
                            bundle4.putInt("android.support.action.semanticAction", 0);
                            if (i4 >= 28) {
                                try {
                                    AbstractC0155p.m352b(m336a, 0);
                                } catch (Exception e8) {
                                    e = e8;
                                    z2 = false;
                                    str2 = "ActivityLauncherHelper";
                                    z3 = true;
                                    Log.w(str2, "FullScreenIntent notification launch failed: " + e.getMessage());
                                    try {
                                        context.startActivity(intent);
                                        component = intent.getComponent();
                                        if (component != null) {
                                        }
                                        Log.d(str2, str + component);
                                        return z3;
                                    } catch (Exception e9) {
                                        AbstractC2059a.m4320d("context.startActivity failed: ", e9.getMessage(), str2, e9);
                                        return z2;
                                    }
                                }
                            }
                            if (i4 >= 29) {
                                AbstractC0156q.m355c(m336a, false);
                            }
                            if (i4 >= 31) {
                                AbstractC0157r.m357a(m336a, false);
                            }
                            bundle4.putBoolean("android.support.action.showsUserInterface", c0149j.f621d);
                            AbstractC0150k.m321b(m336a, bundle4);
                            AbstractC0150k.m320a(m344a, AbstractC0150k.m323d(m336a));
                        }
                        i = Build.VERSION.SDK_INT;
                    } catch (Exception e10) {
                        e = e10;
                        z2 = false;
                    }
                } catch (Exception e11) {
                    e = e11;
                    str2 = "ActivityLauncherHelper";
                    z2 = false;
                    z3 = true;
                    Log.w(str2, "FullScreenIntent notification launch failed: " + e.getMessage());
                    context.startActivity(intent);
                    component = intent.getComponent();
                    if (component != null) {
                    }
                    Log.d(str2, str + component);
                    return z3;
                }
                try {
                    m344a.setShowWhen(true);
                    try {
                        AbstractC0150k.m328i(m344a, false);
                        AbstractC0150k.m326g(m344a, null);
                        AbstractC0150k.m329j(m344a, null);
                        AbstractC0150k.m327h(m344a, false);
                        AbstractC0151l.m331b(m344a, "alarm");
                        AbstractC0151l.m332c(m344a, 0);
                        AbstractC0151l.m335f(m344a, 0);
                        AbstractC0151l.m333d(m344a, null);
                        AbstractC0151l.m334e(m344a, notification.sound, notification.audioAttributes);
                        if (i < 28) {
                            ArrayList arrayList5 = new ArrayList(arrayList3.size());
                            Iterator it2 = arrayList3.iterator();
                            if (it2.hasNext()) {
                                it2.next().getClass();
                                throw new ClassCastException();
                            }
                            C2013c c2013c = new C2013c(arrayList.size() + arrayList5.size());
                            c2013c.addAll(arrayList5);
                            c2013c.addAll(arrayList);
                            arrayList = new ArrayList(c2013c);
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                AbstractC0151l.m330a(m344a, (String) it3.next());
                            }
                        }
                        if (arrayList4.size() > 0) {
                            bundle2 = new Bundle();
                            Bundle bundle5 = bundle2.getBundle("android.car.EXTENSIONS");
                            if (bundle5 == null) {
                                bundle5 = new Bundle();
                            }
                            Bundle bundle6 = new Bundle(bundle5);
                            Bundle bundle7 = new Bundle();
                            int i5 = 0;
                            while (i5 < arrayList4.size()) {
                                String num = Integer.toString(i5);
                                C0149j c0149j2 = (C0149j) arrayList4.get(i5);
                                Bundle bundle8 = new Bundle();
                                ArrayList arrayList6 = arrayList4;
                                IconCompat iconCompat3 = c0149j2.f619b;
                                IconCompat iconCompat4 = c0149j2.f619b;
                                if (iconCompat4 != null) {
                                    i3 = iconCompat4.m2172b();
                                    notificationManager3 = notificationManager;
                                } else {
                                    notificationManager3 = notificationManager;
                                    i3 = 0;
                                }
                                bundle8.putInt("icon", i3);
                                bundle8.putCharSequence("title", c0149j2.f622e);
                                bundle8.putParcelable("actionIntent", c0149j2.f623f);
                                Bundle bundle9 = c0149j2.f618a;
                                Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                                bundle10.putBoolean("android.support.allowGeneratedReplies", c0149j2.f620c);
                                bundle8.putBundle("extras", bundle10);
                                bundle8.putParcelableArray("remoteInputs", null);
                                bundle8.putBoolean("showsUserInterface", c0149j2.f621d);
                                bundle8.putInt("semanticAction", 0);
                                bundle7.putBundle(num, bundle8);
                                i5++;
                                arrayList4 = arrayList6;
                                notificationManager = notificationManager3;
                            }
                            notificationManager2 = notificationManager;
                            bundle5.putBundle("invisible_actions", bundle7);
                            bundle6.putBundle("invisible_actions", bundle7);
                            bundle2.putBundle("android.car.EXTENSIONS", bundle5);
                            bundle.putBundle("android.car.EXTENSIONS", bundle6);
                        } else {
                            notificationManager2 = notificationManager;
                            bundle2 = null;
                        }
                        int i6 = Build.VERSION.SDK_INT;
                        m344a.setExtras(bundle2);
                        AbstractC0153n.m343e(m344a, null);
                        z2 = false;
                        try {
                            AbstractC0154o.m345b(m344a, 0);
                            AbstractC0154o.m348e(m344a, null);
                            AbstractC0154o.m349f(m344a, null);
                            AbstractC0154o.m350g(m344a, 3000L);
                            AbstractC0154o.m347d(m344a, 0);
                            if (!TextUtils.isEmpty("jarvis_activity_launcher")) {
                                m344a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                            }
                            if (i6 >= 28) {
                                Iterator it4 = arrayList3.iterator();
                                if (it4.hasNext()) {
                                    it4.next().getClass();
                                    throw new ClassCastException();
                                }
                            }
                            if (i6 >= 29) {
                                AbstractC0156q.m353a(m344a, true);
                                AbstractC0156q.m354b(m344a, null);
                            }
                            Notification build = m344a.build();
                            AbstractC1547i.m3504d("build(...)", build);
                            NotificationManager notificationManager4 = notificationManager2;
                            notificationManager4.notify(8899, build);
                            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0140a(7, notificationManager4), 1500L);
                            str2 = "ActivityLauncherHelper";
                        } catch (Exception e12) {
                            e = e12;
                            str2 = "ActivityLauncherHelper";
                            z3 = true;
                            Log.w(str2, "FullScreenIntent notification launch failed: " + e.getMessage());
                            context.startActivity(intent);
                            component = intent.getComponent();
                            if (component != null && (component = intent.getPackage()) == null) {
                                component = intent.getAction();
                            }
                            Log.d(str2, str + component);
                            return z3;
                        }
                        try {
                            Log.d(str2, "Triggered activity launch via FullScreenIntent notification");
                            return true;
                        } catch (Exception e13) {
                            e = e13;
                            z3 = true;
                            Log.w(str2, "FullScreenIntent notification launch failed: " + e.getMessage());
                            context.startActivity(intent);
                            component = intent.getComponent();
                            if (component != null) {
                                component = intent.getAction();
                            }
                            Log.d(str2, str + component);
                            return z3;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        z2 = false;
                    }
                } catch (Exception e15) {
                    e = e15;
                    z3 = true;
                    str2 = "ActivityLauncherHelper";
                    z2 = false;
                    Log.w(str2, "FullScreenIntent notification launch failed: " + e.getMessage());
                    context.startActivity(intent);
                    component = intent.getComponent();
                    if (component != null) {
                    }
                    Log.d(str2, str + component);
                    return z3;
                }
            } catch (Exception e16) {
                e = e16;
                str2 = "ActivityLauncherHelper";
                z2 = false;
                z3 = true;
                Log.w(str2, "FullScreenIntent notification launch failed: " + e.getMessage());
                context.startActivity(intent);
                component = intent.getComponent();
                if (component != null) {
                }
                Log.d(str2, str + component);
                return z3;
            }
        }
    }

    /* renamed from: H */
    public static int m938H(byte[] bArr, int i, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1238M abstractC1238M = (AbstractC1238M) interfaceC1228C;
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a + m951T;
        while (m951T < i3) {
            m951T = m953V(bArr, m951T, c1257d);
            abstractC1238M.m2691h(AbstractC1184d.m2515e(c1257d.f4498b));
        }
        if (m951T == i3) {
            return m951T;
        }
        throw C1231F.m2682g();
    }

    /* renamed from: H0 */
    public static boolean m939H0(MediaProjection mediaProjection, DisplayMetrics displayMetrics) {
        C0470c c0470c;
        JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
        if (jarvisConversationService == null) {
            mediaProjection.stop();
            return false;
        }
        if (!((Boolean) JarvisConversationService.f4621D0.m4750f()).booleanValue() || (c0470c = jarvisConversationService.f4683i) == null || !c0470c.m1047d()) {
            mediaProjection.stop();
            return false;
        }
        final C0852d m1631p = C0852d.f2749s.m1631p();
        m1631p.f2762l = new C0241b(1);
        C0044a c0044a = new C0044a(3);
        C2269v c2269v = m1631p.f2757g;
        if (((Boolean) c2269v.m4750f()).booleanValue()) {
            Log.w("ScreenCaptureManager", "Screen capture is already active");
            return false;
        }
        m1631p.f2751a = mediaProjection;
        m1631p.f2761k = c0044a;
        m1631p.f2766p = 0;
        int i = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        int i4 = displayMetrics.densityDpi;
        float max = 768.0f / Math.max(i, i3);
        if (max > 1.0f) {
            max = 1.0f;
        }
        final int i5 = ((int) (i * max)) & (-2);
        final int i6 = ((int) (i3 * max)) & (-2);
        Log.i("ScreenCaptureManager", "Starting screen capture: " + i5 + "x" + i6 + " (orig: " + i + "x" + i3 + ") at density " + i4);
        HandlerThread handlerThread = new HandlerThread("JarvisScreenCaptureThread");
        handlerThread.start();
        m1631p.f2754d = handlerThread;
        HandlerThread handlerThread2 = m1631p.f2754d;
        AbstractC1547i.m3502b(handlerThread2);
        m1631p.f2755e = new Handler(handlerThread2.getLooper());
        C0851c c0851c = new C0851c(m1631p);
        m1631p.f2756f = c0851c;
        try {
            mediaProjection.registerCallback(c0851c, m1631p.f2755e);
            ImageReader newInstance = ImageReader.newInstance(i5, i6, 1, 2);
            m1631p.f2753c = newInstance;
            if (newInstance != null) {
                newInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: W1.a
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) {
                        C0852d c0852d = C0852d.this;
                        int i7 = i5;
                        int i8 = i6;
                        AbstractC1547i.m3502b(imageReader);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - c0852d.f2764n < 500 && c0852d.f2767q != null) {
                            Image acquireLatestImage = imageReader.acquireLatestImage();
                            if (acquireLatestImage != null) {
                                acquireLatestImage.close();
                                return;
                            }
                            return;
                        }
                        Image image = null;
                        try {
                            try {
                                image = imageReader.acquireLatestImage();
                            } catch (Exception e) {
                                Log.e("ScreenCaptureManager", "Error acquiring image frame: " + e.getMessage(), e);
                                if (0 == 0) {
                                    return;
                                }
                            }
                            if (image == null) {
                                return;
                            }
                            Image.Plane[] planes = image.getPlanes();
                            AbstractC1547i.m3502b(planes);
                            if (planes.length != 0) {
                                ByteBuffer buffer = planes[0].getBuffer();
                                AbstractC1547i.m3504d("getBuffer(...)", buffer);
                                int pixelStride = planes[0].getPixelStride();
                                int rowStride = planes[0].getRowStride();
                                int i9 = pixelStride * i7;
                                int i10 = rowStride - i9;
                                Bitmap createBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                                AbstractC1547i.m3504d("createBitmap(...)", createBitmap);
                                if (i10 != 0 || buffer.remaining() < i7 * i8 * pixelStride) {
                                    byte[] bArr = new byte[i9];
                                    ByteBuffer allocate = ByteBuffer.allocate(i7 * i8 * 4);
                                    int min = Math.min(i8, image.getHeight());
                                    for (int i11 = 0; i11 < min; i11++) {
                                        int i12 = i11 * rowStride;
                                        if (i12 + i9 <= buffer.capacity()) {
                                            buffer.position(i12);
                                            buffer.get(bArr, 0, i9);
                                            allocate.put(bArr, 0, i9);
                                        }
                                    }
                                    allocate.rewind();
                                    createBitmap.copyPixelsFromBuffer(allocate);
                                } else {
                                    buffer.position(0);
                                    createBitmap.copyPixelsFromBuffer(buffer);
                                }
                                synchronized (c0852d.f2768r) {
                                    try {
                                        Bitmap bitmap = c0852d.f2767q;
                                        c0852d.f2767q = createBitmap;
                                        if (bitmap != null) {
                                            bitmap.recycle();
                                        }
                                        c0852d.f2764n = currentTimeMillis;
                                    } finally {
                                    }
                                }
                                c0852d.f2759i.m4751g(Boolean.TRUE);
                                if (currentTimeMillis - c0852d.f2763m >= c0852d.f2765o) {
                                    c0852d.f2763m = currentTimeMillis;
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    createBitmap.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    AbstractC1547i.m3504d("toByteArray(...)", byteArray);
                                    int i13 = c0852d.f2766p + 1;
                                    c0852d.f2766p = i13;
                                    if (i13 % 10 == 1) {
                                        Log.i("ScreenCaptureManager", "Streamed frame #" + i13 + " to Gemini (" + (byteArray.length / 1024) + " KB, " + createBitmap.getWidth() + "x" + createBitmap.getHeight() + ")");
                                    }
                                    C0044a c0044a2 = c0852d.f2761k;
                                    if (c0044a2 != null) {
                                        c0044a2.invoke(byteArray);
                                    }
                                }
                            }
                            image.close();
                        } catch (Throwable th) {
                            if (0 != 0) {
                                image.close();
                            }
                            throw th;
                        }
                    }
                }, m1631p.f2755e);
            }
            ImageReader imageReader = m1631p.f2753c;
            VirtualDisplay createVirtualDisplay = mediaProjection.createVirtualDisplay("JarvisScreenMirror", i5, i6, i4, 16, imageReader != null ? imageReader.getSurface() : null, new C0850b(), m1631p.f2755e);
            if (createVirtualDisplay == null) {
                throw new IllegalStateException("Android did not create a screen capture display");
            }
            m1631p.f2752b = createVirtualDisplay;
            m1631p.f2759i.m4751g(Boolean.FALSE);
            c2269v.m4751g(Boolean.TRUE);
            Log.i("ScreenCaptureManager", "Screen capture display started; waiting for first frame");
            return true;
        } catch (Exception e) {
            Log.e("ScreenCaptureManager", "Could not start screen capture: " + e.getMessage(), e);
            m1631p.m1764d();
            return false;
        }
    }

    /* renamed from: I */
    public static int m940I(byte[] bArr, int i, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1226A abstractC1226A = (AbstractC1226A) interfaceC1228C;
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a + m951T;
        while (m951T < i3) {
            m951T = m951T(bArr, m951T, c1257d);
            abstractC1226A.m2671h(c1257d.f4497a);
        }
        if (m951T == i3) {
            return m951T;
        }
        throw C1231F.m2682g();
    }

    /* renamed from: I0 */
    public static void m941I0(C0685g c0685g, byte[] bArr) {
        long j;
        AbstractC1547i.m3505e("cursor", c0685g);
        AbstractC1547i.m3505e("key", bArr);
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = c0685g.f2302f;
            int i3 = c0685g.f2303g;
            int i4 = c0685g.f2304h;
            if (bArr2 != null) {
                while (i3 < i4) {
                    int i5 = i % length;
                    bArr2[i3] = (byte) (bArr2[i3] ^ bArr[i5]);
                    i3++;
                    i = i5 + 1;
                }
            }
            long j3 = c0685g.f2301e;
            C0686h c0686h = c0685g.f2298b;
            AbstractC1547i.m3502b(c0686h);
            if (j3 == c0686h.f2306c) {
                throw new IllegalStateException("no more bytes");
            }
            j = c0685g.f2301e;
        } while (c0685g.m1457b(j == -1 ? 0L : j + (c0685g.f2304h - c0685g.f2303g)) != -1);
    }

    /* renamed from: J */
    public static int m942J(byte[] bArr, int i, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1238M abstractC1238M = (AbstractC1238M) interfaceC1228C;
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a + m951T;
        while (m951T < i3) {
            m951T = m953V(bArr, m951T, c1257d);
            abstractC1238M.m2691h(c1257d.f4498b);
        }
        if (m951T == i3) {
            return m951T;
        }
        throw C1231F.m2682g();
    }

    /* renamed from: K */
    public static int m943K(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1226A abstractC1226A = (AbstractC1226A) interfaceC1228C;
        int m951T = m951T(bArr, i3, c1257d);
        abstractC1226A.m2671h(AbstractC1184d.m2514d(c1257d.f4497a));
        while (m951T < i4) {
            int m951T2 = m951T(bArr, m951T, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            m951T = m951T(bArr, m951T2, c1257d);
            abstractC1226A.m2671h(AbstractC1184d.m2514d(c1257d.f4497a));
        }
        return m951T;
    }

    /* renamed from: L */
    public static int m944L(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1238M abstractC1238M = (AbstractC1238M) interfaceC1228C;
        int m953V = m953V(bArr, i3, c1257d);
        abstractC1238M.m2691h(AbstractC1184d.m2515e(c1257d.f4498b));
        while (m953V < i4) {
            int m951T = m951T(bArr, m953V, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            m953V = m953V(bArr, m951T, c1257d);
            abstractC1238M.m2691h(AbstractC1184d.m2515e(c1257d.f4498b));
        }
        return m953V;
    }

    /* renamed from: M */
    public static int m945M(byte[] bArr, int i, C1257d c1257d) {
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a;
        if (i3 < 0) {
            throw C1231F.m2680e();
        }
        if (i3 == 0) {
            c1257d.f4499c = GeminiConstants.RELEASE_API_KEY;
            return m951T;
        }
        c1257d.f4499c = new String(bArr, m951T, i3, AbstractC1229D.f4444a);
        return m951T + i3;
    }

    /* renamed from: N */
    public static int m946N(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        int m951T = m951T(bArr, i3, c1257d);
        int i5 = c1257d.f4497a;
        if (i5 < 0) {
            throw C1231F.m2680e();
        }
        if (i5 == 0) {
            interfaceC1228C.add(GeminiConstants.RELEASE_API_KEY);
        } else {
            interfaceC1228C.add(new String(bArr, m951T, i5, AbstractC1229D.f4444a));
            m951T += i5;
        }
        while (m951T < i4) {
            int m951T2 = m951T(bArr, m951T, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            m951T = m951T(bArr, m951T2, c1257d);
            int i6 = c1257d.f4497a;
            if (i6 < 0) {
                throw C1231F.m2680e();
            }
            if (i6 == 0) {
                interfaceC1228C.add(GeminiConstants.RELEASE_API_KEY);
            } else {
                interfaceC1228C.add(new String(bArr, m951T, i6, AbstractC1229D.f4444a));
                m951T += i6;
            }
        }
        return m951T;
    }

    /* renamed from: O */
    public static int m947O(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        int m951T = m951T(bArr, i3, c1257d);
        int i5 = c1257d.f4497a;
        if (i5 < 0) {
            throw C1231F.m2680e();
        }
        if (i5 == 0) {
            interfaceC1228C.add(GeminiConstants.RELEASE_API_KEY);
        } else {
            int i6 = m951T + i5;
            if (AbstractC1292u0.f4575a.mo1005t0(m951T, i6, bArr) != 0) {
                throw C1231F.m2677b();
            }
            interfaceC1228C.add(new String(bArr, m951T, i5, AbstractC1229D.f4444a));
            m951T = i6;
        }
        while (m951T < i4) {
            int m951T2 = m951T(bArr, m951T, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            m951T = m951T(bArr, m951T2, c1257d);
            int i7 = c1257d.f4497a;
            if (i7 < 0) {
                throw C1231F.m2680e();
            }
            if (i7 == 0) {
                interfaceC1228C.add(GeminiConstants.RELEASE_API_KEY);
            } else {
                int i8 = m951T + i7;
                if (AbstractC1292u0.f4575a.mo1005t0(m951T, i8, bArr) != 0) {
                    throw C1231F.m2677b();
                }
                interfaceC1228C.add(new String(bArr, m951T, i7, AbstractC1229D.f4444a));
                m951T = i8;
            }
        }
        return m951T;
    }

    /* renamed from: P */
    public static int m948P(byte[] bArr, int i, C1257d c1257d) {
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a;
        if (i3 < 0) {
            throw C1231F.m2680e();
        }
        if (i3 == 0) {
            c1257d.f4499c = GeminiConstants.RELEASE_API_KEY;
            return m951T;
        }
        c1257d.f4499c = AbstractC1292u0.f4575a.mo998R(m951T, i3, bArr);
        return m951T + i3;
    }

    /* renamed from: Q */
    public static int m949Q(int i, byte[] bArr, int i3, int i4, C1268i0 c1268i0, C1257d c1257d) {
        if ((i >>> 3) == 0) {
            throw C1231F.m2676a();
        }
        int i5 = i & 7;
        if (i5 == 0) {
            int m953V = m953V(bArr, i3, c1257d);
            c1268i0.m2846d(i, Long.valueOf(c1257d.f4498b));
            return m953V;
        }
        if (i5 == 1) {
            c1268i0.m2846d(i, Long.valueOf(m987v(i3, bArr)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int m951T = m951T(bArr, i3, c1257d);
            int i6 = c1257d.f4497a;
            if (i6 < 0) {
                throw C1231F.m2680e();
            }
            if (i6 > bArr.length - m951T) {
                throw C1231F.m2682g();
            }
            if (i6 == 0) {
                c1268i0.m2846d(i, AbstractC1269j.f4524c);
            } else {
                c1268i0.m2846d(i, AbstractC1269j.m2849h(m951T, i6, bArr));
            }
            return m951T + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw C1231F.m2676a();
            }
            c1268i0.m2846d(i, Integer.valueOf(m984t(i3, bArr)));
            return i3 + 4;
        }
        C1268i0 m2843c = C1268i0.m2843c();
        int i7 = (i & (-8)) | 4;
        int i8 = 0;
        while (true) {
            if (i3 >= i4) {
                break;
            }
            int m951T2 = m951T(bArr, i3, c1257d);
            int i9 = c1257d.f4497a;
            if (i9 == i7) {
                i8 = i9;
                i3 = m951T2;
                break;
            }
            i8 = i9;
            i3 = m949Q(i9, bArr, m951T2, i4, m2843c, c1257d);
        }
        if (i3 > i4 || i8 != i7) {
            throw C1231F.m2681f();
        }
        c1268i0.m2846d(i, m2843c);
        return i3;
    }

    /* renamed from: S */
    public static int m950S(int i, byte[] bArr, int i3, C1257d c1257d) {
        int i4 = i & 127;
        int i5 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            c1257d.f4497a = i4 | (b3 << 7);
            return i5;
        }
        int i6 = i4 | ((b3 & Byte.MAX_VALUE) << 7);
        int i7 = i3 + 2;
        byte b4 = bArr[i5];
        if (b4 >= 0) {
            c1257d.f4497a = i6 | (b4 << 14);
            return i7;
        }
        int i8 = i6 | ((b4 & Byte.MAX_VALUE) << 14);
        int i9 = i3 + 3;
        byte b5 = bArr[i7];
        if (b5 >= 0) {
            c1257d.f4497a = i8 | (b5 << 21);
            return i9;
        }
        int i10 = i8 | ((b5 & Byte.MAX_VALUE) << 21);
        int i11 = i3 + 4;
        byte b6 = bArr[i9];
        if (b6 >= 0) {
            c1257d.f4497a = i10 | (b6 << 28);
            return i11;
        }
        int i12 = i10 | ((b6 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                c1257d.f4497a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    /* renamed from: T */
    public static int m951T(byte[] bArr, int i, C1257d c1257d) {
        int i3 = i + 1;
        byte b3 = bArr[i];
        if (b3 < 0) {
            return m950S(b3, bArr, i3, c1257d);
        }
        c1257d.f4497a = b3;
        return i3;
    }

    /* renamed from: U */
    public static int m952U(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1226A abstractC1226A = (AbstractC1226A) interfaceC1228C;
        int m951T = m951T(bArr, i3, c1257d);
        abstractC1226A.m2671h(c1257d.f4497a);
        while (m951T < i4) {
            int m951T2 = m951T(bArr, m951T, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            m951T = m951T(bArr, m951T2, c1257d);
            abstractC1226A.m2671h(c1257d.f4497a);
        }
        return m951T;
    }

    /* renamed from: V */
    public static int m953V(byte[] bArr, int i, C1257d c1257d) {
        int i3 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            c1257d.f4498b = j;
            return i3;
        }
        int i4 = i + 2;
        byte b3 = bArr[i3];
        long j3 = (j & 127) | ((b3 & Byte.MAX_VALUE) << 7);
        int i5 = 7;
        while (b3 < 0) {
            int i6 = i4 + 1;
            i5 += 7;
            j3 |= (r10 & Byte.MAX_VALUE) << i5;
            b3 = bArr[i4];
            i4 = i6;
        }
        c1257d.f4498b = j3;
        return i4;
    }

    /* renamed from: W */
    public static int m954W(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1238M abstractC1238M = (AbstractC1238M) interfaceC1228C;
        int m953V = m953V(bArr, i3, c1257d);
        abstractC1238M.m2691h(c1257d.f4498b);
        while (m953V < i4) {
            int m951T = m951T(bArr, m953V, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            m953V = m953V(bArr, m951T, c1257d);
            abstractC1238M.m2691h(c1257d.f4498b);
        }
        return m953V;
    }

    /* renamed from: Y */
    public static final C1391b m955Y(Enum[] enumArr) {
        AbstractC1547i.m3505e("entries", enumArr);
        return new C1391b(enumArr);
    }

    /* renamed from: a */
    public static void m956a(Throwable th, Throwable th2) {
        AbstractC1547i.m3505e("<this>", th);
        AbstractC1547i.m3505e("exception", th2);
        if (th != th2) {
            Integer num = AbstractC1407a.f5143a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC1398a.f5101a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* renamed from: a0 */
    public static C0063t m957a0(String str) {
        boolean find;
        AbstractC1547i.m3505e("utterance", str);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        String obj = AbstractC2049j.m4303h1(lowerCase).toString();
        List list = C0063t.f276f;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            String str2 = (String) obj2;
            int i = 0;
            while (true) {
                if (i >= str2.length()) {
                    String quote = Pattern.quote(str2);
                    AbstractC1547i.m3504d("quote(...)", quote);
                    String str3 = "(?<![\\p{L}\\p{N}])" + quote + "(?![\\p{L}\\p{N}])";
                    AbstractC1547i.m3505e("pattern", str3);
                    Pattern compile = Pattern.compile(str3);
                    AbstractC1547i.m3504d("compile(...)", compile);
                    AbstractC1547i.m3505e("input", obj);
                    find = compile.matcher(obj).find();
                    break;
                }
                if (AbstractC0730a.m1558E(str2.charAt(i))) {
                    find = AbstractC2049j.m4276G0(obj, str2, false);
                    break;
                }
                i++;
            }
            if (find) {
                arrayList.add(obj2);
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        return new C0063t(str, !isEmpty, arrayList, !isEmpty ? 40 : 25);
    }

    /* renamed from: b */
    public static void m958b(InterfaceC1904h interfaceC1904h, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                interfaceC1904h.bindNull(i);
            } else if (obj instanceof byte[]) {
                interfaceC1904h.bindBlob(i, (byte[]) obj);
            } else if (obj instanceof Float) {
                interfaceC1904h.bindDouble(i, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                interfaceC1904h.bindDouble(i, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                interfaceC1904h.bindLong(i, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                interfaceC1904h.bindLong(i, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                interfaceC1904h.bindLong(i, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                interfaceC1904h.bindLong(i, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                interfaceC1904h.bindString(i, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                interfaceC1904h.bindLong(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0125l m959b0(SSLSession sSLSession) {
        List list;
        Certificate[] localCertificates;
        Certificate[] peerCertificates;
        List list2 = C0938r.f3124b;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        C0120g m262c = C0120g.f421b.m262c(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        EnumC0139z m1593u = AbstractC0730a.m1593u(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        if (peerCertificates != null) {
            list = AbstractC0170c.m375l(Arrays.copyOf(peerCertificates, peerCertificates.length));
            localCertificates = sSLSession.getLocalCertificates();
            if (localCertificates != null) {
                list2 = AbstractC0170c.m375l(Arrays.copyOf(localCertificates, localCertificates.length));
            }
            return new C0125l(m1593u, m262c, list2, new C0124k(0, list));
        }
        list = list2;
        localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
        }
        return new C0125l(m1593u, m262c, list2, new C0124k(0, list));
    }

    /* renamed from: c */
    public static C0978i m960c(C0978i c0978i) {
        C0975f c0975f = c0978i.f3226b;
        c0975f.m2007b();
        return c0975f.f3217j > 0 ? c0978i : C0978i.f3225c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0047, code lost:
    
        if (r5.f742c == r8.hashCode()) goto L21;
     */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList m961c0(Context context, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0209l c0209l;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        C0210m c0210m = new C0210m(resources, theme);
        synchronized (AbstractC0214q.f753c) {
            try {
                SparseArray sparseArray = (SparseArray) AbstractC0214q.f752b.get(c0210m);
                colorStateList = null;
                if (sparseArray != null && sparseArray.size() > 0 && (c0209l = (C0209l) sparseArray.get(i)) != null) {
                    if (c0209l.f741b.equals(resources.getConfiguration())) {
                        if (theme == null) {
                            if (c0209l.f742c != 0) {
                            }
                            colorStateList2 = c0209l.f740a;
                        }
                        if (theme != null) {
                        }
                    }
                    sparseArray.remove(i);
                }
                colorStateList2 = null;
            } finally {
            }
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = AbstractC0214q.f751a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateList = AbstractC0200c.m508a(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateList == null) {
            return AbstractC0208k.m520b(resources, i, theme);
        }
        synchronized (AbstractC0214q.f753c) {
            try {
                WeakHashMap weakHashMap = AbstractC0214q.f752b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(c0210m);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(c0210m, sparseArray2);
                }
                sparseArray2.append(i, new C0209l(colorStateList, c0210m.f743a.getConfiguration(), theme));
            } finally {
            }
        }
        return colorStateList;
    }

    /* renamed from: d0 */
    public static Drawable m962d0(Context context, int i) {
        return C1784L0.m4033b().m4036c(context, i);
    }

    /* renamed from: f0 */
    public static final Class m963f0(C1542d c1542d) {
        Class mo3500a = c1542d.mo3500a();
        AbstractC1547i.m3503c("null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>", mo3500a);
        return mo3500a;
    }

    /* renamed from: g */
    public static void m964g(int i, int i3, int i4) {
        if (i >= 0 && i3 <= i4) {
            if (i > i3) {
                throw new IllegalArgumentException(AbstractC0087a.m236i(i, i3, "fromIndex: ", " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i3 + ", size: " + i4);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: g0 */
    public static final Class m965g0(InterfaceC1958c interfaceC1958c) {
        AbstractC1547i.m3505e("<this>", interfaceC1958c);
        Class mo3500a = ((InterfaceC1541c) interfaceC1958c).mo3500a();
        if (!mo3500a.isPrimitive()) {
            return mo3500a;
        }
        String name = mo3500a.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals("long")) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return mo3500a;
    }

    /* renamed from: h */
    public static int m966h(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : AbstractC0158s.m359a(new C0159t(context).f624a) ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    /* renamed from: h0 */
    public static boolean m967h0(ContextWrapper contextWrapper) {
        Object systemService = contextWrapper.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        return powerManager != null && powerManager.isIgnoringBatteryOptimizations(contextWrapper.getPackageName());
    }

    /* renamed from: i */
    public static int m968i(int i, int i3, int i4) {
        return i < i3 ? i3 : i > i4 ? i4 : i;
    }

    /* renamed from: i0 */
    public static boolean m969i0(Context context) {
        AbstractC1547i.m3505e("context", context);
        return Build.VERSION.SDK_INT < 33 || m966h(context, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    /* renamed from: j */
    public static AbstractC0407d m970j(int i) {
        if (i != 0 && i == 1) {
            return new C0751d();
        }
        return new C0756i();
    }

    /* renamed from: j0 */
    public static boolean m971j0(Context context) {
        AbstractC1547i.m3505e("context", context);
        return m966h(context, "android.permission.RECORD_AUDIO") == 0;
    }

    /* renamed from: k0 */
    public static boolean m972k0(Context context) {
        AbstractC1547i.m3505e("context", context);
        C0752e c0752e = JarvisAccessibilityService.f4595v;
        if (JarvisAccessibilityService.f4598y != null) {
            return true;
        }
        String m4318b = AbstractC2059a.m4318b(context.getPackageName(), "/", JarvisAccessibilityService.class.getCanonicalName());
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (string == null) {
            return false;
        }
        return AbstractC2049j.m4276G0(string, m4318b, false);
    }

    /* renamed from: m0 */
    public static boolean m973m0() {
        boolean isEnabled;
        try {
            if (f1484b == null) {
                isEnabled = Trace.isEnabled();
                return isEnabled;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f1484b == null) {
                f1483a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f1484b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f1484b.invoke(null, Long.valueOf(f1483a))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e);
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* renamed from: n */
    public static List m974n(Context context) {
        Object m1591s;
        Signature[] signatureArr;
        SigningInfo signingInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (Build.VERSION.SDK_INT >= 28) {
                signingInfo = packageManager.getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                signatureArr = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
                if (signatureArr == null) {
                    signatureArr = new Signature[0];
                }
            } else {
                signatureArr = packageManager.getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr == null) {
                    signatureArr = new Signature[0];
                }
            }
            ArrayList arrayList = new ArrayList(signatureArr.length);
            for (Signature signature : signatureArr) {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
                AbstractC1547i.m3504d("digest(...)", digest);
                arrayList.add(AbstractC0928h.m1906b0(digest, new C0044a(6)));
            }
            m1591s = AbstractC0929i.m1927y0(AbstractC0929i.m1916n0(arrayList));
        } catch (Throwable th) {
            m1591s = AbstractC0730a.m1591s(th);
        }
        Object obj = C0938r.f3124b;
        if (m1591s instanceof C0909e) {
            m1591s = obj;
        }
        return (List) m1591s;
    }

    /* renamed from: n0 */
    public static final boolean m975n0(Context context) {
        return false;
    }

    /* renamed from: o */
    public static int m976o(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1259e abstractC1259e = (AbstractC1259e) interfaceC1228C;
        int m953V = m953V(bArr, i3, c1257d);
        abstractC1259e.m2787h(c1257d.f4498b != 0);
        while (m953V < i4) {
            int m951T = m951T(bArr, m953V, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            m953V = m953V(bArr, m951T, c1257d);
            abstractC1259e.m2787h(c1257d.f4498b != 0);
        }
        return m953V;
    }

    /* renamed from: o0 */
    public static int m977o0(Object obj, InterfaceC1262f0 interfaceC1262f0, byte[] bArr, int i, int i3, int i4, C1257d c1257d) {
        int m2740J = ((C1247W) interfaceC1262f0).m2740J(obj, bArr, i, i3, i4, c1257d);
        c1257d.f4499c = obj;
        return m2740J;
    }

    /* renamed from: p */
    public static int m978p(byte[] bArr, int i, C1257d c1257d) {
        int m951T = m951T(bArr, i, c1257d);
        int i3 = c1257d.f4497a;
        if (i3 < 0) {
            throw C1231F.m2680e();
        }
        if (i3 > bArr.length - m951T) {
            throw C1231F.m2682g();
        }
        if (i3 == 0) {
            c1257d.f4499c = AbstractC1269j.f4524c;
            return m951T;
        }
        c1257d.f4499c = AbstractC1269j.m2849h(m951T, i3, bArr);
        return m951T + i3;
    }

    /* renamed from: p0 */
    public static int m979p0(Object obj, InterfaceC1262f0 interfaceC1262f0, byte[] bArr, int i, int i3, C1257d c1257d) {
        int i4 = i + 1;
        int i5 = bArr[i];
        if (i5 < 0) {
            i4 = m950S(i5, bArr, i4, c1257d);
            i5 = c1257d.f4497a;
        }
        int i6 = i4;
        if (i5 < 0 || i5 > i3 - i6) {
            throw C1231F.m2682g();
        }
        int i7 = i5 + i6;
        interfaceC1262f0.mo2759f(obj, bArr, i6, i7, c1257d);
        c1257d.f4499c = obj;
        return i7;
    }

    /* renamed from: q */
    public static int m980q(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        int m951T = m951T(bArr, i3, c1257d);
        int i5 = c1257d.f4497a;
        if (i5 < 0) {
            throw C1231F.m2680e();
        }
        if (i5 > bArr.length - m951T) {
            throw C1231F.m2682g();
        }
        if (i5 == 0) {
            interfaceC1228C.add(AbstractC1269j.f4524c);
        } else {
            interfaceC1228C.add(AbstractC1269j.m2849h(m951T, i5, bArr));
            m951T += i5;
        }
        while (m951T < i4) {
            int m951T2 = m951T(bArr, m951T, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            m951T = m951T(bArr, m951T2, c1257d);
            int i6 = c1257d.f4497a;
            if (i6 < 0) {
                throw C1231F.m2680e();
            }
            if (i6 > bArr.length - m951T) {
                throw C1231F.m2682g();
            }
            if (i6 == 0) {
                interfaceC1228C.add(AbstractC1269j.f4524c);
            } else {
                interfaceC1228C.add(AbstractC1269j.m2849h(m951T, i6, bArr));
                m951T += i6;
            }
        }
        return m951T;
    }

    /* renamed from: r */
    public static double m981r(int i, byte[] bArr) {
        return Double.longBitsToDouble(m987v(i, bArr));
    }

    /* renamed from: s */
    public static int m982s(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1281p abstractC1281p = (AbstractC1281p) interfaceC1228C;
        abstractC1281p.m2942h(m981r(i3, bArr));
        int i5 = i3 + 8;
        while (i5 < i4) {
            int m951T = m951T(bArr, i5, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            abstractC1281p.m2942h(Double.longBitsToDouble(m987v(m951T, bArr)));
            i5 = m951T + 8;
        }
        return i5;
    }

    /* renamed from: s0 */
    public static void m983s0(Context context) {
        AbstractC1547i.m3505e("context", context);
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    /* renamed from: t */
    public static int m984t(int i, byte[] bArr) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: u */
    public static int m985u(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1226A abstractC1226A = (AbstractC1226A) interfaceC1228C;
        abstractC1226A.m2671h(m984t(i3, bArr));
        int i5 = i3 + 4;
        while (i5 < i4) {
            int m951T = m951T(bArr, i5, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            abstractC1226A.m2671h(m984t(m951T, bArr));
            i5 = m951T + 4;
        }
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02e6 A[Catch: Exception -> 0x0311, TryCatch #8 {Exception -> 0x0311, blocks: (B:102:0x02dd, B:104:0x02e6, B:105:0x0309), top: B:101:0x02dd }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x029d  */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC0979a m986u0(Context context, String str, String str2, Integer num, boolean z2) {
        String str3;
        String str4;
        String str5;
        Object obj;
        JarvisAccessibilityService jarvisAccessibilityService;
        ?? r18;
        Cursor query;
        Throwable th;
        String str6;
        String substring;
        String str7;
        Object obj2;
        AbstractC1547i.m3505e("recipientName", str);
        AbstractC1547i.m3505e("callType", str2);
        if (m966h(context, "android.permission.READ_CONTACTS") != 0) {
            return C0833y.f2673g;
        }
        List<C0824p> m895x = AbstractC0407d.m895x(context, str);
        if (m895x.isEmpty()) {
            return new C0831w(str);
        }
        if (m895x.size() > 1) {
            Iterator it = m895x.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (AbstractC2057r.m4316z0(((C0824p) obj2).f2654a, AbstractC2049j.m4303h1(str).toString())) {
                    break;
                }
            }
            if (((C0824p) obj2) == null) {
                ArrayList arrayList = new ArrayList(AbstractC0931k.m1935k0(m895x));
                for (C0824p c0824p : m895x) {
                    arrayList.add(c0824p.f2654a + " (" + c0824p.f2655b + ")");
                }
                return new C0799A(str, arrayList);
            }
        }
        C0824p c0824p2 = (C0824p) AbstractC0929i.m1918p0(m895x);
        String str8 = c0824p2.f2655b;
        StringBuilder sb = new StringBuilder();
        int length = str8.length();
        for (int i = 0; i < length; i++) {
            char charAt = str8.charAt(i);
            if (Character.isDigit(charAt) || charAt == '+') {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        String str9 = "toString(...)";
        AbstractC1547i.m3504d("toString(...)", sb2);
        StringBuilder sb3 = new StringBuilder();
        int length2 = sb2.length();
        for (int i3 = 0; i3 < length2; i3++) {
            char charAt2 = sb2.charAt(i3);
            if (Character.isDigit(charAt2)) {
                sb3.append(charAt2);
            }
        }
        String sb4 = sb3.toString();
        AbstractC1547i.m3504d("toString(...)", sb4);
        if (sb4.length() == 0) {
            return new C0832x(AbstractC0087a.m241n("No valid phone number digits for ", c0824p2.f2654a, "."));
        }
        if (sb4.length() == 10) {
            sb4 = "91".concat(sb4);
        } else if (AbstractC2057r.m4312D0(sb4, "0", false) && sb4.length() == 11) {
            String substring2 = sb4.substring(1);
            AbstractC1547i.m3504d("substring(...)", substring2);
            sb4 = "91".concat(substring2);
        }
        String str10 = sb4;
        List m1714a = AbstractC0815g.m1714a(context, "WhatsApp");
        if ((m1714a.size() >= 2 || (!m1714a.isEmpty() && AbstractC0815g.m1715b(context, ((C0810b) m1714a.get(0)).f2635b))) && num == null) {
            return new C0834z(c0824p2.f2654a, m1714a.size() >= 2 ? m1714a.size() : 2);
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
        String str11 = "video";
        String str12 = AbstractC2049j.m4276G0(lowerCase, "video", false) ? "video" : "voice";
        if (!z2) {
            return new C0800B(c0824p2.f2654a, str12);
        }
        int intValue = (num != null ? num.intValue() : 1) - 1;
        C0810b c0810b = (m1714a.isEmpty() || intValue < 0 || intValue >= m1714a.size()) ? (C0810b) AbstractC0929i.m1919q0(m1714a) : (C0810b) m1714a.get(intValue);
        String str13 = c0810b != null ? c0810b.f2635b : (num != null && num.intValue() == 2) ? "com.whatsapp.w4b" : "com.whatsapp";
        if (c0810b == null || (str3 = c0810b.f2634a) == null) {
            str3 = AbstractC2049j.m4276G0(str13, "w4b", false) ? "WhatsApp Business" : "WhatsApp";
        }
        String str14 = str12.equals("video") ? "vnd.android.cursor.item/vnd.com.whatsapp.video.call" : "vnd.android.cursor.item/vnd.com.whatsapp.voip.call";
        ?? contentResolver = context.getContentResolver();
        String[] strArr = {"_id", "data1"};
        String[] strArr2 = {str14};
        try {
            r18 = ContactsContract.Data.CONTENT_URI;
            query = contentResolver.query(r18, strArr, "mimetype = ?", strArr2, null);
        } catch (Exception unused) {
        }
        try {
            if (query != null) {
                try {
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("data1");
                    contentResolver = ".";
                    try {
                        if (str10.length() >= 10) {
                            try {
                                int length3 = str10.length();
                                substring = str10.substring(length3 - (10 > length3 ? length3 : 10));
                                AbstractC1547i.m3504d("substring(...)", substring);
                            } catch (Throwable th2) {
                                th = th2;
                                str6 = "video";
                                str9 = null;
                                contentResolver = contentResolver;
                                r18 = str6;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    AbstractC0730a.m1584l(query, th);
                                    throw th3;
                                }
                            }
                        } else {
                            substring = str10;
                        }
                        while (query.moveToNext()) {
                            try {
                                String string = query.getString(columnIndexOrThrow2);
                                if (string != null) {
                                    StringBuilder sb5 = new StringBuilder();
                                    int i4 = columnIndexOrThrow2;
                                    int length4 = string.length();
                                    str7 = str11;
                                    int i5 = 0;
                                    while (i5 < length4) {
                                        int i6 = length4;
                                        try {
                                            char charAt3 = string.charAt(i5);
                                            if (Character.isDigit(charAt3)) {
                                                sb5.append(charAt3);
                                            }
                                            i5++;
                                            length4 = i6;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th = th;
                                            str6 = str7;
                                            str9 = null;
                                            contentResolver = contentResolver;
                                            r18 = str6;
                                            throw th;
                                        }
                                    }
                                    String sb6 = sb5.toString();
                                    AbstractC1547i.m3504d("toString(...)", sb6);
                                    if (AbstractC2049j.m4276G0(sb6, substring, false)) {
                                        obj = Long.valueOf(query.getLong(columnIndexOrThrow));
                                        AbstractC0730a.m1584l(query, null);
                                        str5 = contentResolver;
                                        str4 = str7;
                                        break;
                                    }
                                    columnIndexOrThrow2 = i4;
                                    str11 = str7;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str7 = str11;
                            }
                        }
                        r18 = str11;
                        str9 = null;
                        AbstractC0730a.m1584l(query, null);
                        obj = str9;
                        str5 = contentResolver;
                        str4 = r18;
                        if (obj != null) {
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setDataAndType(Uri.parse("content://com.android.contacts/data/" + obj), str14);
                            intent.setPackage(str13);
                            intent.addFlags(335544320);
                            try {
                                m937G0(context, intent);
                                return new C0801C(c0824p2.f2654a, str12, str3);
                            } catch (Exception unused2) {
                            }
                        }
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(AbstractC2059a.m4321e("https://api.whatsapp.com/send?phone=", str10)));
                        intent2.setPackage(str13);
                        intent2.addFlags(335544320);
                        m937G0(context, intent2);
                        C0752e c0752e = JarvisAccessibilityService.f4595v;
                        jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
                        if (jarvisAccessibilityService != null) {
                            String lowerCase2 = str12.toLowerCase(Locale.ROOT);
                            AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                            boolean m4276G0 = AbstractC2049j.m4276G0(lowerCase2, str4, false);
                            Handler handler = new Handler(Looper.getMainLooper());
                            handler.postDelayed(new RunnableC0014k(jarvisAccessibilityService, m4276G0, handler), 500L);
                        }
                        return new C0801C(c0824p2.f2654a, str12, str3);
                    } catch (Throwable th6) {
                        th = th6;
                        r18 = str11;
                        str9 = null;
                        th = th;
                        contentResolver = contentResolver;
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    contentResolver = ".";
                }
            }
            m937G0(context, intent2);
            C0752e c0752e2 = JarvisAccessibilityService.f4595v;
            jarvisAccessibilityService = JarvisAccessibilityService.f4598y;
            if (jarvisAccessibilityService != null) {
            }
            return new C0801C(c0824p2.f2654a, str12, str3);
        } catch (Exception unused3) {
            return new C0832x(AbstractC0087a.m225C("Could not connect WhatsApp ", str12, " call to ", c0824p2.f2654a, str5));
        }
        contentResolver = ".";
        r18 = "video";
        str9 = null;
        obj = str9;
        str5 = contentResolver;
        str4 = r18;
        if (obj != null) {
        }
        Intent intent22 = new Intent("android.intent.action.VIEW", Uri.parse(AbstractC2059a.m4321e("https://api.whatsapp.com/send?phone=", str10)));
        intent22.setPackage(str13);
        intent22.addFlags(335544320);
    }

    /* renamed from: v */
    public static long m987v(int i, byte[] bArr) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: w */
    public static int m988w(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1238M abstractC1238M = (AbstractC1238M) interfaceC1228C;
        abstractC1238M.m2691h(m987v(i3, bArr));
        int i5 = i3 + 8;
        while (i5 < i4) {
            int m951T = m951T(bArr, i5, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            abstractC1238M.m2691h(m987v(m951T, bArr));
            i5 = m951T + 8;
        }
        return i5;
    }

    /* renamed from: x */
    public static float m989x(int i, byte[] bArr) {
        return Float.intBitsToFloat(m984t(i, bArr));
    }

    /* renamed from: x0 */
    public static C0981b m990x0(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i = duplicate.getShort() & 65535;
        if (i > 100) {
            throw new IOException("Cannot read metadata.");
        }
        duplicate.position(duplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                j = -1;
                break;
            }
            int i4 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j != -1) {
            duplicate.position(duplicate.position() + ((int) (j - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j3 = duplicate.getInt() & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = duplicate.getInt();
                long j4 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    duplicate.position((int) (j4 + j));
                    C0981b c0981b = new C0981b();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    c0981b.f1907e = duplicate;
                    c0981b.f1904b = position;
                    int i7 = position - duplicate.getInt(position);
                    c0981b.f1905c = i7;
                    c0981b.f1906d = ((ByteBuffer) c0981b.f1907e).getShort(i7);
                    return c0981b;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* renamed from: y */
    public static int m991y(int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        AbstractC1293v abstractC1293v = (AbstractC1293v) interfaceC1228C;
        abstractC1293v.m2983h(m989x(i3, bArr));
        int i5 = i3 + 4;
        while (i5 < i4) {
            int m951T = m951T(bArr, i5, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            abstractC1293v.m2983h(Float.intBitsToFloat(m984t(m951T, bArr)));
            i5 = m951T + 4;
        }
        return i5;
    }

    /* renamed from: y0 */
    public static void m992y0(Context context) {
        AbstractC1547i.m3505e("context", context);
        try {
            Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception unused) {
            Intent intent2 = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        }
    }

    /* renamed from: z */
    public static int m993z(InterfaceC1262f0 interfaceC1262f0, int i, byte[] bArr, int i3, int i4, InterfaceC1228C interfaceC1228C, C1257d c1257d) {
        int i5 = (i & (-8)) | 4;
        Object mo2761h = interfaceC1262f0.mo2761h();
        int m977o0 = m977o0(mo2761h, interfaceC1262f0, bArr, i3, i4, i5, c1257d);
        interfaceC1262f0.mo2763j(mo2761h);
        c1257d.f4499c = mo2761h;
        interfaceC1228C.add(mo2761h);
        while (m977o0 < i4) {
            int m951T = m951T(bArr, m977o0, c1257d);
            if (i != c1257d.f4497a) {
                break;
            }
            Object mo2761h2 = interfaceC1262f0.mo2761h();
            int m977o02 = m977o0(mo2761h2, interfaceC1262f0, bArr, m951T, i4, i5, c1257d);
            interfaceC1262f0.mo2763j(mo2761h2);
            c1257d.f4499c = mo2761h2;
            interfaceC1228C.add(mo2761h2);
            m977o0 = m977o02;
        }
        return m977o0;
    }

    /* renamed from: z0 */
    public static void m994z0(Context context) {
        AbstractC1547i.m3505e("context", context);
        try {
            try {
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName()));
                intent.addFlags(268435456);
                context.startActivity(intent);
            } catch (Exception unused) {
                Intent intent2 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                intent2.addFlags(268435456);
                context.startActivity(intent2);
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: B0 */
    public abstract void mo995B0(boolean z2);

    /* renamed from: D0 */
    public abstract void mo996D0(boolean z2);

    /* renamed from: J0 */
    public abstract TransformationMethod mo997J0(TransformationMethod transformationMethod);

    /* renamed from: R */
    public abstract String mo998R(int i, int i3, byte[] bArr);

    /* renamed from: X */
    public abstract int mo999X(String str, byte[] bArr, int i, int i3);

    /* renamed from: Z */
    public C0462h mo571Z(int i, C0462h[] c0462hArr) {
        int i3 = (i & 1) == 0 ? 400 : 700;
        boolean z2 = (i & 2) != 0;
        C0462h c0462h = null;
        int i4 = Integer.MAX_VALUE;
        for (C0462h c0462h2 : c0462hArr) {
            int abs = (Math.abs(c0462h2.f1720c - i3) * 2) + (c0462h2.f1721d == z2 ? 0 : 1);
            if (c0462h == null || i4 > abs) {
                c0462h = c0462h2;
                i4 = abs;
            }
        }
        return c0462h;
    }

    /* renamed from: d */
    public abstract boolean mo1000d(AbstractFutureC2066h abstractFutureC2066h, C2062d c2062d);

    /* renamed from: e */
    public abstract boolean mo1001e(AbstractFutureC2066h abstractFutureC2066h, Object obj, Object obj2);

    /* renamed from: e0 */
    public abstract InputFilter[] mo1002e0(InputFilter[] inputFilterArr);

    /* renamed from: f */
    public abstract boolean mo1003f(AbstractFutureC2066h abstractFutureC2066h, C2065g c2065g, C2065g c2065g2);

    /* renamed from: k */
    public abstract Typeface mo566k(Context context, C0204g c0204g, Resources resources, int i);

    /* renamed from: l */
    public abstract Typeface mo567l(Context context, C0462h[] c0462hArr, int i);

    /* renamed from: l0 */
    public abstract boolean mo1004l0();

    /* renamed from: m */
    public Typeface mo568m(Context context, Resources resources, int i, String str, int i3) {
        File m1554A = AbstractC0730a.m1554A(context);
        if (m1554A == null) {
            return null;
        }
        try {
            if (AbstractC0730a.m1588p(m1554A, resources, i)) {
                return Typeface.createFromFile(m1554A.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m1554A.delete();
        }
    }

    /* renamed from: q0 */
    public abstract void mo740q0(int i);

    /* renamed from: r0 */
    public abstract void mo741r0(Typeface typeface, boolean z2);

    /* renamed from: t0 */
    public abstract int mo1005t0(int i, int i3, byte[] bArr);

    /* renamed from: v0 */
    public abstract void mo1006v0(C2065g c2065g, C2065g c2065g2);

    /* renamed from: w0 */
    public abstract void mo1007w0(C2065g c2065g, Thread thread);
}
