package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.room.RoomSQLiteQuery;
import com.sun.jna.Function;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import p019E2.C0197c;
import p026G1.C0247h;
import p039J2.C0403z;
import p168u.C2177c;
import p176w.AbstractC2245i;
import p176w.AbstractC2246j;
import p176w.C2237a;
import p176w.C2240d;
import p176w.C2241e;
import p176w.C2243g;
import p176w.C2244h;
import p179x.AbstractC2285o;
import p179x.C2273c;
import p179x.C2275e;
import p179x.C2279i;
import p179x.C2281k;
import p179x.C2283m;
import p187z.AbstractC2379c;
import p187z.AbstractC2380d;
import p187z.AbstractC2391o;
import p187z.AbstractC2394r;
import p187z.C2381e;
import p187z.C2382f;
import p187z.C2383g;
import p187z.C2390n;
import p187z.C2392p;
import p187z.C2395s;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: s */
    public static C2395s f3474s;

    /* renamed from: b */
    public final SparseArray f3475b;

    /* renamed from: c */
    public final ArrayList f3476c;

    /* renamed from: d */
    public final C2241e f3477d;

    /* renamed from: e */
    public int f3478e;

    /* renamed from: f */
    public int f3479f;

    /* renamed from: g */
    public int f3480g;

    /* renamed from: h */
    public int f3481h;

    /* renamed from: i */
    public boolean f3482i;

    /* renamed from: j */
    public int f3483j;

    /* renamed from: k */
    public C2390n f3484k;

    /* renamed from: l */
    public C0197c f3485l;

    /* renamed from: m */
    public int f3486m;

    /* renamed from: n */
    public HashMap f3487n;

    /* renamed from: o */
    public final SparseArray f3488o;

    /* renamed from: p */
    public final C2382f f3489p;

    /* renamed from: q */
    public int f3490q;

    /* renamed from: r */
    public int f3491r;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3475b = new SparseArray();
        this.f3476c = new ArrayList(4);
        this.f3477d = new C2241e();
        this.f3478e = 0;
        this.f3479f = 0;
        this.f3480g = Integer.MAX_VALUE;
        this.f3481h = Integer.MAX_VALUE;
        this.f3482i = true;
        this.f3483j = 257;
        this.f3484k = null;
        this.f3485l = null;
        this.f3486m = -1;
        this.f3487n = new HashMap();
        this.f3488o = new SparseArray();
        this.f3489p = new C2382f(this, this);
        this.f3490q = 0;
        this.f3491r = 0;
        m2150h(attributeSet, 0);
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    public static C2395s getSharedValues() {
        if (f3474s == null) {
            C2395s c2395s = new C2395s();
            new SparseIntArray();
            new HashMap();
            f3474s = c2395s;
        }
        return f3474s;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2381e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f3476c;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((AbstractC2379c) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i4 = (int) ((parseInt / 1080.0f) * width);
                        int i5 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f3 = i4;
                        float f4 = i5;
                        float f5 = i4 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f3, f4, f5, f4, paint);
                        float parseInt4 = i5 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f5, f4, f5, parseInt4, paint);
                        canvas.drawLine(f5, parseInt4, f3, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f3, f4, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f3, f4, f5, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f5, f4, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f3482i = true;
        super.forceLayout();
    }

    /* renamed from: g */
    public final C2240d m2149g(View view) {
        if (view == this) {
            return this.f3477d;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C2381e) {
            return ((C2381e) view.getLayoutParams()).f7907p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C2381e) {
            return ((C2381e) view.getLayoutParams()).f7907p0;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C2381e(-2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C2381e c2381e = new C2381e(context, attributeSet);
        c2381e.f7876a = -1;
        c2381e.f7878b = -1;
        c2381e.f7880c = -1.0f;
        c2381e.f7882d = true;
        c2381e.f7884e = -1;
        c2381e.f7886f = -1;
        c2381e.f7888g = -1;
        c2381e.f7890h = -1;
        c2381e.f7892i = -1;
        c2381e.f7894j = -1;
        c2381e.f7896k = -1;
        c2381e.f7898l = -1;
        c2381e.f7900m = -1;
        c2381e.f7902n = -1;
        c2381e.f7904o = -1;
        c2381e.f7906p = -1;
        c2381e.f7908q = 0;
        c2381e.f7909r = 0.0f;
        c2381e.f7910s = -1;
        c2381e.f7911t = -1;
        c2381e.f7912u = -1;
        c2381e.f7913v = -1;
        c2381e.f7914w = Integer.MIN_VALUE;
        c2381e.f7915x = Integer.MIN_VALUE;
        c2381e.f7916y = Integer.MIN_VALUE;
        c2381e.f7917z = Integer.MIN_VALUE;
        c2381e.f7850A = Integer.MIN_VALUE;
        c2381e.f7851B = Integer.MIN_VALUE;
        c2381e.f7852C = Integer.MIN_VALUE;
        c2381e.f7853D = 0;
        c2381e.f7854E = 0.5f;
        c2381e.f7855F = 0.5f;
        c2381e.f7856G = null;
        c2381e.f7857H = -1.0f;
        c2381e.f7858I = -1.0f;
        c2381e.f7859J = 0;
        c2381e.f7860K = 0;
        c2381e.f7861L = 0;
        c2381e.f7862M = 0;
        c2381e.f7863N = 0;
        c2381e.f7864O = 0;
        c2381e.f7865P = 0;
        c2381e.f7866Q = 0;
        c2381e.f7867R = 1.0f;
        c2381e.f7868S = 1.0f;
        c2381e.f7869T = -1;
        c2381e.f7870U = -1;
        c2381e.f7871V = -1;
        c2381e.f7872W = false;
        c2381e.f7873X = false;
        c2381e.f7874Y = null;
        c2381e.f7875Z = 0;
        c2381e.f7877a0 = true;
        c2381e.f7879b0 = true;
        c2381e.f7881c0 = false;
        c2381e.f7883d0 = false;
        c2381e.f7885e0 = false;
        c2381e.f7887f0 = -1;
        c2381e.f7889g0 = -1;
        c2381e.f7891h0 = -1;
        c2381e.f7893i0 = -1;
        c2381e.f7895j0 = Integer.MIN_VALUE;
        c2381e.f7897k0 = Integer.MIN_VALUE;
        c2381e.f7899l0 = 0.5f;
        c2381e.f7907p0 = new C2240d();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2394r.f8053b);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            int i3 = AbstractC2380d.f7849a.get(index);
            switch (i3) {
                case 1:
                    c2381e.f7871V = obtainStyledAttributes.getInt(index, c2381e.f7871V);
                    break;
                case 2:
                    int resourceId = obtainStyledAttributes.getResourceId(index, c2381e.f7906p);
                    c2381e.f7906p = resourceId;
                    if (resourceId == -1) {
                        c2381e.f7906p = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    c2381e.f7908q = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7908q);
                    break;
                case 4:
                    float f3 = obtainStyledAttributes.getFloat(index, c2381e.f7909r) % 360.0f;
                    c2381e.f7909r = f3;
                    if (f3 < 0.0f) {
                        c2381e.f7909r = (360.0f - f3) % 360.0f;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    c2381e.f7876a = obtainStyledAttributes.getDimensionPixelOffset(index, c2381e.f7876a);
                    break;
                case 6:
                    c2381e.f7878b = obtainStyledAttributes.getDimensionPixelOffset(index, c2381e.f7878b);
                    break;
                case Platform.AIX /* 7 */:
                    c2381e.f7880c = obtainStyledAttributes.getFloat(index, c2381e.f7880c);
                    break;
                case Platform.ANDROID /* 8 */:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, c2381e.f7884e);
                    c2381e.f7884e = resourceId2;
                    if (resourceId2 == -1) {
                        c2381e.f7884e = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case Platform.GNU /* 9 */:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, c2381e.f7886f);
                    c2381e.f7886f = resourceId3;
                    if (resourceId3 == -1) {
                        c2381e.f7886f = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, c2381e.f7888g);
                    c2381e.f7888g = resourceId4;
                    if (resourceId4 == -1) {
                        c2381e.f7888g = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case Platform.NETBSD /* 11 */:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, c2381e.f7890h);
                    c2381e.f7890h = resourceId5;
                    if (resourceId5 == -1) {
                        c2381e.f7890h = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, c2381e.f7892i);
                    c2381e.f7892i = resourceId6;
                    if (resourceId6 == -1) {
                        c2381e.f7892i = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, c2381e.f7894j);
                    c2381e.f7894j = resourceId7;
                    if (resourceId7 == -1) {
                        c2381e.f7894j = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, c2381e.f7896k);
                    c2381e.f7896k = resourceId8;
                    if (resourceId8 == -1) {
                        c2381e.f7896k = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case RoomSQLiteQuery.POOL_LIMIT /* 15 */:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, c2381e.f7898l);
                    c2381e.f7898l = resourceId9;
                    if (resourceId9 == -1) {
                        c2381e.f7898l = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case DLLCallback.DLL_FPTRS /* 16 */:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, c2381e.f7900m);
                    c2381e.f7900m = resourceId10;
                    if (resourceId10 == -1) {
                        c2381e.f7900m = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, c2381e.f7910s);
                    c2381e.f7910s = resourceId11;
                    if (resourceId11 == -1) {
                        c2381e.f7910s = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, c2381e.f7911t);
                    c2381e.f7911t = resourceId12;
                    if (resourceId12 == -1) {
                        c2381e.f7911t = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, c2381e.f7912u);
                    c2381e.f7912u = resourceId13;
                    if (resourceId13 == -1) {
                        c2381e.f7912u = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 20:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, c2381e.f7913v);
                    c2381e.f7913v = resourceId14;
                    if (resourceId14 == -1) {
                        c2381e.f7913v = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    c2381e.f7914w = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7914w);
                    break;
                case 22:
                    c2381e.f7915x = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7915x);
                    break;
                case 23:
                    c2381e.f7916y = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7916y);
                    break;
                case 24:
                    c2381e.f7917z = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7917z);
                    break;
                case 25:
                    c2381e.f7850A = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7850A);
                    break;
                case 26:
                    c2381e.f7851B = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7851B);
                    break;
                case 27:
                    c2381e.f7872W = obtainStyledAttributes.getBoolean(index, c2381e.f7872W);
                    break;
                case 28:
                    c2381e.f7873X = obtainStyledAttributes.getBoolean(index, c2381e.f7873X);
                    break;
                case 29:
                    c2381e.f7854E = obtainStyledAttributes.getFloat(index, c2381e.f7854E);
                    break;
                case 30:
                    c2381e.f7855F = obtainStyledAttributes.getFloat(index, c2381e.f7855F);
                    break;
                case 31:
                    int i4 = obtainStyledAttributes.getInt(index, 0);
                    c2381e.f7861L = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 32:
                    int i5 = obtainStyledAttributes.getInt(index, 0);
                    c2381e.f7862M = i5;
                    if (i5 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 33:
                    try {
                        c2381e.f7863N = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7863N);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, c2381e.f7863N) == -2) {
                            c2381e.f7863N = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 34:
                    try {
                        c2381e.f7865P = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7865P);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, c2381e.f7865P) == -2) {
                            c2381e.f7865P = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 35:
                    c2381e.f7867R = Math.max(0.0f, obtainStyledAttributes.getFloat(index, c2381e.f7867R));
                    c2381e.f7861L = 2;
                    break;
                case 36:
                    try {
                        c2381e.f7864O = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7864O);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, c2381e.f7864O) == -2) {
                            c2381e.f7864O = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 37:
                    try {
                        c2381e.f7866Q = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7866Q);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, c2381e.f7866Q) == -2) {
                            c2381e.f7866Q = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 38:
                    c2381e.f7868S = Math.max(0.0f, obtainStyledAttributes.getFloat(index, c2381e.f7868S));
                    c2381e.f7862M = 2;
                    break;
                default:
                    switch (i3) {
                        case 44:
                            C2390n.m4961h(c2381e, obtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            c2381e.f7857H = obtainStyledAttributes.getFloat(index, c2381e.f7857H);
                            break;
                        case 46:
                            c2381e.f7858I = obtainStyledAttributes.getFloat(index, c2381e.f7858I);
                            break;
                        case 47:
                            c2381e.f7859J = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            c2381e.f7860K = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            c2381e.f7869T = obtainStyledAttributes.getDimensionPixelOffset(index, c2381e.f7869T);
                            break;
                        case 50:
                            c2381e.f7870U = obtainStyledAttributes.getDimensionPixelOffset(index, c2381e.f7870U);
                            break;
                        case 51:
                            c2381e.f7874Y = obtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = obtainStyledAttributes.getResourceId(index, c2381e.f7902n);
                            c2381e.f7902n = resourceId15;
                            if (resourceId15 == -1) {
                                c2381e.f7902n = obtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            int resourceId16 = obtainStyledAttributes.getResourceId(index, c2381e.f7904o);
                            c2381e.f7904o = resourceId16;
                            if (resourceId16 == -1) {
                                c2381e.f7904o = obtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            c2381e.f7853D = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7853D);
                            break;
                        case 55:
                            c2381e.f7852C = obtainStyledAttributes.getDimensionPixelSize(index, c2381e.f7852C);
                            break;
                        default:
                            switch (i3) {
                                case Function.THROW_LAST_ERROR /* 64 */:
                                    C2390n.m4960g(c2381e, obtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    C2390n.m4960g(c2381e, obtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    c2381e.f7875Z = obtainStyledAttributes.getInt(index, c2381e.f7875Z);
                                    break;
                                case 67:
                                    c2381e.f7882d = obtainStyledAttributes.getBoolean(index, c2381e.f7882d);
                                    break;
                            }
                    }
            }
        }
        obtainStyledAttributes.recycle();
        c2381e.m4945a();
        return c2381e;
    }

    public int getMaxHeight() {
        return this.f3481h;
    }

    public int getMaxWidth() {
        return this.f3480g;
    }

    public int getMinHeight() {
        return this.f3479f;
    }

    public int getMinWidth() {
        return this.f3478e;
    }

    public int getOptimizationLevel() {
        return this.f3477d.f7431D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        C2241e c2241e = this.f3477d;
        if (c2241e.f7404j == null) {
            int id2 = getId();
            if (id2 != -1) {
                c2241e.f7404j = getContext().getResources().getResourceEntryName(id2);
            } else {
                c2241e.f7404j = "parent";
            }
        }
        if (c2241e.f7401h0 == null) {
            c2241e.f7401h0 = c2241e.f7404j;
            Log.v("ConstraintLayout", " setDebugName " + c2241e.f7401h0);
        }
        Iterator it = c2241e.f7440q0.iterator();
        while (it.hasNext()) {
            C2240d c2240d = (C2240d) it.next();
            View view = c2240d.f7397f0;
            if (view != null) {
                if (c2240d.f7404j == null && (id = view.getId()) != -1) {
                    c2240d.f7404j = getContext().getResources().getResourceEntryName(id);
                }
                if (c2240d.f7401h0 == null) {
                    c2240d.f7401h0 = c2240d.f7404j;
                    Log.v("ConstraintLayout", " setDebugName " + c2240d.f7401h0);
                }
            }
        }
        c2241e.mo4695n(sb);
        return sb.toString();
    }

    /* renamed from: h */
    public final void m2150h(AttributeSet attributeSet, int i) {
        C2241e c2241e = this.f3477d;
        c2241e.f7397f0 = this;
        C2382f c2382f = this.f3489p;
        c2241e.f7444u0 = c2382f;
        c2241e.f7442s0.f7606f = c2382f;
        this.f3475b.put(getId(), this);
        this.f3484k = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC2394r.f8053b, i, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    this.f3478e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3478e);
                } else if (index == 17) {
                    this.f3479f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3479f);
                } else if (index == 14) {
                    this.f3480g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3480g);
                } else if (index == 15) {
                    this.f3481h = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3481h);
                } else if (index == 113) {
                    this.f3483j = obtainStyledAttributes.getInt(index, this.f3483j);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m2151i(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f3485l = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C2390n c2390n = new C2390n();
                        this.f3484k = c2390n;
                        c2390n.m4964e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f3484k = null;
                    }
                    this.f3486m = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        c2241e.f7431D0 = this.f3483j;
        C2177c.f7123p = c2241e.m4711W(512);
    }

    /* renamed from: i */
    public final void m2151i(int i) {
        int eventType;
        C0403z c0403z;
        Context context = getContext();
        C0197c c0197c = new C0197c(26, false);
        c0197c.f709c = new SparseArray();
        c0197c.f710d = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            eventType = xml.getEventType();
            c0403z = null;
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
        while (true) {
            char c3 = 1;
            if (eventType == 1) {
                this.f3485l = c0197c;
                return;
            }
            if (eventType == 0) {
                xml.getName();
            } else if (eventType == 2) {
                String name = xml.getName();
                switch (name.hashCode()) {
                    case -1349929691:
                        if (name.equals("ConstraintSet")) {
                            c3 = 4;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 80204913:
                        if (name.equals("State")) {
                            c3 = 2;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 1382829617:
                        if (name.equals("StateSet")) {
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 1657696882:
                        if (name.equals("layoutDescription")) {
                            c3 = 0;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 1901439077:
                        if (name.equals("Variant")) {
                            c3 = 3;
                            break;
                        }
                        c3 = 65535;
                        break;
                    default:
                        c3 = 65535;
                        break;
                }
                if (c3 == 2) {
                    c0403z = new C0403z(context, xml);
                    ((SparseArray) c0197c.f709c).put(c0403z.f1454a, c0403z);
                } else if (c3 == 3) {
                    C2383g c2383g = new C2383g(context, xml);
                    if (c0403z != null) {
                        ((ArrayList) c0403z.f1456c).add(c2383g);
                    }
                } else if (c3 == 4) {
                    c0197c.m464I(context, xml);
                }
            }
            eventType = xml.next();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x032b  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2152j(C2241e c2241e, int i, int i3, int i4) {
        int i5;
        int max;
        int i6;
        int max2;
        int i7;
        int i8;
        boolean z2;
        C2382f c2382f;
        int i9;
        int i10;
        int i11;
        boolean z3;
        ArrayList arrayList;
        int i12;
        C2382f c2382f2;
        int i13;
        C2382f c2382f3;
        boolean z4;
        C2281k c2281k;
        C2283m c2283m;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z5;
        Iterator it;
        Iterator it2;
        boolean z6;
        C2241e c2241e2 = c2241e;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        int max3 = Math.max(0, getPaddingTop());
        int max4 = Math.max(0, getPaddingBottom());
        int i20 = max3 + max4;
        int paddingWidth = getPaddingWidth();
        C2382f c2382f4 = this.f3489p;
        c2382f4.f7919b = max3;
        c2382f4.f7920c = max4;
        c2382f4.f7921d = paddingWidth;
        c2382f4.f7922e = i20;
        c2382f4.f7923f = i3;
        c2382f4.f7924g = i4;
        int max5 = Math.max(0, getPaddingStart());
        int max6 = Math.max(0, getPaddingEnd());
        int i21 = 1;
        if (max5 <= 0 && max6 <= 0) {
            max5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            max5 = max6;
        }
        int i22 = size - paddingWidth;
        int i23 = size2 - i20;
        int i24 = c2382f4.f7922e;
        int i25 = c2382f4.f7921d;
        int childCount = getChildCount();
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    i5 = 0;
                } else {
                    i5 = Math.min(this.f3480g - i25, i22);
                    i21 = 1;
                }
            } else if (childCount == 0) {
                max = Math.max(0, this.f3478e);
                i5 = max;
                i21 = 2;
            } else {
                i5 = 0;
                i21 = 2;
            }
        } else if (childCount == 0) {
            max = Math.max(0, this.f3478e);
            i5 = max;
            i21 = 2;
        } else {
            i5 = i22;
            i21 = 2;
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                i6 = mode2 != 1073741824 ? 0 : Math.min(this.f3481h - i24, i23);
                i7 = 1;
            } else if (childCount == 0) {
                max2 = Math.max(0, this.f3479f);
                i6 = max2;
                i7 = 2;
            } else {
                i6 = 0;
                i7 = 2;
            }
        } else if (childCount == 0) {
            max2 = Math.max(0, this.f3479f);
            i6 = max2;
            i7 = 2;
        } else {
            i6 = i23;
            i7 = 2;
        }
        int m4696q = c2241e.m4696q();
        C2275e c2275e = c2241e2.f7442s0;
        int i26 = i5;
        if (i26 != m4696q || i6 != c2241e.m4692k()) {
            c2275e.f7603c = true;
        }
        c2241e2.f7384Y = 0;
        c2241e2.f7385Z = 0;
        int i27 = this.f3480g - i25;
        int[] iArr = c2241e2.f7362C;
        iArr[0] = i27;
        iArr[1] = this.f3481h - i24;
        c2241e2.f7389b0 = 0;
        c2241e2.f7391c0 = 0;
        c2241e2.m4679M(i21);
        c2241e2.m4681O(i26);
        c2241e2.m4680N(i7);
        c2241e2.m4678L(i6);
        int i28 = this.f3478e - i25;
        if (i28 < 0) {
            c2241e2.f7389b0 = 0;
        } else {
            c2241e2.f7389b0 = i28;
        }
        int i29 = this.f3479f - i24;
        if (i29 < 0) {
            c2241e2.f7391c0 = 0;
        } else {
            c2241e2.f7391c0 = i29;
        }
        c2241e2.f7447x0 = max5;
        c2241e2.f7448y0 = max3;
        C0247h c0247h = c2241e2.f7441r0;
        c0247h.getClass();
        C2382f c2382f5 = c2241e2.f7444u0;
        int size3 = c2241e2.f7440q0.size();
        int m4696q2 = c2241e.m4696q();
        int m4692k = c2241e.m4692k();
        boolean m4727c = AbstractC2246j.m4727c(i, 128);
        boolean z7 = m4727c || AbstractC2246j.m4727c(i, 64);
        if (z7) {
            for (int i30 = 0; i30 < size3; i30++) {
                C2240d c2240d = (C2240d) c2241e2.f7440q0.get(i30);
                int[] iArr2 = c2240d.f7417p0;
                boolean z8 = (iArr2[0] == 3) && (iArr2[1] == 3) && c2240d.f7382W > 0.0f;
                if ((c2240d.m4703x() && z8) || ((c2240d.m4704y() && z8) || (c2240d instanceof C2243g) || c2240d.m4703x() || c2240d.m4704y())) {
                    i8 = 1073741824;
                    z7 = false;
                    break;
                }
            }
        }
        i8 = 1073741824;
        boolean z9 = ((mode == i8 && mode2 == i8) || m4727c) & z7;
        if (z9) {
            int min = Math.min(iArr[0], i22);
            int min2 = Math.min(iArr[1], i23);
            if (mode == 1073741824 && c2241e.m4696q() != min) {
                c2241e2.m4681O(min);
                c2241e2.f7442s0.f7602b = true;
            }
            if (mode2 == 1073741824 && c2241e.m4692k() != min2) {
                c2241e2.m4678L(min2);
                c2241e2.f7442s0.f7602b = true;
            }
            if (mode == 1073741824 && mode2 == 1073741824) {
                boolean z10 = c2275e.f7602b;
                C2241e c2241e3 = c2275e.f7601a;
                if (z10 || c2275e.f7603c) {
                    Iterator it3 = c2241e3.f7440q0.iterator();
                    while (it3.hasNext()) {
                        C2240d c2240d2 = (C2240d) it3.next();
                        c2240d2.m4689h();
                        c2240d2.f7386a = false;
                        c2240d2.f7392d.m4782n();
                        c2240d2.f7394e.m4785m();
                    }
                    i16 = 0;
                    c2241e3.m4689h();
                    c2241e3.f7386a = false;
                    c2241e3.f7392d.m4782n();
                    c2241e3.f7394e.m4785m();
                    c2275e.f7603c = false;
                } else {
                    i16 = 0;
                }
                c2275e.m4761b(c2275e.f7604d);
                c2241e3.f7384Y = i16;
                c2241e3.f7385Z = i16;
                int m4691j = c2241e3.m4691j(i16);
                int m4691j2 = c2241e3.m4691j(1);
                if (c2275e.f7602b) {
                    c2275e.m4762c();
                }
                int m4697r = c2241e3.m4697r();
                int m4698s = c2241e3.m4698s();
                z2 = z9;
                c2241e3.f7392d.f7641h.mo4769d(m4697r);
                c2241e3.f7394e.f7641h.mo4769d(m4698s);
                c2275e.m4766g();
                ArrayList arrayList2 = c2275e.f7605e;
                c2382f = c2382f5;
                if (m4691j == 2 || m4691j2 == 2) {
                    if (m4727c) {
                        Iterator it4 = arrayList2.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                if (!((AbstractC2285o) it4.next()).mo4757k()) {
                                    m4727c = false;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    if (m4727c && m4691j == 2) {
                        c2241e3.m4679M(1);
                        i9 = m4696q2;
                        c2241e3.m4681O(c2275e.m4763d(c2241e3, 0));
                        c2241e3.f7392d.f7638e.mo4769d(c2241e3.m4696q());
                    } else {
                        i9 = m4696q2;
                    }
                    if (m4727c && m4691j2 == 2) {
                        i17 = 1;
                        c2241e3.m4680N(1);
                        c2241e3.m4678L(c2275e.m4763d(c2241e3, 1));
                        c2241e3.f7394e.f7638e.mo4769d(c2241e3.m4692k());
                        int[] iArr3 = c2241e3.f7417p0;
                        i10 = m4692k;
                        i18 = iArr3[0];
                        if (i18 != i17 || i18 == 4) {
                            int m4696q3 = c2241e3.m4696q() + m4697r;
                            c2241e3.f7392d.f7642i.mo4769d(m4696q3);
                            c2241e3.f7392d.f7638e.mo4769d(m4696q3 - m4697r);
                            c2275e.m4766g();
                            i19 = iArr3[1];
                            if (i19 != 1 || i19 == 4) {
                                int m4692k2 = c2241e3.m4692k() + m4698s;
                                c2241e3.f7394e.f7642i.mo4769d(m4692k2);
                                c2241e3.f7394e.f7638e.mo4769d(m4692k2 - m4698s);
                            }
                            c2275e.m4766g();
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        it = arrayList2.iterator();
                        while (it.hasNext()) {
                            AbstractC2285o abstractC2285o = (AbstractC2285o) it.next();
                            if (abstractC2285o.f7635b != c2241e3 || abstractC2285o.f7640g) {
                                abstractC2285o.mo4754e();
                            }
                        }
                        it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            AbstractC2285o abstractC2285o2 = (AbstractC2285o) it2.next();
                            if (z5 || abstractC2285o2.f7635b != c2241e3) {
                                if (!abstractC2285o2.f7641h.f7618j || ((!abstractC2285o2.f7642i.f7618j && !(abstractC2285o2 instanceof C2279i)) || (!abstractC2285o2.f7638e.f7618j && !(abstractC2285o2 instanceof C2273c) && !(abstractC2285o2 instanceof C2279i)))) {
                                    z6 = false;
                                    break;
                                }
                            }
                        }
                        z6 = true;
                        c2241e3.m4679M(m4691j);
                        c2241e3.m4680N(m4691j2);
                        z3 = z6;
                        i15 = 1073741824;
                        i11 = 2;
                    }
                } else {
                    i9 = m4696q2;
                }
                i17 = 1;
                int[] iArr32 = c2241e3.f7417p0;
                i10 = m4692k;
                i18 = iArr32[0];
                if (i18 != i17) {
                }
                int m4696q32 = c2241e3.m4696q() + m4697r;
                c2241e3.f7392d.f7642i.mo4769d(m4696q32);
                c2241e3.f7392d.f7638e.mo4769d(m4696q32 - m4697r);
                c2275e.m4766g();
                i19 = iArr32[1];
                if (i19 != 1) {
                }
                int m4692k22 = c2241e3.m4692k() + m4698s;
                c2241e3.f7394e.f7642i.mo4769d(m4692k22);
                c2241e3.f7394e.f7638e.mo4769d(m4692k22 - m4698s);
                c2275e.m4766g();
                z5 = true;
                it = arrayList2.iterator();
                while (it.hasNext()) {
                }
                it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                }
                z6 = true;
                c2241e3.m4679M(m4691j);
                c2241e3.m4680N(m4691j2);
                z3 = z6;
                i15 = 1073741824;
                i11 = 2;
            } else {
                z2 = z9;
                c2382f = c2382f5;
                i9 = m4696q2;
                i10 = m4692k;
                boolean z11 = c2275e.f7602b;
                C2241e c2241e4 = c2275e.f7601a;
                if (z11) {
                    Iterator it5 = c2241e4.f7440q0.iterator();
                    while (it5.hasNext()) {
                        C2240d c2240d3 = (C2240d) it5.next();
                        c2240d3.m4689h();
                        c2240d3.f7386a = false;
                        C2281k c2281k2 = c2240d3.f7392d;
                        c2281k2.f7638e.f7618j = false;
                        c2281k2.f7640g = false;
                        c2281k2.m4782n();
                        C2283m c2283m2 = c2240d3.f7394e;
                        c2283m2.f7638e.f7618j = false;
                        c2283m2.f7640g = false;
                        c2283m2.m4785m();
                    }
                    i14 = 0;
                    c2241e4.m4689h();
                    c2241e4.f7386a = false;
                    C2281k c2281k3 = c2241e4.f7392d;
                    c2281k3.f7638e.f7618j = false;
                    c2281k3.f7640g = false;
                    c2281k3.m4782n();
                    C2283m c2283m3 = c2241e4.f7394e;
                    c2283m3.f7638e.f7618j = false;
                    c2283m3.f7640g = false;
                    c2283m3.m4785m();
                    c2275e.m4762c();
                } else {
                    i14 = 0;
                }
                c2275e.m4761b(c2275e.f7604d);
                c2241e4.f7384Y = i14;
                c2241e4.f7385Z = i14;
                c2241e4.f7392d.f7641h.mo4769d(i14);
                c2241e4.f7394e.f7641h.mo4769d(i14);
                i15 = 1073741824;
                if (mode == 1073741824) {
                    z3 = c2241e2.m4709T(i14, m4727c);
                    i11 = 1;
                } else {
                    i11 = 0;
                    z3 = true;
                }
                if (mode2 == 1073741824) {
                    z3 &= c2241e2.m4709T(1, m4727c);
                    i11++;
                }
            }
            if (z3) {
                c2241e2.mo4682P(mode == i15, mode2 == i15);
            }
        } else {
            z2 = z9;
            c2382f = c2382f5;
            i9 = m4696q2;
            i10 = m4692k;
            i11 = 0;
            z3 = false;
        }
        if (z3 && i11 == 2) {
            return;
        }
        int i31 = c2241e2.f7431D0;
        if (size3 > 0) {
            int size4 = c2241e2.f7440q0.size();
            boolean m4711W = c2241e2.m4711W(64);
            C2382f c2382f6 = c2241e2.f7444u0;
            for (int i32 = 0; i32 < size4; i32++) {
                C2240d c2240d4 = (C2240d) c2241e2.f7440q0.get(i32);
                if (!(c2240d4 instanceof C2244h) && !(c2240d4 instanceof C2237a) && !c2240d4.f7365F && (!m4711W || (c2281k = c2240d4.f7392d) == null || (c2283m = c2240d4.f7394e) == null || !c2281k.f7638e.f7618j || !c2283m.f7638e.f7618j)) {
                    int m4691j3 = c2240d4.m4691j(0);
                    int m4691j4 = c2240d4.m4691j(1);
                    boolean z12 = m4691j3 == 3 && c2240d4.f7419r != 1 && m4691j4 == 3 && c2240d4.f7420s != 1;
                    if (!z12 && c2241e2.m4711W(1) && !(c2240d4 instanceof C2243g)) {
                        if (m4691j3 == 3 && c2240d4.f7419r == 0 && m4691j4 != 3 && !c2240d4.m4703x()) {
                            z12 = true;
                        }
                        if (m4691j4 == 3 && c2240d4.f7420s == 0 && m4691j3 != 3 && !c2240d4.m4703x()) {
                            z12 = true;
                        }
                        if (m4691j3 == 3 || m4691j4 == 3) {
                            if (c2240d4.f7382W > 0.0f) {
                                z12 = true;
                            }
                            if (z12) {
                                c0247h.m608s(0, c2240d4, c2382f6);
                            }
                        }
                    }
                    if (z12) {
                    }
                }
            }
            ConstraintLayout constraintLayout = c2382f6.f7918a;
            int childCount2 = constraintLayout.getChildCount();
            for (int i33 = 0; i33 < childCount2; i33++) {
                constraintLayout.getChildAt(i33);
            }
            ArrayList arrayList3 = constraintLayout.f3476c;
            int size5 = arrayList3.size();
            if (size5 > 0) {
                for (int i34 = 0; i34 < size5; i34++) {
                    ((AbstractC2379c) arrayList3.get(i34)).getClass();
                }
            }
        }
        c0247h.m591A(c2241e2);
        ArrayList arrayList4 = (ArrayList) c0247h.f885b;
        int size6 = arrayList4.size();
        int i35 = i9;
        int i36 = i10;
        if (size3 > 0) {
            c0247h.m613z(c2241e2, 0, i35, i36);
        }
        if (size6 > 0) {
            int[] iArr4 = c2241e2.f7417p0;
            boolean z13 = iArr4[0] == 2;
            boolean z14 = iArr4[1] == 2;
            int m4696q4 = c2241e.m4696q();
            C2241e c2241e5 = (C2241e) c0247h.f887d;
            int max7 = Math.max(m4696q4, c2241e5.f7389b0);
            int max8 = Math.max(c2241e.m4692k(), c2241e5.f7391c0);
            int i37 = 0;
            boolean z15 = false;
            while (i37 < size6) {
                C2240d c2240d5 = (C2240d) arrayList4.get(i37);
                if (c2240d5 instanceof C2243g) {
                    int m4696q5 = c2240d5.m4696q();
                    int m4692k3 = c2240d5.m4692k();
                    i13 = i31;
                    c2382f3 = c2382f;
                    boolean m608s = z15 | c0247h.m608s(1, c2240d5, c2382f3);
                    int m4696q6 = c2240d5.m4696q();
                    int m4692k4 = c2240d5.m4692k();
                    if (m4696q6 != m4696q5) {
                        c2240d5.m4681O(m4696q6);
                        if (z13 && c2240d5.m4697r() + c2240d5.f7380U > max7) {
                            max7 = Math.max(max7, c2240d5.mo4690i(4).m4659e() + c2240d5.m4697r() + c2240d5.f7380U);
                        }
                        z4 = true;
                    } else {
                        z4 = m608s;
                    }
                    if (m4692k4 != m4692k3) {
                        c2240d5.m4678L(m4692k4);
                        if (z14 && c2240d5.m4698s() + c2240d5.f7381V > max8) {
                            max8 = Math.max(max8, c2240d5.mo4690i(5).m4659e() + c2240d5.m4698s() + c2240d5.f7381V);
                        }
                        z4 = true;
                    }
                    z15 = ((C2243g) c2240d5).f7502y0 | z4;
                } else {
                    i13 = i31;
                    c2382f3 = c2382f;
                }
                i37++;
                c2382f = c2382f3;
                i31 = i13;
            }
            int i38 = i31;
            C2382f c2382f7 = c2382f;
            int i39 = 0;
            while (i39 < 2) {
                int i40 = 0;
                while (i40 < size6) {
                    C2240d c2240d6 = (C2240d) arrayList4.get(i40);
                    if (((c2240d6 instanceof AbstractC2245i) && !(c2240d6 instanceof C2243g)) || (c2240d6 instanceof C2244h) || c2240d6.f7399g0 == 8 || ((z2 && c2240d6.f7392d.f7638e.f7618j && c2240d6.f7394e.f7638e.f7618j) || (c2240d6 instanceof C2243g))) {
                        c2382f2 = c2382f7;
                        arrayList = arrayList4;
                        i12 = size6;
                    } else {
                        int m4696q7 = c2240d6.m4696q();
                        int m4692k5 = c2240d6.m4692k();
                        arrayList = arrayList4;
                        int i41 = c2240d6.f7387a0;
                        i12 = size6;
                        boolean m608s2 = c0247h.m608s(i39 == 1 ? 2 : 1, c2240d6, c2382f7) | z15;
                        int m4696q8 = c2240d6.m4696q();
                        c2382f2 = c2382f7;
                        int m4692k6 = c2240d6.m4692k();
                        if (m4696q8 != m4696q7) {
                            c2240d6.m4681O(m4696q8);
                            if (z13 && c2240d6.m4697r() + c2240d6.f7380U > max7) {
                                max7 = Math.max(max7, c2240d6.mo4690i(4).m4659e() + c2240d6.m4697r() + c2240d6.f7380U);
                            }
                            m608s2 = true;
                        }
                        if (m4692k6 != m4692k5) {
                            c2240d6.m4678L(m4692k6);
                            if (z14 && c2240d6.m4698s() + c2240d6.f7381V > max8) {
                                max8 = Math.max(max8, c2240d6.mo4690i(5).m4659e() + c2240d6.m4698s() + c2240d6.f7381V);
                            }
                            m608s2 = true;
                        }
                        z15 = (!c2240d6.f7364E || i41 == c2240d6.f7387a0) ? m608s2 : true;
                    }
                    i40++;
                    arrayList4 = arrayList;
                    size6 = i12;
                    c2382f7 = c2382f2;
                }
                C2382f c2382f8 = c2382f7;
                ArrayList arrayList5 = arrayList4;
                int i42 = size6;
                if (!z15) {
                    break;
                }
                i39++;
                c0247h.m613z(c2241e, i39, i35, i36);
                c2382f7 = c2382f8;
                arrayList4 = arrayList5;
                size6 = i42;
                z15 = false;
            }
            c2241e2 = c2241e;
            i31 = i38;
        }
        c2241e2.f7431D0 = i31;
        C2177c.f7123p = c2241e2.m4711W(512);
    }

    /* renamed from: k */
    public final void m2153k(C2240d c2240d, C2381e c2381e, SparseArray sparseArray, int i, int i3) {
        View view = (View) this.f3475b.get(i);
        C2240d c2240d2 = (C2240d) sparseArray.get(i);
        if (c2240d2 == null || view == null || !(view.getLayoutParams() instanceof C2381e)) {
            return;
        }
        c2381e.f7881c0 = true;
        if (i3 == 6) {
            C2381e c2381e2 = (C2381e) view.getLayoutParams();
            c2381e2.f7881c0 = true;
            c2381e2.f7907p0.f7364E = true;
        }
        c2240d.mo4690i(6).m4656b(c2240d2.mo4690i(i3), c2381e.f7853D, c2381e.f7852C, true);
        c2240d.f7364E = true;
        c2240d.mo4690i(3).m4664j();
        c2240d.mo4690i(5).m4664j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i3, int i4, int i5) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            C2381e c2381e = (C2381e) childAt.getLayoutParams();
            C2240d c2240d = c2381e.f7907p0;
            if (childAt.getVisibility() != 8 || c2381e.f7883d0 || c2381e.f7885e0 || isInEditMode) {
                int m4697r = c2240d.m4697r();
                int m4698s = c2240d.m4698s();
                childAt.layout(m4697r, m4698s, c2240d.m4696q() + m4697r, c2240d.m4692k() + m4698s);
            }
        }
        ArrayList arrayList = this.f3476c;
        int size = arrayList.size();
        if (size > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                ((AbstractC2379c) arrayList.get(i7)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:276:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0310  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i3) {
        boolean z2;
        int i4;
        int i5;
        C2240d c2240d;
        int i6;
        C2240d c2240d2;
        int i7;
        C2240d c2240d3;
        int i8;
        C2381e c2381e;
        float f3;
        int i9;
        int i10;
        int i11;
        float parseFloat;
        int i12;
        ArrayList arrayList;
        ArrayList arrayList2;
        String resourceName;
        int id;
        C2240d c2240d4;
        ConstraintLayout constraintLayout = this;
        if (constraintLayout.f3490q == i) {
            int i13 = constraintLayout.f3491r;
        }
        int i14 = 0;
        if (!constraintLayout.f3482i) {
            int childCount = getChildCount();
            int i15 = 0;
            while (true) {
                if (i15 >= childCount) {
                    break;
                }
                if (constraintLayout.getChildAt(i15).isLayoutRequested()) {
                    constraintLayout.f3482i = true;
                    break;
                }
                i15++;
            }
        }
        constraintLayout.f3490q = i;
        constraintLayout.f3491r = i3;
        boolean z3 = (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
        C2241e c2241e = constraintLayout.f3477d;
        c2241e.f7445v0 = z3;
        if (constraintLayout.f3482i) {
            constraintLayout.f3482i = false;
            int childCount2 = getChildCount();
            int i16 = 0;
            while (true) {
                if (i16 >= childCount2) {
                    z2 = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i16).isLayoutRequested()) {
                        z2 = true;
                        break;
                    }
                    i16++;
                }
            }
            if (z2) {
                boolean isInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i17 = 0; i17 < childCount3; i17++) {
                    C2240d m2149g = constraintLayout.m2149g(constraintLayout.getChildAt(i17));
                    if (m2149g != null) {
                        m2149g.mo4671C();
                    }
                }
                Object obj = null;
                if (isInEditMode) {
                    for (int i18 = 0; i18 < childCount3; i18++) {
                        View childAt = constraintLayout.getChildAt(i18);
                        try {
                            resourceName = getResources().getResourceName(childAt.getId());
                            Integer valueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                if (constraintLayout.f3487n == null) {
                                    constraintLayout.f3487n = new HashMap();
                                }
                                int indexOf = resourceName.indexOf("/");
                                constraintLayout.f3487n.put(indexOf != -1 ? resourceName.substring(indexOf + 1) : resourceName, valueOf);
                            }
                            int indexOf2 = resourceName.indexOf(47);
                            if (indexOf2 != -1) {
                                resourceName = resourceName.substring(indexOf2 + 1);
                            }
                            id = childAt.getId();
                        } catch (Resources.NotFoundException unused) {
                        }
                        if (id != 0) {
                            View view = (View) constraintLayout.f3475b.get(id);
                            if (view == null && (view = constraintLayout.findViewById(id)) != null && view != constraintLayout && view.getParent() == constraintLayout) {
                                constraintLayout.onViewAdded(view);
                            }
                            if (view != constraintLayout) {
                                c2240d4 = view == null ? null : ((C2381e) view.getLayoutParams()).f7907p0;
                                c2240d4.f7401h0 = resourceName;
                            }
                        }
                        c2240d4 = c2241e;
                        c2240d4.f7401h0 = resourceName;
                    }
                }
                if (constraintLayout.f3486m != -1) {
                    for (int i19 = 0; i19 < childCount3; i19++) {
                        constraintLayout.getChildAt(i19).getId();
                    }
                }
                C2390n c2390n = constraintLayout.f3484k;
                if (c2390n != null) {
                    c2390n.m4962a(constraintLayout);
                }
                c2241e.f7440q0.clear();
                ArrayList arrayList3 = constraintLayout.f3476c;
                int size = arrayList3.size();
                if (size > 0) {
                    int i20 = 0;
                    while (i20 < size) {
                        AbstractC2379c abstractC2379c = (AbstractC2379c) arrayList3.get(i20);
                        if (abstractC2379c.isInEditMode()) {
                            abstractC2379c.setIds(abstractC2379c.f7846f);
                        }
                        AbstractC2245i abstractC2245i = abstractC2379c.f7845e;
                        if (abstractC2245i == null) {
                            arrayList = arrayList3;
                        } else {
                            abstractC2245i.f7511r0 = i14;
                            Arrays.fill(abstractC2245i.f7510q0, obj);
                            int i21 = i14;
                            while (i21 < abstractC2379c.f7843c) {
                                int i22 = abstractC2379c.f7842b[i21];
                                View view2 = (View) constraintLayout.f3475b.get(i22);
                                if (view2 == null) {
                                    Integer valueOf2 = Integer.valueOf(i22);
                                    HashMap hashMap = abstractC2379c.f7848h;
                                    String str = (String) hashMap.get(valueOf2);
                                    int m4942f = abstractC2379c.m4942f(constraintLayout, str);
                                    if (m4942f != 0) {
                                        abstractC2379c.f7842b[i21] = m4942f;
                                        hashMap.put(Integer.valueOf(m4942f), str);
                                        view2 = (View) constraintLayout.f3475b.get(m4942f);
                                    }
                                }
                                if (view2 != null) {
                                    AbstractC2245i abstractC2245i2 = abstractC2379c.f7845e;
                                    C2240d m2149g2 = constraintLayout.m2149g(view2);
                                    abstractC2245i2.getClass();
                                    if (m2149g2 != abstractC2245i2 && m2149g2 != null) {
                                        int i23 = abstractC2245i2.f7511r0 + 1;
                                        C2240d[] c2240dArr = abstractC2245i2.f7510q0;
                                        arrayList2 = arrayList3;
                                        if (i23 > c2240dArr.length) {
                                            abstractC2245i2.f7510q0 = (C2240d[]) Arrays.copyOf(c2240dArr, c2240dArr.length * 2);
                                        }
                                        C2240d[] c2240dArr2 = abstractC2245i2.f7510q0;
                                        int i24 = abstractC2245i2.f7511r0;
                                        c2240dArr2[i24] = m2149g2;
                                        abstractC2245i2.f7511r0 = i24 + 1;
                                        i21++;
                                        arrayList3 = arrayList2;
                                    }
                                }
                                arrayList2 = arrayList3;
                                i21++;
                                arrayList3 = arrayList2;
                            }
                            arrayList = arrayList3;
                            abstractC2379c.f7845e.mo4718S();
                        }
                        i20++;
                        arrayList3 = arrayList;
                        obj = null;
                        i14 = 0;
                    }
                }
                for (int i25 = 0; i25 < childCount3; i25++) {
                    constraintLayout.getChildAt(i25);
                }
                SparseArray sparseArray = constraintLayout.f3488o;
                sparseArray.clear();
                sparseArray.put(0, c2241e);
                sparseArray.put(getId(), c2241e);
                for (int i26 = 0; i26 < childCount3; i26++) {
                    View childAt2 = constraintLayout.getChildAt(i26);
                    sparseArray.put(childAt2.getId(), constraintLayout.m2149g(childAt2));
                }
                int i27 = 0;
                while (i27 < childCount3) {
                    View childAt3 = constraintLayout.getChildAt(i27);
                    C2240d m2149g3 = constraintLayout.m2149g(childAt3);
                    if (m2149g3 != null) {
                        C2381e c2381e2 = (C2381e) childAt3.getLayoutParams();
                        c2241e.f7440q0.add(m2149g3);
                        C2240d c2240d5 = m2149g3.f7379T;
                        if (c2240d5 != null) {
                            ((C2241e) c2240d5).f7440q0.remove(m2149g3);
                            m2149g3.mo4671C();
                        }
                        m2149g3.f7379T = c2241e;
                        c2381e2.m4945a();
                        m2149g3.f7399g0 = childAt3.getVisibility();
                        m2149g3.f7397f0 = childAt3;
                        if (childAt3 instanceof AbstractC2379c) {
                            ((AbstractC2379c) childAt3).mo2147h(m2149g3, c2241e.f7445v0);
                        }
                        if (c2381e2.f7883d0) {
                            C2244h c2244h = (C2244h) m2149g3;
                            int i28 = c2381e2.f7901m0;
                            int i29 = c2381e2.f7903n0;
                            float f4 = c2381e2.f7905o0;
                            if (f4 != -1.0f) {
                                if (f4 > -1.0f) {
                                    c2244h.f7504q0 = f4;
                                    c2244h.f7505r0 = -1;
                                    c2244h.f7506s0 = -1;
                                }
                            } else if (i28 != -1) {
                                if (i28 > -1) {
                                    c2244h.f7504q0 = -1.0f;
                                    c2244h.f7505r0 = i28;
                                    c2244h.f7506s0 = -1;
                                }
                            } else if (i29 != -1 && i29 > -1) {
                                c2244h.f7504q0 = -1.0f;
                                c2244h.f7505r0 = -1;
                                c2244h.f7506s0 = i29;
                            }
                        } else {
                            int i30 = c2381e2.f7887f0;
                            int i31 = c2381e2.f7889g0;
                            int i32 = c2381e2.f7891h0;
                            int i33 = c2381e2.f7893i0;
                            int i34 = c2381e2.f7895j0;
                            i4 = childCount3;
                            int i35 = c2381e2.f7897k0;
                            float f5 = c2381e2.f7899l0;
                            int i36 = c2381e2.f7906p;
                            if (i36 != -1) {
                                C2240d c2240d6 = (C2240d) sparseArray.get(i36);
                                if (c2240d6 != null) {
                                    float f6 = c2381e2.f7909r;
                                    m2149g3.m4701v(7, 7, c2381e2.f7908q, 0, c2240d6);
                                    m2149g3.f7363D = f6;
                                }
                                c2381e = c2381e2;
                            } else {
                                if (i30 != -1) {
                                    C2240d c2240d7 = (C2240d) sparseArray.get(i30);
                                    if (c2240d7 != null) {
                                        m2149g3.m4701v(2, 2, ((ViewGroup.MarginLayoutParams) c2381e2).leftMargin, i34, c2240d7);
                                    }
                                } else {
                                    i5 = -1;
                                    if (i31 != -1) {
                                        C2240d c2240d8 = (C2240d) sparseArray.get(i31);
                                        if (c2240d8 != null) {
                                            m2149g3.m4701v(2, 4, ((ViewGroup.MarginLayoutParams) c2381e2).leftMargin, i34, c2240d8);
                                        }
                                    }
                                    if (i32 == i5) {
                                        C2240d c2240d9 = (C2240d) sparseArray.get(i32);
                                        if (c2240d9 != null) {
                                            m2149g3.m4701v(4, 2, ((ViewGroup.MarginLayoutParams) c2381e2).rightMargin, i35, c2240d9);
                                        }
                                    } else if (i33 != i5 && (c2240d = (C2240d) sparseArray.get(i33)) != null) {
                                        m2149g3.m4701v(4, 4, ((ViewGroup.MarginLayoutParams) c2381e2).rightMargin, i35, c2240d);
                                    }
                                    i6 = c2381e2.f7892i;
                                    if (i6 == -1) {
                                        C2240d c2240d10 = (C2240d) sparseArray.get(i6);
                                        if (c2240d10 != null) {
                                            m2149g3.m4701v(3, 3, ((ViewGroup.MarginLayoutParams) c2381e2).topMargin, c2381e2.f7915x, c2240d10);
                                        }
                                    } else {
                                        int i37 = c2381e2.f7894j;
                                        if (i37 != -1 && (c2240d2 = (C2240d) sparseArray.get(i37)) != null) {
                                            m2149g3.m4701v(3, 5, ((ViewGroup.MarginLayoutParams) c2381e2).topMargin, c2381e2.f7915x, c2240d2);
                                        }
                                    }
                                    i7 = c2381e2.f7896k;
                                    if (i7 == -1) {
                                        C2240d c2240d11 = (C2240d) sparseArray.get(i7);
                                        if (c2240d11 != null) {
                                            m2149g3.m4701v(5, 3, ((ViewGroup.MarginLayoutParams) c2381e2).bottomMargin, c2381e2.f7917z, c2240d11);
                                        }
                                    } else {
                                        int i38 = c2381e2.f7898l;
                                        if (i38 != -1 && (c2240d3 = (C2240d) sparseArray.get(i38)) != null) {
                                            m2149g3.m4701v(5, 5, ((ViewGroup.MarginLayoutParams) c2381e2).bottomMargin, c2381e2.f7917z, c2240d3);
                                        }
                                    }
                                    i8 = c2381e2.f7900m;
                                    if (i8 == -1) {
                                        c2381e = c2381e2;
                                        m2153k(m2149g3, c2381e2, sparseArray, i8, 6);
                                    } else {
                                        c2381e = c2381e2;
                                        int i39 = c2381e.f7902n;
                                        if (i39 != -1) {
                                            m2153k(m2149g3, c2381e, sparseArray, i39, 3);
                                        } else {
                                            int i40 = c2381e.f7904o;
                                            if (i40 != -1) {
                                                m2153k(m2149g3, c2381e, sparseArray, i40, 5);
                                            }
                                        }
                                    }
                                    if (f5 >= 0.0f) {
                                        m2149g3.f7393d0 = f5;
                                    }
                                    f3 = c2381e.f7855F;
                                    if (f3 >= 0.0f) {
                                        m2149g3.f7395e0 = f3;
                                    }
                                }
                                i5 = -1;
                                if (i32 == i5) {
                                }
                                i6 = c2381e2.f7892i;
                                if (i6 == -1) {
                                }
                                i7 = c2381e2.f7896k;
                                if (i7 == -1) {
                                }
                                i8 = c2381e2.f7900m;
                                if (i8 == -1) {
                                }
                                if (f5 >= 0.0f) {
                                }
                                f3 = c2381e.f7855F;
                                if (f3 >= 0.0f) {
                                }
                            }
                            if (isInEditMode && ((i12 = c2381e.f7869T) != -1 || c2381e.f7870U != -1)) {
                                int i41 = c2381e.f7870U;
                                m2149g3.f7384Y = i12;
                                m2149g3.f7385Z = i41;
                            }
                            if (c2381e.f7877a0) {
                                m2149g3.m4679M(1);
                                m2149g3.m4681O(((ViewGroup.MarginLayoutParams) c2381e).width);
                                if (((ViewGroup.MarginLayoutParams) c2381e).width == -2) {
                                    m2149g3.m4679M(2);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) c2381e).width == -1) {
                                if (c2381e.f7872W) {
                                    m2149g3.m4679M(3);
                                } else {
                                    m2149g3.m4679M(4);
                                }
                                m2149g3.mo4690i(2).f7357g = ((ViewGroup.MarginLayoutParams) c2381e).leftMargin;
                                m2149g3.mo4690i(4).f7357g = ((ViewGroup.MarginLayoutParams) c2381e).rightMargin;
                            } else {
                                m2149g3.m4679M(3);
                                m2149g3.m4681O(0);
                            }
                            if (c2381e.f7879b0) {
                                i9 = -1;
                                m2149g3.m4680N(1);
                                m2149g3.m4678L(((ViewGroup.MarginLayoutParams) c2381e).height);
                                if (((ViewGroup.MarginLayoutParams) c2381e).height == -2) {
                                    m2149g3.m4680N(2);
                                }
                            } else {
                                i9 = -1;
                                if (((ViewGroup.MarginLayoutParams) c2381e).height == -1) {
                                    if (c2381e.f7873X) {
                                        m2149g3.m4680N(3);
                                    } else {
                                        m2149g3.m4680N(4);
                                    }
                                    m2149g3.mo4690i(3).f7357g = ((ViewGroup.MarginLayoutParams) c2381e).topMargin;
                                    m2149g3.mo4690i(5).f7357g = ((ViewGroup.MarginLayoutParams) c2381e).bottomMargin;
                                } else {
                                    m2149g3.m4680N(3);
                                    m2149g3.m4678L(0);
                                }
                            }
                            String str2 = c2381e.f7856G;
                            if (str2 == null || str2.length() == 0) {
                                m2149g3.f7382W = 0.0f;
                            } else {
                                int length = str2.length();
                                int indexOf3 = str2.indexOf(44);
                                if (indexOf3 <= 0 || indexOf3 >= length - 1) {
                                    i10 = i9;
                                    i11 = 0;
                                } else {
                                    String substring = str2.substring(0, indexOf3);
                                    i10 = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : i9;
                                    i11 = indexOf3 + 1;
                                }
                                int indexOf4 = str2.indexOf(58);
                                if (indexOf4 < 0 || indexOf4 >= length - 1) {
                                    String substring2 = str2.substring(i11);
                                    if (substring2.length() > 0) {
                                        parseFloat = Float.parseFloat(substring2);
                                    }
                                    parseFloat = 0.0f;
                                } else {
                                    String substring3 = str2.substring(i11, indexOf4);
                                    String substring4 = str2.substring(indexOf4 + 1);
                                    if (substring3.length() > 0 && substring4.length() > 0) {
                                        try {
                                            float parseFloat2 = Float.parseFloat(substring3);
                                            float parseFloat3 = Float.parseFloat(substring4);
                                            if (parseFloat2 > 0.0f && parseFloat3 > 0.0f) {
                                                parseFloat = i10 == 1 ? Math.abs(parseFloat3 / parseFloat2) : Math.abs(parseFloat2 / parseFloat3);
                                            }
                                        } catch (NumberFormatException unused2) {
                                        }
                                    }
                                    parseFloat = 0.0f;
                                }
                                if (parseFloat > 0.0f) {
                                    m2149g3.f7382W = parseFloat;
                                    m2149g3.f7383X = i10;
                                }
                            }
                            float f7 = c2381e.f7857H;
                            float[] fArr = m2149g3.f7407k0;
                            fArr[0] = f7;
                            fArr[1] = c2381e.f7858I;
                            m2149g3.f7403i0 = c2381e.f7859J;
                            m2149g3.f7405j0 = c2381e.f7860K;
                            int i42 = c2381e.f7875Z;
                            if (i42 >= 0 && i42 <= 3) {
                                m2149g3.f7418q = i42;
                            }
                            int i43 = c2381e.f7861L;
                            int i44 = c2381e.f7863N;
                            int i45 = c2381e.f7865P;
                            float f8 = c2381e.f7867R;
                            m2149g3.f7419r = i43;
                            m2149g3.f7422u = i44;
                            if (i45 == Integer.MAX_VALUE) {
                                i45 = 0;
                            }
                            m2149g3.f7423v = i45;
                            m2149g3.f7424w = f8;
                            if (f8 > 0.0f && f8 < 1.0f && i43 == 0) {
                                m2149g3.f7419r = 2;
                            }
                            int i46 = c2381e.f7862M;
                            int i47 = c2381e.f7864O;
                            int i48 = c2381e.f7866Q;
                            float f9 = c2381e.f7868S;
                            m2149g3.f7420s = i46;
                            m2149g3.f7425x = i47;
                            if (i48 == Integer.MAX_VALUE) {
                                i48 = 0;
                            }
                            m2149g3.f7426y = i48;
                            m2149g3.f7427z = f9;
                            if (f9 > 0.0f && f9 < 1.0f && i46 == 0) {
                                m2149g3.f7420s = 2;
                            }
                            i27++;
                            constraintLayout = this;
                            childCount3 = i4;
                        }
                    }
                    i4 = childCount3;
                    i27++;
                    constraintLayout = this;
                    childCount3 = i4;
                }
            }
            if (z2) {
                c2241e.f7441r0.m591A(c2241e);
            }
        }
        m2152j(c2241e, this.f3483j, i, i3);
        int m4696q = c2241e.m4696q();
        int m4692k = c2241e.m4692k();
        boolean z4 = c2241e.f7432E0;
        boolean z5 = c2241e.f7433F0;
        C2382f c2382f = this.f3489p;
        int i49 = c2382f.f7922e;
        int resolveSizeAndState = View.resolveSizeAndState(m4696q + c2382f.f7921d, i, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(m4692k + i49, i3, 0) & 16777215;
        int min = Math.min(this.f3480g, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f3481h, resolveSizeAndState2);
        if (z4) {
            min |= 16777216;
        }
        if (z5) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        C2240d m2149g = m2149g(view);
        if ((view instanceof C2392p) && !(m2149g instanceof C2244h)) {
            C2381e c2381e = (C2381e) view.getLayoutParams();
            C2244h c2244h = new C2244h();
            c2381e.f7907p0 = c2244h;
            c2381e.f7883d0 = true;
            c2244h.m4723S(c2381e.f7871V);
        }
        if (view instanceof AbstractC2379c) {
            AbstractC2379c abstractC2379c = (AbstractC2379c) view;
            abstractC2379c.m4944i();
            ((C2381e) view.getLayoutParams()).f7885e0 = true;
            ArrayList arrayList = this.f3476c;
            if (!arrayList.contains(abstractC2379c)) {
                arrayList.add(abstractC2379c);
            }
        }
        this.f3475b.put(view.getId(), view);
        this.f3482i = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f3475b.remove(view.getId());
        C2240d m2149g = m2149g(view);
        this.f3477d.f7440q0.remove(m2149g);
        m2149g.mo4671C();
        this.f3476c.remove(view);
        this.f3482i = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f3482i = true;
        super.requestLayout();
    }

    public void setConstraintSet(C2390n c2390n) {
        this.f3484k = c2390n;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.f3475b;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.f3481h) {
            return;
        }
        this.f3481h = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f3480g) {
            return;
        }
        this.f3480g = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f3479f) {
            return;
        }
        this.f3479f = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.f3478e) {
            return;
        }
        this.f3478e = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC2391o abstractC2391o) {
        C0197c c0197c = this.f3485l;
        if (c0197c != null) {
            c0197c.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.f3483j = i;
        C2241e c2241e = this.f3477d;
        c2241e.f7431D0 = i;
        C2177c.f7123p = c2241e.m4711W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3475b = new SparseArray();
        this.f3476c = new ArrayList(4);
        this.f3477d = new C2241e();
        this.f3478e = 0;
        this.f3479f = 0;
        this.f3480g = Integer.MAX_VALUE;
        this.f3481h = Integer.MAX_VALUE;
        this.f3482i = true;
        this.f3483j = 257;
        this.f3484k = null;
        this.f3485l = null;
        this.f3486m = -1;
        this.f3487n = new HashMap();
        this.f3488o = new SparseArray();
        this.f3489p = new C2382f(this, this);
        this.f3490q = 0;
        this.f3491r = 0;
        m2150h(attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C2381e c2381e = new C2381e(layoutParams);
        c2381e.f7876a = -1;
        c2381e.f7878b = -1;
        c2381e.f7880c = -1.0f;
        c2381e.f7882d = true;
        c2381e.f7884e = -1;
        c2381e.f7886f = -1;
        c2381e.f7888g = -1;
        c2381e.f7890h = -1;
        c2381e.f7892i = -1;
        c2381e.f7894j = -1;
        c2381e.f7896k = -1;
        c2381e.f7898l = -1;
        c2381e.f7900m = -1;
        c2381e.f7902n = -1;
        c2381e.f7904o = -1;
        c2381e.f7906p = -1;
        c2381e.f7908q = 0;
        c2381e.f7909r = 0.0f;
        c2381e.f7910s = -1;
        c2381e.f7911t = -1;
        c2381e.f7912u = -1;
        c2381e.f7913v = -1;
        c2381e.f7914w = Integer.MIN_VALUE;
        c2381e.f7915x = Integer.MIN_VALUE;
        c2381e.f7916y = Integer.MIN_VALUE;
        c2381e.f7917z = Integer.MIN_VALUE;
        c2381e.f7850A = Integer.MIN_VALUE;
        c2381e.f7851B = Integer.MIN_VALUE;
        c2381e.f7852C = Integer.MIN_VALUE;
        c2381e.f7853D = 0;
        c2381e.f7854E = 0.5f;
        c2381e.f7855F = 0.5f;
        c2381e.f7856G = null;
        c2381e.f7857H = -1.0f;
        c2381e.f7858I = -1.0f;
        c2381e.f7859J = 0;
        c2381e.f7860K = 0;
        c2381e.f7861L = 0;
        c2381e.f7862M = 0;
        c2381e.f7863N = 0;
        c2381e.f7864O = 0;
        c2381e.f7865P = 0;
        c2381e.f7866Q = 0;
        c2381e.f7867R = 1.0f;
        c2381e.f7868S = 1.0f;
        c2381e.f7869T = -1;
        c2381e.f7870U = -1;
        c2381e.f7871V = -1;
        c2381e.f7872W = false;
        c2381e.f7873X = false;
        c2381e.f7874Y = null;
        c2381e.f7875Z = 0;
        c2381e.f7877a0 = true;
        c2381e.f7879b0 = true;
        c2381e.f7881c0 = false;
        c2381e.f7883d0 = false;
        c2381e.f7885e0 = false;
        c2381e.f7887f0 = -1;
        c2381e.f7889g0 = -1;
        c2381e.f7891h0 = -1;
        c2381e.f7893i0 = -1;
        c2381e.f7895j0 = Integer.MIN_VALUE;
        c2381e.f7897k0 = Integer.MIN_VALUE;
        c2381e.f7899l0 = 0.5f;
        c2381e.f7907p0 = new C2240d();
        return c2381e;
    }
}
