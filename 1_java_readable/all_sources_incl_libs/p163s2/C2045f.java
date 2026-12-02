package p163s2;

import java.util.regex.Matcher;
import kotlin.jvm.internal.AbstractC1547i;
import kotlin.jvm.internal.AbstractC1548j;
import p092a.AbstractC0979a;
import p133k2.InterfaceC1517a;

/* renamed from: s2.f */
/* loaded from: classes.dex */
public final class C2045f extends AbstractC1548j implements InterfaceC1517a {

    /* renamed from: b */
    public final /* synthetic */ C2047h f6868b;

    /* renamed from: c */
    public final /* synthetic */ String f6869c;

    /* renamed from: d */
    public final /* synthetic */ int f6870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2045f(C2047h c2047h, String str, int i) {
        super(0);
        this.f6868b = c2047h;
        this.f6869c = str;
        this.f6870d = i;
    }

    @Override // p133k2.InterfaceC1517a
    public final Object invoke() {
        C2047h c2047h = this.f6868b;
        String str = this.f6869c;
        AbstractC1547i.m3505e("input", str);
        Matcher matcher = c2047h.f6872b.matcher(str);
        AbstractC1547i.m3504d("matcher(...)", matcher);
        return AbstractC0979a.m2040c(matcher, this.f6870d, str);
    }
}
