.class public final LW0/j;
.super LW0/i;
.source "SourceFile"


# static fields
.field public static final D:[I


# instance fields
.field public final C:Landroid/view/accessibility/AccessibilityManager;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const v0, 0x7f0403d3

    const v1, 0x7f0403d5

    filled-new-array {v0, v1}, [I

    move-result-object v0

    sput-object v0, LW0/j;->D:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/google/android/material/snackbar/SnackbarContentLayout;Lcom/google/android/material/snackbar/SnackbarContentLayout;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, LW0/i;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/google/android/material/snackbar/SnackbarContentLayout;Lcom/google/android/material/snackbar/SnackbarContentLayout;)V

    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string p2, "accessibility"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/accessibility/AccessibilityManager;

    iput-object p1, p0, LW0/j;->C:Landroid/view/accessibility/AccessibilityManager;

    return-void
.end method

.method public static g(Landroid/view/View;Ljava/lang/String;I)LW0/j;
    .locals 7

    const/4 v0, 0x0

    move-object v1, v0

    :cond_0
    instance-of v2, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    if-eqz v2, :cond_1

    check-cast p0, Landroid/view/ViewGroup;

    goto :goto_1

    :cond_1
    instance-of v2, p0, Landroid/widget/FrameLayout;

    if-eqz v2, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    const v2, 0x1020002

    if-ne v1, v2, :cond_2

    check-cast p0, Landroid/view/ViewGroup;

    goto :goto_1

    :cond_2
    move-object v1, p0

    check-cast v1, Landroid/view/ViewGroup;

    :cond_3
    if-eqz p0, :cond_5

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    instance-of v2, p0, Landroid/view/View;

    if-eqz v2, :cond_4

    check-cast p0, Landroid/view/View;

    goto :goto_0

    :cond_4
    move-object p0, v0

    :cond_5
    :goto_0
    if-nez p0, :cond_0

    move-object p0, v1

    :goto_1
    if-eqz p0, :cond_7

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    sget-object v2, LW0/j;->D:[I

    invoke-virtual {v0, v2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, -0x1

    invoke-virtual {v2, v3, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v5

    const/4 v6, 0x1

    invoke-virtual {v2, v6, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    if-eq v5, v4, :cond_6

    if-eq v6, v4, :cond_6

    const v2, 0x7f0c0066

    goto :goto_2

    :cond_6
    const v2, 0x7f0c002b

    :goto_2
    invoke-virtual {v1, v2, p0, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    new-instance v2, LW0/j;

    invoke-direct {v2, v0, p0, v1, v1}, LW0/j;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/google/android/material/snackbar/SnackbarContentLayout;Lcom/google/android/material/snackbar/SnackbarContentLayout;)V

    iget-object p0, v2, LW0/i;->i:LW0/h;

    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    check-cast p0, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    invoke-virtual {p0}, Lcom/google/android/material/snackbar/SnackbarContentLayout;->getMessageView()Landroid/widget/TextView;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iput p2, v2, LW0/i;->k:I

    return-object v2

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "No suitable parent found from the given view. Please provide a valid view."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final h()V
    .locals 5

    invoke-static {}, LB/j;->r()LB/j;

    move-result-object v0

    iget v1, p0, LW0/i;->k:I

    const/4 v2, -0x2

    if-ne v1, v2, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v2, v3, :cond_1

    iget-object v2, p0, LW0/j;->C:Landroid/view/accessibility/AccessibilityManager;

    invoke-static {v2, v1}, LA1/l;->a(Landroid/view/accessibility/AccessibilityManager;I)I

    move-result v1

    :cond_1
    :goto_0
    iget-object v2, p0, LW0/i;->v:LW0/f;

    iget-object v3, v0, LB/j;->b:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    invoke-virtual {v0, v2}, LB/j;->u(LW0/f;)Z

    move-result v4

    if-eqz v4, :cond_2

    iget-object v2, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v2, LW0/l;

    iput v1, v2, LW0/l;->b:I

    iget-object v1, v0, LB/j;->c:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object v1, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v1, LW0/l;

    invoke-virtual {v0, v1}, LB/j;->H(LW0/l;)V

    monitor-exit v3

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_2
    iget-object v4, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v4, LW0/l;

    if-eqz v4, :cond_3

    iget-object v4, v4, LW0/l;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v2, :cond_3

    const/4 v4, 0x1

    goto :goto_1

    :cond_3
    const/4 v4, 0x0

    :goto_1
    if-eqz v4, :cond_4

    iget-object v2, v0, LB/j;->e:Ljava/lang/Object;

    check-cast v2, LW0/l;

    iput v1, v2, LW0/l;->b:I

    goto :goto_2

    :cond_4
    new-instance v4, LW0/l;

    invoke-direct {v4, v1, v2}, LW0/l;-><init>(ILW0/f;)V

    iput-object v4, v0, LB/j;->e:Ljava/lang/Object;

    :goto_2
    iget-object v1, v0, LB/j;->d:Ljava/lang/Object;

    check-cast v1, LW0/l;

    if-eqz v1, :cond_5

    const/4 v2, 0x4

    invoke-virtual {v0, v1, v2}, LB/j;->e(LW0/l;I)Z

    move-result v1

    if-eqz v1, :cond_5

    monitor-exit v3

    goto :goto_3

    :cond_5
    const/4 v1, 0x0

    iput-object v1, v0, LB/j;->d:Ljava/lang/Object;

    invoke-virtual {v0}, LB/j;->I()V

    monitor-exit v3

    :goto_3
    return-void

    :goto_4
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
