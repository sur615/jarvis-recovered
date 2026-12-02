package p061Q1;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.room.QueryInterceptorDatabase;
import java.io.Serializable;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0031a;
import p043L1.C0438i;
import p070S2.AbstractC0730a;
import p089Z.C0954l;
import p089Z.C0960r;
import p089Z.C0961s;
import p089Z.InterfaceC0951i;
import p091Z1.C0972c;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1517a;
import p163s2.AbstractC2049j;

/* renamed from: Q1.a */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0653a implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f2220b;

    /* renamed from: c */
    public final /* synthetic */ Object f2221c;

    /* renamed from: d */
    public final /* synthetic */ Object f2222d;

    /* renamed from: e */
    public final /* synthetic */ Object f2223e;

    public /* synthetic */ RunnableC0653a(C0674v c0674v, LinearLayout linearLayout, InterfaceC1517a interfaceC1517a) {
        this.f2220b = 1;
        this.f2221c = c0674v;
        this.f2222d = linearLayout;
        this.f2223e = interfaceC1517a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00dc, code lost:
    
        if (r1.equals("dark") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e5, code lost:
    
        if (r1.equals("red") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ee, code lost:
    
        if (r1.equals("sunset") == false) goto L56;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        switch (this.f2220b) {
            case 0:
                String str3 = (String) this.f2222d;
                boolean m3501a = AbstractC1547i.m3501a(str3, "custom");
                C0674v c0674v = (C0674v) this.f2221c;
                if (m3501a && (str2 = (String) this.f2223e) != null && !AbstractC2049j.m4286Q0(str2)) {
                    C0438i c0438i = c0674v.f2263V;
                    AbstractC1547i.m3502b(c0438i);
                    c0438i.f1642n.evaluateJavascript("window.JarvisOrb && window.JarvisOrb.setBackground('" + str2 + "');", null);
                    return;
                }
                int hashCode = str3.hashCode();
                if (hashCode == -891172202) {
                    str = "sunset";
                    break;
                } else if (hashCode == 112785) {
                    str = "red";
                    break;
                } else {
                    if (hashCode == 3075958) {
                        str = "dark";
                        break;
                    }
                    str = "light";
                }
                C0438i c0438i2 = c0674v.f2263V;
                AbstractC1547i.m3502b(c0438i2);
                c0438i2.f1642n.evaluateJavascript("window.JarvisOrb && window.JarvisOrb.setTheme('" + str + "');", null);
                return;
            case 1:
                if (((C0674v) this.f2221c).f2263V != null) {
                    ((LinearLayout) this.f2222d).setVisibility(8);
                }
                InterfaceC1517a interfaceC1517a = (InterfaceC1517a) this.f2223e;
                if (interfaceC1517a != null) {
                    interfaceC1517a.invoke();
                    return;
                }
                return;
            case 2:
                C0031a c0031a = (C0031a) this.f2222d;
                AbstractC0979a abstractC0979a = (AbstractC0979a) this.f2223e;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f2221c;
                c0031a.getClass();
                try {
                    C0961s m1590r = AbstractC0730a.m1590r((Context) c0031a.f95c);
                    if (m1590r == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C0960r c0960r = (C0960r) ((InterfaceC0951i) m1590r.f3138d);
                    synchronized (c0960r.f3166e) {
                        c0960r.f3168g = threadPoolExecutor;
                    }
                    ((InterfaceC0951i) m1590r.f3138d).mo86a(new C0954l(abstractC0979a, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    abstractC0979a.mo1943G(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 3:
                QueryInterceptorDatabase.query$lambda$7((QueryInterceptorDatabase) this.f2223e, (String) this.f2222d, (Object[]) this.f2221c);
                return;
            default:
                QueryInterceptorDatabase.execSQL$lambda$12((QueryInterceptorDatabase) this.f2223e, (String) this.f2222d, (C0972c) this.f2221c);
                return;
        }
    }

    public /* synthetic */ RunnableC0653a(QueryInterceptorDatabase queryInterceptorDatabase, String str, Serializable serializable, int i) {
        this.f2220b = i;
        this.f2223e = queryInterceptorDatabase;
        this.f2222d = str;
        this.f2221c = serializable;
    }

    public /* synthetic */ RunnableC0653a(Object obj, Object obj2, Object obj3, int i) {
        this.f2220b = i;
        this.f2222d = obj;
        this.f2223e = obj2;
        this.f2221c = obj3;
    }
}
