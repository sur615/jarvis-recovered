package p070S2;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.EdgeEffect;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.R;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p011C2.C0127n;
import p011C2.EnumC0139z;
import p012D.AbstractC0146g;
import p012D.AbstractC0147h;
import p015D2.AbstractC0170c;
import p016E.AbstractC0172b;
import p020F.RunnableC0212o;
import p024G.AbstractC0226a;
import p034I1.C0338g;
import p038J1.C0373b;
import p040K2.AbstractC0407d;
import p040K2.AbstractC0415l;
import p051O.AbstractC0485e;
import p055P.C0527W;
import p055P.C0576w0;
import p055P.C0580y0;
import p075U0.C0752e;
import p077V.AbstractC0779d;
import p077V.AbstractC0780e;
import p080W.C0835a;
import p085X1.C0909e;
import p085X1.C0912h;
import p088Y1.AbstractC0924d;
import p088Y1.AbstractC0930j;
import p089Z.C0945c;
import p089Z.C0960r;
import p089Z.C0961s;
import p092a.AbstractC0979a;
import p099b2.C1168b;
import p099b2.C1176j;
import p099b2.InterfaceC1173g;
import p099b2.InterfaceC1174h;
import p099b2.InterfaceC1175i;
import p139m0.InterfaceC1687f;
import p150p0.C1924d;
import p150p0.C1925e;
import p152p2.C1951c;
import p160r2.C2004h;
import p163s2.AbstractC2049j;
import p165t0.AbstractC2097x;
import p178w2.C2269v;

