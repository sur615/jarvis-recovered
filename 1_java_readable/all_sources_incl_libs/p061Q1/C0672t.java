package p061Q1;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.jarvis.assistant.data.model.ConversationState;
import p085X1.C0906b;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: Q1.t */
/* loaded from: classes.dex */
public final class C0672t extends WebViewClient {

    /* renamed from: a */
    public final /* synthetic */ C0674v f2261a;

    public C0672t(C0674v c0674v) {
        this.f2261a = c0674v;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C0674v c0674v = this.f2261a;
        c0674v.f2265X = true;
        String str2 = c0674v.f2267Z;
        if (str2 == null) {
            str2 = c0674v.m1440S().m780c();
        }
        String str3 = c0674v.f2268a0;
        if (str3 == null) {
            str3 = c0674v.m1440S().m781d();
        }
        c0674v.m1445X(str2, str3);
        String str4 = c0674v.f2266Y;
        if (str4 == null) {
            int i = AbstractC0671s.f2260a[((ConversationState) ((C2269v) ((InterfaceC2261n) c0674v.m1441T().f2202e.f5726c)).m4750f()).ordinal()];
            if (i == 1) {
                str4 = "listening";
            } else if (i == 2) {
                str4 = "speaking";
            } else if (i == 3) {
                str4 = "thinking";
            } else {
                if (i != 4) {
                    throw new C0906b();
                }
                str4 = "idle";
            }
        }
        c0674v.m1444W(str4);
    }
}
