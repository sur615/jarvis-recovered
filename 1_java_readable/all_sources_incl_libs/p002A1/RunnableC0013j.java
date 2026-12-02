package p002A1;

import android.graphics.Typeface;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;

/* renamed from: A1.j */
/* loaded from: classes.dex */
public final class RunnableC0013j implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f35b = 2;

    /* renamed from: c */
    public int f36c;

    /* renamed from: d */
    public final /* synthetic */ Object f37d;

    /* renamed from: e */
    public final /* synthetic */ Object f38e;

    public RunnableC0013j(TextView textView, Typeface typeface, int i) {
        this.f37d = textView;
        this.f38e = typeface;
        this.f36c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AccessibilityNodeInfo m3013C;
        switch (this.f35b) {
            case 0:
                JarvisAccessibilityService jarvisAccessibilityService = (JarvisAccessibilityService) this.f37d;
                AccessibilityNodeInfo rootInActiveWindow = jarvisAccessibilityService.getRootInActiveWindow();
                if (rootInActiveWindow != null && (m3013C = JarvisAccessibilityService.m3013C(rootInActiveWindow)) != null) {
                    JarvisAccessibilityService.m3021a(jarvisAccessibilityService, m3013C);
                    Log.d("JarvisAccessibility", "Successfully tapped WhatsApp send button on attempt " + this.f36c + ". Disarming.");
                    break;
                } else {
                    int i = this.f36c + 1;
                    this.f36c = i;
                    if (i < 14) {
                        ((Handler) this.f38e).postDelayed(this, 300L);
                        break;
                    }
                }
                break;
            case 1:
                ((BottomSheetBehavior) this.f38e).m2567K((View) this.f37d, this.f36c, false);
                break;
            default:
                ((TextView) this.f37d).setTypeface((Typeface) this.f38e, this.f36c);
                break;
        }
    }

    public RunnableC0013j(JarvisAccessibilityService jarvisAccessibilityService, Handler handler) {
        this.f37d = jarvisAccessibilityService;
        this.f38e = handler;
    }

    public RunnableC0013j(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.f38e = bottomSheetBehavior;
        this.f37d = view;
        this.f36c = i;
    }
}
