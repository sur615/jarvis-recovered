package p030H1;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.media.projection.MediaProjectionManager;
import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.p104ui.home.MainActivity;
import kotlin.jvm.internal.AbstractC1547i;
import p061Q1.C0674v;
import p085X1.C0914j;
import p133k2.InterfaceC1517a;

/* renamed from: H1.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C0297d implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f1054b;

    /* renamed from: c */
    public final /* synthetic */ ComponentCallbacks f1055c;

    public /* synthetic */ C0297d(ComponentCallbacks componentCallbacks, int i) {
        this.f1054b = i;
        this.f1055c = componentCallbacks;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        switch (this.f1054b) {
            case 0:
                JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                Context applicationContext = ((JarvisConversationService) this.f1055c).getApplicationContext();
                AbstractC1547i.m3503c("null cannot be cast to non-null type com.jarvis.assistant.JarvisApp", applicationContext);
                return ((JarvisApp) applicationContext).m3010d();
            case 1:
                ((C0674v) this.f1055c).m1441T();
                JarvisConversationService.f4625H0.m4751g(null);
                return C0914j.f3069a;
            default:
                int i = MainActivity.f4723P;
                Object systemService = ((MainActivity) this.f1055c).getSystemService("media_projection");
                AbstractC1547i.m3503c("null cannot be cast to non-null type android.media.projection.MediaProjectionManager", systemService);
                return (MediaProjectionManager) systemService;
        }
    }
}
