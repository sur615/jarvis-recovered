package p020F;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.profileinstaller.ProfileInstallerInitializer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.MultiInstanceInvalidationClient;
import androidx.room.MultiInstanceInvalidationClient$callback$1;
import androidx.room.TransactionExecutor;
import com.jarvis.assistant.p104ui.settings.OverlayAvatarActivity;
import com.sun.jna.Platform;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.AbstractC1547i;
import p038J1.C0373b;
import p043L1.C0437h;
import p043L1.C0438i;
import p057P1.C0596e;
import p061Q1.C0674v;
import p088Y1.AbstractC0930j;
import p096b.AbstractActivityC1120o;
import p096b.C1113h;
import p096b.C1131z;
import p120h.AbstractActivityC1430i;
import p120h.ExecutorC1435n;
import p120h.RunnableC1432k;
import p127j0.AbstractC1506i;
import p135l0.AbstractC1595V;

/* renamed from: F.n */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0211n implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f745b;

    /* renamed from: c */
    public final /* synthetic */ Object f746c;

    /* renamed from: d */
    public final /* synthetic */ Object f747d;

    public /* synthetic */ RunnableC0211n(Object obj, int i, Object obj2) {
        this.f745b = i;
        this.f746c = obj;
        this.f747d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        Object obj = this.f747d;
        Object obj2 = this.f746c;
        switch (this.f745b) {
            case 0:
                ((AbstractC0199b) obj2).mo507h((Typeface) obj);
                return;
            case 1:
                List list = (List) obj2;
                if (list.isEmpty()) {
                    return;
                }
                C0437h c0437h = ((C0596e) obj).f2054V;
                AbstractC1547i.m3502b(c0437h);
                int size = list.size() - 1;
                RecyclerView recyclerView = (RecyclerView) c0437h.f1628i;
                if (recyclerView.f3787y) {
                    return;
                }
                AbstractC1595V abstractC1595V = recyclerView.f3767o;
                if (abstractC1595V == null) {
                    Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    return;
                } else {
                    abstractC1595V.mo2330z0(recyclerView, size);
                    return;
                }
            case 2:
                C0438i c0438i = ((C0674v) obj2).f2263V;
                AbstractC1547i.m3502b(c0438i);
                c0438i.f1642n.evaluateJavascript("window.JarvisOrb && window.JarvisOrb.setState('" + ((String) obj) + "');", null);
                return;
            case 3:
                int i3 = OverlayAvatarActivity.f4763E;
                OverlayAvatarActivity overlayAvatarActivity = (OverlayAvatarActivity) obj2;
                overlayAvatarActivity.getClass();
                C0373b m3144x = OverlayAvatarActivity.m3144x();
                String str = (String) obj;
                AbstractC1547i.m3505e("value", str);
                List m1931g0 = AbstractC0930j.m1931g0("alien", "blob", "cat", "circle", "cloud", "droid", "drop", "flower", "ghost", "hexagon", "mech", "pebble", "pill", "puddle", "square", "star", "triangle");
                SharedPreferences.Editor edit = m3144x.f1314a.edit();
                String str2 = m1931g0.contains(str) ? str : null;
                if (str2 == null) {
                    str2 = "ghost";
                }
                edit.putString("key_task_overlay_avatar", str2).apply();
                OverlayAvatarActivity.m3142v(overlayAvatarActivity, OverlayAvatarActivity.m3144x().m788k());
                return;
            case 4:
                MultiInstanceInvalidationClient$callback$1.onInvalidation$lambda$0((MultiInstanceInvalidationClient) obj2, (String[]) obj);
                return;
            case 5:
                TransactionExecutor.execute$lambda$1$lambda$0((Runnable) obj2, (TransactionExecutor) obj);
                return;
            case 6:
                AbstractActivityC1430i abstractActivityC1430i = (AbstractActivityC1430i) obj2;
                int i4 = AbstractActivityC1120o.f3869u;
                abstractActivityC1430i.f3870b.m2241a(new C1113h((C1131z) obj, abstractActivityC1430i));
                return;
            case Platform.AIX /* 7 */:
                Runnable runnable = (Runnable) obj;
                ExecutorC1435n executorC1435n = (ExecutorC1435n) obj2;
                executorC1435n.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    executorC1435n.m3393a();
                }
            default:
                ((ProfileInstallerInitializer) obj2).getClass();
                (Build.VERSION.SDK_INT >= 28 ? AbstractC1506i.m3493a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC1432k((Context) obj, i), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
        }
    }
}
