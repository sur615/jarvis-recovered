package p006B1;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: B1.o */
/* loaded from: classes.dex */
public final class C0058o {

    /* renamed from: a */
    public final String f235a;

    /* renamed from: b */
    public final String f236b;

    /* renamed from: c */
    public final String f237c;

    /* renamed from: d */
    public final String f238d;

    /* renamed from: e */
    public final String f239e;

    /* renamed from: f */
    public final List f240f;

    /* renamed from: g */
    public final ArrayList f241g;

    /* renamed from: h */
    public final ArrayList f242h;

    /* renamed from: i */
    public final Set f243i;

    /* renamed from: j */
    public final String f244j;

    /* renamed from: k */
    public final String f245k;

    /* renamed from: l */
    public final String f246l;

    /* renamed from: m */
    public final String f247m;

    /* renamed from: n */
    public final int f248n;

    /* renamed from: o */
    public final int f249o;

    /* renamed from: p */
    public final int f250p;

    /* renamed from: q */
    public final long f251q;

    /* renamed from: r */
    public final boolean f252r;

    /* renamed from: s */
    public final String f253s;

    /* renamed from: t */
    public final String f254t;

    public C0058o(String str, String str2, String str3, String str4, String str5, List list, ArrayList arrayList, ArrayList arrayList2, Set set, String str6, String str7, String str8, String str9, int i, int i3, int i4, long j, boolean z2, String str10, String str11) {
        AbstractC1547i.m3505e("taskId", str);
        AbstractC1547i.m3505e("originalGoal", str2);
        AbstractC1547i.m3505e("normalizedGoal", str3);
        AbstractC1547i.m3505e("currentStatus", str9);
        this.f235a = str;
        this.f236b = str2;
        this.f237c = str3;
        this.f238d = str4;
        this.f239e = str5;
        this.f240f = list;
        this.f241g = arrayList;
        this.f242h = arrayList2;
        this.f243i = set;
        this.f244j = str6;
        this.f245k = str7;
        this.f246l = str8;
        this.f247m = str9;
        this.f248n = i;
        this.f249o = i3;
        this.f250p = i4;
        this.f251q = j;
        this.f252r = z2;
        this.f253s = str10;
        this.f254t = str11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0058o)) {
            return false;
        }
        C0058o c0058o = (C0058o) obj;
        return AbstractC1547i.m3501a(this.f235a, c0058o.f235a) && AbstractC1547i.m3501a(this.f236b, c0058o.f236b) && AbstractC1547i.m3501a(this.f237c, c0058o.f237c) && this.f238d.equals(c0058o.f238d) && AbstractC1547i.m3501a(this.f239e, c0058o.f239e) && this.f240f.equals(c0058o.f240f) && this.f241g.equals(c0058o.f241g) && this.f242h.equals(c0058o.f242h) && this.f243i.equals(c0058o.f243i) && AbstractC1547i.m3501a(this.f244j, c0058o.f244j) && AbstractC1547i.m3501a(this.f245k, c0058o.f245k) && AbstractC1547i.m3501a(this.f246l, c0058o.f246l) && AbstractC1547i.m3501a(this.f247m, c0058o.f247m) && this.f248n == c0058o.f248n && this.f249o == c0058o.f249o && this.f250p == c0058o.f250p && this.f251q == c0058o.f251q && this.f252r == c0058o.f252r && AbstractC1547i.m3501a(this.f253s, c0058o.f253s) && AbstractC1547i.m3501a(this.f254t, c0058o.f254t);
    }

    public final int hashCode() {
        int m234g = AbstractC0087a.m234g(this.f238d, AbstractC0087a.m234g(this.f237c, AbstractC0087a.m234g(this.f236b, this.f235a.hashCode() * 31, 31), 31), 31);
        String str = this.f239e;
        int hashCode = (this.f243i.hashCode() + ((this.f242h.hashCode() + ((this.f241g.hashCode() + ((this.f240f.hashCode() + ((m234g + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        String str2 = this.f244j;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f245k;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f246l;
        int hashCode4 = (Boolean.hashCode(this.f252r) + ((Long.hashCode(this.f251q) + ((Integer.hashCode(this.f250p) + ((Integer.hashCode(this.f249o) + ((Integer.hashCode(this.f248n) + AbstractC0087a.m234g(this.f247m, (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str5 = this.f253s;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f254t;
        return hashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AgentTaskSnapshot(taskId=");
        sb.append(this.f235a);
        sb.append(", originalGoal=");
        sb.append(this.f236b);
        sb.append(", normalizedGoal=");
        sb.append(this.f237c);
        sb.append(", currentPlan=");
        sb.append(this.f238d);
        sb.append(", currentStepId=");
        sb.append(this.f239e);
        sb.append(", steps=");
        sb.append(this.f240f);
        sb.append(", completedSteps=");
        sb.append(this.f241g);
        sb.append(", pendingSteps=");
        sb.append(this.f242h);
        sb.append(", processedItems=");
        sb.append(this.f243i);
        sb.append(", currentObservation=");
        sb.append(this.f244j);
        sb.append(", lastAction=");
        sb.append(this.f245k);
        sb.append(", lastActionResult=");
        sb.append(this.f246l);
        sb.append(", currentStatus=");
        sb.append(this.f247m);
        sb.append(", progressPercentage=");
        sb.append(this.f248n);
        sb.append(", retryCount=");
        sb.append(this.f249o);
        sb.append(", recoveryCount=");
        sb.append(this.f250p);
        sb.append(", lastProgressTimestamp=");
        sb.append(this.f251q);
        sb.append(", cancellationRequested=");
        sb.append(this.f252r);
        sb.append(", finalVerificationResult=");
        sb.append(this.f253s);
        sb.append(", failureReason=");
        return AbstractC0087a.m243p(sb, this.f254t, ")");
    }
}
