.class public LP/l0;
.super LP/n0;
.source "SourceFile"


# instance fields
.field public final c:Landroid/view/WindowInsets$Builder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LP/n0;-><init>()V

    .line 2
    invoke-static {}, LA1/l;->f()Landroid/view/WindowInsets$Builder;

    move-result-object v0

    iput-object v0, p0, LP/l0;->c:Landroid/view/WindowInsets$Builder;

    return-void
.end method

.method public constructor <init>(LP/v0;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LP/n0;-><init>(LP/v0;)V

    .line 4
    invoke-virtual {p1}, LP/v0;->f()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 5
    invoke-static {p1}, LA1/l;->g(Landroid/view/WindowInsets;)Landroid/view/WindowInsets$Builder;

    move-result-object p1

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, LA1/l;->f()Landroid/view/WindowInsets$Builder;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LP/l0;->c:Landroid/view/WindowInsets$Builder;

    return-void
.end method


# virtual methods
.method public b()LP/v0;
    .locals 3

    invoke-virtual {p0}, LP/n0;->a()V

    iget-object v0, p0, LP/l0;->c:Landroid/view/WindowInsets$Builder;

    invoke-static {v0}, LA1/l;->h(Landroid/view/WindowInsets$Builder;)Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, LP/v0;->g(Landroid/view/View;Landroid/view/WindowInsets;)LP/v0;

    move-result-object v0

    iget-object v1, p0, LP/n0;->b:[LG/c;

    iget-object v2, v0, LP/v0;->a:LP/t0;

    invoke-virtual {v2, v1}, LP/t0;->o([LG/c;)V

    return-object v0
.end method

.method public d(LG/c;)V
    .locals 1

    iget-object v0, p0, LP/l0;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LG/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, LA1/l;->C(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public e(LG/c;)V
    .locals 1

    iget-object v0, p0, LP/l0;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LG/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, LA1/l;->v(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public f(LG/c;)V
    .locals 1

    iget-object v0, p0, LP/l0;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LG/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, LA1/l;->z(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public g(LG/c;)V
    .locals 1

    iget-object v0, p0, LP/l0;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LG/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, LA1/l;->l(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public h(LG/c;)V
    .locals 1

    iget-object v0, p0, LP/l0;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LG/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, LA1/l;->D(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method
