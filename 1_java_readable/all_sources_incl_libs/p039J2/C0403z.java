package p039J2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.sun.jna.Function;
import java.util.ArrayList;
import p187z.AbstractC2394r;
import p187z.C2390n;

/* renamed from: J2.z */
/* loaded from: classes.dex */
public final class C0403z {

    /* renamed from: a */
    public final int f1454a;

    /* renamed from: b */
    public final int f1455b;

    /* renamed from: c */
    public final Object f1456c;

    public C0403z(Context context, XmlResourceParser xmlResourceParser) {
        this.f1456c = new ArrayList();
        this.f1455b = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC2394r.f8059h);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.f1454a = obtainStyledAttributes.getResourceId(index, this.f1454a);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f1455b);
                this.f1455b = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new C2390n().m4963b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        obtainStyledAttributes.recycle();
    }

    public C0403z() {
        this.f1456c = new C0403z[Function.MAX_NARGS];
        this.f1454a = 0;
        this.f1455b = 0;
    }

    public C0403z(int i, int i3) {
        this.f1456c = null;
        this.f1454a = i;
        int i4 = i3 & 7;
        this.f1455b = i4 == 0 ? 8 : i4;
    }
}
