package p061Q1;

import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.view.View;
import android.widget.Toast;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.GeminiConstants;
import com.jarvis.assistant.p104ui.home.MainActivity;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import com.jarvis.assistant.p104ui.permission.PermissionActivity;
import com.jarvis.assistant.p104ui.settings.ApiConnectionActivity;
import com.sun.jna.Platform;
import kotlin.jvm.internal.AbstractC1547i;
import p030H1.C0297d;
import p040K2.AbstractC0415l;
import p042L0.C0429b;
import p075U0.C0752e;
import p082W1.C0852d;
import p105d.C1327h;
import p120h.AbstractActivityC1430i;
import p120h.C1423b;
import p163s2.AbstractC2057r;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;

/* renamed from: Q1.f */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0658f implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ int f2235b;

    /* renamed from: c */
    public final /* synthetic */ C0674v f2236c;

    public /* synthetic */ ViewOnClickListenerC0658f(C0674v c0674v, int i) {
        this.f2235b = i;
        this.f2236c = c0674v;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MainActivity mainActivity;
        int i = 1;
        switch (this.f2235b) {
            case 0:
                C0674v c0674v = this.f2236c;
                try {
                    c0674v.m3280P(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + c0674v.m3275K().getPackageName())));
                    break;
                } catch (Exception unused) {
                    Toast.makeText(c0674v.m3275K(), "Open Android Settings → Apps → JARVIS → Display over other apps.", 1).show();
                    return;
                }
            case 1:
                AbstractActivityC1430i m3282g = this.f2236c.m3282g();
                mainActivity = m3282g instanceof MainActivity ? (MainActivity) m3282g : null;
                if (mainActivity != null) {
                    mainActivity.m3132z(1);
                    break;
                }
                break;
            case 2:
                AbstractActivityC1430i m3282g2 = this.f2236c.m3282g();
                mainActivity = m3282g2 instanceof MainActivity ? (MainActivity) m3282g2 : null;
                if (mainActivity != null) {
                    mainActivity.m3132z(2);
                    break;
                }
                break;
            case 3:
                C0674v c0674v2 = this.f2236c;
                c0674v2.m1442U(new C0297d(c0674v2, i));
                break;
            case 4:
                AbstractActivityC1430i m3282g3 = this.f2236c.m3282g();
                mainActivity = m3282g3 instanceof MainActivity ? (MainActivity) m3282g3 : null;
                if (mainActivity != null) {
                    C0752e c0752e = C0852d.f2749s;
                    if (!((Boolean) ((C2269v) ((InterfaceC2261n) c0752e.m1631p().f2758h.f5726c)).m4750f()).booleanValue()) {
                        if (!((Boolean) ((C2269v) ((InterfaceC2261n) JarvisConversationService.f4622E0.f5726c)).m4750f()).booleanValue() || !AbstractC1547i.m3501a(((C2269v) ((InterfaceC2261n) JarvisConversationService.f4630M0.f5726c)).m4750f(), "LIVE")) {
                            Toast.makeText(mainActivity, "Start Jarvis and wait for LIVE before sharing your screen.", 1).show();
                            break;
                        } else {
                            C1327h c1327h = mainActivity.f4735M;
                            Intent createScreenCaptureIntent = ((MediaProjectionManager) mainActivity.f4734L.getValue()).createScreenCaptureIntent();
                            AbstractC1547i.m3504d("createScreenCaptureIntent(...)", createScreenCaptureIntent);
                            c1327h.mo3160a(createScreenCaptureIntent);
                            break;
                        }
                    } else {
                        JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                        c0752e.m1631p().m1764d();
                        JarvisConversationService jarvisConversationService2 = JarvisConversationService.f4620C0;
                        if (jarvisConversationService2 != null) {
                            jarvisConversationService2.m3107R();
                        }
                        Toast.makeText(mainActivity, "Screen sharing stopped.", 0).show();
                        break;
                    }
                }
                break;
            case 5:
                C0674v c0674v3 = this.f2236c;
                c0674v3.m3280P(new Intent(c0674v3.m3275K(), (Class<?>) MemoryActivity.class));
                break;
            case 6:
                C0674v c0674v4 = this.f2236c;
                c0674v4.getClass();
                String[] strArr = (String[]) GeminiConstants.INSTANCE.getSUPPORTED_LANGUAGES().toArray(new String[0]);
                String m784g = c0674v4.m1440S().m784g();
                int length = strArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                    } else if (!AbstractC2057r.m4316z0(strArr[i3], m784g)) {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    i3 = 0;
                }
                C0429b c0429b = new C0429b(c0674v4.m3275K());
                C1423b c1423b = (C1423b) c0429b.f654c;
                c1423b.f5273d = "Select Conversation Language";
                DialogInterfaceOnClickListenerC0657e dialogInterfaceOnClickListenerC0657e = new DialogInterfaceOnClickListenerC0657e(strArr, 0, c0674v4);
                c1423b.f5283n = strArr;
                c1423b.f5285p = dialogInterfaceOnClickListenerC0657e;
                c1423b.f5288s = i3;
                c1423b.f5287r = true;
                c1423b.f5278i = "Cancel";
                c0429b.m423d();
                break;
            case Platform.AIX /* 7 */:
                C0674v c0674v5 = this.f2236c;
                Context m3275K = c0674v5.m3275K();
                if (AbstractC0415l.m966h(m3275K, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC0415l.m966h(m3275K, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    c0674v5.f2272e0.mo3160a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                    break;
                } else {
                    c0674v5.m1439R();
                    break;
                }
            case Platform.ANDROID /* 8 */:
                C0674v c0674v6 = this.f2236c;
                c0674v6.m3280P(new Intent(c0674v6.m3275K(), (Class<?>) ApiConnectionActivity.class));
                break;
            case Platform.GNU /* 9 */:
                Context m3275K2 = this.f2236c.m3275K();
                try {
                    Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
                    intent.addFlags(268435456);
                    m3275K2.startActivity(intent);
                    break;
                } catch (Exception unused2) {
                    return;
                }
            case 10:
                C0674v c0674v7 = this.f2236c;
                c0674v7.m3280P(new Intent(c0674v7.m3275K(), (Class<?>) PermissionActivity.class));
                break;
            default:
                AbstractActivityC1430i m3282g4 = this.f2236c.m3282g();
                mainActivity = m3282g4 instanceof MainActivity ? (MainActivity) m3282g4 : null;
                if (mainActivity != null) {
                    mainActivity.m3131y();
                    break;
                }
                break;
        }
    }
}
