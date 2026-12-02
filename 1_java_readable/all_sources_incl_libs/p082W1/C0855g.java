package p082W1;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;
import kotlin.jvm.internal.AbstractC1547i;
import p006B1.C0059p;
import p010C1.AbstractC0087a;

/* renamed from: W1.g */
/* loaded from: classes.dex */
public final class C0855g {

    /* renamed from: a */
    public final boolean f2786a;

    /* renamed from: b */
    public final AccessibilityNodeInfo f2787b;

    /* renamed from: c */
    public final List f2788c;

    /* renamed from: d */
    public final C0059p f2789d;

    /* renamed from: e */
    public final boolean f2790e;

    /* renamed from: f */
    public final String f2791f;

    public C0855g(boolean z2, AccessibilityNodeInfo accessibilityNodeInfo, List list, C0059p c0059p, boolean z3, String str) {
        AbstractC1547i.m3505e("elements", list);
        this.f2786a = z2;
        this.f2787b = accessibilityNodeInfo;
        this.f2788c = list;
        this.f2789d = c0059p;
        this.f2790e = z3;
        this.f2791f = str;
    }

    /* renamed from: a */
    public final boolean m1782a() {
        return this.f2786a;
    }

    /* renamed from: b */
    public final C0059p m1783b() {
        return this.f2789d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0855g)) {
            return false;
        }
        C0855g c0855g = (C0855g) obj;
        return this.f2786a == c0855g.f2786a && AbstractC1547i.m3501a(this.f2787b, c0855g.f2787b) && AbstractC1547i.m3501a(this.f2788c, c0855g.f2788c) && AbstractC1547i.m3501a(this.f2789d, c0855g.f2789d) && this.f2790e == c0855g.f2790e && this.f2791f.equals(c0855g.f2791f);
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f2786a) * 31;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f2787b;
        int hashCode2 = (this.f2788c.hashCode() + ((hashCode + (accessibilityNodeInfo == null ? 0 : accessibilityNodeInfo.hashCode())) * 31)) * 31;
        C0059p c0059p = this.f2789d;
        return this.f2791f.hashCode() + ((Boolean.hashCode(this.f2790e) + ((hashCode2 + (c0059p != null ? c0059p.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UiWaitResult(ready=");
        sb.append(this.f2786a);
        sb.append(", root=");
        sb.append(this.f2787b);
        sb.append(", elements=");
        sb.append(this.f2788c);
        sb.append(", signature=");
        sb.append(this.f2789d);
        sb.append(", changedFromPrevious=");
        sb.append(this.f2790e);
        sb.append(", reason=");
        return AbstractC0087a.m243p(sb, this.f2791f, ")");
    }
}
