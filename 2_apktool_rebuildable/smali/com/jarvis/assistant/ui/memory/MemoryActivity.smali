.class public final Lcom/jarvis/assistant/ui/memory/MemoryActivity;
.super Lh/i;
.source "SourceFile"


# static fields
.field public static final synthetic H:I


# instance fields
.field public B:LL1/d;

.field public final C:LX1/g;

.field public D:LR1/m;

.field public E:Ljava/util/List;

.field public F:Ljava/lang/String;

.field public G:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lh/i;-><init>()V

    new-instance v0, LG1/b;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->C:LX1/g;

    sget-object v0, LY1/r;->b:LY1/r;

    iput-object v0, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->E:Ljava/util/List;

    const-string v0, "All"

    iput-object v0, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->F:Ljava/lang/String;

    const-string v0, ""

    iput-object v0, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->G:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 19

    move-object/from16 v0, p0

    invoke-static/range {p0 .. p0}, LS2/a;->d(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p1}, Lh/i;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c001f

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v4, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    const v2, 0x7f090068

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v7, v3

    check-cast v7, Landroid/widget/Button;

    if-eqz v7, :cond_9

    const v2, 0x7f09006d

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v8, v3

    check-cast v8, Landroid/widget/ImageButton;

    if-eqz v8, :cond_9

    const v2, 0x7f0900bb

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v9, v3

    check-cast v9, Landroid/widget/TextView;

    if-eqz v9, :cond_9

    const v2, 0x7f0900bc

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v10, v3

    check-cast v10, Landroid/widget/TextView;

    if-eqz v10, :cond_9

    const v2, 0x7f0900bd

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v11, v3

    check-cast v11, Landroid/widget/TextView;

    if-eqz v11, :cond_9

    const v2, 0x7f0900be

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v12, v3

    check-cast v12, Landroid/widget/TextView;

    if-eqz v12, :cond_9

    const v2, 0x7f0900bf

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v13, v3

    check-cast v13, Landroid/widget/TextView;

    if-eqz v13, :cond_9

    const v2, 0x7f0900c0

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v14, v3

    check-cast v14, Landroid/widget/TextView;

    if-eqz v14, :cond_9

    const v2, 0x7f09010e

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v15, v3

    check-cast v15, Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz v15, :cond_9

    const v2, 0x7f09015b

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    if-eqz v3, :cond_9

    const v2, 0x7f090217

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v16, v3

    check-cast v16, Landroidx/recyclerview/widget/RecyclerView;

    if-eqz v16, :cond_9

    const v2, 0x7f090286

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Lcom/google/android/material/textfield/TextInputLayout;

    if-eqz v3, :cond_9

    const v2, 0x7f0902b2

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v17, v3

    check-cast v17, Landroid/widget/TextView;

    if-eqz v17, :cond_9

    const v2, 0x7f0902b5

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v18, v3

    check-cast v18, Landroid/widget/TextView;

    if-eqz v18, :cond_9

    new-instance v2, LL1/d;

    check-cast v1, Landroid/widget/LinearLayout;

    move-object v5, v2

    move-object v6, v1

    invoke-direct/range {v5 .. v18}, LL1/d;-><init>(Landroid/widget/LinearLayout;Landroid/widget/Button;Landroid/widget/ImageButton;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/google/android/material/textfield/TextInputEditText;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    iput-object v2, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    invoke-virtual {v0, v1}, Lh/i;->setContentView(Landroid/view/View;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    const-string v2, "binding"

    if-eqz v1, :cond_8

    iget-object v1, v1, LL1/d;->a:Landroid/widget/LinearLayout;

    const-string v3, "getRoot(...)"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, LS2/a;->c(Landroid/view/View;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    if-eqz v1, :cond_7

    new-instance v3, LR1/a;

    const/4 v5, 0x0

    invoke-direct {v3, v0, v5}, LR1/a;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;I)V

    iget-object v1, v1, LL1/d;->c:Landroid/widget/ImageButton;

    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    if-eqz v1, :cond_6

    new-instance v3, LR1/a;

    const/4 v5, 0x1

    invoke-direct {v3, v0, v5}, LR1/a;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;I)V

    iget-object v1, v1, LL1/d;->b:Landroid/widget/Button;

    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v1, LR1/m;

    new-instance v3, LR1/c;

    const/4 v5, 0x0

    invoke-direct {v3, v0, v5}, LR1/c;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;I)V

    new-instance v5, LR1/c;

    const/4 v6, 0x1

    invoke-direct {v5, v0, v6}, LR1/c;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;I)V

    invoke-direct {v1, v3, v5}, LR1/m;-><init>(LR1/c;LR1/c;)V

    iput-object v1, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->D:LR1/m;

    iget-object v1, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    if-eqz v1, :cond_5

    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    const/4 v5, 0x1

    invoke-direct {v3, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    iget-object v1, v1, LL1/d;->k:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Ll0/V;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    if-eqz v1, :cond_4

    iget-object v3, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->D:LR1/m;

    if-eqz v3, :cond_3

    iget-object v1, v1, LL1/d;->k:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Ll0/M;)V

    new-instance v5, LX1/d;

    iget-object v1, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    if-eqz v1, :cond_2

    iget-object v3, v1, LL1/d;->d:Landroid/widget/TextView;

    const-string v6, "All"

    invoke-direct {v5, v3, v6}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, LX1/d;

    iget-object v3, v1, LL1/d;->g:Landroid/widget/TextView;

    const-string v7, "Personal"

    invoke-direct {v6, v3, v7}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, LX1/d;

    iget-object v3, v1, LL1/d;->h:Landroid/widget/TextView;

    const-string v8, "Preferences"

    invoke-direct {v7, v3, v8}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, LX1/d;

    iget-object v3, v1, LL1/d;->e:Landroid/widget/TextView;

    const-string v9, "Contacts"

    invoke-direct {v8, v3, v9}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v9, LX1/d;

    iget-object v3, v1, LL1/d;->i:Landroid/widget/TextView;

    const-string v10, "Routines"

    invoke-direct {v9, v3, v10}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v10, LX1/d;

    iget-object v1, v1, LL1/d;->f:Landroid/widget/TextView;

    const-string v3, "Notes"

    invoke-direct {v10, v1, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array/range {v5 .. v10}, [LX1/d;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LX1/d;

    iget-object v6, v5, LX1/d;->b:Ljava/lang/Object;

    const-string v7, "component1(...)"

    invoke-static {v7, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v6, Landroid/widget/TextView;

    iget-object v5, v5, LX1/d;->c:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    new-instance v7, LR1/b;

    invoke-direct {v7, v0, v5, v1, v6}, LR1/b;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Ljava/lang/String;Ljava/util/List;Landroid/widget/TextView;)V

    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    if-eqz v1, :cond_1

    new-instance v2, LR1/h;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, LR1/h;-><init>(Lh/i;I)V

    iget-object v1, v1, LL1/d;->j:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v1

    new-instance v2, LR1/g;

    invoke-direct {v2, v0, v4}, LR1/g;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Lb2/d;)V

    const/4 v3, 0x3

    invoke-static {v1, v4, v4, v2, v3}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    return-void

    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_3
    const-string v1, "adapter"

    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_9
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public final v()V
    .locals 9

    iget-object v0, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->E:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LI1/j;

    iget-object v5, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->F:Ljava/lang/String;

    const-string v6, "All"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    const/4 v6, 0x1

    if-nez v5, :cond_2

    iget-object v5, v4, LI1/j;->b:Ljava/lang/String;

    iget-object v7, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->F:Ljava/lang/String;

    invoke-static {v5, v7}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_1

    :cond_1
    move v5, v3

    goto :goto_2

    :cond_2
    :goto_1
    move v5, v6

    :goto_2
    iget-object v7, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->G:Ljava/lang/String;

    invoke-static {v7}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_4

    :cond_3
    :goto_3
    move v3, v6

    goto :goto_4

    :cond_4
    iget-object v7, v4, LI1/j;->e:Ljava/lang/String;

    iget-object v8, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->G:Ljava/lang/String;

    invoke-static {v7, v8, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-nez v7, :cond_3

    iget-object v7, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->G:Ljava/lang/String;

    iget-object v8, v4, LI1/j;->c:Ljava/lang/String;

    invoke-static {v8, v7, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-nez v7, :cond_3

    iget-object v7, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->G:Ljava/lang/String;

    iget-object v4, v4, LI1/j;->b:Ljava/lang/String;

    invoke-static {v4, v7, v6}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_3

    :cond_5
    :goto_4
    if-eqz v5, :cond_0

    if-eqz v3, :cond_0

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_6
    iget-object v0, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    const/4 v2, 0x0

    const-string v4, "binding"

    if-eqz v0, :cond_b

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v5

    const-string v6, "SAVED MEMORIES ("

    const-string v7, ")"

    invoke-static {v5, v6, v7}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-object v0, v0, LL1/d;->l:Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->D:LR1/m;

    if-eqz v0, :cond_a

    iget-object v0, v0, Ll0/H;->d:Ll0/f;

    invoke-virtual {v0, v1, v2}, Ll0/f;->b(Ljava/util/List;LF/n;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object v0, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    if-eqz v0, :cond_7

    iget-object v0, v0, LL1/d;->m:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_5

    :cond_7
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_8
    iget-object v0, p0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->B:LL1/d;

    if-eqz v0, :cond_9

    iget-object v0, v0, LL1/d;->m:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :goto_5
    return-void

    :cond_9
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_a
    const-string v0, "adapter"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_b
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2
.end method
