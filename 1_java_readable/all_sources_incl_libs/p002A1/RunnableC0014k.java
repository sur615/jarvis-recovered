package p002A1;

import android.graphics.Rect;
import android.os.Handler;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import p163s2.AbstractC2049j;

/* renamed from: A1.k */
/* loaded from: classes.dex */
public final class RunnableC0014k implements Runnable {

    /* renamed from: b */
    public int f39b;

    /* renamed from: c */
    public boolean f40c;

    /* renamed from: d */
    public final /* synthetic */ JarvisAccessibilityService f41d;

    /* renamed from: e */
    public final /* synthetic */ boolean f42e;

    /* renamed from: f */
    public final /* synthetic */ Handler f43f;

    public RunnableC0014k(JarvisAccessibilityService jarvisAccessibilityService, boolean z2, Handler handler) {
        this.f41d = jarvisAccessibilityService;
        this.f42e = z2;
        this.f43f = handler;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r4.performAction(16) != false) goto L35;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        JarvisAccessibilityService jarvisAccessibilityService = this.f41d;
        AccessibilityNodeInfo rootInActiveWindow = jarvisAccessibilityService.getRootInActiveWindow();
        if (rootInActiveWindow != null) {
            if (this.f40c) {
                AccessibilityNodeInfo m3012B = JarvisAccessibilityService.m3012B(rootInActiveWindow);
                if (m3012B != null) {
                    JarvisAccessibilityService.m3021a(jarvisAccessibilityService, m3012B);
                    Log.d("JarvisAccessibility", "Tapped WhatsApp Call confirmation dialog button!");
                    return;
                }
            } else {
                AccessibilityNodeInfo m3011A = JarvisAccessibilityService.m3011A(rootInActiveWindow, this.f42e);
                if (m3011A != null) {
                    if (!m3011A.isClickable() || !m3011A.performAction(16)) {
                        AccessibilityNodeInfo parent = m3011A.getParent();
                        if (parent != null && parent.isClickable()) {
                            String viewIdResourceName = parent.getViewIdResourceName();
                            if (viewIdResourceName != null) {
                                str = viewIdResourceName.toLowerCase(Locale.ROOT);
                                AbstractC1547i.m3504d("toLowerCase(...)", str);
                            } else {
                                str = GeminiConstants.RELEASE_API_KEY;
                            }
                            if (!AbstractC2049j.m4276G0(str, "header", false)) {
                                if (!AbstractC2049j.m4276G0(str, "action_bar", false)) {
                                    if (!AbstractC2049j.m4276G0(str, "toolbar", false)) {
                                    }
                                }
                            }
                        }
                        Rect rect = new Rect();
                        m3011A.getBoundsInScreen(rect);
                        if (rect.width() > 0 && rect.height() > 0) {
                            jarvisAccessibilityService.m3056h(rect.centerX(), rect.centerY());
                        }
                    }
                    this.f40c = true;
                    Log.d("JarvisAccessibility", "Tapped WhatsApp call button, watching for confirmation dialog...");
                }
            }
        }
        int i = this.f39b + 1;
        this.f39b = i;
        if (i < 16) {
            this.f43f.postDelayed(this, 350L);
        }
    }
}
