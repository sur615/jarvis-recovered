.class public Lh/D;
.super Lb/p;
.source "SourceFile"

# interfaces
.implements Lh/j;


# instance fields
.field public e:Lh/B;

.field public final f:Lh/C;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 4

    const/4 v0, 0x1

    const v1, 0x7f04017a

    if-nez p2, :cond_0

    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v3

    invoke-virtual {v3, v1, v2, v0}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v2, v2, Landroid/util/TypedValue;->resourceId:I

    goto :goto_0

    :cond_0
    move v2, p2

    :goto_0
    invoke-direct {p0, p1, v2}, Lb/p;-><init>(Landroid/content/Context;I)V

    new-instance v2, Lh/C;

    invoke-direct {v2, p0}, Lh/C;-><init>(Lh/D;)V

    iput-object v2, p0, Lh/D;->f:Lh/C;

    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v2

    if-nez p2, :cond_1

    new-instance p2, Landroid/util/TypedValue;

    invoke-direct {p2}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    invoke-virtual {p1, v1, p2, v0}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget p2, p2, Landroid/util/TypedValue;->resourceId:I

    :cond_1
    move-object p1, v2

    check-cast p1, Lh/B;

    iput p2, p1, Lh/B;->U:I

    invoke-virtual {v2}, Lh/p;->d()V

    return-void
.end method


# virtual methods
.method public final addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 3

    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    check-cast v0, Lh/B;

    invoke-virtual {v0}, Lh/B;->v()V

    iget-object v1, v0, Lh/B;->B:Landroid/view/ViewGroup;

    const v2, 0x1020002

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    invoke-virtual {v1, p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, v0, Lh/B;->n:Lh/w;

    iget-object p2, v0, Lh/B;->m:Landroid/view/Window;

    invoke-virtual {p2}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    move-result-object p2

    invoke-virtual {p1, p2}, Lh/w;->a(Landroid/view/Window$Callback;)V

    return-void
.end method

.method public final dismiss()V
    .locals 1

    invoke-super {p0}, Landroid/app/Dialog;->dismiss()V

    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    invoke-virtual {v0}, Lh/p;->e()V

    return-void
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lh/D;->f:Lh/C;

    invoke-static {v1, v0, p0, p1}, La/a;->s(LP/j;Landroid/view/View;Landroid/view/Window$Callback;Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public final f()Lh/p;
    .locals 3

    iget-object v0, p0, Lh/D;->e:Lh/B;

    if-nez v0, :cond_0

    sget-object v0, Lh/p;->b:Lh/n;

    new-instance v0, Lh/B;

    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-direct {v0, v1, v2, p0, p0}, Lh/B;-><init>(Landroid/content/Context;Landroid/view/Window;Lh/j;Ljava/lang/Object;)V

    iput-object v0, p0, Lh/D;->e:Lh/B;

    :cond_0
    iget-object v0, p0, Lh/D;->e:Lh/B;

    return-object v0
.end method

.method public final findViewById(I)Landroid/view/View;
    .locals 1

    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    check-cast v0, Lh/B;

    invoke-virtual {v0}, Lh/B;->v()V

    iget-object v0, v0, Lh/B;->m:Landroid/view/Window;

    invoke-virtual {v0, p1}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final g()V
    .locals 1

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p0}, Landroidx/lifecycle/Y;->i(Landroid/view/View;Landroidx/lifecycle/v;)V

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p0}, LS2/a;->O(Landroid/view/View;Lm0/f;)V

    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0, p0}, LK2/d;->l0(Landroid/view/View;Lb/A;)V

    return-void
.end method

.method public final h(Landroid/view/KeyEvent;)Z
    .locals 0

    invoke-super {p0, p1}, Landroid/app/Dialog;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public final invalidateOptionsMenu()V
    .locals 2

    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    check-cast v0, Lh/B;

    iget-object v1, v0, Lh/B;->p:Lh/N;

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lh/B;->z()V

    iget-object v1, v0, Lh/B;->p:Lh/N;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lh/B;->A(I)V

    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    invoke-virtual {v0}, Lh/p;->a()V

    invoke-super {p0, p1}, Lb/p;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object p1

    invoke-virtual {p1}, Lh/p;->d()V

    return-void
.end method

.method public final onStop()V
    .locals 2

    invoke-super {p0}, Lb/p;->onStop()V

    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    check-cast v0, Lh/B;

    invoke-virtual {v0}, Lh/B;->z()V

    iget-object v0, v0, Lh/B;->p:Lh/N;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lh/N;->z:Z

    iget-object v0, v0, Lh/N;->y:Ll/j;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ll/j;->a()V

    :cond_0
    return-void
.end method

.method public setContentView(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh/D;->g()V

    .line 2
    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    invoke-virtual {v0, p1}, Lh/p;->h(I)V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Lh/D;->g()V

    .line 4
    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    invoke-virtual {v0, p1}, Lh/p;->i(Landroid/view/View;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    .line 5
    invoke-virtual {p0}, Lh/D;->g()V

    .line 6
    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lh/p;->j(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public final setTitle(I)V
    .locals 2

    .line 3
    invoke-super {p0, p1}, Landroid/app/Dialog;->setTitle(I)V

    .line 4
    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lh/p;->l(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 2
    invoke-virtual {p0}, Lh/D;->f()Lh/p;

    move-result-object v0

    invoke-virtual {v0, p1}, Lh/p;->l(Ljava/lang/CharSequence;)V

    return-void
.end method
