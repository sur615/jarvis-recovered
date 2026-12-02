package p184y0;

import android.net.Uri;
import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p135l0.C1606d;
import p180x0.AbstractC2288c;
import p180x0.C2287b;
import p180x0.InterfaceC2291f;

/* renamed from: y0.g */
/* loaded from: classes.dex */
public abstract class AbstractC2333g {
    /* renamed from: a */
    public static void m4851a(WebMessagePort webMessagePort) {
        webMessagePort.close();
    }

    /* renamed from: b */
    public static WebMessage m4852b(C2287b c2287b) {
        String str = c2287b.f7645b;
        C1606d[] c1606dArr = c2287b.f7644a;
        WebMessagePort[] webMessagePortArr = null;
        if (c1606dArr != null) {
            int length = c1606dArr.length;
            WebMessagePort[] webMessagePortArr2 = new WebMessagePort[length];
            for (int i = 0; i < length; i++) {
                C1606d c1606d = c1606dArr[i];
                if (((WebMessagePort) c1606d.f5726c) == null) {
                    C1606d c1606d2 = AbstractC2345s.f7768a;
                    c1606d.f5726c = (WebMessagePort) ((WebkitToCompatConverterBoundaryInterface) c1606d2.f5726c).convertWebMessagePort(Proxy.getInvocationHandler(null));
                }
                webMessagePortArr2[i] = (WebMessagePort) c1606d.f5726c;
            }
            webMessagePortArr = webMessagePortArr2;
        }
        return new WebMessage(str, webMessagePortArr);
    }

    /* renamed from: c */
    public static WebMessagePort[] m4853c(WebView webView) {
        return webView.createWebMessageChannel();
    }

    /* renamed from: d */
    public static C2287b m4854d(WebMessage webMessage) {
        C1606d[] c1606dArr;
        String data = webMessage.getData();
        WebMessagePort[] ports = webMessage.getPorts();
        if (ports == null) {
            c1606dArr = null;
        } else {
            C1606d[] c1606dArr2 = new C1606d[ports.length];
            for (int i = 0; i < ports.length; i++) {
                WebMessagePort webMessagePort = ports[i];
                C1606d c1606d = new C1606d(14);
                c1606d.f5726c = webMessagePort;
                c1606dArr2[i] = c1606d;
            }
            c1606dArr = c1606dArr2;
        }
        return new C2287b(data, c1606dArr);
    }

    /* renamed from: e */
    public static CharSequence m4855e(WebResourceError webResourceError) {
        return webResourceError.getDescription();
    }

    /* renamed from: f */
    public static int m4856f(WebResourceError webResourceError) {
        return webResourceError.getErrorCode();
    }

    /* renamed from: g */
    public static boolean m4857g(WebSettings webSettings) {
        return webSettings.getOffscreenPreRaster();
    }

    /* renamed from: h */
    public static void m4858h(WebMessagePort webMessagePort, WebMessage webMessage) {
        webMessagePort.postMessage(webMessage);
    }

    /* renamed from: i */
    public static void m4859i(WebView webView, long j, InterfaceC2291f interfaceC2291f) {
        webView.postVisualStateCallback(j, new C2332f());
    }

    /* renamed from: j */
    public static void m4860j(WebView webView, WebMessage webMessage, Uri uri) {
        webView.postWebMessage(webMessage, uri);
    }

    /* renamed from: k */
    public static void m4861k(WebSettings webSettings, boolean z2) {
        webSettings.setOffscreenPreRaster(z2);
    }

    /* renamed from: l */
    public static void m4862l(WebMessagePort webMessagePort, AbstractC2288c abstractC2288c) {
        webMessagePort.setWebMessageCallback(new C2331e(0));
    }

    /* renamed from: m */
    public static void m4863m(WebMessagePort webMessagePort, AbstractC2288c abstractC2288c, Handler handler) {
        webMessagePort.setWebMessageCallback(new C2331e(1), handler);
    }
}
