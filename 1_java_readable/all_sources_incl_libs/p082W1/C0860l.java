package p082W1;

import com.jarvis.assistant.automation.accessibility.JarvisAccessibilityService;
import java.io.Serializable;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.C1558t;
import p133k2.InterfaceC1517a;

/* renamed from: W1.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C0860l implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f2805b;

    /* renamed from: c */
    public final /* synthetic */ JarvisAccessibilityService f2806c;

    /* renamed from: d */
    public final /* synthetic */ Serializable f2807d;

    public /* synthetic */ C0860l(JarvisAccessibilityService jarvisAccessibilityService, Serializable serializable, int i) {
        this.f2805b = i;
        this.f2806c = jarvisAccessibilityService;
        this.f2807d = serializable;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        boolean z2;
        switch (this.f2805b) {
            case 0:
                return Boolean.valueOf(this.f2806c.m3039M(((C0854f) ((C1558t) this.f2807d).f5536b).f2780f));
            default:
                JarvisAccessibilityService jarvisAccessibilityService = this.f2806c;
                jarvisAccessibilityService.getClass();
                String str = (String) this.f2807d;
                AbstractC1547i.m3505e("gesture", str);
                String lowerCase = str.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                switch (lowerCase.hashCode()) {
                    case 3015911:
                        if (lowerCase.equals("back")) {
                            z2 = jarvisAccessibilityService.performGlobalAction(1);
                            break;
                        }
                        z2 = false;
                        break;
                    case 3208415:
                        if (lowerCase.equals("home")) {
                            z2 = jarvisAccessibilityService.performGlobalAction(2);
                            break;
                        }
                        z2 = false;
                        break;
                    case 1082295672:
                        if (lowerCase.equals("recents")) {
                            z2 = jarvisAccessibilityService.performGlobalAction(3);
                            break;
                        }
                        z2 = false;
                        break;
                    case 1272354024:
                        if (lowerCase.equals("notifications")) {
                            z2 = jarvisAccessibilityService.performGlobalAction(4);
                            break;
                        }
                        z2 = false;
                        break;
                    default:
                        z2 = false;
                        break;
                }
                return Boolean.valueOf(z2);
        }
    }
}
