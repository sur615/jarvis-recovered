package p184y0;

import android.content.pm.PackageInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: y0.h */
/* loaded from: classes.dex */
public abstract class AbstractC2334h {
    /* renamed from: a */
    public static PackageInfo m4864a() {
        return WebView.getCurrentWebViewPackage();
    }

    /* renamed from: b */
    public static boolean m4865b(WebSettings webSettings) {
        return webSettings.getSafeBrowsingEnabled();
    }

    /* renamed from: c */
    public static WebChromeClient m4866c(WebView webView) {
        return webView.getWebChromeClient();
    }

    /* renamed from: d */
    public static WebViewClient m4867d(WebView webView) {
        return webView.getWebViewClient();
    }

    /* renamed from: e */
    public static void m4868e(WebSettings webSettings, boolean z2) {
        webSettings.setSafeBrowsingEnabled(z2);
    }
}
