package p079V1;

import android.content.ComponentName;
import android.os.UserHandle;
import kotlin.jvm.internal.AbstractC1547i;
import p010C1.AbstractC0087a;

/* renamed from: V1.b */
/* loaded from: classes.dex */
public final class C0810b {

    /* renamed from: a */
    public final String f2634a;

    /* renamed from: b */
    public final String f2635b;

    /* renamed from: c */
    public final UserHandle f2636c;

    /* renamed from: d */
    public final ComponentName f2637d;

    /* renamed from: e */
    public final boolean f2638e;

    public C0810b(String str, String str2, UserHandle userHandle, ComponentName componentName, boolean z2) {
        AbstractC1547i.m3505e("label", str);
        this.f2634a = str;
        this.f2635b = str2;
        this.f2636c = userHandle;
        this.f2637d = componentName;
        this.f2638e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0810b)) {
            return false;
        }
        C0810b c0810b = (C0810b) obj;
        return AbstractC1547i.m3501a(this.f2634a, c0810b.f2634a) && AbstractC1547i.m3501a(this.f2635b, c0810b.f2635b) && AbstractC1547i.m3501a(this.f2636c, c0810b.f2636c) && AbstractC1547i.m3501a(this.f2637d, c0810b.f2637d) && this.f2638e == c0810b.f2638e;
    }

    public final int hashCode() {
        int m234g = AbstractC0087a.m234g(this.f2635b, this.f2634a.hashCode() * 31, 31);
        UserHandle userHandle = this.f2636c;
        int hashCode = (m234g + (userHandle == null ? 0 : userHandle.hashCode())) * 31;
        ComponentName componentName = this.f2637d;
        return Boolean.hashCode(this.f2638e) + ((hashCode + (componentName != null ? componentName.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "InstalledApp(label=" + this.f2634a + ", packageName=" + this.f2635b + ", userHandle=" + this.f2636c + ", componentName=" + this.f2637d + ", isDualOrWorkProfile=" + this.f2638e + ")";
    }
}
