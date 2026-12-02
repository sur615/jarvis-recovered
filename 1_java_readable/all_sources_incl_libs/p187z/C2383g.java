package p187z;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* renamed from: z.g */
/* loaded from: classes.dex */
public final class C2383g {

    /* renamed from: a */
    public final float f7926a;

    /* renamed from: b */
    public final float f7927b;

    /* renamed from: c */
    public final float f7928c;

    /* renamed from: d */
    public final float f7929d;

    /* renamed from: e */
    public final int f7930e;

    public C2383g(Context context, XmlResourceParser xmlResourceParser) {
        this.f7926a = Float.NaN;
        this.f7927b = Float.NaN;
        this.f7928c = Float.NaN;
        this.f7929d = Float.NaN;
        this.f7930e = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC2394r.f8061j);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f7930e);
                this.f7930e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new C2390n().m4963b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f7929d = obtainStyledAttributes.getDimension(index, this.f7929d);
            } else if (index == 2) {
                this.f7927b = obtainStyledAttributes.getDimension(index, this.f7927b);
            } else if (index == 3) {
                this.f7928c = obtainStyledAttributes.getDimension(index, this.f7928c);
            } else if (index == 4) {
                this.f7926a = obtainStyledAttributes.getDimension(index, this.f7926a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        obtainStyledAttributes.recycle();
    }
}
