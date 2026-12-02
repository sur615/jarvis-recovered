.class public final Landroidx/lifecycle/B;
.super Landroidx/lifecycle/C;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/t;


# instance fields
.field public final f:Landroidx/lifecycle/v;

.field public final synthetic g:Landroidx/lifecycle/D;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/D;Landroidx/lifecycle/v;Landroidx/lifecycle/F;)V
    .locals 0

    iput-object p1, p0, Landroidx/lifecycle/B;->g:Landroidx/lifecycle/D;

    invoke-direct {p0, p1, p3}, Landroidx/lifecycle/C;-><init>(Landroidx/lifecycle/D;Landroidx/lifecycle/F;)V

    iput-object p2, p0, Landroidx/lifecycle/B;->f:Landroidx/lifecycle/v;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/v;Landroidx/lifecycle/n;)V
    .locals 2

    iget-object p1, p0, Landroidx/lifecycle/B;->f:Landroidx/lifecycle/v;

    invoke-interface {p1}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object p2

    iget-object p2, p2, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v0, Landroidx/lifecycle/o;->b:Landroidx/lifecycle/o;

    if-ne p2, v0, :cond_0

    iget-object p1, p0, Landroidx/lifecycle/B;->g:Landroidx/lifecycle/D;

    iget-object p2, p0, Landroidx/lifecycle/C;->b:Landroidx/lifecycle/F;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/D;->removeObserver(Landroidx/lifecycle/F;)V

    return-void

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eq v0, p2, :cond_1

    invoke-virtual {p0}, Landroidx/lifecycle/B;->e()Z

    move-result v0

    invoke-virtual {p0, v0}, Landroidx/lifecycle/C;->b(Z)V

    invoke-interface {p1}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object v0

    iget-object v0, v0, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    move-object v1, v0

    move-object v0, p2

    move-object p2, v1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final c()V
    .locals 1

    iget-object v0, p0, Landroidx/lifecycle/B;->f:Landroidx/lifecycle/v;

    invoke-interface {v0}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/lifecycle/x;->f(Landroidx/lifecycle/u;)V

    return-void
.end method

.method public final d(Landroidx/lifecycle/v;)Z
    .locals 1

    iget-object v0, p0, Landroidx/lifecycle/B;->f:Landroidx/lifecycle/v;

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final e()Z
    .locals 2

    iget-object v0, p0, Landroidx/lifecycle/B;->f:Landroidx/lifecycle/v;

    invoke-interface {v0}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object v0

    iget-object v0, v0, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v1, Landroidx/lifecycle/o;->e:Landroidx/lifecycle/o;

    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v0

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method
