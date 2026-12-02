package p074U;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import p004B.C0031a;
import p055P.AbstractC0521P;
import p055P.C0537d;
import p055P.InterfaceC0535c;
import p061Q1.C0654b;
import p141n.C1860u;

/* renamed from: U.b */
/* loaded from: classes.dex */
public final class C0747b extends InputConnectionWrapper {

    /* renamed from: a */
    public final /* synthetic */ C0654b f2458a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0747b(InputConnection inputConnection, C0654b c0654b) {
        super(inputConnection, false);
        this.f2458a = c0654b;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Bundle bundle2;
        InterfaceC0535c interfaceC0535c;
        C0031a c0031a = inputContentInfo == null ? null : new C0031a(15, new C0031a(14, inputContentInfo));
        C0654b c0654b = this.f2458a;
        if ((i & 1) != 0) {
            try {
                ((InputContentInfo) ((C0031a) c0031a.f95c).f95c).requestPermission();
                InputContentInfo inputContentInfo2 = (InputContentInfo) ((C0031a) c0031a.f95c).f95c;
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo2);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
            }
        } else {
            bundle2 = bundle;
        }
        ClipDescription description = ((InputContentInfo) ((C0031a) c0031a.f95c).f95c).getDescription();
        C0031a c0031a2 = (C0031a) c0031a.f95c;
        ClipData clipData = new ClipData(description, new ClipData.Item(((InputContentInfo) c0031a2.f95c).getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC0535c = new C0031a(clipData, 2);
        } else {
            C0537d c0537d = new C0537d();
            c0537d.f1944c = clipData;
            c0537d.f1945d = 2;
            interfaceC0535c = c0537d;
        }
        interfaceC0535c.mo95j(((InputContentInfo) c0031a2.f95c).getLinkUri());
        interfaceC0535c.setExtras(bundle2);
        if (AbstractC0521P.m1220h((C1860u) c0654b.f2225b, interfaceC0535c.mo89d()) == null) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
