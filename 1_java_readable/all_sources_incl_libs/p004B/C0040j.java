package p004B;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.ContactsContract;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.sun.jna.Platform;
import java.io.InterruptedIOException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p011C2.C0126m;
import p011C2.C0127n;
import p011C2.C0128o;
import p011C2.C0129p;
import p014D1.C0162a;
import p014D1.C0163b;
import p014D1.C0166e;
import p014D1.C0167f;
import p015D2.AbstractC0170c;
import p015D2.ThreadFactoryC0169b;
import p022F1.C0221a;
import p027G2.C0258j;
import p027G2.RunnableC0255g;
import p032I.InterfaceMenuItemC0327a;
import p034I1.C0338g;
import p040K2.AbstractC0415l;
import p041L.InterfaceC0420c;
import p051O.AbstractC0485e;
import p051O.C0483c;
import p058P2.C0607f;
import p070S2.AbstractC0730a;
import p075U0.C0752e;
import p081W0.AbstractC0844i;
import p081W0.C0841f;
import p081W0.C0846k;
import p081W0.C0847l;
import p088Y1.AbstractC0929i;
import p088Y1.AbstractC0931k;
import p088Y1.C0939s;
import p089Z.C0962t;
import p089Z.C0965w;
import p092a.AbstractC0979a;
import p093a0.C0980a;
import p093a0.C0981b;
import p094a1.AbstractC0983b;
import p094a1.C0992k;
import p094a1.C0993l;
import p106d0.AbstractComponentCallbacksC1369t;
import p106d0.C1340L;
import p106d0.C1343O;
import p106d0.C1348U;
import p106d0.C1355f;
import p122h1.AbstractC1466p;
import p122h1.C1451a;
import p122h1.C1452b;
import p122h1.C1459i;
import p122h1.C1460j;
import p122h1.C1461k;
import p122h1.C1465o;
import p122h1.C1467q;
import p122h1.C1468r;
import p122h1.C1469s;
import p125i1.C1476d;
import p125i1.C1483k;
import p134l.AbstractC1562a;
import p134l.C1566e;
import p138m.MenuC1652B;
import p138m.MenuC1668m;
import p138m.MenuItemC1675t;
import p140m1.C1724f0;
import p140m1.EnumC1712Z;
import p140m1.EnumC1748r0;
import p161s.C2012b;
import p161s.C2015e;
import p161s.C2021k;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p164t.AbstractC2059a;

/* renamed from: B.j */
/* loaded from: classes.dex */
public final class C0040j implements InterfaceC0420c {

    /* renamed from: f */
    public static C0040j f116f;

    /* renamed from: b */
    public Object f117b;

    /* renamed from: c */
    public Object f118c;

    /* renamed from: d */
    public Object f119d;

    /* renamed from: e */
    public Object f120e;

    public /* synthetic */ C0040j(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f117b = obj;
        this.f118c = obj2;
        this.f119d = obj3;
        this.f120e = obj4;
    }

    /* renamed from: r */
    public static C0040j m126r() {
        if (f116f == null) {
            f116f = new C0040j(5);
        }
        return f116f;
    }

