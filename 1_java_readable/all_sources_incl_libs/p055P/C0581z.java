package p055P;

import android.text.TextUtils;
import android.view.View;

/* renamed from: P.z */
/* loaded from: classes.dex */
public final class C0581z extends AbstractC0507B {

    /* renamed from: f */
    public final /* synthetic */ int f2028f;

    public C0581z(int i, Class cls, int i3, int i4, int i5) {
        this.f2028f = i5;
        this.f1904b = i;
        this.f1907e = cls;
        this.f1906d = i3;
        this.f1905c = i4;
    }

    @Override // p055P.AbstractC0507B
    /* renamed from: c */
    public final Object mo1134c(View view) {
        switch (this.f2028f) {
            case 0:
                return Boolean.valueOf(AbstractC0514I.m1191d(view));
            case 1:
                return AbstractC0514I.m1189b(view);
            case 2:
                return AbstractC0516K.m1205b(view);
            default:
                return Boolean.valueOf(AbstractC0514I.m1190c(view));
        }
    }

    @Override // p055P.AbstractC0507B
    /* renamed from: d */
    public final void mo1135d(View view, Object obj) {
        switch (this.f2028f) {
            case 0:
                AbstractC0514I.m1197j(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                AbstractC0514I.m1195h(view, (CharSequence) obj);
                break;
            case 2:
                AbstractC0516K.m1208e(view, (CharSequence) obj);
                break;
            default:
                AbstractC0514I.m1194g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // p055P.AbstractC0507B
    /* renamed from: g */
    public final boolean mo1138g(Object obj, Object obj2) {
        switch (this.f2028f) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return !((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            case 2:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
        }
    }
}
