package p056P0;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import com.jarvis.assistant.R;
import p040K2.AbstractC0407d;
import p063R.AbstractC0705a;
import p096b.C1107b;

/* renamed from: P0.a */
/* loaded from: classes.dex */
public abstract class AbstractC0582a {

    /* renamed from: a */
    public final TimeInterpolator f2029a;

    /* renamed from: b */
    public final View f2030b;

    /* renamed from: c */
    public final int f2031c;

    /* renamed from: d */
    public final int f2032d;

    /* renamed from: e */
    public final int f2033e;

    /* renamed from: f */
    public C1107b f2034f;

    public AbstractC0582a(View view) {
        this.f2030b = view;
        Context context = view.getContext();
        this.f2029a = AbstractC0407d.m878k0(context, R.attr.motionEasingStandardDecelerateInterpolator, AbstractC0705a.m1535b(0.0f, 0.0f, 0.0f, 1.0f));
        this.f2031c = AbstractC0407d.m876j0(context, R.attr.motionDurationMedium2, 300);
        this.f2032d = AbstractC0407d.m876j0(context, R.attr.motionDurationShort3, 150);
        this.f2033e = AbstractC0407d.m876j0(context, R.attr.motionDurationShort2, 100);
    }
}
