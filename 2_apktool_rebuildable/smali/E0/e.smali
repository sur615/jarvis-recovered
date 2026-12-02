.class public LE0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ/r;


# instance fields
.field public b:I

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I[LM/h;)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput p1, p0, LE0/e;->b:I

    .line 9
    iput-object p2, p0, LE0/e;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Lh/f;->i(Landroid/content/Context;I)I

    move-result v0

    invoke-direct {p0, p1, v0}, LE0/e;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lh/b;

    new-instance v1, Landroid/view/ContextThemeWrapper;

    .line 5
    invoke-static {p1, p2}, Lh/f;->i(Landroid/content/Context;I)I

    move-result v2

    invoke-direct {v1, p1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    invoke-direct {v0, v1}, Lh/b;-><init>(Landroid/view/ContextThemeWrapper;)V

    iput-object v0, p0, LE0/e;->c:Ljava/lang/Object;

    .line 6
    iput p2, p0, LE0/e;->b:I

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;I)V
    .locals 0

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LE0/e;->c:Ljava/lang/Object;

    iput p2, p0, LE0/e;->b:I

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LE0/e;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()Lh/f;
    .locals 12

    new-instance v0, Lh/f;

    iget-object v1, p0, LE0/e;->c:Ljava/lang/Object;

    check-cast v1, Lh/b;

    iget-object v2, v1, Lh/b;->a:Landroid/view/ContextThemeWrapper;

    iget v3, p0, LE0/e;->b:I

    invoke-direct {v0, v2, v3}, Lh/f;-><init>(Landroid/view/ContextThemeWrapper;I)V

    iget-object v2, v1, Lh/b;->e:Landroid/view/View;

    iget-object v3, v0, Lh/f;->g:Lh/e;

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    iput-object v2, v3, Lh/e;->w:Landroid/view/View;

    goto :goto_0

    :cond_0
    iget-object v2, v1, Lh/b;->d:Ljava/lang/CharSequence;

    if-eqz v2, :cond_1

    iput-object v2, v3, Lh/e;->d:Ljava/lang/CharSequence;

    iget-object v5, v3, Lh/e;->u:Landroid/widget/TextView;

    if-eqz v5, :cond_1

    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v2, v1, Lh/b;->c:Landroid/graphics/drawable/Drawable;

    if-eqz v2, :cond_2

    iput-object v2, v3, Lh/e;->s:Landroid/graphics/drawable/Drawable;

    iget-object v5, v3, Lh/e;->t:Landroid/widget/ImageView;

    if-eqz v5, :cond_2

    invoke-virtual {v5, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v5, v3, Lh/e;->t:Landroid/widget/ImageView;

    invoke-virtual {v5, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_2
    :goto_0
    iget-object v2, v1, Lh/b;->f:Ljava/lang/String;

    if-eqz v2, :cond_3

    iput-object v2, v3, Lh/e;->e:Ljava/lang/String;

    iget-object v5, v3, Lh/e;->v:Landroid/widget/TextView;

    if-eqz v5, :cond_3

    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    iget-object v2, v1, Lh/b;->g:Ljava/lang/String;

    if-nez v2, :cond_4

    goto :goto_1

    :cond_4
    iget-object v5, v1, Lh/b;->h:Landroid/content/DialogInterface$OnClickListener;

    const/4 v6, -0x1

    invoke-virtual {v3, v6, v2, v5}, Lh/e;->c(ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    :goto_1
    iget-object v2, v1, Lh/b;->i:Ljava/lang/String;

    const/4 v5, 0x0

    if-nez v2, :cond_5

    goto :goto_2

    :cond_5
    const/4 v6, -0x2

    invoke-virtual {v3, v6, v2, v5}, Lh/e;->c(ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    :goto_2
    iget-object v2, v1, Lh/b;->j:Ljava/lang/String;

    if-nez v2, :cond_6

    goto :goto_3

    :cond_6
    iget-object v6, v1, Lh/b;->k:LQ1/x;

    const/4 v7, -0x3

    invoke-virtual {v3, v7, v2, v6}, Lh/e;->c(ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    :goto_3
    iget-object v2, v1, Lh/b;->n:[Ljava/lang/CharSequence;

    const/4 v6, 0x1

    if-nez v2, :cond_7

    iget-object v2, v1, Lh/b;->o:Ljava/lang/Object;

    if-eqz v2, :cond_c

    :cond_7
    iget v2, v3, Lh/e;->A:I

    iget-object v7, v1, Lh/b;->b:Landroid/view/LayoutInflater;

    invoke-virtual {v7, v2, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroidx/appcompat/app/AlertController$RecycleListView;

    iget-boolean v7, v1, Lh/b;->r:Z

    if-eqz v7, :cond_8

    iget v7, v3, Lh/e;->B:I

    goto :goto_4

    :cond_8
    iget v7, v3, Lh/e;->C:I

    :goto_4
    iget-object v8, v1, Lh/b;->o:Ljava/lang/Object;

    if-eqz v8, :cond_9

    goto :goto_5

    :cond_9
    new-instance v8, Lh/d;

    iget-object v9, v1, Lh/b;->n:[Ljava/lang/CharSequence;

    iget-object v10, v1, Lh/b;->a:Landroid/view/ContextThemeWrapper;

    const v11, 0x1020014

    invoke-direct {v8, v10, v7, v11, v9}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;II[Ljava/lang/Object;)V

    :goto_5
    iput-object v8, v3, Lh/e;->x:Landroid/widget/ListAdapter;

    iget v7, v1, Lh/b;->s:I

    iput v7, v3, Lh/e;->y:I

    iget-object v7, v1, Lh/b;->p:Landroid/content/DialogInterface$OnClickListener;

    if-eqz v7, :cond_a

    new-instance v7, Lh/a;

    invoke-direct {v7, v1, v3}, Lh/a;-><init>(Lh/b;Lh/e;)V

    invoke-virtual {v2, v7}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    :cond_a
    iget-boolean v7, v1, Lh/b;->r:Z

    if-eqz v7, :cond_b

    invoke-virtual {v2, v6}, Landroid/widget/AbsListView;->setChoiceMode(I)V

    :cond_b
    iput-object v2, v3, Lh/e;->f:Landroidx/appcompat/app/AlertController$RecycleListView;

    :cond_c
    iget-object v2, v1, Lh/b;->q:Landroid/view/View;

    if-eqz v2, :cond_d

    iput-object v2, v3, Lh/e;->g:Landroid/view/View;

    iput-boolean v4, v3, Lh/e;->h:Z

    :cond_d
    iget-boolean v2, v1, Lh/b;->l:Z

    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setCancelable(Z)V

    iget-boolean v2, v1, Lh/b;->l:Z

    if-eqz v2, :cond_e

    invoke-virtual {v0, v6}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    :cond_e
    invoke-virtual {v0, v5}, Landroid/app/Dialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    invoke-virtual {v0, v5}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    iget-object v1, v1, Lh/b;->m:Lm/n;

    if-eqz v1, :cond_f

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    :cond_f
    return-object v0
.end method

.method public b()Z
    .locals 2

    iget v0, p0, LE0/e;->b:I

    iget-object v1, p0, LE0/e;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public c(Landroid/view/View;)Z
    .locals 1

    iget-object p1, p0, LE0/e;->c:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget v0, p0, LE0/e;->b:I

    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->H(I)V

    const/4 p1, 0x1

    return p1
.end method

.method public d()V
    .locals 1

    invoke-virtual {p0}, LE0/e;->a()Lh/f;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method