    /* renamed from: A */
    public void m127A(C0841f c0841f) {
        synchronized (this.f117b) {
            try {
                if (m155u(c0841f)) {
                    C0847l c0847l = (C0847l) this.f119d;
                    if (!c0847l.f2732c) {
                        c0847l.f2732c = true;
                        ((Handler) this.f118c).removeCallbacksAndMessages(c0847l);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m128B() {
        int size;
        int i;
        ThreadPoolExecutor threadPoolExecutor;
        byte[] bArr = AbstractC0170c.f640a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.f118c).iterator();
                AbstractC1547i.m3504d("readyAsyncCalls.iterator()", it);
                while (it.hasNext()) {
                    RunnableC0255g runnableC0255g = (RunnableC0255g) it.next();
                    if (((ArrayDeque) this.f119d).size() >= 64) {
                        break;
                    }
                    if (runnableC0255g.f924c.get() < 5) {
                        it.remove();
                        runnableC0255g.f924c.incrementAndGet();
                        arrayList.add(runnableC0255g);
                        ((ArrayDeque) this.f119d).add(runnableC0255g);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.f119d).size();
                    ((ArrayDeque) this.f120e).size();
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    RunnableC0255g runnableC0255g2 = (RunnableC0255g) arrayList.get(i);
                    synchronized (this) {
                        try {
                            if (((ThreadPoolExecutor) this.f117b) == null) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                SynchronousQueue synchronousQueue = new SynchronousQueue();
                                String str = AbstractC0170c.f646g + " Dispatcher";
                                AbstractC1547i.m3505e("name", str);
                                this.f117b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new ThreadFactoryC0169b(str, false));
                            }
                            threadPoolExecutor = (ThreadPoolExecutor) this.f117b;
                            AbstractC1547i.m3502b(threadPoolExecutor);
                        } finally {
                        }
                    }
                    runnableC0255g2.getClass();
                    C0258j c0258j = runnableC0255g2.f925d;
                    C0040j c0040j = c0258j.f928b.f525b;
                    byte[] bArr2 = AbstractC0170c.f640a;
                    try {
                        try {
                            threadPoolExecutor.execute(runnableC0255g2);
                        } catch (RejectedExecutionException e) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e);
                            c0258j.m641i(interruptedIOException);
                            ((C0607f) runnableC0255g2.f923b.f710d).m1386c(interruptedIOException, null);
                            c0258j.f928b.f525b.m148m(runnableC0255g2);
                        }
                    } catch (Throwable th) {
                        c0258j.f928b.f525b.m148m(runnableC0255g2);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        size = arrayList.size();
        while (i < size) {
        }
    }

    /* renamed from: C */
    public void m129C(C1451a c1451a) {
        c1451a.getClass();
        C1467q c1467q = new C1467q(C1465o.class, c1451a.f5370a);
        HashMap hashMap = (HashMap) this.f118c;
        if (!hashMap.containsKey(c1467q)) {
            hashMap.put(c1467q, c1451a);
            return;
        }
        C1451a c1451a2 = (C1451a) hashMap.get(c1467q);
        if (c1451a2.equals(c1451a) && c1451a.equals(c1451a2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + c1467q);
    }

    /* renamed from: D */
    public void m130D(C1452b c1452b) {
        C1468r c1468r = new C1468r(c1452b.f5372a, C1465o.class);
        HashMap hashMap = (HashMap) this.f117b;
        if (!hashMap.containsKey(c1468r)) {
            hashMap.put(c1468r, c1452b);
            return;
        }
        C1452b c1452b2 = (C1452b) hashMap.get(c1468r);
        if (c1452b2.equals(c1452b) && c1452b.equals(c1452b2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + c1468r);
    }

    /* renamed from: E */
    public void m131E(C1460j c1460j) {
        c1460j.getClass();
        C1467q c1467q = new C1467q(AbstractC1466p.class, c1460j.f5385a);
        HashMap hashMap = (HashMap) this.f120e;
        if (!hashMap.containsKey(c1467q)) {
            hashMap.put(c1467q, c1460j);
            return;
        }
        C1460j c1460j2 = (C1460j) hashMap.get(c1467q);
        if (c1460j2.equals(c1460j) && c1460j.equals(c1460j2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + c1467q);
    }

    /* renamed from: F */
    public void m132F(C1461k c1461k) {
        C1468r c1468r = new C1468r(c1461k.f5386a, AbstractC1466p.class);
        HashMap hashMap = (HashMap) this.f119d;
        if (!hashMap.containsKey(c1468r)) {
            hashMap.put(c1468r, c1461k);
            return;
        }
        C1461k c1461k2 = (C1461k) hashMap.get(c1468r);
        if (c1461k2.equals(c1461k) && c1461k.equals(c1461k2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + c1468r);
    }

    /* renamed from: G */
    public void m133G(C0841f c0841f) {
        synchronized (this.f117b) {
            try {
                if (m155u(c0841f)) {
                    C0847l c0847l = (C0847l) this.f119d;
                    if (c0847l.f2732c) {
                        c0847l.f2732c = false;
                        m134H(c0847l);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: H */
    public void m134H(C0847l c0847l) {
        int i = c0847l.f2731b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        Handler handler = (Handler) this.f118c;
        handler.removeCallbacksAndMessages(c0847l);
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0847l), i);
    }

    /* renamed from: I */
    public void m135I() {
        C0847l c0847l = (C0847l) this.f120e;
        if (c0847l != null) {
            this.f119d = c0847l;
            this.f120e = null;
            C0841f c0841f = (C0841f) c0847l.f2730a.get();
            if (c0841f == null) {
                this.f119d = null;
            } else {
                Handler handler = AbstractC0844i.f2704z;
                handler.sendMessage(handler.obtainMessage(0, c0841f.f2684a));
            }
        }
    }

    /* renamed from: J */
    public void m136J(String str) {
        AbstractC1547i.m3505e("url", str);
        if (AbstractC2057r.m4312D0(str, "ws:", true)) {
            String substring = str.substring(3);
            AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring);
            str = "http:".concat(substring);
        } else if (AbstractC2057r.m4312D0(str, "wss:", true)) {
            String substring2 = str.substring(4);
            AbstractC1547i.m3504d("this as java.lang.String).substring(startIndex)", substring2);
            str = "https:".concat(substring2);
        }
        AbstractC1547i.m3505e("<this>", str);
        C0128o c0128o = new C0128o();
        c0128o.m283c(null, str);
        this.f117b = c0128o.m281a();
    }

    /* renamed from: a */
    public void m137a(AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t) {
        if (((ArrayList) this.f119d).contains(abstractComponentCallbacksC1369t)) {
            throw new IllegalStateException("Fragment already added: " + abstractComponentCallbacksC1369t);
        }
        synchronized (((ArrayList) this.f119d)) {
            ((ArrayList) this.f119d).add(abstractComponentCallbacksC1369t);
        }
        abstractComponentCallbacksC1369t.f5043l = true;
    }

    /* renamed from: b */
    public void m138b(Object obj, Object obj2, C1724f0 c1724f0, boolean z2) {
        byte[] array;
        if (((ConcurrentHashMap) this.f118c) == null) {
            throw new IllegalStateException("addPrimitive cannot be called after build");
        }
        if (obj == null && obj2 == null) {
            throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
        }
        if (c1724f0.m3888F() != EnumC1712Z.ENABLED) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f118c;
        Integer valueOf = Integer.valueOf(c1724f0.m3886D());
        if (c1724f0.m3887E() == EnumC1748r0.RAW) {
            valueOf = null;
        }
        AbstractC0983b m3426a = C1459i.f5383b.m3426a(C1465o.m3432c(c1724f0.m3885C().m3851D(), c1724f0.m3885C().m3852E(), c1724f0.m3885C().m3850C(), c1724f0.m3887E(), valueOf));
        int ordinal = c1724f0.m3887E().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal == 3) {
                    array = AbstractC0983b.f3232a;
                } else if (ordinal != 4) {
                    throw new GeneralSecurityException("unknown output prefix type");
                }
            }
            array = ByteBuffer.allocate(5).put((byte) 0).putInt(c1724f0.m3886D()).array();
        } else {
            array = ByteBuffer.allocate(5).put((byte) 1).putInt(c1724f0.m3886D()).array();
        }
        C0992k c0992k = new C0992k(obj, obj2, array, c1724f0.m3888F(), c1724f0.m3887E(), c1724f0.m3886D(), c1724f0.m3885C().m3851D(), m3426a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0992k);
        byte[] bArr = c0992k.f3246c;
        C0993l c0993l = new C0993l(bArr != null ? Arrays.copyOf(bArr, bArr.length) : null);
        List list = (List) concurrentHashMap.put(c0993l, Collections.unmodifiableList(arrayList));
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            arrayList2.add(c0992k);
            concurrentHashMap.put(c0993l, Collections.unmodifiableList(arrayList2));
        }
        if (z2) {
            if (((C0992k) this.f119d) != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f119d = c0992k;
        }
    }

    /* renamed from: c */
    public C0338g m139c() {
        Map unmodifiableMap;
        C0129p c0129p = (C0129p) this.f117b;
        if (c0129p == null) {
            throw new IllegalStateException("url == null");
        }
        String str = (String) this.f118c;
        C0127n m274b = ((C0126m) this.f119d).m274b();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f120e;
        byte[] bArr = AbstractC0170c.f640a;
        AbstractC1547i.m3505e("<this>", linkedHashMap);
        if (linkedHashMap.isEmpty()) {
            unmodifiableMap = C0939s.f3125b;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            AbstractC1547i.m3504d("{\n    Collections.unmodi…(LinkedHashMap(this))\n  }", unmodifiableMap);
        }
        return new C0338g(c0129p, str, m274b, null, unmodifiableMap);
    }

    /* renamed from: d */
    public C1483k m140d() {
        Integer num = (Integer) this.f117b;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (((Integer) this.f118c) == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((C1476d) this.f119d) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (((C1476d) this.f120e) == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f117b));
        }
        Integer num2 = (Integer) this.f118c;
        int intValue = num2.intValue();
        C1476d c1476d = (C1476d) this.f119d;
        if (intValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (c1476d == C1476d.f5421g) {
            if (intValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (c1476d == C1476d.f5422h) {
            if (intValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (c1476d == C1476d.f5423i) {
            if (intValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (c1476d == C1476d.f5424j) {
            if (intValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (c1476d != C1476d.f5425k) {
                throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
            }
            if (intValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new C1483k(((Integer) this.f117b).intValue(), ((Integer) this.f118c).intValue(), (C1476d) this.f120e, (C1476d) this.f119d);
    }

    /* renamed from: e */
    public boolean m141e(C0847l c0847l, int i) {
        C0841f c0841f = (C0841f) c0847l.f2730a.get();
        if (c0841f == null) {
            return false;
        }
        ((Handler) this.f118c).removeCallbacksAndMessages(c0847l);
        Handler handler = AbstractC0844i.f2704z;
        handler.sendMessage(handler.obtainMessage(1, i, 0, c0841f.f2684a));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (r12 == false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0096 A[Catch: Exception -> 0x003d, TryCatch #0 {Exception -> 0x003d, blocks: (B:7:0x0018, B:10:0x0024, B:11:0x0040, B:14:0x004c, B:21:0x008e, B:23:0x0096, B:24:0x00d3, B:27:0x00bc, B:39:0x0051, B:41:0x0059, B:43:0x0061), top: B:6:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc A[Catch: Exception -> 0x003d, TryCatch #0 {Exception -> 0x003d, blocks: (B:7:0x0018, B:10:0x0024, B:11:0x0040, B:14:0x004c, B:21:0x008e, B:23:0x0096, B:24:0x00d3, B:27:0x00bc, B:39:0x0051, B:41:0x0059, B:43:0x0061), top: B:6:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m142f() {
        boolean z2;
        Intent intent;
        JarvisApp jarvisApp = (JarvisApp) this.f117b;
        String str = "com.whatsapp.w4b";
        C0221a c0221a = (C0221a) this.f120e;
        if (c0221a == null) {
            return "There is no draft waiting to be sent.";
        }
        String str2 = c0221a.f795c;
        try {
            String encode = URLEncoder.encode(str2, "UTF-8");
            String str3 = GeminiConstants.RELEASE_API_KEY;
            String str4 = c0221a.f794b;
            if (str4 != null) {
                Pattern compile = Pattern.compile("[^0-9]");
                AbstractC1547i.m3504d("compile(...)", compile);
                str3 = compile.matcher(str4).replaceAll(GeminiConstants.RELEASE_API_KEY);
                AbstractC1547i.m3504d("replaceAll(...)", str3);
            }
            boolean z3 = false;
            if (str3.length() == 10) {
                str3 = "91".concat(str3);
            } else if (str3.length() == 11 && AbstractC2057r.m4312D0(str3, "0", false)) {
                String substring = str3.substring(1);
                AbstractC1547i.m3504d("substring(...)", substring);
                str3 = "91".concat(substring);
            }
            if (jarvisApp.getPackageManager().getPackageInfo("com.whatsapp", 0) != null) {
                z2 = true;
                if (!z2) {
                    try {
                        z3 = jarvisApp.getPackageManager().getPackageInfo("com.whatsapp.w4b", 0) != null;
                    } catch (Exception unused) {
                    }
                }
                str = "com.whatsapp";
                if (AbstractC2049j.m4286Q0(str3)) {
                    intent = new Intent("android.intent.action.VIEW", Uri.parse("https://api.whatsapp.com/send?phone=" + str3 + "&text=" + encode));
                    intent.setPackage(str);
                    intent.addFlags(268435456);
                } else {
                    intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", str2);
                    intent.setPackage(str);
                    intent.addFlags(268435456);
                }
                C0752e c0752e = JarvisAccessibilityService.f4595v;
                C0752e.m1609F(str2);
                AbstractC0415l.m937G0(jarvisApp, intent);
                String str5 = c0221a.f793a;
                this.f120e = null;
                return "Sending WhatsApp message to " + str5 + ".";
            }
            z2 = false;
            if (!z2) {
            }
            str = "com.whatsapp";
            if (AbstractC2049j.m4286Q0(str3)) {
            }
            C0752e c0752e2 = JarvisAccessibilityService.f4595v;
            C0752e.m1609F(str2);
            AbstractC0415l.m937G0(jarvisApp, intent);
            String str52 = c0221a.f793a;
            this.f120e = null;
            return "Sending WhatsApp message to " + str52 + ".";
        } catch (Exception e) {
            AbstractC2059a.m4320d("Failed to send WhatsApp message: ", e.getMessage(), "WhatsAppAssistant", e);
            this.f120e = null;
            return "Failed to open WhatsApp. Please ensure WhatsApp is installed.";
        }
    }

    /* renamed from: g */
    public String m143g(String str, boolean z2) {
        Intent intent = null;
        String str2 = null;
        String obj = str != null ? AbstractC2049j.m4303h1(str).toString() : null;
        if (obj == null) {
            obj = GeminiConstants.RELEASE_API_KEY;
        }
        String str3 = z2 ? "for everyone" : "for me";
        boolean m4286Q0 = AbstractC2049j.m4286Q0(obj);
        JarvisApp jarvisApp = (JarvisApp) this.f117b;
        if (m4286Q0) {
            try {
                C0752e c0752e = JarvisAccessibilityService.f4595v;
                C0752e.m1608E(z2);
                Intent launchIntentForPackage = jarvisApp.getPackageManager().getLaunchIntentForPackage("com.whatsapp");
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(268566528);
                    intent = launchIntentForPackage;
                }
                if (intent != null) {
                    AbstractC0415l.m937G0(jarvisApp, intent);
                }
                return "Deleting the last message " + str3 + ".";
            } catch (Exception e) {
                AbstractC2059a.m4320d("Failed to delete WhatsApp message: ", e.getMessage(), "WhatsAppAssistant", e);
                return "Could not open WhatsApp to delete the message.";
            }
        }
        AbstractC0979a m361a = ((C0167f) this.f118c).m361a(obj);
        if (m361a instanceof C0166e) {
            str2 = ((C0166e) m361a).f634g.f629c;
        } else if (m361a instanceof C0163b) {
            ArrayList arrayList = ((C0163b) m361a).f631g;
            this.f119d = arrayList;
            List m1909A0 = AbstractC0929i.m1909A0(arrayList, 3);
            ArrayList arrayList2 = new ArrayList(AbstractC0931k.m1935k0(m1909A0));
            Iterator it = m1909A0.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C0162a) it.next()).f628b);
            }
            return AbstractC0087a.m225C("Which ", obj, "? I found ", AbstractC0929i.m1923u0(arrayList2, " and ", null, null, null, 62), ".");
        }
        if (str2 == null) {
            str2 = obj;
        }
        String m242o = AbstractC0087a.m242o("[^0-9]", "compile(...)", str2, GeminiConstants.RELEASE_API_KEY, "replaceAll(...)");
        if (AbstractC2049j.m4286Q0(m242o)) {
            return AbstractC0087a.m241n("I couldn't find a phone number for ", obj, " to open that chat.");
        }
        if (m242o.length() == 10) {
            m242o = "91".concat(m242o);
        } else if (m242o.length() == 11 && AbstractC2057r.m4312D0(m242o, "0", false)) {
            String substring = m242o.substring(1);
            AbstractC1547i.m3504d("substring(...)", substring);
            m242o = "91".concat(substring);
        }
        try {
            C0752e c0752e2 = JarvisAccessibilityService.f4595v;
            C0752e.m1608E(z2);
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://api.whatsapp.com/send?phone=" + m242o));
            intent2.setPackage("com.whatsapp");
            intent2.addFlags(268435456);
            AbstractC0415l.m937G0(jarvisApp, intent2);
            return "Deleting the last message " + str3 + " in the chat with " + obj + ".";
        } catch (Exception e3) {
            Log.e("WhatsAppAssistant", "Failed to open chat to delete WhatsApp message: " + e3.getMessage(), e3);
            return AbstractC0087a.m243p(new StringBuilder("Could not open the chat with "), obj, " to delete the message.");
        }
    }

    /* renamed from: h */
    public void m144h(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((C2021k) this.f118c).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                m144h(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* renamed from: i */
    public AbstractComponentCallbacksC1369t m145i(String str) {
        C1343O c1343o = (C1343O) ((HashMap) this.f117b).get(str);
        if (c1343o != null) {
            return c1343o.f4892c;
        }
        return null;
    }

    /* renamed from: j */
    public AbstractComponentCallbacksC1369t m146j(String str) {
        for (C1343O c1343o : ((HashMap) this.f117b).values()) {
            if (c1343o != null) {
                AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o.f4892c;
                if (!str.equals(abstractComponentCallbacksC1369t.f5037f)) {
                    abstractComponentCallbacksC1369t = abstractComponentCallbacksC1369t.f5052u.f4837c.m146j(str);
                }
                if (abstractComponentCallbacksC1369t != null) {
                    return abstractComponentCallbacksC1369t;
                }
            }
        }
        return null;
    }

    /* renamed from: k */
    public void m147k(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        m128B();
    }

    @Override // p041L.InterfaceC0420c
    /* renamed from: l */
    public void mo97l() {
        View view = (View) this.f117b;
        view.clearAnimation();
        ((ViewGroup) this.f118c).endViewTransition(view);
        ((C1355f) this.f119d).m2545d();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Animation from operation " + ((C1348U) this.f120e) + " has been cancelled.");
        }
    }

    /* renamed from: m */
    public void m148m(RunnableC0255g runnableC0255g) {
        AbstractC1547i.m3505e("call", runnableC0255g);
        runnableC0255g.f924c.decrementAndGet();
        m147k((ArrayDeque) this.f119d, runnableC0255g);
    }

    /* renamed from: n */
    public C1566e m149n(AbstractC1562a abstractC1562a) {
        ArrayList arrayList = (ArrayList) this.f119d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1566e c1566e = (C1566e) arrayList.get(i);
            if (c1566e != null && c1566e.f5553b == abstractC1562a) {
                return c1566e;
            }
        }
        C1566e c1566e2 = new C1566e((Context) this.f120e, abstractC1562a);
        arrayList.add(c1566e2);
        return c1566e2;
    }

    /* renamed from: o */
    public ArrayList m150o() {
        ArrayList arrayList = new ArrayList();
        for (C1343O c1343o : ((HashMap) this.f117b).values()) {
            if (c1343o != null) {
                arrayList.add(c1343o);
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public ArrayList m151p() {
        ArrayList arrayList = new ArrayList();
        for (C1343O c1343o : ((HashMap) this.f117b).values()) {
            if (c1343o != null) {
                arrayList.add(c1343o.f4892c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    public List m152q() {
        ArrayList arrayList;
        if (((ArrayList) this.f119d).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f119d)) {
            arrayList = new ArrayList((ArrayList) this.f119d);
        }
        return arrayList;
    }

    /* renamed from: s */
    public Uri m153s(String str, String str2) {
        int columnIndex;
        try {
            ContentResolver contentResolver = ((JarvisApp) this.f117b).getContentResolver();
            Uri uri = ContactsContract.Data.CONTENT_URI;
            Cursor query = contentResolver.query(uri, new String[]{"_id"}, "contact_id = ? AND mimetype = ?", new String[]{str, str2}, null);
            if (query != null) {
                try {
                    if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_id")) >= 0) {
                        Uri withAppendedPath = Uri.withAppendedPath(uri, String.valueOf(query.getLong(columnIndex)));
                        AbstractC0730a.m1584l(query, null);
                        return withAppendedPath;
                    }
                    AbstractC0730a.m1584l(query, null);
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: t */
    public void m154t(String str, String str2) {
        AbstractC1547i.m3505e("value", str2);
        C0126m c0126m = (C0126m) this.f119d;
        c0126m.getClass();
        AbstractC0730a.m1580g(str);
        AbstractC0730a.m1583j(str2, str);
        c0126m.m275c(str);
        c0126m.m273a(str, str2);
    }

    /* renamed from: u */
    public boolean m155u(C0841f c0841f) {
        C0847l c0847l = (C0847l) this.f119d;
        return (c0847l == null || c0841f == null || c0847l.f2730a.get() != c0841f) ? false : true;
    }

    /* renamed from: v */
    public void m156v(C1343O c1343o) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o.f4892c;
        String str = abstractComponentCallbacksC1369t.f5037f;
        HashMap hashMap = (HashMap) this.f117b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(abstractComponentCallbacksC1369t.f5037f, c1343o);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Added fragment to active set " + abstractComponentCallbacksC1369t);
        }
    }

    /* renamed from: w */
    public void m157w(C1343O c1343o) {
        AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = c1343o.f4892c;
        if (abstractComponentCallbacksC1369t.f5014B) {
            ((C1340L) this.f120e).m3223g(abstractComponentCallbacksC1369t);
        }
        if (((C1343O) ((HashMap) this.f117b).put(abstractComponentCallbacksC1369t.f5037f, null)) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + abstractComponentCallbacksC1369t);
        }
    }

    /* renamed from: x */
    public void m158x(String str, AbstractC0415l abstractC0415l) {
        AbstractC1547i.m3505e("method", str);
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (abstractC0415l == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                throw new IllegalArgumentException(AbstractC0087a.m241n("method ", str, " must have a request body.").toString());
            }
        } else if (!AbstractC0730a.m1565L(str)) {
            throw new IllegalArgumentException(AbstractC0087a.m241n("method ", str, " must not have a request body.").toString());
        }
        this.f118c = str;
    }

    /* renamed from: y */
    public boolean m159y(AbstractC1562a abstractC1562a, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f117b).onActionItemClicked(m149n(abstractC1562a), new MenuItemC1675t((Context) this.f120e, (InterfaceMenuItemC0327a) menuItem));
    }

    /* renamed from: z */
    public boolean m160z(AbstractC1562a abstractC1562a, MenuC1668m menuC1668m) {
        C1566e m149n = m149n(abstractC1562a);
        C2021k c2021k = (C2021k) this.f118c;
        Menu menu = (Menu) c2021k.getOrDefault(menuC1668m, null);
        if (menu == null) {
            menu = new MenuC1652B((Context) this.f120e, menuC1668m);
            c2021k.put(menuC1668m, menu);
        }
        return ((ActionMode.Callback) this.f117b).onCreateActionMode(m149n, menu);
    }

    public C0040j(int i) {
        switch (i) {
            case 2:
                this.f118c = new ArrayDeque();
                this.f119d = new ArrayDeque();
                this.f120e = new ArrayDeque();
                break;
            case 3:
                this.f120e = new LinkedHashMap();
                this.f118c = "GET";
                this.f119d = new C0126m();
                break;
            case 5:
                this.f117b = new Object();
                this.f118c = new Handler(Looper.getMainLooper(), new C0846k(this));
                break;
            case Platform.GNU /* 9 */:
                this.f119d = new ArrayList();
                this.f117b = new HashMap();
                this.f118c = new HashMap();
                break;
            case 10:
                this.f117b = new HashMap();
                this.f118c = new HashMap();
                this.f119d = new HashMap();
                this.f120e = new HashMap();
                break;
            case 13:
                this.f117b = new C2012b();
                this.f118c = new SparseArray();
                this.f119d = new C2015e();
                this.f120e = new C2012b();
                break;
            default:
                this.f117b = new C0483c(10);
                this.f118c = new C2021k();
                this.f119d = new ArrayList();
                this.f120e = new HashSet();
                break;
        }
    }

    public C0040j(C1469s c1469s) {
        this.f117b = new HashMap(c1469s.f5404a);
        this.f118c = new HashMap(c1469s.f5405b);
        this.f119d = new HashMap(c1469s.f5406c);
        this.f120e = new HashMap(c1469s.f5407d);
    }

    public C0040j(Typeface typeface, C0981b c0981b) {
        int i;
        int i3;
        this.f120e = typeface;
        this.f117b = c0981b;
        this.f119d = new C0962t(1024);
        int m1132a = c0981b.m1132a(6);
        if (m1132a != 0) {
            int i4 = m1132a + c0981b.f1904b;
            i = ((ByteBuffer) c0981b.f1907e).getInt(((ByteBuffer) c0981b.f1907e).getInt(i4) + i4);
        } else {
            i = 0;
        }
        this.f118c = new char[i * 2];
        int m1132a2 = c0981b.m1132a(6);
        if (m1132a2 != 0) {
            int i5 = m1132a2 + c0981b.f1904b;
            i3 = ((ByteBuffer) c0981b.f1907e).getInt(((ByteBuffer) c0981b.f1907e).getInt(i5) + i5);
        } else {
            i3 = 0;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            C0965w c0965w = new C0965w(this, i6);
            C0980a m1985c = c0965w.m1985c();
            int m1132a3 = m1985c.m1132a(4);
            Character.toChars(m1132a3 != 0 ? ((ByteBuffer) m1985c.f1907e).getInt(m1132a3 + m1985c.f1904b) : 0, (char[]) this.f118c, i6 * 2);
            AbstractC0485e.m1092a("invalid metadata codepoint length", c0965w.m1984b() > 0);
            ((C0962t) this.f119d).m1977a(c0965w, 0, c0965w.m1984b() - 1);
        }
    }
}
