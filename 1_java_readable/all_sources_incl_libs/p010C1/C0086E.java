package p010C1;

import com.jarvis.assistant.data.model.GeminiConstants;
import kotlin.jvm.internal.AbstractC1547i;
import p070S2.AbstractC0730a;

/* renamed from: C1.E */
/* loaded from: classes.dex */
public final class C0086E {

    /* renamed from: a */
    public final AbstractC0730a f353a;

    /* renamed from: b */
    public final float f354b;

    /* renamed from: c */
    public final String f355c;

    public /* synthetic */ C0086E() {
        this(null, 0.0f, GeminiConstants.RELEASE_API_KEY);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0086E)) {
            return false;
        }
        C0086E c0086e = (C0086E) obj;
        return AbstractC1547i.m3501a(this.f353a, c0086e.f353a) && Float.compare(this.f354b, c0086e.f354b) == 0 && AbstractC1547i.m3501a(this.f355c, c0086e.f355c);
    }

    public final int hashCode() {
        AbstractC0730a abstractC0730a = this.f353a;
        return this.f355c.hashCode() + ((Float.hashCode(this.f354b) + ((abstractC0730a == null ? 0 : abstractC0730a.hashCode()) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedCommandResult(command=");
        sb.append(this.f353a);
        sb.append(", confidence=");
        sb.append(this.f354b);
        sb.append(", matchedPattern=");
        return AbstractC0087a.m243p(sb, this.f355c, ")");
    }

    public C0086E(AbstractC0730a abstractC0730a, float f3, String str) {
        AbstractC1547i.m3505e("matchedPattern", str);
        this.f353a = abstractC0730a;
        this.f354b = f3;
        this.f355c = str;
    }
}
