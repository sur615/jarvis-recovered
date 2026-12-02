package p030H1;

import com.jarvis.assistant.background.JarvisConversationService;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;
import p079V1.AbstractC0815g;
import p079V1.C0810b;
import p079V1.C0811c;
import p079V1.C0812d;
import p079V1.C0813e;
import p079V1.C0814f;
import p085X1.C0914j;
import p088Y1.AbstractC0930j;
import p099b2.InterfaceC1170d;
import p103c2.EnumC1187a;
import p108d2.AbstractC1384h;
import p133k2.InterfaceC1528l;
import p164t.AbstractC2059a;

/* renamed from: H1.v */
/* loaded from: classes.dex */
public final class C0315v extends AbstractC1384h implements InterfaceC1528l {

    /* renamed from: b */
    public final /* synthetic */ JarvisConversationService f1103b;

    /* renamed from: c */
    public final /* synthetic */ String f1104c;

    /* renamed from: d */
    public final /* synthetic */ Integer f1105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0315v(JarvisConversationService jarvisConversationService, String str, Integer num, InterfaceC1170d interfaceC1170d) {
        super(1, interfaceC1170d);
        this.f1103b = jarvisConversationService;
        this.f1104c = str;
        this.f1105d = num;
    }

    @Override // p108d2.AbstractC1377a
    public final InterfaceC1170d create(InterfaceC1170d interfaceC1170d) {
        return new C0315v(this.f1103b, this.f1104c, this.f1105d, interfaceC1170d);
    }

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        return ((C0315v) create((InterfaceC1170d) obj)).invokeSuspend(C0914j.f3069a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p108d2.AbstractC1377a
    public final Object invokeSuspend(Object obj) {
        AbstractC0730a c0812d;
        AbstractC0730a c0814f;
        EnumC1187a enumC1187a = EnumC1187a.f4024b;
        AbstractC0730a.m1569P(obj);
        Object obj2 = AbstractC0815g.f2644a;
        String str = this.f1104c;
        JarvisConversationService jarvisConversationService = this.f1103b;
        List m1714a = AbstractC0815g.m1714a(jarvisConversationService, str);
        if (m1714a.isEmpty()) {
            c0812d = new C0813e(str);
        } else {
            Integer num = this.f1105d;
            Integer valueOf = num != null ? Integer.valueOf(num.intValue() - 1) : null;
            if (valueOf == null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                AbstractC1547i.m3504d("toLowerCase(...)", lowerCase);
                Pattern compile = Pattern.compile("\\b(2|2nd|second|dual)\\b");
                AbstractC1547i.m3504d("compile(...)", compile);
                if (compile.matcher(lowerCase).find()) {
                    valueOf = 1;
                } else {
                    Pattern compile2 = Pattern.compile("\\b(1|1st|first)\\b");
                    AbstractC1547i.m3504d("compile(...)", compile2);
                    if (compile2.matcher(lowerCase).find()) {
                        valueOf = 0;
                    }
                }
            }
            int size = m1714a.size();
            AbstractC0730a abstractC0730a = C0811c.f2639a;
            if (size < 2 && !AbstractC0815g.m1715b(jarvisConversationService, ((C0810b) m1714a.get(0)).f2635b)) {
                if (AbstractC0815g.m1716c(jarvisConversationService, (C0810b) m1714a.get(0), 1)) {
                    c0814f = new C0814f((C0810b) m1714a.get(0));
                    c0812d = c0814f;
                }
                c0812d = abstractC0730a;
            } else if (valueOf != null && AbstractC0930j.m1929e0(m1714a).m4195f(valueOf.intValue())) {
                int intValue = valueOf.intValue() + 1;
                C0810b c0810b = (C0810b) m1714a.get(valueOf.intValue());
                if (AbstractC0815g.m1716c(jarvisConversationService, c0810b, intValue)) {
                    c0814f = new C0814f(c0810b);
                    c0812d = c0814f;
                }
                c0812d = abstractC0730a;
            } else if (valueOf == null || m1714a.size() != 1) {
                if (m1714a.size() < 2) {
                    C0810b c0810b2 = (C0810b) m1714a.get(0);
                    String m4317a = AbstractC2059a.m4317a(((C0810b) m1714a.get(0)).f2634a, " 2");
                    String str2 = c0810b2.f2635b;
                    AbstractC1547i.m3505e("label", m4317a);
                    m1714a = AbstractC0930j.m1931g0(m1714a.get(0), new C0810b(m4317a, str2, c0810b2.f2636c, c0810b2.f2637d, true));
                }
                c0812d = new C0812d(str, m1714a);
            } else {
                if (AbstractC0815g.m1716c(jarvisConversationService, (C0810b) m1714a.get(0), valueOf.intValue() + 1)) {
                    c0814f = new C0814f((C0810b) m1714a.get(0));
                    c0812d = c0814f;
                }
                c0812d = abstractC0730a;
            }
        }
        return Boolean.valueOf((c0812d instanceof C0814f) || (c0812d instanceof C0812d));
    }
}
