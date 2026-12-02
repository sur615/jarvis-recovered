package p073T1;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.AdapterView;
import com.jarvis.assistant.p104ui.settings.OverlayAvatarActivity;
import java.util.List;
import kotlin.jvm.internal.C1555q;
import p088Y1.AbstractC0928h;
import p088Y1.AbstractC0929i;

/* renamed from: T1.h */
/* loaded from: classes.dex */
public final class C0740h implements AdapterView.OnItemSelectedListener {

    /* renamed from: b */
    public final /* synthetic */ C1555q f2445b;

    /* renamed from: c */
    public final /* synthetic */ List f2446c;

    /* renamed from: d */
    public final /* synthetic */ OverlayAvatarActivity f2447d;

    public C0740h(C1555q c1555q, List list, OverlayAvatarActivity overlayAvatarActivity) {
        this.f2445b = c1555q;
        this.f2446c = list;
        this.f2447d = overlayAvatarActivity;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        String str;
        if (!this.f2445b.f5533b || (str = (String) AbstractC0929i.m1920r0(this.f2446c, i)) == null) {
            return;
        }
        int i3 = OverlayAvatarActivity.f4763E;
        this.f2447d.getClass();
        OverlayAvatarActivity.m3144x().f1314a.edit().putBoolean("key_task_overlay_free_position", false).apply();
        SharedPreferences.Editor edit = OverlayAvatarActivity.m3144x().f1314a.edit();
        if (!AbstractC0928h.m1908d0(new String[]{"left", "right", "top", "bottom"}).contains(str)) {
            str = null;
        }
        edit.putString("key_task_overlay_edge", str != null ? str : "right").apply();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
