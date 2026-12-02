package p065R1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jarvis.assistant.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC1547i;
import p016E.AbstractC0172b;
import p034I1.C0341j;
import p057P1.C0597f;
import p122h1.C1465o;
import p135l0.AbstractC1582H;
import p135l0.AbstractC1623l0;
import p170u1.AbstractC2197a;

/* renamed from: R1.m */
/* loaded from: classes.dex */
public final class C0722m extends AbstractC1582H {

    /* renamed from: g */
    public static final C0597f f2404g = new C0597f(1);

    /* renamed from: e */
    public final C0712c f2405e;

    /* renamed from: f */
    public final C0712c f2406f;

    public C0722m(C0712c c0712c, C0712c c0712c2) {
        super(f2404g);
        this.f2405e = c0712c;
        this.f2406f = c0712c2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p135l0.AbstractC1587M
    /* renamed from: c */
    public final void mo1382c(AbstractC1623l0 abstractC1623l0, int i) {
        int i3;
        C0721l c0721l = (C0721l) abstractC1623l0;
        Object obj = this.f5654d.f5740f.get(i);
        AbstractC1547i.m3504d("getItem(...)", obj);
        final C0341j c0341j = (C0341j) obj;
        C1465o c1465o = c0721l.f2402u;
        ((TextView) c1465o.f5398f).setText(c0341j.f1182e);
        String format = new SimpleDateFormat("MMM dd, yyyy • HH:mm", Locale.getDefault()).format(new Date(c0341j.f1183f));
        AbstractC1547i.m3504d("format(...)", format);
        ((TextView) c1465o.f5397e).setText(format);
        Locale locale = Locale.ROOT;
        String str = c0341j.f1179b;
        String upperCase = str.toUpperCase(locale);
        AbstractC1547i.m3504d("toUpperCase(...)", upperCase);
        TextView textView = (TextView) c1465o.f5396d;
        textView.setText(upperCase);
        Context context = ((LinearLayout) c1465o.f5393a).getContext();
        switch (str.hashCode()) {
            case -637237544:
                if (str.equals("Preferences")) {
                    i3 = R.color.primary_cyan;
                    break;
                }
                i3 = R.color.status_amber;
                break;
            case -502807437:
                if (str.equals("Contacts")) {
                    i3 = R.color.status_green;
                    break;
                }
                i3 = R.color.status_amber;
                break;
            case 70196303:
                if (str.equals("Routines")) {
                    i3 = R.color.neon_blue;
                    break;
                }
                i3 = R.color.status_amber;
                break;
            case 507808352:
                if (str.equals("Personal")) {
                    i3 = R.color.purple_glow;
                    break;
                }
                i3 = R.color.status_amber;
                break;
            default:
                i3 = R.color.status_amber;
                break;
        }
        textView.setTextColor(AbstractC0172b.m393a(context, i3));
        final C0722m c0722m = c0721l.f2403v;
        final int i4 = 0;
        ((ImageButton) c1465o.f5395c).setOnClickListener(new View.OnClickListener(c0722m) { // from class: R1.k

            /* renamed from: c */
            public final /* synthetic */ C0722m f2400c;

            {
                this.f2400c = c0722m;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        this.f2400c.f2405e.invoke(c0341j);
                        break;
                    default:
                        this.f2400c.f2406f.invoke(c0341j);
                        break;
                }
            }
        });
        final int i5 = 1;
        ((ImageButton) c1465o.f5394b).setOnClickListener(new View.OnClickListener(c0722m) { // from class: R1.k

            /* renamed from: c */
            public final /* synthetic */ C0722m f2400c;

            {
                this.f2400c = c0722m;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i5) {
                    case 0:
                        this.f2400c.f2405e.invoke(c0341j);
                        break;
                    default:
                        this.f2400c.f2406f.invoke(c0341j);
                        break;
                }
            }
        });
    }

    @Override // p135l0.AbstractC1587M
    /* renamed from: d */
    public final AbstractC1623l0 mo1383d(ViewGroup viewGroup) {
        AbstractC1547i.m3505e("parent", viewGroup);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_memory, viewGroup, false);
        int i = R.id.btnDeleteMemory;
        ImageButton imageButton = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnDeleteMemory);
        if (imageButton != null) {
            i = R.id.btnEditMemory;
            ImageButton imageButton2 = (ImageButton) AbstractC2197a.m4578c(inflate, R.id.btnEditMemory);
            if (imageButton2 != null) {
                i = R.id.tvMemoryCategory;
                TextView textView = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvMemoryCategory);
                if (textView != null) {
                    i = R.id.tvMemoryDate;
                    TextView textView2 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvMemoryDate);
                    if (textView2 != null) {
                        i = R.id.tvMemoryFact;
                        TextView textView3 = (TextView) AbstractC2197a.m4578c(inflate, R.id.tvMemoryFact);
                        if (textView3 != null) {
                            return new C0721l(this, new C1465o((LinearLayout) inflate, imageButton, imageButton2, textView, textView2, textView3));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