/* renamed from: S2.a */
/* loaded from: classes.dex */
public abstract class AbstractC0730a {
    /* renamed from: A */
    public static File m1554A(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: B */
    public static C1924d m1555B(C1925e c1925e, SQLiteDatabase sQLiteDatabase) {
        AbstractC1547i.m3505e("refHolder", c1925e);
        AbstractC1547i.m3505e("sqLiteDatabase", sQLiteDatabase);
        C1924d c1924d = c1925e.f6578a;
        if (c1924d != null && AbstractC1547i.m3501a(c1924d.f6577b, sQLiteDatabase)) {
            return c1924d;
        }
        C1924d c1924d2 = new C1924d(sQLiteDatabase);
        c1925e.f6578a = c1924d2;
        return c1924d2;
    }

    /* renamed from: C */
    public static int m1556C(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        throw new IllegalArgumentException(AbstractC0087a.m237j(i, "type needs to be >= FIRST and <= LAST, type="));
    }

    /* renamed from: D */
    public static boolean m1557D(int i) {
        boolean z2;
        if (i != 0) {
            ThreadLocal threadLocal = AbstractC0226a.f819a;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int red = Color.red(i);
            int green = Color.green(i);
            int blue = Color.blue(i);
            if (dArr.length != 3) {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
            double d3 = red / 255.0d;
            double pow = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
            double d4 = green / 255.0d;
            double pow2 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
            double d5 = blue / 255.0d;
            double pow3 = d5 < 0.04045d ? d5 / 12.92d : Math.pow((d5 + 0.055d) / 1.055d, 2.4d);
            z2 = false;
            dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
            double d6 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
            dArr[1] = d6;
            dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
            if (d6 / 100.0d > 0.5d) {
                return true;
            }
        } else {
            z2 = false;
        }
        return z2;
    }

    /* renamed from: E */
    public static boolean m1558E(char c3) {
        return Character.isWhitespace(c3) || Character.isSpaceChar(c3);
    }

    /* renamed from: F */
    public static int m1559F(int i, int i3, float f3) {
        return AbstractC0226a.m543c(AbstractC0226a.m545e(i3, Math.round(Color.alpha(i3) * f3)), i);
    }

    /* renamed from: G */
    public static Typeface m1560G(Configuration configuration, Typeface typeface) {
        int i;
        int i3;
        int weight;
        int i4;
        Typeface create;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        i = configuration.fontWeightAdjustment;
        if (i == Integer.MAX_VALUE) {
            return null;
        }
        i3 = configuration.fontWeightAdjustment;
        if (i3 == 0 || typeface == null) {
            return null;
        }
        weight = typeface.getWeight();
        i4 = configuration.fontWeightAdjustment;
        create = Typeface.create(typeface, AbstractC0415l.m968i(i4 + weight, 1, 1000), typeface.isItalic());
        return create;
    }

    /* renamed from: H */
    public static InterfaceC1175i m1561H(InterfaceC1173g interfaceC1173g, InterfaceC1174h interfaceC1174h) {
        AbstractC1547i.m3505e("key", interfaceC1174h);
        return AbstractC1547i.m3501a(interfaceC1173g.getKey(), interfaceC1174h) ? C1176j.f4007b : interfaceC1173g;
    }

    /* renamed from: I */
    public static MappedByteBuffer m1562I(Context context, Uri uri) {
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: J */
    public static C0127n m1563J(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr2[i3];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i3] = AbstractC2049j.m4303h1(str).toString();
        }
        int m1598z = m1598z(0, strArr2.length - 1, 2);
        if (m1598z >= 0) {
            while (true) {
                String str2 = strArr2[i];
                String str3 = strArr2[i + 1];
                m1580g(str2);
                m1583j(str3, str2);
                if (i == m1598z) {
                    break;
                }
                i += 2;
            }
        }
        return new C0127n(strArr2);
    }

    /* renamed from: K */
    public static float m1564K(EdgeEffect edgeEffect, float f3, float f4) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0780e.m1675c(edgeEffect, f3, f4);
        }
        AbstractC0779d.m1672a(edgeEffect, f3, f4);
        return f3;
    }

    /* renamed from: L */
    public static final boolean m1565L(String str) {
        AbstractC1547i.m3505e("method", str);
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    /* renamed from: M */
    public static InterfaceC1175i m1566M(InterfaceC1173g interfaceC1173g, InterfaceC1175i interfaceC1175i) {
        AbstractC1547i.m3505e("context", interfaceC1175i);
        return interfaceC1175i == C1176j.f4007b ? interfaceC1173g : (InterfaceC1175i) interfaceC1175i.fold(interfaceC1173g, C1168b.f4002d);
    }

    /* renamed from: N */
    public static final void m1567N(Object[] objArr, int i, int i3) {
        AbstractC1547i.m3505e("<this>", objArr);
        while (i < i3) {
            objArr[i] = null;
            i++;
        }
    }

    /* renamed from: O */
    public static final void m1568O(View view, InterfaceC1687f interfaceC1687f) {
        AbstractC1547i.m3505e("<this>", view);
        view.setTag(R.id.view_tree_saved_state_registry_owner, interfaceC1687f);
    }

    /* renamed from: P */
    public static final void m1569P(Object obj) {
        if (obj instanceof C0909e) {
            throw ((C0909e) obj).f3061b;
        }
    }

    /* renamed from: Q */
    public static int m1570Q(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: R */
    public static final void m1571R(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        if (i < 0 || byteBuffer2.remaining() < i || byteBuffer3.remaining() < i || byteBuffer.remaining() < i) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i3 = 0; i3 < i; i3++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    /* renamed from: S */
    public static final byte[] m1572S(int i, int i3, int i4, byte[] bArr, byte[] bArr2) {
        if (i4 < 0 || bArr.length - i4 < i || bArr2.length - i4 < i3) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            bArr3[i5] = (byte) (bArr[i5 + i] ^ bArr2[i5 + i3]);
        }
        return bArr3;
    }

    /* renamed from: T */
    public static final byte[] m1573T(byte[] bArr, byte[] bArr2) {
        if (bArr.length == bArr2.length) {
            return m1572S(0, 0, bArr.length, bArr, bArr2);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    /* renamed from: a */
    public static final boolean m1574a(Object[] objArr, int i, int i3, List list) {
        if (i3 != list.size()) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!AbstractC1547i.m3501a(objArr[i + i4], list.get(i4))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final String m1575b(Object[] objArr, int i, int i3, AbstractC0924d abstractC0924d) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i4];
            if (obj == abstractC0924d) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        AbstractC1547i.m3504d("toString(...)", sb2);
        return sb2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: c */
    public static void m1576c(View view) {
        C0373b c0373b;
        int parseColor;
        AbstractC1547i.m3505e("view", view);
        try {
            C2269v c2269v = JarvisApp.f4580n;
            c0373b = AbstractC2097x.m4394a().m3010d();
        } catch (Exception unused) {
            c0373b = null;
        }
        String m780c = c0373b != null ? c0373b.m780c() : "sunset";
        String m781d = c0373b != null ? c0373b.m781d() : "#FFFFFF";
        switch (m780c.hashCode()) {
            case -1349088399:
                if (m780c.equals("custom")) {
                    try {
                        parseColor = Color.parseColor(m781d);
                        break;
                    } catch (Exception unused2) {
                        parseColor = -1;
                        break;
                    }
                }
                parseColor = Color.parseColor("#EEF2F9");
                break;
            case -891172202:
                if (m780c.equals("sunset")) {
                    parseColor = Color.parseColor("#FFF0EA");
                    break;
                }
                parseColor = Color.parseColor("#EEF2F9");
                break;
            case 112785:
                if (m780c.equals("red")) {
                    parseColor = Color.parseColor("#0E0307");
                    break;
                }
                parseColor = Color.parseColor("#EEF2F9");
                break;
            case 3075958:
                if (m780c.equals("dark")) {
                    parseColor = Color.parseColor("#070914");
                    break;
                }
                parseColor = Color.parseColor("#EEF2F9");
                break;
            default:
                parseColor = Color.parseColor("#EEF2F9");
                break;
        }
        view.setBackgroundColor(parseColor);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static void m1577d(Activity activity) {
        C0373b c0373b;
        C0912h c0912h;
        int i;
        C0576w0 c0576w0;
        WindowInsetsController insetsController;
        AbstractC1547i.m3505e("activity", activity);
        try {
            C2269v c2269v = JarvisApp.f4580n;
            c0373b = AbstractC2097x.m4394a().m3010d();
        } catch (Exception unused) {
            c0373b = null;
        }
        String m780c = c0373b != null ? c0373b.m780c() : "sunset";
        switch (m780c.hashCode()) {
            case -1349088399:
                if (m780c.equals("custom")) {
                    try {
                        i = Color.parseColor(c0373b != null ? c0373b.m781d() : "#FFFFFF");
                    } catch (Exception unused2) {
                        i = -1;
                    }
                    boolean z2 = ((((double) Color.blue(i)) / 255.0d) * 0.114d) + (((((double) Color.green(i)) / 255.0d) * 0.587d) + ((Color.red(i) / 255.0d) * 0.299d)) > 0.55d;
                    c0912h = new C0912h(Integer.valueOf(z2 ? R.style.Theme_JarvisAssistant_CustomLight : R.style.Theme_JarvisAssistant_CustomDark), Boolean.valueOf(z2), Integer.valueOf(i));
                    break;
                }
                c0912h = new C0912h(Integer.valueOf(R.style.Theme_JarvisAssistant_Light), Boolean.TRUE, Integer.valueOf(Color.parseColor("#EEF2F9")));
                break;
            case -891172202:
                if (m780c.equals("sunset")) {
                    c0912h = new C0912h(Integer.valueOf(R.style.Theme_JarvisAssistant_Sunset), Boolean.TRUE, Integer.valueOf(Color.parseColor("#FFF0EA")));
                    break;
                }
                c0912h = new C0912h(Integer.valueOf(R.style.Theme_JarvisAssistant_Light), Boolean.TRUE, Integer.valueOf(Color.parseColor("#EEF2F9")));
                break;
            case 112785:
                if (m780c.equals("red")) {
                    c0912h = new C0912h(Integer.valueOf(R.style.Theme_JarvisAssistant_Red), Boolean.FALSE, Integer.valueOf(Color.parseColor("#0E0307")));
                    break;
                }
                c0912h = new C0912h(Integer.valueOf(R.style.Theme_JarvisAssistant_Light), Boolean.TRUE, Integer.valueOf(Color.parseColor("#EEF2F9")));
                break;
            case 3075958:
                if (m780c.equals("dark")) {
                    c0912h = new C0912h(Integer.valueOf(R.style.Theme_JarvisAssistant_Dark), Boolean.FALSE, Integer.valueOf(Color.parseColor("#070914")));
                    break;
                }
                c0912h = new C0912h(Integer.valueOf(R.style.Theme_JarvisAssistant_Light), Boolean.TRUE, Integer.valueOf(Color.parseColor("#EEF2F9")));
                break;
            default:
                c0912h = new C0912h(Integer.valueOf(R.style.Theme_JarvisAssistant_Light), Boolean.TRUE, Integer.valueOf(Color.parseColor("#EEF2F9")));
                break;
        }
        int intValue = ((Number) c0912h.f3065b).intValue();
        boolean booleanValue = ((Boolean) c0912h.f3066c).booleanValue();
        int intValue2 = ((Number) c0912h.f3067d).intValue();
        activity.setTheme(intValue);
        activity.getWindow().setBackgroundDrawable(new ColorDrawable(intValue2));
        activity.getWindow().getDecorView().setBackgroundColor(intValue2);
        activity.getWindow().setStatusBarColor(intValue2);
        activity.getWindow().setNavigationBarColor(intValue2);
        Window window = activity.getWindow();
        C0752e c0752e = new C0752e(activity.getWindow().getDecorView(), 7);
        if (Build.VERSION.SDK_INT >= 30) {
            insetsController = window.getInsetsController();
            C0580y0 c0580y0 = new C0580y0(insetsController, c0752e);
            c0580y0.f2027h = window;
            c0576w0 = c0580y0;
        } else {
            c0576w0 = new C0576w0(window, c0752e);
        }
        c0576w0.mo1345T(booleanValue);
        c0576w0.mo1344S(booleanValue);
        try {
            View findViewById = activity.findViewById(android.R.id.content);
            if (findViewById != null) {
                findViewById.setBackgroundColor(intValue2);
            }
        } catch (Exception unused3) {
        }
        activity.getWindow().getDecorView().post(new RunnableC0212o(intValue2, 2, activity));
    }

    /* renamed from: e */
    public static final void m1578e(View view) {
        AbstractC1547i.m3505e("<this>", view);
        C0527W c0527w = new C0527W(view, null);
        C2004h c2004h = new C2004h();
        c2004h.f6719e = AbstractC0407d.m886p(c2004h, c2004h, c0527w);
        while (c2004h.hasNext()) {
            View view2 = (View) c2004h.next();
            C0835a c0835a = (C0835a) view2.getTag(R.id.pooling_container_listener_holder_tag);
            if (c0835a == null) {
                c0835a = new C0835a();
                view2.setTag(R.id.pooling_container_listener_holder_tag, c0835a);
            }
            ArrayList arrayList = c0835a.f2676a;
            int m1930f0 = AbstractC0930j.m1930f0(arrayList);
            if (-1 < m1930f0) {
                arrayList.get(m1930f0).getClass();
                throw new ClassCastException();
            }
        }
    }

    /* renamed from: f */
    public static Object m1579f(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(AbstractC0730a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* renamed from: g */
    public static void m1580g(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ('!' > charAt || charAt >= 127) {
                throw new IllegalArgumentException(AbstractC0170c.m372i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
            }
        }
    }

    /* renamed from: h */
    public static void m1581h(int i) {
        if (2 > i || i >= 37) {
            StringBuilder m245r = AbstractC0087a.m245r(i, "radix ", " was not in valid range ");
            m245r.append(new C1951c(2, 36, 1));
            throw new IllegalArgumentException(m245r.toString());
        }
    }

    /* renamed from: i */
    public static int m1582i(Context context, String str) {
        int m315c;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        String m316d = AbstractC0146g.m316d(str);
        if (m316d != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int myUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (myUid2 != myUid || !Objects.equals(packageName2, packageName)) {
                m315c = AbstractC0146g.m315c((AppOpsManager) AbstractC0146g.m313a(context, AppOpsManager.class), m316d, packageName);
            } else if (Build.VERSION.SDK_INT >= 29) {
                AppOpsManager m319c = AbstractC0147h.m319c(context);
                m315c = AbstractC0147h.m317a(m319c, m316d, Binder.getCallingUid(), packageName);
                if (m315c == 0) {
                    m315c = AbstractC0147h.m317a(m319c, m316d, myUid, AbstractC0147h.m318b(context));
                }
            } else {
                m315c = AbstractC0146g.m315c((AppOpsManager) AbstractC0146g.m313a(context, AppOpsManager.class), m316d, packageName);
            }
            if (m315c != 0) {
                return -2;
            }
        }
        return 0;
    }

    /* renamed from: j */
    public static void m1583j(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(AbstractC0170c.m372i("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i), str2));
                sb.append(AbstractC0170c.m380q(str2) ? GeminiConstants.RELEASE_API_KEY : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* renamed from: l */
    public static final void m1584l(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC0415l.m956a(th, th2);
            }
        }
    }

    /* renamed from: m */
    public static void m1585m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: n */
    public static byte[] m1586n(byte[]... bArr) {
        int i = 0;
        for (byte[] bArr2 : bArr) {
            if (i > Integer.MAX_VALUE - bArr2.length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            i += bArr2.length;
        }
        byte[] bArr3 = new byte[i];
        int i3 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, i3, bArr4.length);
            i3 += bArr4.length;
        }
        return bArr3;
    }

    /* renamed from: o */
    public static final void m1587o(int i, int i3) {
        if (i <= i3) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i3 + ").");
    }

    /* renamed from: p */
    public static boolean m1588p(File file, Resources resources, int i) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i);
            try {
                boolean m1589q = m1589q(file, inputStream);
                m1585m(inputStream);
                return m1589q;
            } catch (Throwable th) {
                th = th;
                m1585m(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    /* renamed from: q */
    public static boolean m1589q(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    m1585m(fileOutputStream);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    return true;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            m1585m(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            m1585m(fileOutputStream2);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0961s m1590r(Context context) {
        ProviderInfo providerInfo;
        C0338g c0338g;
        ApplicationInfo applicationInfo;
        C0752e c0945c = Build.VERSION.SDK_INT >= 28 ? new C0945c() : new C0752e();
        PackageManager packageManager = context.getPackageManager();
        AbstractC0485e.m1095d("Package manager required to locate emoji font provider", packageManager);
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo != null) {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] mo1633t = c0945c.mo1633t(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : mo1633t) {
                    arrayList.add(signature.toByteArray());
                }
                c0338g = new C0338g(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
            }
            if (c0338g != null) {
                return null;
            }
            return new C0961s(new C0960r(context, c0338g));
        }
        c0338g = null;
        if (c0338g != null) {
        }
    }

    /* renamed from: s */
    public static final C0909e m1591s(Throwable th) {
        AbstractC1547i.m3505e("exception", th);
        return new C0909e(th);
    }

    /* renamed from: t */
    public static final boolean m1592t(char c3, char c4, boolean z2) {
        if (c3 == c4) {
            return true;
        }
        if (!z2) {
            return false;
        }
        char upperCase = Character.toUpperCase(c3);
        char upperCase2 = Character.toUpperCase(c4);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: u */
    public static EnumC0139z m1593u(String str) {
        AbstractC1547i.m3505e("javaName", str);
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return EnumC0139z.f593e;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return EnumC0139z.f592d;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return EnumC0139z.f591c;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return EnumC0139z.f594f;
            }
        } else if (str.equals("SSLv3")) {
            return EnumC0139z.f595g;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    /* renamed from: v */
    public static InterfaceC1173g m1594v(InterfaceC1173g interfaceC1173g, InterfaceC1174h interfaceC1174h) {
        AbstractC1547i.m3505e("key", interfaceC1174h);
        if (AbstractC1547i.m3501a(interfaceC1173g.getKey(), interfaceC1174h)) {
            return interfaceC1173g;
        }
        return null;
    }

    /* renamed from: w */
    public static int m1595w(Context context, int i, int i3) {
        Integer num;
        TypedValue m2025L = AbstractC0979a.m2025L(context, i);
        if (m2025L != null) {
            int i4 = m2025L.resourceId;
            num = Integer.valueOf(i4 != 0 ? AbstractC0172b.m393a(context, i4) : m2025L.data);
        } else {
            num = null;
        }
        return num != null ? num.intValue() : i3;
    }

    /* renamed from: x */
    public static int m1596x(View view, int i) {
        Context context = view.getContext();
        TypedValue m2027N = AbstractC0979a.m2027N(view.getContext(), i, view.getClass().getCanonicalName());
        int i3 = m2027N.resourceId;
        return i3 != 0 ? AbstractC0172b.m393a(context, i3) : m2027N.data;
    }

    /* renamed from: y */
    public static float m1597y(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0780e.m1674b(edgeEffect);
        }
        return 0.0f;
    }

    /* renamed from: z */
    public static final int m1598z(int i, int i3, int i4) {
        if (i4 > 0) {
            if (i >= i3) {
                return i3;
            }
            int i5 = i3 % i4;
            if (i5 < 0) {
                i5 += i4;
            }
            int i6 = i % i4;
            if (i6 < 0) {
                i6 += i4;
            }
            int i7 = (i5 - i6) % i4;
            if (i7 < 0) {
                i7 += i4;
            }
            return i3 - i7;
        }
        if (i4 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i <= i3) {
            return i3;
        }
        int i8 = -i4;
        int i9 = i % i8;
        if (i9 < 0) {
            i9 += i8;
        }
        int i10 = i3 % i8;
        if (i10 < 0) {
            i10 += i8;
        }
        int i11 = (i9 - i10) % i8;
        if (i11 < 0) {
            i11 += i8;
        }
        return i3 + i11;
    }

    /* renamed from: k */
    public abstract List mo1035k(String str, List list);
}
