package p141n;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import p004B.C0031a;
import p055P.AbstractC0521P;
import p055P.C0537d;
import p055P.InterfaceC0535c;

/* renamed from: n.D */
/* loaded from: classes.dex */
public abstract class AbstractC1767D {
    /* renamed from: a */
    public static boolean m4004a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC0535c interfaceC0535c;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                interfaceC0535c = new C0031a(clipData, 3);
            } else {
                C0537d c0537d = new C0537d();
                c0537d.f1944c = clipData;
                c0537d.f1945d = 3;
                interfaceC0535c = c0537d;
            }
            AbstractC0521P.m1220h(textView, interfaceC0535c.mo89d());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    /* renamed from: b */
    public static boolean m4005b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC0535c interfaceC0535c;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC0535c = new C0031a(clipData, 3);
        } else {
            C0537d c0537d = new C0537d();
            c0537d.f1944c = clipData;
            c0537d.f1945d = 3;
            interfaceC0535c = c0537d;
        }
        AbstractC0521P.m1220h(view, interfaceC0535c.mo89d());
        return true;
    }
}
