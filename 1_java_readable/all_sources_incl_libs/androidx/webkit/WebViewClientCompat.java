package androidx.webkit;

import android.app.PendingIntent;
import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p019E2.C0197c;
import p070S2.AbstractC0730a;
import p135l0.C1606d;
import p175v2.AbstractC2221j;
import p184y0.AbstractC2330d;
import p184y0.AbstractC2333g;
import p184y0.AbstractC2335i;
import p184y0.AbstractC2336j;
import p184y0.AbstractC2344r;
import p184y0.AbstractC2345s;
import p184y0.C2328b;

/* loaded from: classes.dex */
public abstract class WebViewClientCompat extends WebViewClient implements WebViewClientBoundaryInterface {

    /* renamed from: a */
    public static final String[] f3833a = {"VISUAL_STATE_CALLBACK", "RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_HTTP_ERROR", "SHOULD_OVERRIDE_WITH_REDIRECTS", "SAFE_BROWSING_HIT"};

    /* renamed from: b */
    public static void m2453b(C0197c c0197c) {
        if (!AbstractC2221j.m4637b("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL")) {
            C2328b c2328b = AbstractC2344r.f7764a;
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        C2328b c2328b2 = AbstractC2344r.f7766c;
        if (c2328b2.mo4847a()) {
            if (((SafeBrowsingResponse) c0197c.f709c) == null) {
                C1606d c1606d = AbstractC2345s.f7768a;
                c0197c.f709c = AbstractC2335i.m4870b(((WebkitToCompatConverterBoundaryInterface) c1606d.f5726c).convertSafeBrowsingResponse(Proxy.getInvocationHandler((SafeBrowsingResponseBoundaryInterface) c0197c.f710d)));
            }
            AbstractC2336j.m4880e((SafeBrowsingResponse) c0197c.f709c, true);
            return;
        }
        if (!c2328b2.mo4848b()) {
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        if (((SafeBrowsingResponseBoundaryInterface) c0197c.f710d) == null) {
            C1606d c1606d2 = AbstractC2345s.f7768a;
            c0197c.f710d = (SafeBrowsingResponseBoundaryInterface) AbstractC0730a.m1579f(SafeBrowsingResponseBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) c1606d2.f5726c).convertSafeBrowsingResponse((SafeBrowsingResponse) c0197c.f709c));
        }
        ((SafeBrowsingResponseBoundaryInterface) c0197c.f710d).showInterstitial(true);
    }

    /* renamed from: a */
    public final void m2454a(WebView webView, WebResourceRequest webResourceRequest, C0197c c0197c) {
        if (AbstractC2221j.m4637b("WEB_RESOURCE_ERROR_GET_CODE") && AbstractC2221j.m4637b("WEB_RESOURCE_ERROR_GET_DESCRIPTION") && AbstractC2330d.m4850b(webResourceRequest)) {
            AbstractC2344r.f7765b.getClass();
            if (((WebResourceError) c0197c.f709c) == null) {
                C1606d c1606d = AbstractC2345s.f7768a;
                c0197c.f709c = (WebResourceError) ((WebkitToCompatConverterBoundaryInterface) c1606d.f5726c).convertWebResourceError(Proxy.getInvocationHandler((WebResourceErrorBoundaryInterface) c0197c.f710d));
            }
            int m4856f = AbstractC2333g.m4856f((WebResourceError) c0197c.f709c);
            AbstractC2344r.f7764a.getClass();
            if (((WebResourceError) c0197c.f709c) == null) {
                C1606d c1606d2 = AbstractC2345s.f7768a;
                c0197c.f709c = (WebResourceError) ((WebkitToCompatConverterBoundaryInterface) c1606d2.f5726c).convertWebResourceError(Proxy.getInvocationHandler((WebResourceErrorBoundaryInterface) c0197c.f710d));
            }
            onReceivedError(webView, m4856f, AbstractC2333g.m4855e((WebResourceError) c0197c.f709c).toString(), AbstractC2330d.m4849a(webResourceRequest).toString());
        }
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return f3833a;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onPageCommitVisible(WebView webView, String str) {
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, InvocationHandler invocationHandler) {
        C0197c c0197c = new C0197c(25, false);
        c0197c.f710d = (WebResourceErrorBoundaryInterface) AbstractC0730a.m1579f(WebResourceErrorBoundaryInterface.class, invocationHandler);
        m2454a(webView, webResourceRequest, c0197c);
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, InvocationHandler invocationHandler) {
        C0197c c0197c = new C0197c(24, false);
        c0197c.f710d = (SafeBrowsingResponseBoundaryInterface) AbstractC0730a.m1579f(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
        m2453b(c0197c);
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final boolean onWebAuthnIntent(WebView webView, PendingIntent pendingIntent, InvocationHandler invocationHandler) {
        return false;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, AbstractC2330d.m4849a(webResourceRequest).toString());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        C0197c c0197c = new C0197c(25, false);
        c0197c.f709c = webResourceError;
        m2454a(webView, webResourceRequest, c0197c);
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        C0197c c0197c = new C0197c(24, false);
        c0197c.f709c = safeBrowsingResponse;
        m2453b(c0197c);
    }
}
