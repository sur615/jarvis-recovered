package p055P;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: P.i */
/* loaded from: classes.dex */
public final class C0547i {

    /* renamed from: a */
    public final DisplayCutout f1972a;

    public C0547i(DisplayCutout displayCutout) {
        this.f1972a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0547i.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f1972a, ((C0547i) obj).f1972a);
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f1972a.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f1972a + "}";
    }
}
