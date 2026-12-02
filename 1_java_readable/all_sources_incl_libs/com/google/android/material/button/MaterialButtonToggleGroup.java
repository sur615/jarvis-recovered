package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import com.google.android.material.timepicker.C1222f;
import com.jarvis.assistant.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import p004B.C0031a;
import p017E0.C0184k;
import p021F0.C0219d;
import p021F0.C0220e;
import p043L1.C0431b;
import p052O0.AbstractC0496k;
import p055P.AbstractC0521P;
import p075U0.C0748a;
import p075U0.C0757j;
import p090Z0.AbstractC0969a;
import p188z0.AbstractC2397a;

/* loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: l */
    public static final /* synthetic */ int f4135l = 0;

    /* renamed from: b */
    public final ArrayList f4136b;

    /* renamed from: c */
    public final C0031a f4137c;

    /* renamed from: d */
    public final LinkedHashSet f4138d;

    /* renamed from: e */
    public final C0219d f4139e;

    /* renamed from: f */
    public Integer[] f4140f;

    /* renamed from: g */
    public boolean f4141g;

    /* renamed from: h */
    public boolean f4142h;

    /* renamed from: i */
    public boolean f4143i;

    /* renamed from: j */
    public final int f4144j;

    /* renamed from: k */
    public HashSet f4145k;

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(AbstractC0969a.m1987a(context, attributeSet, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, R.attr.materialButtonToggleGroupStyle);
        this.f4136b = new ArrayList();
        this.f4137c = new C0031a(4, this);
        this.f4138d = new LinkedHashSet();
        this.f4139e = new C0219d(0, this);
        this.f4141g = false;
        this.f4145k = new HashSet();
        TypedArray m1120f = AbstractC0496k.m1120f(getContext(), attributeSet, AbstractC2397a.f8082m, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(m1120f.getBoolean(3, false));
        this.f4144j = m1120f.getResourceId(1, -1);
        this.f4143i = m1120f.getBoolean(2, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(m1120f.getBoolean(0, true));
        m1120f.recycle();
        WeakHashMap weakHashMap = AbstractC0521P.f1916a;
        setImportantForAccessibility(1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m2583c(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m2583c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if ((getChildAt(i3) instanceof MaterialButton) && m2583c(i3)) {
                i++;
            }
        }
        return i;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap weakHashMap = AbstractC0521P.f1916a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f4137c);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    /* renamed from: a */
    public final void m2581a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i);
            int min = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i - 1)).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(-min);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -min;
                layoutParams2.setMarginStart(0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        m2582b(materialButton.getId(), materialButton.f4132p);
        C0757j shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f4136b.add(new C0220e(shapeAppearanceModel.f2507e, shapeAppearanceModel.f2510h, shapeAppearanceModel.f2508f, shapeAppearanceModel.f2509g));
        materialButton.setEnabled(isEnabled());
        AbstractC0521P.m1224l(materialButton, new C0184k(1, this));
    }

    /* renamed from: b */
    public final void m2582b(int i, boolean z2) {
        if (i == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i);
            return;
        }
        HashSet hashSet = new HashSet(this.f4145k);
        if (z2 && !hashSet.contains(Integer.valueOf(i))) {
            if (this.f4142h && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i));
        } else {
            if (z2 || !hashSet.contains(Integer.valueOf(i))) {
                return;
            }
            if (!this.f4143i || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i));
            }
        }
        m2584d(hashSet);
    }

    /* renamed from: c */
    public final boolean m2583c(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    /* renamed from: d */
    public final void m2584d(Set set) {
        HashSet hashSet = this.f4145k;
        this.f4145k = new HashSet(set);
        for (int i = 0; i < getChildCount(); i++) {
            int id = ((MaterialButton) getChildAt(i)).getId();
            boolean contains = set.contains(Integer.valueOf(id));
            View findViewById = findViewById(id);
            if (findViewById instanceof MaterialButton) {
                this.f4141g = true;
                ((MaterialButton) findViewById).setChecked(contains);
                this.f4141g = false;
            }
            if (hashSet.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                set.contains(Integer.valueOf(id));
                Iterator it = this.f4138d.iterator();
                while (it.hasNext()) {
                    ((C1222f) it.next()).m2670a();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f4139e);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put((MaterialButton) getChildAt(i), Integer.valueOf(i));
        }
        this.f4140f = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    /* renamed from: e */
    public final void m2585e() {
        C0220e c0220e;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i = 0; i < childCount; i++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i);
            if (materialButton.getVisibility() != 8) {
                C0431b m1656e = materialButton.getShapeAppearanceModel().m1656e();
                C0220e c0220e2 = (C0220e) this.f4136b.get(i);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z2 = getOrientation() == 0;
                    C0748a c0748a = C0220e.f788e;
                    if (i == firstVisibleChildIndex) {
                        c0220e = z2 ? AbstractC0496k.m1119e(this) ? new C0220e(c0748a, c0748a, c0220e2.f790b, c0220e2.f791c) : new C0220e(c0220e2.f789a, c0220e2.f792d, c0748a, c0748a) : new C0220e(c0220e2.f789a, c0748a, c0220e2.f790b, c0748a);
                    } else if (i == lastVisibleChildIndex) {
                        c0220e = z2 ? AbstractC0496k.m1119e(this) ? new C0220e(c0220e2.f789a, c0220e2.f792d, c0748a, c0748a) : new C0220e(c0748a, c0748a, c0220e2.f790b, c0220e2.f791c) : new C0220e(c0748a, c0220e2.f792d, c0748a, c0220e2.f791c);
                    } else {
                        c0220e2 = null;
                    }
                    c0220e2 = c0220e;
                }
                if (c0220e2 == null) {
                    m1656e.f1525e = new C0748a(0.0f);
                    m1656e.f1526f = new C0748a(0.0f);
                    m1656e.f1527g = new C0748a(0.0f);
                    m1656e.f1528h = new C0748a(0.0f);
                } else {
                    m1656e.f1525e = c0220e2.f789a;
                    m1656e.f1528h = c0220e2.f792d;
                    m1656e.f1526f = c0220e2.f790b;
                    m1656e.f1527g = c0220e2.f791c;
                }
                materialButton.setShapeAppearanceModel(m1656e.m1025a());
            }
        }
    }

    public int getCheckedButtonId() {
        if (!this.f4142h || this.f4145k.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f4145k.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            int id = ((MaterialButton) getChildAt(i)).getId();
            if (this.f4145k.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i3) {
        Integer[] numArr = this.f4140f;
        if (numArr != null && i3 < numArr.length) {
            return numArr[i3].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i3;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f4144j;
        if (i != -1) {
            m2584d(Collections.singleton(Integer.valueOf(i)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, getVisibleButtonCount(), false, this.f4142h ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i3) {
        m2585e();
        m2581a();
        super.onMeasure(i, i3);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f4136b.remove(indexOfChild);
        }
        m2585e();
        m2581a();
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        for (int i = 0; i < getChildCount(); i++) {
            ((MaterialButton) getChildAt(i)).setEnabled(z2);
        }
    }

    public void setSelectionRequired(boolean z2) {
        this.f4143i = z2;
    }

    public void setSingleSelection(boolean z2) {
        if (this.f4142h != z2) {
            this.f4142h = z2;
            m2584d(new HashSet());
        }
        for (int i = 0; i < getChildCount(); i++) {
            ((MaterialButton) getChildAt(i)).setA11yClassName((this.f4142h ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
