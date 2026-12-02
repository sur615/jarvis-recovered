package p077V;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import p055P.C0541f;
import p055P.InterfaceC0539e;
import p055P.InterfaceC0563q;

/* renamed from: V.r */
/* loaded from: classes.dex */
public final class C0793r implements InterfaceC0563q {
    /* renamed from: a */
    public final C0541f m1704a(View view, C0541f c0541f) {
        CharSequence coerceToStyledText;
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c0541f);
        }
        if (c0541f.f1954a.mo96k() == 2) {
            return c0541f;
        }
        InterfaceC0539e interfaceC0539e = c0541f.f1954a;
        ClipData mo87b = interfaceC0539e.mo87b();
        int mo92g = interfaceC0539e.mo92g();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z2 = false;
        for (int i = 0; i < mo87b.getItemCount(); i++) {
            ClipData.Item itemAt = mo87b.getItemAt(i);
            if ((mo92g & 1) != 0) {
                coerceToStyledText = itemAt.coerceToText(context);
                if (coerceToStyledText instanceof Spanned) {
                    coerceToStyledText = coerceToStyledText.toString();
                }
            } else {
                coerceToStyledText = itemAt.coerceToStyledText(context);
            }
            if (coerceToStyledText != null) {
                if (z2) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), coerceToStyledText);
                } else {
                    int selectionStart = Selection.getSelectionStart(editable);
                    int selectionEnd = Selection.getSelectionEnd(editable);
                    int max = Math.max(0, Math.min(selectionStart, selectionEnd));
                    int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                    Selection.setSelection(editable, max2);
                    editable.replace(max, max2, coerceToStyledText);
                    z2 = true;
                }
            }
        }
        return null;
    }
}
