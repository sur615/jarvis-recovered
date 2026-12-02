package p097b0;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import java.nio.ByteBuffer;
import p075U0.C0752e;
import p089Z.C0948f;
import p089Z.C0952j;
import p093a0.C0981b;

/* renamed from: b0.b */
/* loaded from: classes.dex */
public final class C1133b extends InputConnectionWrapper {

    /* renamed from: a */
    public final EditText f3922a;

    /* renamed from: b */
    public final C0752e f3923b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1133b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        C0752e c0752e = new C0752e();
        this.f3922a = editText;
        this.f3923b = c0752e;
        if (C0952j.f3141k != null) {
            C0952j m1965a = C0952j.m1965a();
            if (m1965a.m1966b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            C0948f c0948f = m1965a.f3146e;
            c0948f.getClass();
            Bundle bundle = editorInfo.extras;
            C0981b c0981b = (C0981b) c0948f.f3135c.f117b;
            int m1132a = c0981b.m1132a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", m1132a != 0 ? ((ByteBuffer) c0981b.f1907e).getInt(m1132a + c0981b.f1904b) : 0);
            Bundle bundle2 = editorInfo.extras;
            c0948f.f3133a.getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i3) {
        Editable editableText = this.f3922a.getEditableText();
        this.f3923b.getClass();
        return C0752e.m1624v(this, editableText, i, i3, false) || super.deleteSurroundingText(i, i3);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i3) {
        Editable editableText = this.f3922a.getEditableText();
        this.f3923b.getClass();
        return C0752e.m1624v(this, editableText, i, i3, true) || super.deleteSurroundingTextInCodePoints(i, i3);
    }
}
