package p020F;

import android.content.res.Resources;
import java.util.Objects;

/* renamed from: F.m */
/* loaded from: classes.dex */
public final class C0210m {

    /* renamed from: a */
    public final Resources f743a;

    /* renamed from: b */
    public final Resources.Theme f744b;

    public C0210m(Resources resources, Resources.Theme theme) {
        this.f743a = resources;
        this.f744b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0210m.class != obj.getClass()) {
            return false;
        }
        C0210m c0210m = (C0210m) obj;
        return this.f743a.equals(c0210m.f743a) && Objects.equals(this.f744b, c0210m.f744b);
    }

    public final int hashCode() {
        return Objects.hash(this.f743a, this.f744b);
    }
}
