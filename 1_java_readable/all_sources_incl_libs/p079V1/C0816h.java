package p079V1;

import android.util.Log;
import com.jarvis.assistant.data.model.GeminiConstants;
import java.net.URLEncoder;
import java.util.ArrayList;
import p004B.C0040j;
import p011C2.C0133t;
import p011C2.C0137x;
import p027G2.C0258j;
import p034I1.C0338g;
import p070S2.AbstractC0730a;
import p085X1.C0911g;
import p085X1.C0914j;
import p088Y1.AbstractC0929i;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1532p;
import p163s2.AbstractC2049j;
import p164t.AbstractC2059a;
import p167t2.InterfaceC2164t;

/* renamed from: V1.h */
/* loaded from: classes.dex */
public final class C0816h extends AbstractC1384h implements InterfaceC1532p {

    /* renamed from: b */
    public final /* synthetic */ String f2645b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0816h(String str, InterfaceC1170d interfaceC1170d) {
        super(2, interfaceC1170d);
        this.f2645b = str;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(Object obj, InterfaceC1170d interfaceC1170d) {
        return new C0816h(this.f2645b, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1532p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0816h) create((InterfaceC2164t) obj, (InterfaceC1170d) obj2)).invokeSuspend(C0914j.f3069a);
    }

    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        String str = this.f2645b;
        if (AbstractC2049j.m4286Q0(str)) {
            return "Empty search query provided.";
        }
        try {
            String encode = URLEncoder.encode(str, "UTF-8");
            C0040j c0040j = new C0040j(3);
            c0040j.m136J("https://html.duckduckgo.com/html/?q=" + encode);
            c0040j.m154t("User-Agent", "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
            c0040j.m154t("Accept-Language", "en-US,en;q=0.9");
            C0338g m139c = c0040j.m139c();
            C0911g c0911g = C0817i.f2646a;
            C0133t c0133t = (C0133t) c0911g.getValue();
            c0133t.getClass();
            C0137x c0137x = new C0258j(c0133t, m139c, false).m637e().f577h;
            String str2 = GeminiConstants.RELEASE_API_KEY;
            ArrayList m1717a = C0817i.m1717a(c0137x != null ? c0137x.m302f() : GeminiConstants.RELEASE_API_KEY);
            if (!m1717a.isEmpty()) {
                return "Search Results for '" + str + "':\n\n" + AbstractC0929i.m1923u0(m1717a, "\n\n", null, null, null, 62);
            }
            String str3 = "https://www.google.com/search?q=" + encode + "&hl=en";
            C0040j c0040j2 = new C0040j(3);
            c0040j2.m136J(str3);
            c0040j2.m154t("User-Agent", "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
            C0338g m139c2 = c0040j2.m139c();
            C0133t c0133t2 = (C0133t) c0911g.getValue();
            c0133t2.getClass();
            C0137x c0137x2 = new C0258j(c0133t2, m139c2, false).m637e().f577h;
            if (c0137x2 != null) {
                str2 = c0137x2.m302f();
            }
            ArrayList m1718b = C0817i.m1718b(str2);
            if (m1718b.isEmpty()) {
                return "Could not extract direct answer snippets for '" + str + "'. Try asking with specific details.";
            }
            return "Search Results for '" + str + "':\n\n" + AbstractC0929i.m1923u0(m1718b, "\n\n", null, null, null, 62);
        } catch (Exception e) {
            Log.e("BuiltInChromeEngine", "Search failed for '" + str + "'", e);
            return AbstractC2059a.m4321e("Web research failed: ", e.getMessage());
        }
    }
}
