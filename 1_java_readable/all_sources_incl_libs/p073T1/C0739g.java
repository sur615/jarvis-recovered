package p073T1;

import android.webkit.JavascriptInterface;
import com.jarvis.assistant.p104ui.settings.OverlayAvatarActivity;
import kotlin.jvm.internal.AbstractC1547i;
import p012D.RunnableC0140a;
import p020F.RunnableC0211n;

/* renamed from: T1.g */
/* loaded from: classes.dex */
public final class C0739g {

    /* renamed from: a */
    public final /* synthetic */ OverlayAvatarActivity f2444a;

    public C0739g(OverlayAvatarActivity overlayAvatarActivity) {
        this.f2444a = overlayAvatarActivity;
    }

    @JavascriptInterface
    public final void pageReady() {
        OverlayAvatarActivity overlayAvatarActivity = this.f2444a;
        overlayAvatarActivity.runOnUiThread(new RunnableC0140a(4, overlayAvatarActivity));
    }

    @JavascriptInterface
    public final void selectAvatar(String str) {
        AbstractC1547i.m3505e("name", str);
        OverlayAvatarActivity overlayAvatarActivity = this.f2444a;
        overlayAvatarActivity.runOnUiThread(new RunnableC0211n(overlayAvatarActivity, 3, str));
    }
}
