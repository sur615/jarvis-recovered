.class public final LP/y0;
.super La/a;
.source "SourceFile"


# instance fields
.field public final g:Landroid/view/WindowInsetsController;

.field public h:Landroid/view/Window;


# direct methods
.method public constructor <init>(Landroid/view/WindowInsetsController;LU0/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP/y0;->g:Landroid/view/WindowInsetsController;

    return-void
.end method


# virtual methods
.method public final S(Z)V
    .locals 1

    iget-object v0, p0, LP/y0;->h:Landroid/view/Window;

    if-eqz p1, :cond_1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v0

    or-int/lit8 v0, v0, 0x10

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_0
    iget-object p1, p0, LP/y0;->g:Landroid/view/WindowInsetsController;

    invoke-static {p1}, LP/x0;->f(Landroid/view/WindowInsetsController;)V

    goto :goto_0

    :cond_1
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v0

    and-int/lit8 v0, v0, -0x11

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_2
    iget-object p1, p0, LP/y0;->g:Landroid/view/WindowInsetsController;

    invoke-static {p1}, LP/x0;->g(Landroid/view/WindowInsetsController;)V

    :goto_0
    return-void
.end method

.method public final T(Z)V
    .locals 1

    iget-object v0, p0, LP/y0;->h:Landroid/view/Window;

    if-eqz p1, :cond_1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v0

    or-int/lit16 v0, v0, 0x2000

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_0
    iget-object p1, p0, LP/y0;->g:Landroid/view/WindowInsetsController;

    invoke-static {p1}, LP/x0;->c(Landroid/view/WindowInsetsController;)V

    goto :goto_0

    :cond_1
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v0

    and-int/lit16 v0, v0, -0x2001

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_2
    iget-object p1, p0, LP/y0;->g:Landroid/view/WindowInsetsController;

    invoke-static {p1}, LP/x0;->e(Landroid/view/WindowInsetsController;)V

    :goto_0
    return-void
.end method

.method public final z()Z
    .locals 1

    iget-object v0, p0, LP/y0;->g:Landroid/view/WindowInsetsController;

    invoke-static {v0}, LP/x0;->h(Landroid/view/WindowInsetsController;)V

    iget-object v0, p0, LP/y0;->g:Landroid/view/WindowInsetsController;

    invoke-static {v0}, LP/x0;->a(Landroid/view/WindowInsetsController;)I

    move-result v0

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method
