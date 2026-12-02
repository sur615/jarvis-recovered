package p135l0;

import android.os.SystemClock;
import android.view.MenuItem;
import androidx.appcompat.widget.ActionMenuView;
import androidx.room.RoomSQLiteQuery;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p070S2.AbstractC0730a;
import p085X1.C0914j;
import p094a1.C0996o;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p106d0.C1330B;
import p108d2.AbstractC1379c;
import p133k2.InterfaceC1532p;
import p138m.C1661f;
import p138m.C1670o;
import p138m.InterfaceC1666k;
import p138m.InterfaceC1679x;
import p138m.MenuC1668m;
import p138m.RunnableC1660e;
import p138m.SubMenuC1655E;
import p138m.ViewOnKeyListenerC1662g;
import p141n.C1803V0;
import p141n.C1840k;
import p141n.InterfaceC1772F0;
import p141n.InterfaceC1804W;
import p141n.InterfaceC1846n;
import p147o1.C1907a;
import p159r1.AbstractC1996v;
import p159r1.InterfaceC1988n;
import p170u1.AbstractC2197a;
import p170u1.AbstractC2200d;
import p178w2.C2248a;
import p178w2.C2269v;
import p178w2.InterfaceC2251d;
import p178w2.InterfaceC2252e;
import p178w2.InterfaceC2260m;
import p178w2.InterfaceC2261n;
import p178w2.InterfaceC2267t;
import p182x2.C2322w;
import p184y0.InterfaceC2347u;

/* renamed from: l0.d */
/* loaded from: classes.dex */
public class C1606d implements InterfaceC1772F0, InterfaceC1679x, InterfaceC1666k, InterfaceC1804W, InterfaceC1988n, InterfaceC2251d, InterfaceC2267t, InterfaceC2347u {

    /* renamed from: b */
    public final /* synthetic */ int f5725b;

    /* renamed from: c */
    public Object f5726c;

    public /* synthetic */ C1606d(int i) {
        this.f5725b = i;
    }

