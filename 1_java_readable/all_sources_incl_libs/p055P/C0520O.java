package p055P;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.jarvis.assistant.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: P.O */
/* loaded from: classes.dex */
public final class C0520O {

    /* renamed from: d */
    public static final ArrayList f1912d = new ArrayList();

    /* renamed from: a */
    public WeakHashMap f1913a;

    /* renamed from: b */
    public SparseArray f1914b;

    /* renamed from: c */
    public WeakReference f1915c;

    /* renamed from: a */
    public final View m1212a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f1913a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View m1212a = m1212a(viewGroup.getChildAt(childCount));
                    if (m1212a != null) {
                        return m1212a;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }
}
