package com.jarvis.assistant;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.jarvis.assistant.data.memory.MemoryDatabase;
import kotlin.jvm.internal.AbstractC1547i;
import p004B.C0040j;
import p014D1.C0167f;
import p018E1.C0194e;
import p019E2.C0197c;
import p026G1.C0247h;
import p034I1.C0339h;
import p034I1.C0351t;
import p038J1.C0373b;
import p070S2.AbstractC0730a;
import p122h1.C1465o;
import p135l0.C1606d;
import p167t2.AbstractC2103C;
import p167t2.AbstractC2168v;
import p178w2.AbstractC2265r;
import p178w2.C2269v;
import p185y1.C2348a;
import p186y2.C2355e;
import p189z1.AbstractC2407j;

/* loaded from: classes.dex */
public final class JarvisApp extends Application {

    /* renamed from: n */
    public static final C2269v f4580n;

    /* renamed from: o */
    public static final C1606d f4581o;

    /* renamed from: p */
    public static JarvisApp f4582p;

    /* renamed from: b */
    public final C2355e f4583b = AbstractC2168v.m4498a(AbstractC0730a.m1566M(AbstractC2168v.m4499b(), AbstractC2103C.f7000a));

    /* renamed from: c */
    public C0373b f4584c;

    /* renamed from: d */
    public C0247h f4585d;

    /* renamed from: e */
    public C0351t f4586e;

    /* renamed from: f */
    public C1465o f4587f;

    /* renamed from: g */
    public C0197c f4588g;

    /* renamed from: h */
    public C0247h f4589h;

    /* renamed from: i */
    public C0167f f4590i;

    /* renamed from: j */
    public C0194e f4591j;

    /* renamed from: k */
    public C0040j f4592k;

    /* renamed from: l */
    public C0040j f4593l;

    /* renamed from: m */
    public Activity f4594m;

    static {
        C2269v m4744b = AbstractC2265r.m4744b(Boolean.FALSE);
        f4580n = m4744b;
        f4581o = new C1606d(11, m4744b);
    }

    /* renamed from: a */
    public final C0247h m3007a() {
        C0247h c0247h = this.f4585d;
        if (c0247h != null) {
            return c0247h;
        }
        AbstractC1547i.m3508h("chatRepository");
        throw null;
    }

    /* renamed from: b */
    public final C1465o m3008b() {
        C1465o c1465o = this.f4587f;
        if (c1465o != null) {
            return c1465o;
        }
        AbstractC1547i.m3508h("memoryManager");
        throw null;
    }

    /* renamed from: c */
    public final C0194e m3009c() {
        C0194e c0194e = this.f4591j;
        if (c0194e != null) {
            return c0194e;
        }
        AbstractC1547i.m3508h("phoneControlManager");
        throw null;
    }

    /* renamed from: d */
    public final C0373b m3010d() {
        C0373b c0373b = this.f4584c;
        if (c0373b != null) {
            return c0373b;
        }
        AbstractC1547i.m3508h("preferences");
        throw null;
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        f4582p = this;
        this.f4584c = new C0373b(this);
        this.f4585d = new C0247h(m3010d());
        C0339h c0339h = MemoryDatabase.f4719a;
        MemoryDatabase memoryDatabase = MemoryDatabase.f4720b;
        if (memoryDatabase == null) {
            synchronized (c0339h) {
                memoryDatabase = MemoryDatabase.f4720b;
                if (memoryDatabase == null) {
                    Context applicationContext = getApplicationContext();
                    AbstractC1547i.m3504d("getApplicationContext(...)", applicationContext);
                    RoomDatabase build = Room.databaseBuilder(applicationContext, MemoryDatabase.class, "jarvis_memory.db").fallbackToDestructiveMigration().build();
                    MemoryDatabase.f4720b = (MemoryDatabase) build;
                    memoryDatabase = (MemoryDatabase) build;
                }
            }
        }
        if (memoryDatabase == null) {
            AbstractC1547i.m3508h("memoryDatabase");
            throw null;
        }
        C0351t c0351t = new C0351t(memoryDatabase.mo3123a());
        this.f4586e = c0351t;
        this.f4587f = new C1465o(c0351t, m3010d(), m3007a(), this.f4583b);
        C0197c c0197c = new C0197c(this);
        this.f4588g = c0197c;
        this.f4589h = new C0247h(this, c0197c);
        this.f4590i = new C0167f(this);
        C0167f c0167f = this.f4590i;
        if (c0167f == null) {
            AbstractC1547i.m3508h("contactResolver");
            throw null;
        }
        this.f4591j = new C0194e(this, c0167f);
        C0167f c0167f2 = this.f4590i;
        if (c0167f2 == null) {
            AbstractC1547i.m3508h("contactResolver");
            throw null;
        }
        C0040j c0040j = new C0040j();
        c0040j.f117b = this;
        c0040j.f118c = c0167f2;
        this.f4592k = c0040j;
        C0194e m3009c = m3009c();
        C0247h c0247h = this.f4589h;
        if (c0247h == null) {
            AbstractC1547i.m3508h("youTubeAutomationManager");
            throw null;
        }
        C0040j c0040j2 = this.f4592k;
        if (c0040j2 == null) {
            AbstractC1547i.m3508h("whatsAppAssistant");
            throw null;
        }
        this.f4593l = new C0040j(m3009c, c0247h, c0040j2, m3008b());
        C2269v c2269v = AbstractC2407j.f8134a;
        AbstractC2407j.m4972b(this, AbstractC2168v.m4498a(AbstractC2103C.f7000a));
        registerActivityLifecycleCallbacks(new C2348a(this));
    }
}
