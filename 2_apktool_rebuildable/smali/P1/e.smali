.class public final LP1/e;
.super Ld0/t;
.source "SourceFile"


# instance fields
.field public V:LL1/h;

.field public final W:LP1/j;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ld0/t;-><init>()V

    new-instance v0, LP1/j;

    new-instance v1, LH1/c;

    const/4 v2, 0x2

    invoke-direct {v1, v2, p0}, LH1/c;-><init>(ILjava/lang/Object;)V

    invoke-direct {v0, v1}, LP1/j;-><init>(LH1/c;)V

    iput-object v0, p0, LP1/e;->W:LP1/j;

    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 1

    if-nez p1, :cond_0

    iget-object v0, p0, LP1/e;->V:LL1/h;

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    iget-object v0, v0, LL1/h;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/h;->c:Ljava/lang/Object;

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v0, "getRoot(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    iget-object p1, p0, LP1/e;->V:LL1/h;

    if-eqz p1, :cond_1

    const/16 v0, 0x8

    iget-object p1, p1, LL1/h;->c:Ljava/lang/Object;

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final C()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    iget-object v0, p0, LP1/e;->V:LL1/h;

    if-eqz v0, :cond_0

    iget-object v0, v0, LL1/h;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v1, "getRoot(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, LS2/a;->c(Landroid/view/View;)V

    :cond_0
    return-void
.end method

.method public final G(Landroid/view/View;)V
    .locals 3

    const-string v0, "view"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/h;->c:Ljava/lang/Object;

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v0, "getRoot(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->c1(Z)V

    iget-object p1, p1, LL1/h;->i:Ljava/lang/Object;

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Ll0/V;)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/h;->i:Ljava/lang/Object;

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    iget-object v0, p0, LP1/e;->W:LP1/j;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Ll0/M;)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LP1/a;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LP1/a;-><init>(LP1/e;I)V

    iget-object p1, p1, LL1/h;->g:Ljava/lang/Object;

    check-cast p1, Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LP1/a;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LP1/a;-><init>(LP1/e;I)V

    iget-object p1, p1, LL1/h;->f:Ljava/lang/Object;

    check-cast p1, Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LP1/a;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LP1/a;-><init>(LP1/e;I)V

    iget-object p1, p1, LL1/h;->e:Ljava/lang/Object;

    check-cast p1, Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LP1/a;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LP1/a;-><init>(LP1/e;I)V

    iget-object p1, p1, LL1/h;->b:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LP1/a;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LP1/a;-><init>(LP1/e;I)V

    iget-object p1, p1, LL1/h;->a:Ljava/lang/Object;

    check-cast p1, Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LP1/e;->V:LL1/h;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LP1/a;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, LP1/a;-><init>(LP1/e;I)V

    iget-object p1, p1, LL1/h;->d:Ljava/lang/Object;

    check-cast p1, Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, Ld0/t;->m()Ld0/Q;

    move-result-object p1

    invoke-static {p1}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object p1

    new-instance v0, LP1/d;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LP1/d;-><init>(LP1/e;Lb2/d;)V

    const/4 v2, 0x3

    invoke-static {p1, v1, v1, v0, v2}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    return-void
.end method

.method public final w(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 11

    const-string v0, "inflater"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x7f0c0037

    const/4 v1, 0x0

    invoke-virtual {p1, v0, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    const p2, 0x7f09006c

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Landroid/widget/ImageButton;

    if-eqz v3, :cond_0

    const p2, 0x7f09006e

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Landroid/widget/ImageButton;

    if-eqz v4, :cond_0

    const p2, 0x7f09006f

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Landroid/widget/ImageButton;

    if-eqz v5, :cond_0

    const p2, 0x7f09008e

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Landroid/widget/ImageButton;

    if-eqz v6, :cond_0

    const p2, 0x7f09009f

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    if-eqz v0, :cond_0

    const p2, 0x7f0900c1

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Landroid/widget/LinearLayout;

    if-eqz v7, :cond_0

    const p2, 0x7f0900c2

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Landroid/widget/LinearLayout;

    if-eqz v8, :cond_0

    const p2, 0x7f09010d

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Landroid/widget/EditText;

    if-eqz v9, :cond_0

    const p2, 0x7f09015c

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    if-eqz v0, :cond_0

    const p2, 0x7f090216

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v10, :cond_0

    const p2, 0x7f09029d

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    if-eqz v0, :cond_0

    const p2, 0x7f09029e

    invoke-static {p1, p2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    if-eqz v0, :cond_0

    new-instance p2, LL1/h;

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    move-object v1, p2

    move-object v2, p1

    invoke-direct/range {v1 .. v10}, LL1/h;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/ImageButton;Landroid/widget/ImageButton;Landroid/widget/ImageButton;Landroid/widget/ImageButton;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/EditText;Landroidx/recyclerview/widget/RecyclerView;)V

    iput-object p2, p0, LP1/e;->V:LL1/h;

    const-string p2, "getRoot(...)"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/NullPointerException;

    const-string v0, "Missing required view with ID: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final x()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    const/4 v0, 0x0

    iput-object v0, p0, LP1/e;->V:LL1/h;

    return-void
.end method