    /* renamed from: o */
    public static C1606d m3637o(byte[] bArr, C0996o c0996o) {
        if (c0996o == null) {
            throw new NullPointerException("SecretKeyAccess required");
        }
        return new C1606d(7, C1907a.m4156a(bArr));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x02ba, code lost:
    
        if (r5.equals("js") == false) goto L10;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m3638r(String str) {
        String str2;
        char c3 = 1;
        String guessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        if (guessContentTypeFromName == null) {
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf != -1) {
                String lowerCase = str.substring(lastIndexOf + 1).toLowerCase();
                lowerCase.getClass();
                switch (lowerCase.hashCode()) {
                    case 3315:
                        if (lowerCase.equals("gz")) {
                            c3 = 0;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3401:
                        break;
                    case 97669:
                        if (lowerCase.equals("bmp")) {
                            c3 = 2;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 98819:
                        if (lowerCase.equals("css")) {
                            c3 = 3;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 102340:
                        if (lowerCase.equals("gif")) {
                            c3 = 4;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 103649:
                        if (lowerCase.equals("htm")) {
                            c3 = 5;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 104085:
                        if (lowerCase.equals("ico")) {
                            c3 = 6;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 105441:
                        if (lowerCase.equals("jpg")) {
                            c3 = 7;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 106458:
                        if (lowerCase.equals("m4a")) {
                            c3 = '\b';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 106479:
                        if (lowerCase.equals("m4v")) {
                            c3 = '\t';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 108089:
                        if (lowerCase.equals("mht")) {
                            c3 = '\n';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 108150:
                        if (lowerCase.equals("mjs")) {
                            c3 = 11;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 108272:
                        if (lowerCase.equals("mp3")) {
                            c3 = '\f';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 108273:
                        if (lowerCase.equals("mp4")) {
                            c3 = '\r';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 108324:
                        if (lowerCase.equals("mpg")) {
                            c3 = 14;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 109961:
                        if (lowerCase.equals("oga")) {
                            c3 = 15;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 109967:
                        if (lowerCase.equals("ogg")) {
                            c3 = 16;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 109973:
                        if (lowerCase.equals("ogm")) {
                            c3 = 17;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 109982:
                        if (lowerCase.equals("ogv")) {
                            c3 = 18;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 110834:
                        if (lowerCase.equals("pdf")) {
                            c3 = 19;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 111030:
                        if (lowerCase.equals("pjp")) {
                            c3 = 20;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 111145:
                        if (lowerCase.equals("png")) {
                            c3 = 21;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 114276:
                        if (lowerCase.equals("svg")) {
                            c3 = 22;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 114791:
                        if (lowerCase.equals("tgz")) {
                            c3 = 23;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 114833:
                        if (lowerCase.equals("tif")) {
                            c3 = 24;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 117484:
                        if (lowerCase.equals("wav")) {
                            c3 = 25;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 118660:
                        if (lowerCase.equals("xht")) {
                            c3 = 26;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 118807:
                        if (lowerCase.equals("xml")) {
                            c3 = 27;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 120609:
                        if (lowerCase.equals("zip")) {
                            c3 = 28;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3000872:
                        if (lowerCase.equals("apng")) {
                            c3 = 29;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3145576:
                        if (lowerCase.equals("flac")) {
                            c3 = 30;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3213227:
                        if (lowerCase.equals("html")) {
                            c3 = 31;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3259225:
                        if (lowerCase.equals("jfif")) {
                            c3 = ' ';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3268712:
                        if (lowerCase.equals("jpeg")) {
                            c3 = '!';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3271912:
                        if (lowerCase.equals("json")) {
                            c3 = '\"';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3358085:
                        if (lowerCase.equals("mpeg")) {
                            c3 = '#';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3418175:
                        if (lowerCase.equals("opus")) {
                            c3 = '$';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3529614:
                        if (lowerCase.equals("shtm")) {
                            c3 = '%';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3542678:
                        if (lowerCase.equals("svgz")) {
                            c3 = '&';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3559925:
                        if (lowerCase.equals("tiff")) {
                            c3 = '\'';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3642020:
                        if (lowerCase.equals("wasm")) {
                            c3 = '(';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3645337:
                        if (lowerCase.equals("webm")) {
                            c3 = ')';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3645340:
                        if (lowerCase.equals("webp")) {
                            c3 = '*';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3655064:
                        if (lowerCase.equals("woff")) {
                            c3 = '+';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 3678569:
                        if (lowerCase.equals("xhtm")) {
                            c3 = ',';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 96488848:
                        if (lowerCase.equals("ehtml")) {
                            c3 = '-';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 103877016:
                        if (lowerCase.equals("mhtml")) {
                            c3 = '.';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 106703064:
                        if (lowerCase.equals("pjpeg")) {
                            c3 = '/';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 109418142:
                        if (lowerCase.equals("shtml")) {
                            c3 = '0';
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 114035747:
                        if (lowerCase.equals("xhtml")) {
                            c3 = '1';
                            break;
                        }
                        c3 = 65535;
                        break;
                    default:
                        c3 = 65535;
                        break;
                }
                switch (c3) {
                    case 0:
                    case 23:
                        str2 = "application/gzip";
                        guessContentTypeFromName = str2;
                        break;
                    case 1:
                    case Platform.NETBSD /* 11 */:
                        str2 = "text/javascript";
                        guessContentTypeFromName = str2;
                        break;
                    case 2:
                        str2 = "image/bmp";
                        guessContentTypeFromName = str2;
                        break;
                    case 3:
                        str2 = "text/css";
                        guessContentTypeFromName = str2;
                        break;
                    case 4:
                        str2 = "image/gif";
                        guessContentTypeFromName = str2;
                        break;
                    case 5:
                    case 31:
                    case '%':
                    case '-':
                    case '0':
                        str2 = "text/html";
                        guessContentTypeFromName = str2;
                        break;
                    case 6:
                        str2 = "image/x-icon";
                        guessContentTypeFromName = str2;
                        break;
                    case Platform.AIX /* 7 */:
                    case 20:
                    case ' ':
                    case '!':
                    case '/':
                        str2 = "image/jpeg";
                        guessContentTypeFromName = str2;
                        break;
                    case Platform.ANDROID /* 8 */:
                        str2 = "audio/x-m4a";
                        guessContentTypeFromName = str2;
                        break;
                    case Platform.GNU /* 9 */:
                    case '\r':
                        str2 = "video/mp4";
                        guessContentTypeFromName = str2;
                        break;
                    case '\n':
                    case '.':
                        str2 = "multipart/related";
                        guessContentTypeFromName = str2;
                        break;
                    case '\f':
                        str2 = "audio/mpeg";
                        guessContentTypeFromName = str2;
                        break;
                    case 14:
                    case '#':
                        str2 = "video/mpeg";
                        guessContentTypeFromName = str2;
                        break;
                    case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    case DLLCallback.DLL_FPTRS /* 16 */:
                    case '$':
                        str2 = "audio/ogg";
                        guessContentTypeFromName = str2;
                        break;
                    case 17:
                    case 18:
                        str2 = "video/ogg";
                        guessContentTypeFromName = str2;
                        break;
                    case 19:
                        str2 = "application/pdf";
                        guessContentTypeFromName = str2;
                        break;
                    case 21:
                        str2 = "image/png";
                        guessContentTypeFromName = str2;
                        break;
                    case 22:
                    case '&':
                        str2 = "image/svg+xml";
                        guessContentTypeFromName = str2;
                        break;
                    case 24:
                    case '\'':
                        str2 = "image/tiff";
                        guessContentTypeFromName = str2;
                        break;
                    case 25:
                        str2 = "audio/wav";
                        guessContentTypeFromName = str2;
                        break;
                    case 26:
                    case ',':
                    case '1':
                        str2 = "application/xhtml+xml";
                        guessContentTypeFromName = str2;
                        break;
                    case 27:
                        str2 = "text/xml";
                        guessContentTypeFromName = str2;
                        break;
                    case 28:
                        str2 = "application/zip";
                        guessContentTypeFromName = str2;
                        break;
                    case 29:
                        str2 = "image/apng";
                        guessContentTypeFromName = str2;
                        break;
                    case 30:
                        str2 = "audio/flac";
                        guessContentTypeFromName = str2;
                        break;
                    case '\"':
                        str2 = "application/json";
                        guessContentTypeFromName = str2;
                        break;
                    case '(':
                        str2 = "application/wasm";
                        guessContentTypeFromName = str2;
                        break;
                    case ')':
                        str2 = "video/webm";
                        guessContentTypeFromName = str2;
                        break;
                    case '*':
                        str2 = "image/webp";
                        guessContentTypeFromName = str2;
                        break;
                    case '+':
                        str2 = "application/font-woff";
                        guessContentTypeFromName = str2;
                        break;
                }
            }
            guessContentTypeFromName = null;
        }
        return guessContentTypeFromName == null ? "text/plain" : guessContentTypeFromName;
    }

    @Override // p138m.InterfaceC1679x
    /* renamed from: a */
    public void mo3396a(MenuC1668m menuC1668m, boolean z2) {
        if (menuC1668m instanceof SubMenuC1655E) {
            ((SubMenuC1655E) menuC1668m).f5974z.mo3737k().m3755c(false);
        }
        InterfaceC1679x interfaceC1679x = ((C1840k) this.f5726c).f6365f;
        if (interfaceC1679x != null) {
            interfaceC1679x.mo3396a(menuC1668m, z2);
        }
    }

    @Override // p138m.InterfaceC1679x
    /* renamed from: b */
    public boolean mo3397b(MenuC1668m menuC1668m) {
        C1840k c1840k = (C1840k) this.f5726c;
        if (menuC1668m == c1840k.f6363d) {
            return false;
        }
        ((SubMenuC1655E) menuC1668m).f5973A.getClass();
        c1840k.getClass();
        InterfaceC1679x interfaceC1679x = c1840k.f6365f;
        if (interfaceC1679x != null) {
            return interfaceC1679x.mo3397b(menuC1668m);
        }
        return false;
    }

    @Override // p138m.InterfaceC1666k
    /* renamed from: c */
    public boolean mo3330c(MenuC1668m menuC1668m, MenuItem menuItem) {
        InterfaceC1846n interfaceC1846n = ((ActionMenuView) this.f5726c).f3355A;
        if (interfaceC1846n != null) {
            Iterator it = ((CopyOnWriteArrayList) ((C1803V0) interfaceC1846n).f6289b.f3433H.f886c).iterator();
            while (it.hasNext()) {
                if (((C1330B) it.next()).f4813a.m3209o()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p184y0.InterfaceC2347u
    /* renamed from: d */
    public String[] mo3639d() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f5726c).getSupportedFeatures();
    }

    @Override // p141n.InterfaceC1804W
    /* renamed from: e */
    public void mo3640e(int i) {
    }

    @Override // p141n.InterfaceC1804W
    /* renamed from: f */
    public void mo3641f(int i) {
    }

    @Override // p141n.InterfaceC1772F0
    /* renamed from: g */
    public void mo3642g(MenuC1668m menuC1668m, C1670o c1670o) {
        ViewOnKeyListenerC1662g viewOnKeyListenerC1662g = (ViewOnKeyListenerC1662g) this.f5726c;
        viewOnKeyListenerC1662g.f6007g.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC1662g.f6009i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC1668m == ((C1661f) arrayList.get(i)).f6000b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i3 = i + 1;
        viewOnKeyListenerC1662g.f6007g.postAtTime(new RunnableC1660e(this, i3 < arrayList.size() ? (C1661f) arrayList.get(i3) : null, c1670o, menuC1668m), menuC1668m, SystemClock.uptimeMillis() + 200);
    }

    @Override // p184y0.InterfaceC2347u
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) AbstractC0730a.m1579f(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f5726c).getStatics());
    }

    @Override // p184y0.InterfaceC2347u
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) AbstractC0730a.m1579f(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f5726c).getWebkitToCompatConverter());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    @Override // p178w2.InterfaceC2251d
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo1952h(InterfaceC2252e interfaceC2252e, InterfaceC1170d interfaceC1170d) {
        C2248a c2248a;
        int i;
        Throwable th;
        C2322w c2322w;
        switch (this.f5725b) {
            case 10:
                return ((InterfaceC2260m) this.f5726c).mo1952h(interfaceC2252e, interfaceC1170d);
            case Platform.NETBSD /* 11 */:
                ((C2269v) ((InterfaceC2261n) this.f5726c)).mo1952h(interfaceC2252e, interfaceC1170d);
                return EnumC1187a.f4024b;
            default:
                if (interfaceC1170d instanceof C2248a) {
                    c2248a = (C2248a) interfaceC1170d;
                    int i3 = c2248a.f7519e;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c2248a.f7519e = i3 - Integer.MIN_VALUE;
                        Object obj = c2248a.f7517c;
                        EnumC1187a enumC1187a = EnumC1187a.f4024b;
                        i = c2248a.f7519e;
                        C0914j c0914j = C0914j.f3069a;
                        if (i != 0) {
                            AbstractC0730a.m1569P(obj);
                            C2322w c2322w2 = new C2322w(interfaceC2252e, c2248a.getContext());
                            try {
                                c2248a.f7516b = c2322w2;
                                c2248a.f7519e = 1;
                                Object invoke = ((InterfaceC1532p) this.f5726c).invoke(c2322w2, c2248a);
                                if (invoke != enumC1187a) {
                                    invoke = c0914j;
                                }
                                if (invoke == enumC1187a) {
                                    return enumC1187a;
                                }
                                c2322w = c2322w2;
                            } catch (Throwable th2) {
                                th = th2;
                                c2322w = c2322w2;
                                c2322w.releaseIntercepted();
                                throw th;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c2322w = c2248a.f7516b;
                            try {
                                AbstractC0730a.m1569P(obj);
                            } catch (Throwable th3) {
                                th = th3;
                                c2322w.releaseIntercepted();
                                throw th;
                            }
                        }
                        c2322w.releaseIntercepted();
                        return c0914j;
                    }
                }
                c2248a = new C2248a(this, (AbstractC1379c) interfaceC1170d);
                Object obj2 = c2248a.f7517c;
                EnumC1187a enumC1187a2 = EnumC1187a.f4024b;
                i = c2248a.f7519e;
                C0914j c0914j2 = C0914j.f3069a;
                if (i != 0) {
                }
                c2322w.releaseIntercepted();
                return c0914j2;
        }
    }

    @Override // p159r1.InterfaceC1988n
    /* renamed from: i */
    public Object mo1972i() {
        switch (this.f5725b) {
            case Platform.ANDROID /* 8 */:
                Class cls = (Class) this.f5726c;
                try {
                    return AbstractC1996v.f6704a.mo4226a(cls);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
                }
            default:
                Constructor constructor = (Constructor) this.f5726c;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e3) {
                    AbstractC2197a abstractC2197a = AbstractC2200d.f7243a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e3);
                } catch (InstantiationException e4) {
                    throw new RuntimeException("Failed to invoke constructor '" + AbstractC2200d.m4584b(constructor) + "' with no args", e4);
                } catch (InvocationTargetException e5) {
                    throw new RuntimeException("Failed to invoke constructor '" + AbstractC2200d.m4584b(constructor) + "' with no args", e5.getCause());
                }
        }
    }

    @Override // p141n.InterfaceC1804W
    /* renamed from: j */
    public void mo3643j(int i, float f3) {
    }

    @Override // p138m.InterfaceC1666k
    /* renamed from: k */
    public void mo3337k(MenuC1668m menuC1668m) {
        C1803V0 c1803v0 = ((ActionMenuView) this.f5726c).f3361v;
        if (c1803v0 != null) {
            c1803v0.mo3337k(menuC1668m);
        }
    }

    @Override // p141n.InterfaceC1772F0
    /* renamed from: l */
    public void mo3644l(MenuC1668m menuC1668m, C1670o c1670o) {
        ((ViewOnKeyListenerC1662g) this.f5726c).f6007g.removeCallbacksAndMessages(menuC1668m);
    }

    /* renamed from: m */
    public boolean m3645m(int i, int i3) {
        RunnableC1608e runnableC1608e = (RunnableC1608e) this.f5726c;
        Object obj = runnableC1608e.f5728b.get(i);
        Object obj2 = runnableC1608e.f5729c.get(i3);
        if (obj != null && obj2 != null) {
            return ((AbstractC1604c) runnableC1608e.f5732f.f5736b.f710d).mo1380a(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    /* renamed from: n */
    public boolean m3646n(int i, int i3) {
        RunnableC1608e runnableC1608e = (RunnableC1608e) this.f5726c;
        Object obj = runnableC1608e.f5728b.get(i);
        Object obj2 = runnableC1608e.f5729c.get(i3);
        return (obj == null || obj2 == null) ? obj == null && obj2 == null : ((AbstractC1604c) runnableC1608e.f5732f.f5736b.f710d).mo1381b(obj, obj2);
    }

    /* renamed from: p */
    public void m3647p(int i, int i3) {
        RunnableC1608e runnableC1608e = (RunnableC1608e) this.f5726c;
        Object obj = runnableC1608e.f5728b.get(i);
        Object obj2 = runnableC1608e.f5729c.get(i3);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        Object obj3 = runnableC1608e.f5732f.f5736b.f710d;
    }

    /* renamed from: q */
    public Object m3648q() {
        return ((C2269v) ((InterfaceC2261n) this.f5726c)).m4750f();
    }

    public /* synthetic */ C1606d(int i, Object obj) {
        this.f5725b = i;
        this.f5726c = obj;
    }
}
