package p139m0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.lifecycle.C1044k;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1547i;
import p026G1.C0247h;
import p028H.AbstractC0265a;
import p040K2.AbstractC0415l;
import p055P.AbstractC0521P;
import p077V.AbstractC0777b;
import p077V.AbstractC0778c;
import p116g.AbstractC1399a;
import p120h.C1428g;
import p141n.AbstractC1843l0;
import p141n.C1854r;
import p149p.C1916b;
import p149p.C1920f;

/* renamed from: m0.d */
/* loaded from: classes.dex */
public final class C1685d {

    /* renamed from: a */
    public boolean f6123a;

    /* renamed from: b */
    public boolean f6124b;

    /* renamed from: c */
    public boolean f6125c;

    /* renamed from: d */
    public final Object f6126d;

    /* renamed from: e */
    public Parcelable f6127e;

    /* renamed from: f */
    public Object f6128f;

    public /* synthetic */ C1685d(TextView textView) {
        this.f6127e = null;
        this.f6128f = null;
        this.f6123a = false;
        this.f6124b = false;
        this.f6126d = textView;
    }

    /* renamed from: a */
    public void m3779a() {
        CompoundButton compoundButton = (CompoundButton) this.f6126d;
        Drawable m1671a = AbstractC0778c.m1671a(compoundButton);
        if (m1671a != null) {
            if (this.f6123a || this.f6124b) {
                Drawable mutate = m1671a.mutate();
                if (this.f6123a) {
                    AbstractC0265a.m675h(mutate, (ColorStateList) this.f6127e);
                }
                if (this.f6124b) {
                    AbstractC0265a.m676i(mutate, (PorterDuff.Mode) this.f6128f);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    /* renamed from: b */
    public void m3780b() {
        C1854r c1854r = (C1854r) this.f6126d;
        Drawable checkMarkDrawable = c1854r.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f6123a || this.f6124b) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.f6123a) {
                    AbstractC0265a.m675h(mutate, (ColorStateList) this.f6127e);
                }
                if (this.f6124b) {
                    AbstractC0265a.m676i(mutate, (PorterDuff.Mode) this.f6128f);
                }
                if (mutate.isStateful()) {
                    mutate.setState(c1854r.getDrawableState());
                }
                c1854r.setCheckMarkDrawable(mutate);
            }
        }
    }

    /* renamed from: c */
    public Bundle m3781c(String str) {
        if (!this.f6124b) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = (Bundle) this.f6127e;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.f6127e;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.f6127e;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f6127e = null;
        }
        return bundle2;
    }

    /* renamed from: d */
    public InterfaceC1684c m3782d() {
        String str;
        InterfaceC1684c interfaceC1684c;
        Iterator it = ((C1920f) this.f6126d).iterator();
        do {
            C1916b c1916b = (C1916b) it;
            if (!c1916b.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) c1916b.next();
            AbstractC1547i.m3504d("components", entry);
            str = (String) entry.getKey();
            interfaceC1684c = (InterfaceC1684c) entry.getValue();
        } while (!AbstractC1547i.m3501a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return interfaceC1684c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:3:0x0023, B:5:0x002a, B:8:0x0030, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #1 {all -> 0x003c, blocks: (B:3:0x0023, B:5:0x002a, B:8:0x0030, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0023 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3783e(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f6126d;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC1399a.f5115m;
        C0247h m589t = C0247h.m589t(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) m589t.f886c;
        AbstractC0521P.m1223k(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) m589t.f886c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(AbstractC0415l.m962d0(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    AbstractC0777b.m1669c(compoundButton, m589t.m600k(2));
                }
                if (typedArray.hasValue(3)) {
                    AbstractC0777b.m1670d(compoundButton, AbstractC1843l0.m4103c(typedArray.getInt(3, -1), null));
                }
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(AbstractC0415l.m962d0(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
        } finally {
            m589t.m610w();
        }
    }

    /* renamed from: f */
    public void m3784f(String str, InterfaceC1684c interfaceC1684c) {
        AbstractC1547i.m3505e("provider", interfaceC1684c);
        if (((InterfaceC1684c) ((C1920f) this.f6126d).mo4174g(str, interfaceC1684c)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    /* renamed from: g */
    public void m3785g() {
        if (!this.f6125c) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C1428g c1428g = (C1428g) this.f6128f;
        if (c1428g == null) {
            c1428g = new C1428g(this);
        }
        this.f6128f = c1428g;
        try {
            C1044k.class.getDeclaredConstructor(null);
            C1428g c1428g2 = (C1428g) this.f6128f;
            if (c1428g2 != null) {
                ((LinkedHashSet) c1428g2.f5324b).add(C1044k.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + C1044k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public C1685d() {
        this.f6126d = new C1920f();
        this.f6125c = true;
    }
}
