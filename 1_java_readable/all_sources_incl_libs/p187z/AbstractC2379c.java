package p187z;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import p176w.AbstractC2245i;
import p176w.C2240d;

/* renamed from: z.c */
/* loaded from: classes.dex */
public abstract class AbstractC2379c extends View {

    /* renamed from: b */
    public int[] f7842b;

    /* renamed from: c */
    public int f7843c;

    /* renamed from: d */
    public Context f7844d;

    /* renamed from: e */
    public AbstractC2245i f7845e;

    /* renamed from: f */
    public String f7846f;

    /* renamed from: g */
    public String f7847g;

    /* renamed from: h */
    public HashMap f7848h;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4937a(String str) {
        Context context;
        int i;
        HashMap hashMap;
        if (str == null || str.length() == 0 || (context = this.f7844d) == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (isInEditMode() && constraintLayout != null) {
            Object obj = (trim == null || (hashMap = constraintLayout.f3487n) == null || !hashMap.containsKey(trim)) ? null : constraintLayout.f3487n.get(trim);
            if (obj instanceof Integer) {
                i = ((Integer) obj).intValue();
                if (i == 0 && constraintLayout != null) {
                    i = m4942f(constraintLayout, trim);
                }
                if (i == 0) {
                    try {
                        i = AbstractC2393q.class.getField(trim).getInt(null);
                    } catch (Exception unused) {
                    }
                }
                if (i == 0) {
                    i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
                }
                if (i == 0) {
                    this.f7848h.put(Integer.valueOf(i), trim);
                    m4938b(i);
                    return;
                } else {
                    Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
                    return;
                }
            }
        }
        i = 0;
        if (i == 0) {
            i = m4942f(constraintLayout, trim);
        }
        if (i == 0) {
        }
        if (i == 0) {
        }
        if (i == 0) {
        }
    }

    /* renamed from: b */
    public final void m4938b(int i) {
        if (i == getId()) {
            return;
        }
        int i3 = this.f7843c + 1;
        int[] iArr = this.f7842b;
        if (i3 > iArr.length) {
            this.f7842b = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f7842b;
        int i4 = this.f7843c;
        iArr2[i4] = i;
        this.f7843c = i4 + 1;
    }

    /* renamed from: c */
    public final void m4939c(String str) {
        if (str == null || str.length() == 0 || this.f7844d == null) {
            return;
        }
        String trim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof C2381e) && trim.equals(((C2381e) layoutParams).f7874Y)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m4938b(childAt.getId());
                }
            }
        }
    }

    /* renamed from: d */
    public final void m4940d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i = 0; i < this.f7843c; i++) {
            View view = (View) constraintLayout.f3475b.get(this.f7842b[i]);
            if (view != null) {
                view.setVisibility(visibility);
                if (elevation > 0.0f) {
                    view.setTranslationZ(view.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* renamed from: e */
    public void mo4941e(ConstraintLayout constraintLayout) {
    }

    /* renamed from: f */
    public final int m4942f(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.f7844d.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* renamed from: g */
    public void mo4943g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC2394r.f8053b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 35) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f7846f = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f7847g = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f7842b, this.f7843c);
    }

    /* renamed from: h */
    public abstract void mo2147h(C2240d c2240d, boolean z2);

    /* renamed from: i */
    public final void m4944i() {
        if (this.f7845e == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof C2381e) {
            ((C2381e) layoutParams).f7907p0 = this.f7845e;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f7846f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f7847g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i3) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f7846f = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.f7843c = 0;
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf == -1) {
                m4937a(str.substring(i));
                return;
            } else {
                m4937a(str.substring(i, indexOf));
                i = indexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f7847g = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.f7843c = 0;
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf == -1) {
                m4939c(str.substring(i));
                return;
            } else {
                m4939c(str.substring(i, indexOf));
                i = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f7846f = null;
        this.f7843c = 0;
        for (int i : iArr) {
            m4938b(i);
        }
    }

    @Override // android.view.View
    public final void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.f7846f == null) {
            m4938b(i);
        }
    }
}
