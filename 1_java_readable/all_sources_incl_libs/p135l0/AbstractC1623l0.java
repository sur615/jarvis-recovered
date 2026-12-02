package p135l0;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.sun.jna.Function;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p055P.AbstractC0521P;

/* renamed from: l0.l0 */
/* loaded from: classes.dex */
public abstract class AbstractC1623l0 {

    /* renamed from: t */
    public static final List f5798t = Collections.emptyList();

    /* renamed from: a */
    public final View f5799a;

    /* renamed from: b */
    public WeakReference f5800b;

    /* renamed from: j */
    public int f5808j;

    /* renamed from: r */
    public RecyclerView f5816r;

    /* renamed from: s */
    public AbstractC1587M f5817s;

    /* renamed from: c */
    public int f5801c = -1;

    /* renamed from: d */
    public int f5802d = -1;

    /* renamed from: e */
    public long f5803e = -1;

    /* renamed from: f */
    public int f5804f = -1;

    /* renamed from: g */
    public int f5805g = -1;

    /* renamed from: h */
    public AbstractC1623l0 f5806h = null;

    /* renamed from: i */
    public AbstractC1623l0 f5807i = null;

    /* renamed from: k */
    public ArrayList f5809k = null;

    /* renamed from: l */
    public List f5810l = null;

    /* renamed from: m */
    public int f5811m = 0;

    /* renamed from: n */
    public C1603b0 f5812n = null;

    /* renamed from: o */
    public boolean f5813o = false;

    /* renamed from: p */
    public int f5814p = 0;

    /* renamed from: q */
    public int f5815q = -1;

    public AbstractC1623l0(View view) {
        if (view == null) {
            throw new IllegalArgumentException("itemView may not be null");
        }
        this.f5799a = view;
    }

    /* renamed from: a */
    public final void m3671a(int i) {
        this.f5808j = i | this.f5808j;
    }

    /* renamed from: b */
    public final int m3672b() {
        int i = this.f5805g;
        return i == -1 ? this.f5801c : i;
    }

    /* renamed from: c */
    public final List m3673c() {
        ArrayList arrayList;
        return ((this.f5808j & 1024) != 0 || (arrayList = this.f5809k) == null || arrayList.size() == 0) ? f5798t : this.f5810l;
    }

    /* renamed from: d */
    public final boolean m3674d(int i) {
        return (i & this.f5808j) != 0;
    }

    /* renamed from: e */
    public final boolean m3675e() {
        View view = this.f5799a;
        return (view.getParent() == null || view.getParent() == this.f5816r) ? false : true;
    }

    /* renamed from: f */
    public final boolean m3676f() {
        return (this.f5808j & 1) != 0;
    }

    /* renamed from: g */
    public final boolean m3677g() {
        return (this.f5808j & 4) != 0;
    }

    /* renamed from: h */
    public final boolean m3678h() {
        if ((this.f5808j & 16) == 0) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            if (!this.f5799a.hasTransientState()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final boolean m3679i() {
        return (this.f5808j & 8) != 0;
    }

    /* renamed from: j */
    public final boolean m3680j() {
        return this.f5812n != null;
    }

    /* renamed from: k */
    public final boolean m3681k() {
        return (this.f5808j & Function.MAX_NARGS) != 0;
    }

    /* renamed from: l */
    public final boolean m3682l() {
        return (this.f5808j & 2) != 0;
    }

    /* renamed from: m */
    public final void m3683m(int i, boolean z2) {
        if (this.f5802d == -1) {
            this.f5802d = this.f5801c;
        }
        if (this.f5805g == -1) {
            this.f5805g = this.f5801c;
        }
        if (z2) {
            this.f5805g += i;
        }
        this.f5801c += i;
        View view = this.f5799a;
        if (view.getLayoutParams() != null) {
            ((C1596W) view.getLayoutParams()).f5695c = true;
        }
    }

    /* renamed from: n */
    public final void m3684n() {
        if (RecyclerView.f3707A0 && m3681k()) {
            throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
        }
        this.f5808j = 0;
        this.f5801c = -1;
        this.f5802d = -1;
        this.f5803e = -1L;
        this.f5805g = -1;
        this.f5811m = 0;
        this.f5806h = null;
        this.f5807i = null;
        ArrayList arrayList = this.f5809k;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f5808j &= -1025;
        this.f5814p = 0;
        this.f5815q = -1;
        RecyclerView.m2339l(this);
    }

    /* renamed from: o */
    public final void m3685o(boolean z2) {
        int i = this.f5811m;
        int i3 = z2 ? i - 1 : i + 1;
        this.f5811m = i3;
        if (i3 < 0) {
            this.f5811m = 0;
            if (RecyclerView.f3707A0) {
                throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            }
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
        } else if (!z2 && i3 == 1) {
            this.f5808j |= 16;
        } else if (z2 && i3 == 0) {
            this.f5808j &= -17;
        }
        if (RecyclerView.f3708B0) {
            Log.d("RecyclerView", "setIsRecyclable val:" + z2 + ":" + this);
        }
    }

    /* renamed from: p */
    public final boolean m3686p() {
        return (this.f5808j & 128) != 0;
    }

    /* renamed from: q */
    public final boolean m3687q() {
        return (this.f5808j & 32) != 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f5801c + " id=" + this.f5803e + ", oldPos=" + this.f5802d + ", pLpos:" + this.f5805g);
        if (m3680j()) {
            sb.append(" scrap ");
            sb.append(this.f5813o ? "[changeScrap]" : "[attachedScrap]");
        }
        if (m3677g()) {
            sb.append(" invalid");
        }
        if (!m3676f()) {
            sb.append(" unbound");
        }
        if ((this.f5808j & 2) != 0) {
            sb.append(" update");
        }
        if (m3679i()) {
            sb.append(" removed");
        }
        if (m3686p()) {
            sb.append(" ignored");
        }
        if (m3681k()) {
            sb.append(" tmpDetached");
        }
        if (!m3678h()) {
            sb.append(" not recyclable(" + this.f5811m + ")");
        }
        if ((this.f5808j & 512) != 0 || m3677g()) {
            sb.append(" undefined adapter position");
        }
        if (this.f5799a.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }
}
