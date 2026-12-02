package p163s2;

import java.util.regex.Matcher;
import kotlin.jvm.internal.AbstractC1546h;
import kotlin.jvm.internal.AbstractC1547i;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1528l;

/* renamed from: s2.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C2046g extends AbstractC1546h implements InterfaceC1528l {

    /* renamed from: b */
    public static final C2046g f6871b = new C2046g(1, C2044e.class, "next", "next()Lkotlin/text/MatchResult;", 0);

    @Override // p133k2.InterfaceC1528l
    public final Object invoke(Object obj) {
        C2044e c2044e = (C2044e) obj;
        AbstractC1547i.m3505e("p0", c2044e);
        Matcher matcher = c2044e.f6865a;
        int end = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = c2044e.f6866b;
        if (end > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        AbstractC1547i.m3504d("matcher(...)", matcher2);
        return AbstractC0979a.m2040c(matcher2, end, charSequence);
    }
}
