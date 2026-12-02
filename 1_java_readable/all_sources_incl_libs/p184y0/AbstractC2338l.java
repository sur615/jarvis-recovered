package p184y0;

import android.os.Looper;
import android.webkit.TracingController;
import android.webkit.WebView;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import p049N.AbstractC0475d;
import p180x0.AbstractC2286a;

/* renamed from: y0.l */
/* loaded from: classes.dex */
public abstract class AbstractC2338l {
    /* renamed from: a */
    public static TracingController m4884a() {
        TracingController tracingController;
        tracingController = TracingController.getInstance();
        return tracingController;
    }

    /* renamed from: b */
    public static ClassLoader m4885b() {
        ClassLoader webViewClassLoader;
        webViewClassLoader = WebView.getWebViewClassLoader();
        return webViewClassLoader;
    }

    /* renamed from: c */
    public static Looper m4886c(WebView webView) {
        Looper webViewLooper;
        webViewLooper = webView.getWebViewLooper();
        return webViewLooper;
    }

    /* renamed from: d */
    public static boolean m4887d(TracingController tracingController) {
        boolean isTracing;
        isTracing = tracingController.isTracing();
        return isTracing;
    }

    /* renamed from: e */
    public static void m4888e(String str) {
        WebView.setDataDirectorySuffix(str);
    }

    /* renamed from: f */
    public static void m4889f(TracingController tracingController, AbstractC2286a abstractC2286a) {
        AbstractC0475d.m1080r();
        throw null;
    }

    /* renamed from: g */
    public static boolean m4890g(TracingController tracingController, OutputStream outputStream, Executor executor) {
        boolean stop;
        stop = tracingController.stop(outputStream, executor);
        return stop;
    }
}
