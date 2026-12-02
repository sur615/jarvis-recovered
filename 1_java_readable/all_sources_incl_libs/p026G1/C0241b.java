package p026G1;

import com.jarvis.assistant.JarvisApp;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.p104ui.home.MainActivity;
import com.jarvis.assistant.p104ui.memory.MemoryActivity;
import com.jarvis.assistant.p104ui.settings.ApiConnectionActivity;
import com.jarvis.assistant.p104ui.settings.PersonaActivity;
import com.jarvis.assistant.p104ui.settings.SettingsFragment;
import com.jarvis.assistant.p104ui.voice.VoiceEnrollmentActivity;
import com.sun.jna.Platform;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC1547i;
import p011C2.C0132s;
import p011C2.C0133t;
import p034I1.C0351t;
import p057P1.C0596e;
import p061Q1.C0652X;
import p061Q1.C0674v;
import p085X1.C0914j;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1517a;
import p165t0.AbstractC2097x;
import p178w2.C2269v;

/* renamed from: G1.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C0241b implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ int f871b;

    public /* synthetic */ C0241b(int i) {
        this.f871b = i;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        byte[] bArr;
        int i;
        short m2050m;
        int i3;
        short m2050m2;
        int i4;
        int i5 = 44100;
        int i6 = 264;
        int i7 = 32767;
        int i8 = 3528;
        switch (this.f871b) {
            case 0:
                C0132s c0132s = new C0132s();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c0132s.m292a(8L, timeUnit);
                c0132s.m293b(8L, timeUnit);
                return new C0133t(c0132s);
            case 1:
                JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                if (jarvisConversationService != null) {
                    jarvisConversationService.m3107R();
                }
                return C0914j.f3069a;
            case 2:
                C2269v c2269v = JarvisApp.f4580n;
                return AbstractC2097x.m4394a().m3010d();
            case 3:
                int i9 = MainActivity.f4723P;
                return new C0674v();
            case 4:
                int i10 = MainActivity.f4723P;
                return new C0596e();
            case 5:
                int i11 = MainActivity.f4723P;
                return new SettingsFragment();
            case 6:
                int i12 = MainActivity.f4723P;
                return new C0652X();
            case Platform.AIX /* 7 */:
                int i13 = MemoryActivity.f4738H;
                C2269v c2269v2 = JarvisApp.f4580n;
                C0351t c0351t = AbstractC2097x.m4394a().f4586e;
                if (c0351t != null) {
                    return c0351t;
                }
                AbstractC1547i.m3508h("memoryRepository");
                throw null;
            case Platform.ANDROID /* 8 */:
                int i14 = ApiConnectionActivity.f4757E;
                C2269v c2269v3 = JarvisApp.f4580n;
                return AbstractC2097x.m4394a().m3010d();
            case Platform.GNU /* 9 */:
                int i15 = PersonaActivity.f4767E;
                C2269v c2269v4 = JarvisApp.f4580n;
                return AbstractC2097x.m4394a().m3010d();
            case 10:
                C2269v c2269v5 = JarvisApp.f4580n;
                return AbstractC2097x.m4394a().m3010d();
            case Platform.NETBSD /* 11 */:
                C2269v c2269v6 = JarvisApp.f4580n;
                return AbstractC2097x.m4394a().m3010d();
            case 12:
                int i16 = VoiceEnrollmentActivity.f4775M;
                C2269v c2269v7 = JarvisApp.f4580n;
                return AbstractC2097x.m4394a().m3010d();
            case 13:
                C0132s c0132s2 = new C0132s();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                c0132s2.m292a(10L, timeUnit2);
                c0132s2.m293b(10L, timeUnit2);
                c0132s2.f502h = true;
                return new C0133t(c0132s2);
            case 14:
                byte[] bArr2 = new byte[23814];
                int i17 = 0;
                int i18 = 0;
                while (i17 < 11907) {
                    if (i17 < 3969) {
                        double d3 = i17;
                        double d4 = d3 / 44100;
                        double d5 = d3 / 352;
                        if (d5 > 1.0d) {
                            d5 = 1.0d;
                        }
                        i = i7;
                        bArr = bArr2;
                        m2050m = (short) AbstractC0979a.m2050m((int) (((Math.sin(d4 * 7380.606452931574d) * 0.3d) + Math.sin(d4 * 3690.303226465787d)) * AbstractC0979a.m2048k((3969 - i17) / 1323, 0.0d) * d5 * 22000.0d), -32767, i7);
                    } else if (i17 < 4851) {
                        i = i7;
                        bArr = bArr2;
                        m2050m = 0;
                    } else {
                        double d6 = i17 - 4851;
                        double d7 = d6 / 44100;
                        bArr = bArr2;
                        double d8 = d6 / 264;
                        if (d8 > 1.0d) {
                            d8 = 1.0d;
                        }
                        double m2048k = AbstractC0979a.m2048k((7056 - r8) / (7056 * 0.75d), 0.0d);
                        i = 32767;
                        m2050m = (short) AbstractC0979a.m2050m((int) (((Math.sin(d7 * 16587.609210954106d) * 0.15d) + (Math.sin(d7 * 11058.406140636072d) * 0.35d) + Math.sin(d7 * 5529.203070318036d)) * d8 * m2048k * m2048k * 25000.0d), -32767, 32767);
                        i3 = 1;
                        int i19 = i18 + 1;
                        bArr[i18] = (byte) (m2050m & 255);
                        i18 += 2;
                        bArr[i19] = (byte) ((m2050m >> 8) & 255);
                        i17 += i3;
                        i7 = i;
                        bArr2 = bArr;
                    }
                    i3 = 1;
                    int i192 = i18 + 1;
                    bArr[i18] = (byte) (m2050m & 255);
                    i18 += 2;
                    bArr[i192] = (byte) ((m2050m >> 8) & 255);
                    i17 += i3;
                    i7 = i;
                    bArr2 = bArr;
                }
                return bArr2;
            default:
                byte[] bArr3 = new byte[22050];
                int i20 = 0;
                int i21 = 0;
                while (i20 < 11025) {
                    if (i20 < i8) {
                        double d9 = i20;
                        double d10 = d9 / i5;
                        double d11 = d9 / i6;
                        if (d11 > 1.0d) {
                            d11 = 1.0d;
                        }
                        m2050m2 = (short) AbstractC0979a.m2050m((int) (((Math.sin(d10 * 11058.406140636072d) * 0.25d) + Math.sin(d10 * 5529.203070318036d)) * AbstractC0979a.m2048k((3528 - i20) / 1543, 0.0d) * d11 * 20000.0d), -32767, 32767);
                        i4 = 1;
                    } else if (i20 < 4410) {
                        i4 = 1;
                        m2050m2 = 0;
                    } else {
                        double d12 = i20 - 4410;
                        double d13 = d12 / 44100;
                        double d14 = d12 / 264;
                        if (d14 > 1.0d) {
                            d14 = 1.0d;
                        }
                        double m2048k2 = AbstractC0979a.m2048k((6615 - r3) / (6615 * 0.7d), 0.0d);
                        m2050m2 = (short) AbstractC0979a.m2050m((int) (((Math.sin(d13 * 7380.606452931574d) * 0.2d) + Math.sin(d13 * 3690.303226465787d)) * d14 * m2048k2 * m2048k2 * 21000.0d), -32767, 32767);
                        i4 = 1;
                        int i22 = i21 + 1;
                        bArr3[i21] = (byte) (m2050m2 & 255);
                        i21 += 2;
                        bArr3[i22] = (byte) ((m2050m2 >> 8) & 255);
                        i20 += i4;
                        i8 = 3528;
                        i5 = 44100;
                        i6 = 264;
                    }
                    int i222 = i21 + 1;
                    bArr3[i21] = (byte) (m2050m2 & 255);
                    i21 += 2;
                    bArr3[i222] = (byte) ((m2050m2 >> 8) & 255);
                    i20 += i4;
                    i8 = 3528;
                    i5 = 44100;
                    i6 = 264;
                }
                return bArr3;
        }
    }
}
