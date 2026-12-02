package p163s2;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.internal.AbstractC1547i;

/* renamed from: s2.e */
/* loaded from: classes.dex */
public final class C2044e {

    /* renamed from: a */
    public final Matcher f6865a;

    /* renamed from: b */
    public final CharSequence f6866b;

    /* renamed from: c */
    public C2043d f6867c;

    public C2044e(Matcher matcher, CharSequence charSequence) {
        AbstractC1547i.m3505e("input", charSequence);
        this.f6865a = matcher;
        this.f6866b = charSequence;
    }

    /* renamed from: a */
    public final List m4274a() {
        if (this.f6867c == null) {
            this.f6867c = new C2043d(this);
        }
        C2043d c2043d = this.f6867c;
        AbstractC1547i.m3502b(c2043d);
        return c2043d;
    }
}
