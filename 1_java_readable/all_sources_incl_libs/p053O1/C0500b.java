package p053O1;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.jarvis.assistant.R;
import com.jarvis.assistant.p104ui.settings.OverlayAvatarActivity;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;
import p011C2.C0126m;

/* renamed from: O1.b */
/* loaded from: classes.dex */
public final class C0500b extends WebViewClientCompat {

    /* renamed from: b */
    public final /* synthetic */ int f1875b;

    /* renamed from: c */
    public final /* synthetic */ Object f1876c;

    public /* synthetic */ C0500b(int i, Object obj) {
        this.f1875b = i;
        this.f1876c = obj;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        switch (this.f1875b) {
            case 1:
                super.onPageFinished(webView, str);
                int i = OverlayAvatarActivity.f4763E;
                OverlayAvatarActivity overlayAvatarActivity = (OverlayAvatarActivity) this.f1876c;
                overlayAvatarActivity.getClass();
                OverlayAvatarActivity.m3142v(overlayAvatarActivity, OverlayAvatarActivity.m3144x().m788k());
                WebView webView2 = overlayAvatarActivity.f4764B;
                if (webView2 != null) {
                    webView2.evaluateJavascript(AbstractC0087a.m225C("window.setGalleryTheme && window.setGalleryTheme('#", OverlayAvatarActivity.m3143w(overlayAvatarActivity, R.attr.themeTextPrimary), "', '#", OverlayAvatarActivity.m3143w(overlayAvatarActivity, R.attr.themeAccent), "')"), null);
                    return;
                } else {
                    AbstractC1547i.m3508h("avatarGallery");
                    throw null;
                }
            default:
                super.onPageFinished(webView, str);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f1875b) {
            case 0:
                AbstractC1547i.m3505e("view", webView);
                AbstractC1547i.m3505e("request", webResourceRequest);
                return ((C0501c) this.f1876c).f1879c.m276d(webResourceRequest.getUrl());
            default:
                AbstractC1547i.m3505e("view", webView);
                AbstractC1547i.m3505e("request", webResourceRequest);
                C0126m c0126m = ((OverlayAvatarActivity) this.f1876c).f4766D;
                if (c0126m != null) {
                    return c0126m.m276d(webResourceRequest.getUrl());
                }
                AbstractC1547i.m3508h("assetLoader");
                throw null;
        }
    }
}
