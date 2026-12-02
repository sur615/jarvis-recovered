.class public LP/r0;
.super LP/q0;
.source "SourceFile"


# instance fields
.field public n:LG/c;

.field public o:LG/c;

.field public p:LG/c;


# direct methods
.method public constructor <init>(LP/v0;Landroid/view/WindowInsets;)V
    .locals 0

    invoke-direct {p0, p1, p2}, LP/q0;-><init>(LP/v0;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    iput-object p1, p0, LP/r0;->n:LG/c;

    iput-object p1, p0, LP/r0;->o:LG/c;

    iput-object p1, p0, LP/r0;->p:LG/c;

    return-void
.end method


# virtual methods
.method public g()LG/c;
    .locals 1

    iget-object v0, p0, LP/r0;->o:LG/c;

    if-nez v0, :cond_0

    iget-object v0, p0, LP/o0;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, LA1/l;->t(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LG/c;->c(Landroid/graphics/Insets;)LG/c;

    move-result-object v0

    iput-object v0, p0, LP/r0;->o:LG/c;

    :cond_0
    iget-object v0, p0, LP/r0;->o:LG/c;

    return-object v0
.end method

.method public i()LG/c;
    .locals 1

    iget-object v0, p0, LP/r0;->n:LG/c;

    if-nez v0, :cond_0

    iget-object v0, p0, LP/o0;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, LA1/l;->x(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LG/c;->c(Landroid/graphics/Insets;)LG/c;

    move-result-object v0

    iput-object v0, p0, LP/r0;->n:LG/c;

    :cond_0
    iget-object v0, p0, LP/r0;->n:LG/c;

    return-object v0
.end method

.method public k()LG/c;
    .locals 1

    iget-object v0, p0, LP/r0;->p:LG/c;

    if-nez v0, :cond_0

    iget-object v0, p0, LP/o0;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, LA1/l;->d(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LG/c;->c(Landroid/graphics/Insets;)LG/c;

    move-result-object v0

    iput-object v0, p0, LP/r0;->p:LG/c;

    :cond_0
    iget-object v0, p0, LP/r0;->p:LG/c;

    return-object v0
.end method

.method public l(IIII)LP/v0;
    .locals 1

    iget-object v0, p0, LP/o0;->c:Landroid/view/WindowInsets;

    invoke-static {v0, p1, p2, p3, p4}, LA1/l;->i(Landroid/view/WindowInsets;IIII)Landroid/view/WindowInsets;

    move-result-object p1

    const/4 p2, 0x0

    invoke-static {p2, p1}, LP/v0;->g(Landroid/view/View;Landroid/view/WindowInsets;)LP/v0;

    move-result-object p1

    return-object p1
.end method

.method public q(LG/c;)V
    .locals 0

    return-void
.end method
