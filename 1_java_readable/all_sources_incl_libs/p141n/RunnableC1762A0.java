package p141n;

/* renamed from: n.A0 */
/* loaded from: classes.dex */
public final class RunnableC1762A0 implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ int f6169b;

    /* renamed from: c */
    public final /* synthetic */ C1770E0 f6170c;

    public /* synthetic */ RunnableC1762A0(C1770E0 c1770e0, int i) {
        this.f6169b = i;
        this.f6170c = c1770e0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6169b) {
            case 0:
                C1855r0 c1855r0 = this.f6170c.f6185d;
                if (c1855r0 != null) {
                    c1855r0.setListSelectionHidden(true);
                    c1855r0.requestLayout();
                    break;
                }
                break;
            default:
                C1770E0 c1770e0 = this.f6170c;
                C1855r0 c1855r02 = c1770e0.f6185d;
                if (c1855r02 != null && c1855r02.isAttachedToWindow() && c1770e0.f6185d.getCount() > c1770e0.f6185d.getChildCount() && c1770e0.f6185d.getChildCount() <= c1770e0.f6195n) {
                    c1770e0.f6182A.setInputMethodMode(2);
                    c1770e0.mo3718e();
                    break;
                }
                break;
        }
    }
}
