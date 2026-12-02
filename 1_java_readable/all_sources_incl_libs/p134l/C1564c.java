package p134l;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.jarvis.assistant.R;

/* renamed from: l.c */
/* loaded from: classes.dex */
public final class C1564c extends ContextWrapper {

    /* renamed from: f */
    public static Configuration f5540f;

    /* renamed from: a */
    public int f5541a;

    /* renamed from: b */
    public Resources.Theme f5542b;

    /* renamed from: c */
    public LayoutInflater f5543c;

    /* renamed from: d */
    public Configuration f5544d;

    /* renamed from: e */
    public Resources f5545e;

    public C1564c(Context context, int i) {
        super(context);
        this.f5541a = i;
    }

    /* renamed from: a */
    public final void m3517a(Configuration configuration) {
        if (this.f5545e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f5544d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f5544d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: b */
    public final void m3518b() {
        if (this.f5542b == null) {
            this.f5542b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f5542b.setTo(theme);
            }
        }
        this.f5542b.applyStyle(this.f5541a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f5545e == null) {
            Configuration configuration = this.f5544d;
            if (configuration != null) {
                if (f5540f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f5540f = configuration2;
                }
                if (!configuration.equals(f5540f)) {
                    this.f5545e = createConfigurationContext(this.f5544d).getResources();
                }
            }
            this.f5545e = super.getResources();
        }
        return this.f5545e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f5543c == null) {
            this.f5543c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f5543c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f5542b;
        if (theme != null) {
            return theme;
        }
        if (this.f5541a == 0) {
            this.f5541a = R.style.Theme_AppCompat_Light;
        }
        m3518b();
        return this.f5542b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        if (this.f5541a != i) {
            this.f5541a = i;
            m3518b();
        }
    }
}
