package p052O0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.room.RoomSQLiteQuery;
import com.google.android.material.appbar.MaterialToolbar;
import com.jarvis.assistant.R;
import com.sun.jna.win32.DLLCallback;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p004B.C0039i;
import p010C1.AbstractC0087a;
import p055P.AbstractC0521P;
import p188z0.AbstractC2397a;

/* renamed from: O0.k */
/* loaded from: classes.dex */
public abstract class AbstractC0496k {

    /* renamed from: a */
    public static final int[] f1866a = {R.attr.colorPrimary};

    /* renamed from: b */
    public static final int[] f1867b = {R.attr.colorPrimaryVariant};

    /* renamed from: c */
    public static final C0039i f1868c = new C0039i(2);

    /* renamed from: d */
    public static final /* synthetic */ int f1869d = 0;

    /* renamed from: a */
    public static void m1115a(Context context, AttributeSet attributeSet, int i, int i3) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8069F, i, i3);
        boolean z2 = obtainStyledAttributes.getBoolean(1, false);
        obtainStyledAttributes.recycle();
        if (z2) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m1117c(context, f1867b, "Theme.MaterialComponents");
            }
        }
        m1117c(context, f1866a, "Theme.AppCompat");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0.getResourceId(0, -1) != (-1)) goto L10;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1116b(Context context, AttributeSet attributeSet, int[] iArr, int i, int i3, int... iArr2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2397a.f8069F, i, i3);
        boolean z2 = false;
        if (!obtainStyledAttributes.getBoolean(2, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i3);
            for (int i4 : iArr2) {
                if (obtainStyledAttributes2.getResourceId(i4, -1) == -1) {
                    obtainStyledAttributes2.recycle();
                    break;
                }
            }
            obtainStyledAttributes2.recycle();
            z2 = true;
            obtainStyledAttributes.recycle();
            if (!z2) {
                throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
            }
        }
    }

    /* renamed from: c */
    public static void m1117c(Context context, int[] iArr, String str) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!obtainStyledAttributes.hasValue(i)) {
                obtainStyledAttributes.recycle();
                throw new IllegalArgumentException(AbstractC0087a.m241n("The style on this component requires your app theme to be ", str, " (or a descendant)."));
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    public static ArrayList m1118d(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < materialToolbar.getChildCount(); i++) {
            View childAt = materialToolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static boolean m1119e(View view) {
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        return view.getLayoutDirection() == 1;
    }

    /* renamed from: f */
    public static TypedArray m1120f(Context context, AttributeSet attributeSet, int[] iArr, int i, int i3, int... iArr2) {
        m1115a(context, attributeSet, i, i3);
        m1116b(context, attributeSet, iArr, i, i3, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i3);
    }

    /* renamed from: g */
    public static PorterDuff.Mode m1121g(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case DLLCallback.DLL_FPTRS /* 16 */:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
