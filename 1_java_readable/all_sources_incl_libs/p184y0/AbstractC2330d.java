package p184y0;

import android.net.Uri;
import android.webkit.WebResourceRequest;

/* renamed from: y0.d */
/* loaded from: classes.dex */
public abstract class AbstractC2330d {
    /* renamed from: a */
    public static Uri m4849a(WebResourceRequest webResourceRequest) {
        return webResourceRequest.getUrl();
    }

    /* renamed from: b */
    public static boolean m4850b(WebResourceRequest webResourceRequest) {
        return webResourceRequest.isForMainFrame();
    }
}
