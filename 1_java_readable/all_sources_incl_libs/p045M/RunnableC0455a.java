package p045M;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.C1202j;
import java.util.ArrayList;
import java.util.List;
import p004B.C0031a;
import p020F.AbstractC0199b;
import p051O.AbstractC0485e;
import p089Z.AbstractC0950h;
import p135l0.AbstractC1595V;

/* renamed from: M.a */
/* loaded from: classes.dex */
public final class RunnableC0455a implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f1701b;

    /* renamed from: c */
    public final int f1702c;

    /* renamed from: d */
    public final Object f1703d;

    public /* synthetic */ RunnableC0455a(int i, int i3, Object obj) {
        this.f1701b = i3;
        this.f1703d = obj;
        this.f1702c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1701b) {
            case 0:
                AbstractC0199b abstractC0199b = (AbstractC0199b) ((C0031a) this.f1703d).f95c;
                if (abstractC0199b != null) {
                    abstractC0199b.mo506g(this.f1702c);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) this.f1703d;
                int size = arrayList.size();
                int i = 0;
                if (this.f1702c == 1) {
                    while (i < size) {
                        ((AbstractC0950h) arrayList.get(i)).mo1964b();
                        i++;
                    }
                    break;
                } else {
                    while (i < size) {
                        ((AbstractC0950h) arrayList.get(i)).mo1963a();
                        i++;
                    }
                    break;
                }
            default:
                RecyclerView recyclerView = ((C1202j) this.f1703d).f4208c0;
                if (!recyclerView.f3787y) {
                    AbstractC1595V abstractC1595V = recyclerView.f3767o;
                    if (abstractC1595V != null) {
                        abstractC1595V.mo2330z0(recyclerView, this.f1702c);
                        break;
                    } else {
                        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        break;
                    }
                }
                break;
        }
    }

    public RunnableC0455a(List list, int i, Throwable th) {
        this.f1701b = 1;
        AbstractC0485e.m1095d("initCallbacks cannot be null", list);
        this.f1703d = new ArrayList(list);
        this.f1702c = i;
    }
}
