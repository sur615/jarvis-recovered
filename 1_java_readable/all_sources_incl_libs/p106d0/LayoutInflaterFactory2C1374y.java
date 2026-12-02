package p106d0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p004B.C0040j;
import p010C1.AbstractC0087a;
import p101c0.AbstractC1180a;
import p109e0.AbstractC1388d;
import p109e0.C1385a;
import p109e0.C1387c;
import p120h.AbstractActivityC1430i;

/* renamed from: d0.y */
/* loaded from: classes.dex */
public final class LayoutInflaterFactory2C1374y implements LayoutInflater.Factory2 {

    /* renamed from: b */
    public final C1337I f5072b;

    public LayoutInflaterFactory2C1374y(C1337I c1337i) {
        this.f5072b = c1337i;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z2;
        C1343O m3200f;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        C1337I c1337i = this.f5072b;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, c1337i);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1180a.f4012a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                z2 = AbstractComponentCallbacksC1369t.class.isAssignableFrom(C1331C.m3162b(attributeValue, context.getClassLoader()));
            } catch (ClassNotFoundException unused) {
                z2 = false;
            }
            if (z2) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                AbstractComponentCallbacksC1369t m3172B = resourceId != -1 ? c1337i.m3172B(resourceId) : null;
                if (m3172B == null && string != null) {
                    C0040j c0040j = c1337i.f4837c;
                    ArrayList arrayList = (ArrayList) c0040j.f119d;
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            AbstractComponentCallbacksC1369t abstractComponentCallbacksC1369t = (AbstractComponentCallbacksC1369t) arrayList.get(size);
                            if (abstractComponentCallbacksC1369t != null && string.equals(abstractComponentCallbacksC1369t.f5056y)) {
                                m3172B = abstractComponentCallbacksC1369t;
                                break;
                            }
                            size--;
                        } else {
                            Iterator it = ((HashMap) c0040j.f117b).values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    m3172B = null;
                                    break;
                                }
                                C1343O c1343o = (C1343O) it.next();
                                if (c1343o != null) {
                                    m3172B = c1343o.f4892c;
                                    if (string.equals(m3172B.f5056y)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                if (m3172B == null && id != -1) {
                    m3172B = c1337i.m3172B(id);
                }
                if (m3172B == null) {
                    C1331C m3174D = c1337i.m3174D();
                    context.getClassLoader();
                    m3172B = m3174D.m3164a(attributeValue);
                    m3172B.f5045n = true;
                    m3172B.f5054w = resourceId != 0 ? resourceId : id;
                    m3172B.f5055x = id;
                    m3172B.f5056y = string;
                    m3172B.f5046o = true;
                    m3172B.f5050s = c1337i;
                    C1371v c1371v = c1337i.f4854t;
                    m3172B.f5051t = c1371v;
                    AbstractActivityC1430i abstractActivityC1430i = c1371v.f5061h;
                    m3172B.f5016D = true;
                    if ((c1371v == null ? null : c1371v.f5060g) != null) {
                        m3172B.f5016D = true;
                    }
                    m3200f = c1337i.m3193a(m3172B);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Fragment " + m3172B + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    if (m3172B.f5046o) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    m3172B.f5046o = true;
                    m3172B.f5050s = c1337i;
                    C1371v c1371v2 = c1337i.f4854t;
                    m3172B.f5051t = c1371v2;
                    AbstractActivityC1430i abstractActivityC1430i2 = c1371v2.f5061h;
                    m3172B.f5016D = true;
                    if ((c1371v2 == null ? null : c1371v2.f5060g) != null) {
                        m3172B.f5016D = true;
                    }
                    m3200f = c1337i.m3200f(m3172B);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Retained Fragment " + m3172B + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                }
                ViewGroup viewGroup = (ViewGroup) view;
                C1387c c1387c = AbstractC1388d.f5086a;
                AbstractC1388d.m3305b(new C1385a(m3172B, "Attempting to use <fragment> tag to add fragment " + m3172B + " to container " + viewGroup));
                AbstractC1388d.m3304a(m3172B).getClass();
                m3172B.f5017E = viewGroup;
                m3200f.m3234k();
                m3200f.m3233j();
                View view2 = m3172B.f5018F;
                if (view2 == null) {
                    throw new IllegalStateException(AbstractC0087a.m241n("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (m3172B.f5018F.getTag() == null) {
                    m3172B.f5018F.setTag(string);
                }
                m3172B.f5018F.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1373x(this, m3200f));
                return m3172B.f5018F;
            }
        }
        return null;
    }
}
