package p006B1;

import androidx.room.RoomSQLiteQuery;
import com.jarvis.assistant.background.JarvisConversationService;
import com.jarvis.assistant.data.model.ConversationState;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p014D1.C0162a;
import p034I1.C0341j;
import p047M1.C0470c;
import p079V1.C0810b;
import p082W1.C0852d;
import p082W1.C0854f;
import p085X1.C0914j;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1528l;
import p163s2.AbstractC2049j;
import p163s2.AbstractC2057r;
import p178w2.C2269v;
import p178w2.InterfaceC2261n;
import p189z1.C2398a;

/* renamed from: B1.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0044a implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ int f127b;

    public /* synthetic */ C0044a(int i) {
        this.f127b = i;
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        C0470c c0470c;
        C0470c c0470c2;
        switch (this.f127b) {
            case 0:
                String str = (String) obj;
                AbstractC1547i.m3505e("value", str);
                String m4311C0 = AbstractC2057r.m4311C0(str, "\r\n", "\n");
                Pattern compile = Pattern.compile("\\s+");
                AbstractC1547i.m3504d("compile(...)", compile);
                String replaceAll = compile.matcher(m4311C0).replaceAll(" ");
                AbstractC1547i.m3504d("replaceAll(...)", replaceAll);
                return AbstractC2049j.m4303h1(replaceAll).toString();
            case 1:
                C0162a c0162a = (C0162a) obj;
                AbstractC1547i.m3505e("it", c0162a);
                return c0162a.f628b;
            case 2:
                Float f3 = (Float) obj;
                float floatValue = f3.floatValue();
                if (JarvisConversationService.f4627J0.m4750f() == ConversationState.SPEAKING) {
                    JarvisConversationService.f4631N0.m4751g(f3);
                    JarvisConversationService.f4632O0.m4751g(new C2398a(floatValue, 180.0f, AbstractC0979a.m2049l(0.7f * floatValue, 0.0f, 1.0f), AbstractC0979a.m2049l(0.9f * floatValue, 0.0f, 1.0f), AbstractC0979a.m2049l(0.4f * floatValue, 0.0f, 1.0f)));
                }
                return C0914j.f3069a;
            case 3:
                byte[] bArr = (byte[]) obj;
                AbstractC1547i.m3505e("jpegBytes", bArr);
                JarvisConversationService jarvisConversationService = JarvisConversationService.f4620C0;
                if (jarvisConversationService != null && (c0470c = jarvisConversationService.f4683i) != null && ((Boolean) ((C2269v) ((InterfaceC2261n) C0852d.f2749s.m1631p().f2758h.f5726c)).m4750f()).booleanValue() && c0470c.m1047d() && (c0470c2 = jarvisConversationService.f4683i) != null) {
                    c0470c2.m1050g(bArr);
                }
                return C0914j.f3069a;
            case 4:
                C0341j c0341j = (C0341j) obj;
                AbstractC1547i.m3505e("it", c0341j);
                return c0341j.f1182e;
            case 5:
                C0341j c0341j2 = (C0341j) obj;
                AbstractC1547i.m3505e("it", c0341j2);
                return c0341j2.f1182e;
            case 6:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b3}, 1));
            case Platform.AIX /* 7 */:
                C0064u c0064u = (C0064u) obj;
                AbstractC1547i.m3505e("step", c0064u);
                return (c0064u.f285d == EnumC0065v.f298g ? "✓" : "○") + " " + c0064u.f283b;
            case Platform.ANDROID /* 8 */:
                C0810b c0810b = (C0810b) obj;
                AbstractC1547i.m3505e("it", c0810b);
                String lowerCase = c0810b.f2634a.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                return lowerCase;
            case Platform.GNU /* 9 */:
                C0810b c0810b2 = (C0810b) obj;
                AbstractC1547i.m3505e("it", c0810b2);
                return Boolean.valueOf(c0810b2.f2638e);
            case 10:
                C0854f c0854f = (C0854f) obj;
                AbstractC1547i.m3505e("it", c0854f);
                String str2 = c0854f.f2779e;
                boolean z2 = true;
                if (!AbstractC2049j.m4276G0(str2, "url_bar", true) && !AbstractC2049j.m4276G0(str2, "omnibox", true)) {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case Platform.NETBSD /* 11 */:
                C0854f c0854f2 = (C0854f) obj;
                AbstractC1547i.m3505e("it", c0854f2);
                return c0854f2.f2776b + " " + c0854f2.f2777c;
            case 12:
                C0854f c0854f3 = (C0854f) obj;
                AbstractC1547i.m3505e("it", c0854f3);
                Locale locale = Locale.ROOT;
                AbstractC1547i.m3504d("ROOT", locale);
                String lowerCase2 = c0854f3.f2776b.toLowerCase(locale);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase2);
                String lowerCase3 = c0854f3.f2777c.toLowerCase(locale);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase3);
                return lowerCase2 + " " + lowerCase3;
            case 13:
                C0854f c0854f4 = (C0854f) obj;
                AbstractC1547i.m3505e("it", c0854f4);
                String str3 = c0854f4.f2779e;
                boolean z3 = true;
                if (!AbstractC2049j.m4276G0(str3, "url_bar", true) && !AbstractC2049j.m4276G0(str3, "omnibox", true)) {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 14:
                C0854f c0854f5 = (C0854f) obj;
                AbstractC1547i.m3505e("it", c0854f5);
                return c0854f5.f2776b + " " + c0854f5.f2777c;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                C0854f c0854f6 = (C0854f) obj;
                AbstractC1547i.m3505e("it", c0854f6);
                Locale locale2 = Locale.ROOT;
                AbstractC1547i.m3504d("ROOT", locale2);
                String lowerCase4 = c0854f6.f2776b.toLowerCase(locale2);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase4);
                String lowerCase5 = c0854f6.f2777c.toLowerCase(locale2);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase5);
                return lowerCase4 + " " + lowerCase5;
            case DLLCallback.DLL_FPTRS /* 16 */:
                C0854f c0854f7 = (C0854f) obj;
                return c0854f7.f2775a + ":" + c0854f7.m1775f() + "@" + c0854f7.f2780f.top;
            case 17:
                C0854f c0854f8 = (C0854f) obj;
                return c0854f8.f2775a + ":" + c0854f8.m1775f() + "@" + c0854f8.f2780f.top;
            default:
                C0854f c0854f9 = (C0854f) obj;
                return c0854f9.f2776b + " " + c0854f9.f2777c + " " + c0854f9.f2779e;
        }
    }
}
