package p135l0;

/* renamed from: l0.h0 */
/* loaded from: classes.dex */
public final class C1615h0 {

    /* renamed from: a */
    public int f5758a;

    /* renamed from: b */
    public int f5759b;

    /* renamed from: c */
    public int f5760c;

    /* renamed from: d */
    public int f5761d;

    /* renamed from: e */
    public int f5762e;

    /* renamed from: f */
    public boolean f5763f;

    /* renamed from: g */
    public boolean f5764g;

    /* renamed from: h */
    public boolean f5765h;

    /* renamed from: i */
    public boolean f5766i;

    /* renamed from: j */
    public boolean f5767j;

    /* renamed from: k */
    public boolean f5768k;

    /* renamed from: l */
    public int f5769l;

    /* renamed from: m */
    public long f5770m;

    /* renamed from: n */
    public int f5771n;

    /* renamed from: a */
    public final void m3666a(int i) {
        if ((this.f5761d & i) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f5761d));
    }

    /* renamed from: b */
    public final int m3667b() {
        return this.f5764g ? this.f5759b - this.f5760c : this.f5762e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f5758a + ", mData=null, mItemCount=" + this.f5762e + ", mIsMeasuring=" + this.f5766i + ", mPreviousLayoutItemCount=" + this.f5759b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f5760c + ", mStructureChanged=" + this.f5763f + ", mInPreLayout=" + this.f5764g + ", mRunSimpleAnimations=" + this.f5767j + ", mRunPredictiveAnimations=" + this.f5768k + '}';
    }
}
