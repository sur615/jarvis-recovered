.class public final Lh/M;
.super Ll/a;
.source "SourceFile"

# interfaces
.implements Lm/k;


# instance fields
.field public final d:Landroid/content/Context;

.field public final e:Lm/m;

.field public f:LE2/c;

.field public g:Ljava/lang/ref/WeakReference;

.field public final synthetic h:Lh/N;


# direct methods
.method public constructor <init>(Lh/N;Landroid/content/Context;LE2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh/M;->h:Lh/N;

    iput-object p2, p0, Lh/M;->d:Landroid/content/Context;

    iput-object p3, p0, Lh/M;->f:LE2/c;

    new-instance p1, Lm/m;

    invoke-direct {p1, p2}, Lm/m;-><init>(Landroid/content/Context;)V

    const/4 p2, 0x1

    iput p2, p1, Lm/m;->l:I

    iput-object p1, p0, Lh/M;->e:Lm/m;

    iput-object p0, p1, Lm/m;->e:Lm/k;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v1, v0, Lh/N;->o:Lh/M;

    if-eq v1, p0, :cond_0

    return-void

    :cond_0
    iget-boolean v1, v0, Lh/N;->v:Z

    if-eqz v1, :cond_1

    iput-object p0, v0, Lh/N;->p:Lh/M;

    iget-object v1, p0, Lh/M;->f:LE2/c;

    iput-object v1, v0, Lh/N;->q:LE2/c;

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lh/M;->f:LE2/c;

    invoke-virtual {v1, p0}, LE2/c;->E(Ll/a;)V

    :goto_0
    const/4 v1, 0x0

    iput-object v1, p0, Lh/M;->f:LE2/c;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lh/N;->e0(Z)V

    iget-object v2, v0, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    iget-object v3, v2, Landroidx/appcompat/widget/ActionBarContextView;->l:Landroid/view/View;

    if-nez v3, :cond_2

    invoke-virtual {v2}, Landroidx/appcompat/widget/ActionBarContextView;->e()V

    :cond_2
    iget-object v2, v0, Lh/N;->i:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    iget-boolean v3, v0, Lh/N;->A:Z

    invoke-virtual {v2, v3}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHideOnContentScrollEnabled(Z)V

    iput-object v1, v0, Lh/N;->o:Lh/M;

    return-void
.end method

.method public final b()Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lh/M;->g:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final c(Lm/m;Landroid/view/MenuItem;)Z
    .locals 0

    iget-object p1, p0, Lh/M;->f:LE2/c;

    if-eqz p1, :cond_0

    iget-object p1, p1, LE2/c;->c:Ljava/lang/Object;

    check-cast p1, LB/j;

    invoke-virtual {p1, p0, p2}, LB/j;->y(Ll/a;Landroid/view/MenuItem;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final d()Lm/m;
    .locals 1

    iget-object v0, p0, Lh/M;->e:Lm/m;

    return-object v0
.end method

.method public final e()Landroid/view/MenuInflater;
    .locals 2

    new-instance v0, Ll/h;

    iget-object v1, p0, Lh/M;->d:Landroid/content/Context;

    invoke-direct {v0, v1}, Ll/h;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method public final f()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->getSubtitle()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0}, Landroidx/appcompat/widget/ActionBarContextView;->getTitle()Ljava/lang/CharSequence;

    move-result-object v0

    return-object v0
.end method

.method public final h()V
    .locals 2

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->o:Lh/M;

    if-eq v0, p0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lh/M;->e:Lm/m;

    invoke-virtual {v0}, Lm/m;->w()V

    :try_start_0
    iget-object v1, p0, Lh/M;->f:LE2/c;

    invoke-virtual {v1, p0, v0}, LE2/c;->F(Ll/a;Lm/m;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lm/m;->v()V

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Lm/m;->v()V

    throw v1
.end method

.method public final i()Z
    .locals 1

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    iget-boolean v0, v0, Landroidx/appcompat/widget/ActionBarContextView;->t:Z

    return v0
.end method

.method public final j(Landroid/view/View;)V
    .locals 1

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setCustomView(Landroid/view/View;)V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lh/M;->g:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public final k(Lm/m;)V
    .locals 0

    iget-object p1, p0, Lh/M;->f:LE2/c;

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lh/M;->h()V

    iget-object p1, p0, Lh/M;->h:Lh/N;

    iget-object p1, p1, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    iget-object p1, p1, Landroidx/appcompat/widget/ActionBarContextView;->e:Ln/k;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ln/k;->l()Z

    :cond_1
    return-void
.end method

.method public final l(I)V
    .locals 1

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->g:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lh/M;->m(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final m(Ljava/lang/CharSequence;)V
    .locals 1

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setSubtitle(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final n(I)V
    .locals 1

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->g:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lh/M;->o(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final o(Ljava/lang/CharSequence;)V
    .locals 1

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setTitle(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final p(Z)V
    .locals 1

    iput-boolean p1, p0, Ll/a;->c:Z

    iget-object v0, p0, Lh/M;->h:Lh/N;

    iget-object v0, v0, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v0, p1}, Landroidx/appcompat/widget/ActionBarContextView;->setTitleOptional(Z)V

    return-void
.end method
