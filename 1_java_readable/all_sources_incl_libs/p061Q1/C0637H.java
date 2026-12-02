package p061Q1;

import com.jarvis.assistant.p104ui.home.MainActivity;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AbstractC1546h;
import p106d0.C1337I;

/* renamed from: Q1.H */
/* loaded from: classes.dex */
public final class C0637H {

    /* renamed from: a */
    public boolean f2168a;

    /* renamed from: b */
    public final CopyOnWriteArrayList f2169b;

    /* renamed from: c */
    public AbstractC1546h f2170c;

    /* renamed from: d */
    public final /* synthetic */ int f2171d;

    /* renamed from: e */
    public final /* synthetic */ Object f2172e;

    public C0637H(boolean z2) {
        this.f2168a = z2;
        this.f2169b = new CopyOnWriteArrayList();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0637H(MainActivity mainActivity) {
        this(true);
        this.f2171d = 0;
        this.f2172e = mainActivity;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0637H(C1337I c1337i) {
        this(false);
        this.f2171d = 1;
        this.f2172e = c1337i;
    }
}
