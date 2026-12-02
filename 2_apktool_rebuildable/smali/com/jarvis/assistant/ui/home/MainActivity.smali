.class public final Lcom/jarvis/assistant/ui/home/MainActivity;
.super Lh/i;
.source "SourceFile"


# static fields
.field public static final synthetic P:I


# instance fields
.field public B:LL1/c;

.field public final C:LI1/g;

.field public D:LW0/j;

.field public E:I

.field public final F:LX1/g;

.field public final G:LX1/g;

.field public final H:LX1/g;

.field public final I:LX1/g;

.field public final J:Ld/h;

.field public final K:Ld/h;

.field public final L:LX1/g;

.field public final M:Ld/h;

.field public N:Ljava/lang/String;

.field public O:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 6

    invoke-direct {p0}, Lh/i;-><init>()V

    new-instance v0, LQ1/J;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LQ1/J;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    new-instance v1, LI1/g;

    const-class v2, LQ1/V;

    invoke-static {v2}, Lkotlin/jvm/internal/u;->a(Ljava/lang/Class;)Lkotlin/jvm/internal/d;

    move-result-object v2

    new-instance v3, LQ1/J;

    const/4 v4, 0x1

    invoke-direct {v3, p0, v4}, LQ1/J;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    new-instance v4, LQ1/J;

    const/4 v5, 0x2

    invoke-direct {v4, p0, v5}, LQ1/J;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    invoke-direct {v1, v2, v3, v0, v4}, LI1/g;-><init>(Lkotlin/jvm/internal/d;LQ1/J;LQ1/J;LQ1/J;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->C:LI1/g;

    new-instance v0, LG1/b;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->F:LX1/g;

    new-instance v0, LG1/b;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->G:LX1/g;

    new-instance v0, LG1/b;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->H:LX1/g;

    new-instance v0, LG1/b;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->I:LX1/g;

    new-instance v0, Ld0/E;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ld0/E;-><init>(I)V

    new-instance v1, LQ1/A;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LQ1/A;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    invoke-virtual {p0, v0, v1}, Lb/o;->l(LK2/d;Ld/b;)Ld/h;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->J:Ld/h;

    new-instance v0, Ld0/E;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ld0/E;-><init>(I)V

    new-instance v1, LQ1/A;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LQ1/A;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    invoke-virtual {p0, v0, v1}, Lb/o;->l(LK2/d;Ld/b;)Ld/h;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->K:Ld/h;

    new-instance v0, LH1/d;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LH1/d;-><init>(Landroid/content/ComponentCallbacks;I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->L:LX1/g;

    new-instance v0, Ld0/E;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ld0/E;-><init>(I)V

    new-instance v1, LQ1/A;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, LQ1/A;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    invoke-virtual {p0, v0, v1}, Lb/o;->l(LK2/d;Ld/b;)Ld/h;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->M:Ld/h;

    const-string v0, ""

    iput-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->N:Ljava/lang/String;

    iput-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->O:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 34

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-static/range {p0 .. p0}, LS2/a;->d(Landroid/app/Activity;)V

    sget-object v6, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v6

    invoke-virtual {v6}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v6

    invoke-virtual {v6}, LJ1/b;->c()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->N:Ljava/lang/String;

    invoke-virtual {v6}, LJ1/b;->d()Ljava/lang/String;

    move-result-object v6

    iput-object v6, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->O:Ljava/lang/String;

    invoke-super/range {p0 .. p1}, Lh/i;->onCreate(Landroid/os/Bundle;)V

    invoke-static/range {p0 .. p0}, Lcom/demo/Timer;->check(Landroid/content/Context;)V

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v6

    const v7, 0x7f0c001e

    const/4 v8, 0x0

    invoke-virtual {v6, v7, v8, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v6

    const v7, 0x7f090058

    invoke-static {v6, v7}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v9

    if-eqz v9, :cond_10

    const v7, 0x7f090060

    invoke-static {v6, v7}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v9

    move-object v12, v9

    check-cast v12, Landroid/widget/LinearLayout;

    if-eqz v12, :cond_10

    const v7, 0x7f0900f0

    invoke-static {v6, v7}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;

    if-eqz v9, :cond_10

    const v7, 0x7f090121

    invoke-static {v6, v7}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Landroid/widget/FrameLayout;

    if-eqz v9, :cond_10

    const v9, 0x7f09014e

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object v13, v10

    check-cast v13, Landroid/widget/ImageView;

    if-eqz v13, :cond_f

    const v9, 0x7f09014f

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object v14, v10

    check-cast v14, Landroid/widget/ImageView;

    if-eqz v14, :cond_f

    const v9, 0x7f090150

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object v15, v10

    check-cast v15, Landroid/widget/ImageView;

    if-eqz v15, :cond_f

    const v9, 0x7f090151

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v16, v10

    check-cast v16, Landroid/widget/ImageView;

    if-eqz v16, :cond_f

    const v9, 0x7f090152

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v17, v10

    check-cast v17, Landroid/widget/ImageView;

    if-eqz v17, :cond_f

    const v9, 0x7f0901dc

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v18, v10

    check-cast v18, Landroid/widget/LinearLayout;

    if-eqz v18, :cond_f

    const v9, 0x7f0901dd

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v19, v10

    check-cast v19, Landroid/widget/LinearLayout;

    if-eqz v19, :cond_f

    const v9, 0x7f0901de

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v20, v10

    check-cast v20, Landroid/widget/LinearLayout;

    if-eqz v20, :cond_f

    const v9, 0x7f0901df

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v21, v10

    check-cast v21, Landroid/widget/LinearLayout;

    if-eqz v21, :cond_f

    const v9, 0x7f0901e0

    invoke-static {v6, v9}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v10

    move-object/from16 v22, v10

    check-cast v22, Landroid/widget/LinearLayout;

    if-eqz v22, :cond_f

    move-object v9, v6

    check-cast v9, Landroidx/constraintlayout/widget/ConstraintLayout;

    const v10, 0x7f090262

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v24, v11

    check-cast v24, Landroid/widget/FrameLayout;

    if-eqz v24, :cond_e

    const v10, 0x7f090263

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v25, v11

    check-cast v25, Landroid/widget/FrameLayout;

    if-eqz v25, :cond_e

    const v10, 0x7f090264

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v26, v11

    check-cast v26, Landroid/widget/FrameLayout;

    if-eqz v26, :cond_e

    const v10, 0x7f090266

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v27, v11

    check-cast v27, Landroid/widget/FrameLayout;

    if-eqz v27, :cond_e

    const v10, 0x7f090267

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v28, v11

    check-cast v28, Landroid/widget/FrameLayout;

    if-eqz v28, :cond_e

    const v10, 0x7f0902cf

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v29, v11

    check-cast v29, Landroid/widget/TextView;

    if-eqz v29, :cond_e

    const v10, 0x7f0902d0

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v30, v11

    check-cast v30, Landroid/widget/TextView;

    if-eqz v30, :cond_e

    const v10, 0x7f0902d1

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v31, v11

    check-cast v31, Landroid/widget/TextView;

    if-eqz v31, :cond_e

    const v10, 0x7f0902d2

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v32, v11

    check-cast v32, Landroid/widget/TextView;

    if-eqz v32, :cond_e

    const v10, 0x7f0902d3

    invoke-static {v6, v10}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v11

    move-object/from16 v33, v11

    check-cast v33, Landroid/widget/TextView;

    if-eqz v33, :cond_e

    new-instance v6, LL1/c;

    move-object v10, v6

    move-object v11, v9

    move-object/from16 v23, v9

    invoke-direct/range {v10 .. v33}, LL1/c;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/LinearLayout;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    iput-object v6, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    invoke-virtual {v0, v9}, Lh/i;->setContentView(Landroid/view/View;)V

    goto :goto_0

    :goto_0
    iget-object v6, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    const-string v9, "binding"

    if-eqz v6, :cond_d

    iget-object v6, v6, LL1/c;->q:Landroid/view/View;

    check-cast v6, Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v10, "rootMainLayout"

    invoke-static {v10, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v6}, LS2/a;->c(Landroid/view/View;)V

    if-eqz v1, :cond_0

    const-string v6, "CURRENT_TAB"

    invoke-virtual {v1, v6, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v1

    goto :goto_1

    :cond_0
    move v1, v4

    :goto_1
    iput v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->E:I

    invoke-virtual/range {p0 .. p0}, Lh/i;->n()Ld0/I;

    move-result-object v1

    iget-object v1, v1, Ld0/I;->c:LB/j;

    invoke-virtual {v1}, LB/j;->q()Ljava/util/List;

    move-result-object v1

    const-string v6, "getFragments(...)"

    invoke-static {v6, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    const-string v10, "This transaction is already being added to the back stack"

    if-nez v6, :cond_3

    invoke-virtual/range {p0 .. p0}, Lh/i;->n()Ld0/I;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, Ld0/a;

    invoke-direct {v11, v6}, Ld0/a;-><init>(Ld0/I;)V

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ld0/t;

    invoke-virtual {v11, v6}, Ld0/a;->h(Ld0/t;)V

    goto :goto_2

    :cond_1
    iget-boolean v1, v11, Ld0/a;->g:Z

    if-nez v1, :cond_2

    iget-object v1, v11, Ld0/a;->p:Ld0/I;

    invoke-virtual {v1, v11, v5}, Ld0/I;->z(Ld0/a;Z)V

    goto :goto_3

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    :goto_3
    invoke-virtual/range {p0 .. p0}, Lh/i;->n()Ld0/I;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v6, Ld0/a;

    invoke-direct {v6, v1}, Ld0/a;-><init>(Ld0/I;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->F:LX1/g;

    invoke-virtual {v1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LQ1/v;

    const-string v12, "TAB_0"

    invoke-virtual {v6, v7, v11, v12, v5}, Ld0/a;->e(ILd0/t;Ljava/lang/String;I)V

    iget-object v11, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->G:LX1/g;

    invoke-virtual {v11}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LP1/e;

    const-string v13, "TAB_1"

    invoke-virtual {v6, v7, v12, v13, v5}, Ld0/a;->e(ILd0/t;Ljava/lang/String;I)V

    iget-object v12, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->H:LX1/g;

    invoke-virtual {v12}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    const-string v14, "TAB_2"

    invoke-virtual {v6, v7, v13, v14, v5}, Ld0/a;->e(ILd0/t;Ljava/lang/String;I)V

    iget-object v13, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->I:LX1/g;

    invoke-virtual {v13}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LQ1/X;

    const-string v15, "TAB_3"

    invoke-virtual {v6, v7, v14, v15, v5}, Ld0/a;->e(ILd0/t;Ljava/lang/String;I)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LQ1/v;

    new-instance v14, LX1/d;

    invoke-direct {v14, v7, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v11}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LP1/e;

    new-instance v11, LX1/d;

    invoke-direct {v11, v1, v7}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v12}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    new-instance v12, LX1/d;

    invoke-direct {v12, v1, v7}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v13}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LQ1/X;

    new-instance v13, LX1/d;

    invoke-direct {v13, v1, v7}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v14, v11, v12, v13}, [LX1/d;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LX1/d;

    iget-object v11, v7, LX1/d;->b:Ljava/lang/Object;

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    iget-object v7, v7, LX1/d;->c:Ljava/lang/Object;

    check-cast v7, Ld0/t;

    iget v12, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->E:I

    if-ne v11, v12, :cond_4

    invoke-virtual {v6, v7}, Ld0/a;->i(Ld0/t;)V

    goto :goto_4

    :cond_4
    invoke-virtual {v6, v7}, Ld0/a;->g(Ld0/t;)V

    goto :goto_4

    :cond_5
    iget-boolean v1, v6, Ld0/a;->g:Z

    if-nez v1, :cond_c

    iget-object v1, v6, Ld0/a;->p:Ld0/I;

    invoke-virtual {v1, v6, v4}, Ld0/I;->z(Ld0/a;Z)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v1, :cond_b

    new-instance v6, LQ1/y;

    invoke-direct {v6, v0, v4}, LQ1/y;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    iget-object v1, v1, LL1/c;->s:Landroid/view/View;

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v1, :cond_a

    new-instance v4, LQ1/y;

    invoke-direct {v4, v0, v5}, LQ1/y;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    iget-object v1, v1, LL1/c;->r:Landroid/view/View;

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v1, :cond_9

    new-instance v4, LQ1/y;

    invoke-direct {v4, v0, v3}, LQ1/y;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    iget-object v1, v1, LL1/c;->u:Landroid/view/View;

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v1, :cond_8

    new-instance v3, LQ1/y;

    invoke-direct {v3, v0, v2}, LQ1/y;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    iget-object v1, v1, LL1/c;->v:Landroid/view/View;

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v1, :cond_7

    new-instance v3, LQ1/y;

    const/4 v4, 0x4

    invoke-direct {v3, v0, v4}, LQ1/y;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;I)V

    iget-object v1, v1, LL1/c;->t:Landroid/view/View;

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v1, :cond_6

    new-instance v3, LQ1/z;

    invoke-direct {v3, v0}, LQ1/z;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;)V

    iget-object v1, v1, LL1/c;->t:Landroid/view/View;

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1, v3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    iget v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->E:I

    invoke-virtual {v0, v1}, Lcom/jarvis/assistant/ui/home/MainActivity;->z(I)V

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v1

    new-instance v3, LQ1/G;

    invoke-direct {v3, v0, v8}, LQ1/G;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;Lb2/d;)V

    invoke-static {v1, v8, v8, v3, v2}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    invoke-virtual/range {p0 .. p0}, Lb/o;->i()Lb/z;

    move-result-object v1

    new-instance v2, LQ1/H;

    invoke-direct {v2, v0}, LQ1/H;-><init>(Lcom/jarvis/assistant/ui/home/MainActivity;)V

    invoke-virtual {v1, v0, v2}, Lb/z;->a(Landroidx/lifecycle/v;LQ1/H;)V

    return-void

    :cond_6
    invoke-static {v9}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v8

    :cond_7
    invoke-static {v9}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v8

    :cond_8
    invoke-static {v9}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v8

    :cond_9
    invoke-static {v9}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v8

    :cond_a
    invoke-static {v9}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v8

    :cond_b
    invoke-static {v9}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v8

    :cond_c
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_d
    invoke-static {v9}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v8

    :cond_e
    move v7, v10

    goto :goto_5

    :cond_f
    move v7, v9

    :cond_10
    :goto_5
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v7}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public final onResume()V
    .locals 5

    invoke-super {p0}, Lh/i;->onResume()V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v0

    iget-object v1, v0, LQ1/V;->n:Lw2/v;

    iget-object v2, v0, LQ1/V;->c:LJ1/b;

    invoke-virtual {v2}, LJ1/b;->i()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object v0, v0, LQ1/V;->i:Lw2/v;

    iget-object v1, v2, LJ1/b;->a:Landroid/content/SharedPreferences;

    const-string v3, "key_mic_muted"

    const/4 v4, 0x0

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v0, v2, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v0, v3, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v1, :cond_0

    iget-object v1, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->g:Lz1/c;

    if-eqz v1, :cond_0

    iget-object v1, v1, Lz1/c;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_0
    sget-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v0

    invoke-virtual {v0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    iget-object v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->N:Ljava/lang/String;

    invoke-virtual {v0}, LJ1/b;->c()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->O:Ljava/lang/String;

    invoke-virtual {v0}, LJ1/b;->d()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    :cond_1
    invoke-virtual {v0}, LJ1/b;->c()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->N:Ljava/lang/String;

    invoke-virtual {v0}, LJ1/b;->d()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->O:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/app/Activity;->recreate()V

    :cond_2
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    const-string v0, "outState"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-super {p0, p1}, Lb/o;->onSaveInstanceState(Landroid/os/Bundle;)V

    const-string v0, "CURRENT_TAB"

    iget v1, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->E:I

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    return-void
.end method

.method public final v()V
    .locals 8

    goto :goto_0

    invoke-static {p0}, LK2/l;->j0(Landroid/content/Context;)Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->J:Ld/h;

    const-string v1, "android.permission.RECORD_AUDIO"

    invoke-virtual {v0, v1}, Ld/h;->a(Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-static {p0}, LK2/l;->i0(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_1

    iget-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->K:Ld/h;

    const-string v1, "android.permission.POST_NOTIFICATIONS"

    invoke-virtual {v0, v1}, Ld/h;->a(Ljava/lang/Object;)V

    return-void

    :cond_1
    invoke-static {p0}, LK2/l;->h0(Landroid/content/ContextWrapper;)Z

    move-result v0

    if-nez v0, :cond_2

    new-instance v0, LL0/b;

    invoke-direct {v0, p0}, LL0/b;-><init>(Landroid/content/Context;)V

    const-string v1, "Unrestricted Battery Required"

    iget-object v2, v0, LE0/e;->c:Ljava/lang/Object;

    check-cast v2, Lh/b;

    iput-object v1, v2, Lh/b;->d:Ljava/lang/CharSequence;

    const-string v1, "Jarvis requires Unrestricted Battery access so it can stay active in the background and respond to wake words.\n\nPlease allow it or open Settings."

    iput-object v1, v2, Lh/b;->f:Ljava/lang/String;

    new-instance v1, LQ1/x;

    const/4 v3, 0x2

    invoke-direct {v1, p0, v3}, LQ1/x;-><init>(Lh/i;I)V

    const-string v3, "ALLOW"

    invoke-virtual {v0, v3, v1}, LL0/b;->e(Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    new-instance v1, LQ1/x;

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3}, LQ1/x;-><init>(Lh/i;I)V

    const-string v3, "OPEN SETTINGS"

    iput-object v3, v2, Lh/b;->j:Ljava/lang/String;

    iput-object v1, v2, Lh/b;->k:LQ1/x;

    const-string v1, "CANCEL"

    iput-object v1, v2, Lh/b;->i:Ljava/lang/String;

    invoke-virtual {v0}, LE0/e;->d()V

    return-void

    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v0

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->E0:Ll0/d;

    iget-object v1, v1, Ll0/d;->c:Ljava/lang/Object;

    check-cast v1, Lw2/n;

    check-cast v1, Lw2/v;

    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v2, "setAction(...)"

    const-class v3, Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v4, 0x3

    const-string v5, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication"

    const/4 v6, 0x0

    iget-object v7, v0, Landroidx/lifecycle/a;->b:Landroid/app/Application;

    if-eqz v1, :cond_3

    new-instance v1, Landroid/content/Intent;

    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v1, v7, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v3, "com.jarvis.assistant.STOP_ALL"

    invoke-virtual {v1, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v1}, LE/c;->b(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;

    invoke-static {v0}, Landroidx/lifecycle/Y;->g(LQ1/V;)Lh0/a;

    move-result-object v1

    new-instance v2, LQ1/U;

    invoke-direct {v2, v0, v6}, LQ1/U;-><init>(LQ1/V;Lb2/d;)V

    invoke-static {v1, v6, v6, v2, v4}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto :goto_1

    :cond_3
    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7}, LK2/l;->j0(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-static {v7}, LK2/l;->i0(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-static {v7}, LK2/l;->h0(Landroid/content/ContextWrapper;)Z

    move-result v1

    if-eqz v1, :cond_5

    iget-object v1, v0, LQ1/V;->c:LJ1/b;

    invoke-virtual {v1}, LJ1/b;->b()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-static {v0}, Landroidx/lifecycle/Y;->g(LQ1/V;)Lh0/a;

    move-result-object v1

    new-instance v2, LQ1/T;

    invoke-direct {v2, v0, v6}, LQ1/T;-><init>(LQ1/V;Lb2/d;)V

    invoke-static {v1, v6, v6, v2, v4}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto :goto_1

    :cond_4
    new-instance v0, Landroid/content/Intent;

    invoke-static {v5, v7}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v0, v7, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "com.jarvis.assistant.START_CONVERSATION"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v0}, LE/c;->b(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_1

    :cond_5
    invoke-static {v0}, Landroidx/lifecycle/Y;->g(LQ1/V;)Lh0/a;

    move-result-object v1

    new-instance v2, LQ1/S;

    invoke-direct {v2, v0, v6}, LQ1/S;-><init>(LQ1/V;Lb2/d;)V

    invoke-static {v1, v6, v6, v2, v4}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    :goto_1
    return-void
.end method

.method public final w()LQ1/V;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->C:LI1/g;

    invoke-virtual {v0}, LI1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LQ1/V;

    return-object v0
.end method

.method public final x()V
    .locals 5

    iget-object v0, p0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, v0, LL1/c;->t:Landroid/view/View;

    check-cast v0, Landroid/widget/FrameLayout;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/view/View;->performHapticFeedback(I)Z

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->E0:Ll0/d;

    iget-object v0, v0, Ll0/d;->c:Ljava/lang/Object;

    check-cast v0, Lw2/n;

    check-cast v0, Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v0

    new-instance v2, Landroid/content/Intent;

    iget-object v3, v0, Landroidx/lifecycle/a;->b:Landroid/app/Application;

    const-string v4, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    const-class v4, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v4, "com.jarvis.assistant.STOP_ALL"

    invoke-virtual {v2, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v2

    const-string v4, "setAction(...)"

    invoke-static {v4, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3, v2}, LE/c;->b(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/ComponentName;

    invoke-static {v0}, Landroidx/lifecycle/Y;->g(LQ1/V;)Lh0/a;

    move-result-object v2

    new-instance v3, LQ1/U;

    invoke-direct {v3, v0, v1}, LQ1/U;-><init>(LQ1/V;Lb2/d;)V

    const/4 v0, 0x3

    invoke-static {v2, v1, v1, v3, v0}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/home/MainActivity;->v()V

    :goto_0
    return-void

    :cond_1
    const-string v0, "binding"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1
.end method

.method public final y()V
    .locals 5

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->E0:Ll0/d;

    iget-object v0, v0, Ll0/d;->c:Ljava/lang/Object;

    check-cast v0, Lw2/n;

    check-cast v0, Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/home/MainActivity;->v()V

    goto/16 :goto_0

    :cond_0
    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->K0:Ll0/d;

    iget-object v0, v0, Ll0/d;->c:Ljava/lang/Object;

    check-cast v0, Lw2/n;

    check-cast v0, Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v0, v1, :cond_2

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v0, :cond_4

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_4

    const-string v1, "JarvisService"

    const-string v3, "Manual interruption: stopping audio playback"

    invoke-static {v1, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LL1/h;->b()V

    :cond_1
    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v2, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v0

    iget-object v1, v0, LQ1/V;->i:Lw2/v;

    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v1, v3}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object v1, v0, LQ1/V;->c:LJ1/b;

    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v3, "key_mic_muted"

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v1, :cond_3

    iget-object v1, v1, Lcom/jarvis/assistant/background/JarvisConversationService;->g:Lz1/c;

    if-eqz v1, :cond_3

    iget-object v1, v1, Lz1/c;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_3
    invoke-static {v0}, Landroidx/lifecycle/Y;->g(LQ1/V;)Lh0/a;

    move-result-object v1

    new-instance v3, LQ1/Q;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v2, v4}, LQ1/Q;-><init>(LQ1/V;ZLb2/d;)V

    const/4 v0, 0x3

    invoke-static {v1, v4, v4, v3, v0}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    :cond_4
    :goto_0
    return-void
.end method

.method public final z(I)V
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p1

    iget v2, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->E:I

    iput v1, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->E:I

    const/4 v3, 0x0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget-object v5, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->F:LX1/g;

    invoke-virtual {v5}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LQ1/v;

    new-instance v6, LX1/d;

    invoke-direct {v6, v4, v5}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    iget-object v8, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->G:LX1/g;

    invoke-virtual {v8}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LP1/e;

    new-instance v9, LX1/d;

    invoke-direct {v9, v7, v8}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v7, 0x2

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v10, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->H:LX1/g;

    invoke-virtual {v10}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    new-instance v11, LX1/d;

    invoke-direct {v11, v8, v10}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v8, 0x3

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    iget-object v12, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->I:LX1/g;

    invoke-virtual {v12}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LQ1/X;

    new-instance v13, LX1/d;

    invoke-direct {v13, v10, v12}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v6, v9, v11, v13}, [LX1/d;

    move-result-object v6

    invoke-static {v6}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    invoke-virtual/range {p0 .. p0}, Lh/i;->n()Ld0/I;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v10, Ld0/a;

    invoke-direct {v10, v9}, Ld0/a;-><init>(Ld0/I;)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_0
    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_2

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LX1/d;

    iget-object v12, v11, LX1/d;->b:Ljava/lang/Object;

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    move-result v12

    iget-object v11, v11, LX1/d;->c:Ljava/lang/Object;

    check-cast v11, Ld0/t;

    invoke-virtual {v11}, Ld0/t;->p()Z

    move-result v13

    if-eqz v13, :cond_0

    if-ne v12, v1, :cond_1

    invoke-virtual {v10, v11}, Ld0/a;->i(Ld0/t;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v10, v11}, Ld0/a;->g(Ld0/t;)V

    goto :goto_0

    :cond_2
    iget-boolean v9, v10, Ld0/a;->g:Z

    if-nez v9, :cond_12

    iget-object v9, v10, Ld0/a;->p:Ld0/I;

    invoke-virtual {v9, v10, v5}, Ld0/I;->z(Ld0/a;Z)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_3
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    const/high16 v10, 0x3f800000    # 1.0f

    const/4 v11, 0x0

    if-eqz v9, :cond_7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LX1/d;

    iget-object v12, v9, LX1/d;->b:Ljava/lang/Object;

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    move-result v12

    iget-object v9, v9, LX1/d;->c:Ljava/lang/Object;

    check-cast v9, Ld0/t;

    iget-object v9, v9, Ld0/t;->F:Landroid/view/View;

    if-eqz v9, :cond_3

    if-ne v12, v1, :cond_6

    invoke-virtual {v9, v3}, Landroid/view/View;->setVisibility(I)V

    invoke-static {v9}, LS2/a;->c(Landroid/view/View;)V

    if-eq v2, v1, :cond_5

    invoke-virtual {v9, v11}, Landroid/view/View;->setAlpha(F)V

    if-le v1, v2, :cond_4

    const/high16 v12, 0x41900000    # 18.0f

    goto :goto_2

    :cond_4
    const/high16 v12, -0x3e700000    # -18.0f

    :goto_2
    invoke-virtual {v9, v12}, Landroid/view/View;->setTranslationX(F)V

    invoke-virtual {v9}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v12

    invoke-virtual {v12}, Landroid/view/ViewPropertyAnimator;->cancel()V

    invoke-virtual {v9}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v9

    invoke-virtual {v9, v10}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v9

    invoke-virtual {v9, v11}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v9

    const-wide/16 v10, 0xbe

    invoke-virtual {v9, v10, v11}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v9

    new-instance v10, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v10}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-virtual {v9, v10}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v9

    invoke-virtual {v9}, Landroid/view/ViewPropertyAnimator;->start()V

    goto :goto_1

    :cond_5
    invoke-virtual {v9, v10}, Landroid/view/View;->setAlpha(F)V

    invoke-virtual {v9, v11}, Landroid/view/View;->setTranslationX(F)V

    goto :goto_1

    :cond_6
    invoke-virtual {v9}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v10

    invoke-virtual {v10}, Landroid/view/ViewPropertyAnimator;->cancel()V

    const/16 v10, 0x8

    invoke-virtual {v9, v10}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_7
    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    const v9, 0x7f04046e

    invoke-virtual {v6, v9, v2, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v2, v2, Landroid/util/TypedValue;->data:I

    if-eqz v2, :cond_8

    goto :goto_3

    :cond_8
    const v2, 0x7f06001c

    invoke-static {v0, v2}, LE/b;->a(Landroid/content/Context;I)I

    :goto_3
    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    const v9, 0x7f040483

    invoke-virtual {v6, v9, v2, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v2, v2, Landroid/util/TypedValue;->data:I

    if-eqz v2, :cond_9

    goto :goto_4

    :cond_9
    const v2, 0x7f060331

    invoke-static {v0, v2}, LE/b;->a(Landroid/content/Context;I)I

    move-result v2

    :goto_4
    new-instance v6, Landroid/util/TypedValue;

    invoke-direct {v6}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v9

    const v12, 0x7f040484

    invoke-virtual {v9, v12, v6, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v6, v6, Landroid/util/TypedValue;->data:I

    if-eqz v6, :cond_a

    goto :goto_5

    :cond_a
    const/4 v6, -0x1

    :goto_5
    new-instance v9, LX1/h;

    iget-object v12, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    const-string v14, "binding"

    if-eqz v12, :cond_11

    new-instance v15, LX1/d;

    iget-object v13, v12, LL1/c;->d:Landroid/widget/TextView;

    iget-object v3, v12, LL1/c;->m:Landroid/view/View;

    check-cast v3, Landroid/widget/ImageView;

    invoke-direct {v15, v3, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v3, v12, LL1/c;->h:Landroid/view/View;

    check-cast v3, Landroid/widget/LinearLayout;

    invoke-direct {v9, v4, v3, v15}, LX1/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;)V

    new-instance v3, LX1/h;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget-object v12, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v12, :cond_10

    new-instance v13, LX1/d;

    iget-object v15, v12, LL1/c;->c:Landroid/widget/TextView;

    iget-object v5, v12, LL1/c;->l:Landroid/view/View;

    check-cast v5, Landroid/widget/ImageView;

    invoke-direct {v13, v5, v15}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v5, v12, LL1/c;->b:Landroid/widget/LinearLayout;

    invoke-direct {v3, v4, v5, v13}, LX1/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;)V

    new-instance v4, LX1/h;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v7, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v7, :cond_f

    new-instance v12, LX1/d;

    iget-object v13, v7, LL1/c;->f:Landroid/widget/TextView;

    iget-object v15, v7, LL1/c;->o:Landroid/view/View;

    check-cast v15, Landroid/widget/ImageView;

    invoke-direct {v12, v15, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v7, v7, LL1/c;->j:Landroid/view/View;

    check-cast v7, Landroid/widget/LinearLayout;

    invoke-direct {v4, v5, v7, v12}, LX1/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;)V

    new-instance v5, LX1/h;

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    iget-object v8, v0, Lcom/jarvis/assistant/ui/home/MainActivity;->B:LL1/c;

    if-eqz v8, :cond_e

    new-instance v12, LX1/d;

    iget-object v13, v8, LL1/c;->g:Landroid/widget/TextView;

    iget-object v14, v8, LL1/c;->p:Landroid/view/View;

    check-cast v14, Landroid/widget/ImageView;

    invoke-direct {v12, v14, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v8, v8, LL1/c;->k:Landroid/view/View;

    check-cast v8, Landroid/widget/LinearLayout;

    invoke-direct {v5, v7, v8, v12}, LX1/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;)V

    filled-new-array {v9, v3, v4, v5}, [LX1/h;

    move-result-object v3

    invoke-static {v3}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LX1/h;

    iget-object v5, v4, LX1/h;->b:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    iget-object v7, v4, LX1/h;->c:Ljava/lang/Object;

    const-string v8, "component2(...)"

    invoke-static {v8, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v7, Landroid/widget/LinearLayout;

    iget-object v4, v4, LX1/h;->d:Ljava/io/Serializable;

    check-cast v4, LX1/d;

    if-ne v5, v1, :cond_b

    const/4 v5, 0x1

    goto :goto_7

    :cond_b
    const/4 v5, 0x0

    :goto_7
    const-string v9, "component1(...)"

    iget-object v12, v4, LX1/d;->b:Ljava/lang/Object;

    invoke-static {v9, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v12, Landroid/widget/ImageView;

    iget-object v4, v4, LX1/d;->c:Ljava/lang/Object;

    invoke-static {v8, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v4, Landroid/widget/TextView;

    if-eqz v5, :cond_c

    const v5, 0x7f08007d

    invoke-virtual {v7, v5}, Landroid/view/View;->setBackgroundResource(I)V

    invoke-virtual {v7, v11}, Landroid/view/View;->setAlpha(F)V

    const v5, 0x3f6147ae    # 0.88f

    invoke-virtual {v7, v5}, Landroid/view/View;->setScaleX(F)V

    invoke-virtual {v7, v5}, Landroid/view/View;->setScaleY(F)V

    invoke-virtual {v7}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v5

    invoke-virtual {v5, v10}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v5

    invoke-virtual {v5, v10}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v5

    invoke-virtual {v5, v10}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v5

    const-wide/16 v7, 0xf0

    invoke-virtual {v5, v7, v8}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v5

    new-instance v7, Landroid/view/animation/OvershootInterpolator;

    const v8, 0x3f99999a    # 1.2f

    invoke-direct {v7, v8}, Landroid/view/animation/OvershootInterpolator;-><init>(F)V

    invoke-virtual {v5, v7}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v5

    invoke-virtual {v5}, Landroid/view/ViewPropertyAnimator;->start()V

    invoke-static {v6}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    invoke-virtual {v12, v5}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v4, v10}, Landroid/view/View;->setAlpha(F)V

    const/4 v5, 0x0

    goto :goto_6

    :cond_c
    invoke-virtual {v7}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v5

    invoke-virtual {v5}, Landroid/view/ViewPropertyAnimator;->cancel()V

    const/4 v5, 0x0

    invoke-virtual {v7, v5}, Landroid/view/View;->setBackgroundResource(I)V

    invoke-virtual {v7, v10}, Landroid/view/View;->setAlpha(F)V

    invoke-virtual {v7, v10}, Landroid/view/View;->setScaleX(F)V

    invoke-virtual {v7, v10}, Landroid/view/View;->setScaleY(F)V

    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v7

    invoke-virtual {v12, v7}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 v7, 0x3f400000    # 0.75f

    invoke-virtual {v4, v7}, Landroid/view/View;->setAlpha(F)V

    goto/16 :goto_6

    :cond_d
    return-void

    :cond_e
    invoke-static {v14}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1

    :cond_f
    const/4 v1, 0x0

    invoke-static {v14}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_10
    const/4 v1, 0x0

    invoke-static {v14}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_11
    const/4 v1, 0x0

    invoke-static {v14}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_12
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "This transaction is already being added to the back stack"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method
