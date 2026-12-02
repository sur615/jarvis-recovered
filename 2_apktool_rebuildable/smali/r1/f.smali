.class public final Lr1/f;
.super Lp1/p;
.source "SourceFile"


# instance fields
.field public a:Lp1/p;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Lp1/d;

.field public final synthetic e:Lw1/a;

.field public final synthetic f:Lr1/g;


# direct methods
.method public constructor <init>(Lr1/g;ZZLp1/d;Lw1/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr1/f;->f:Lr1/g;

    iput-boolean p2, p0, Lr1/f;->b:Z

    iput-boolean p3, p0, Lr1/f;->c:Z

    iput-object p4, p0, Lr1/f;->d:Lp1/d;

    iput-object p5, p0, Lr1/f;->e:Lw1/a;

    return-void
.end method


# virtual methods
.method public final a(Lx1/a;)Ljava/lang/Object;
    .locals 6

    iget-boolean v0, p0, Lr1/f;->b:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lx1/a;->H()V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, Lr1/f;->a:Lp1/p;

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lr1/f;->e:Lw1/a;

    iget-object v1, p0, Lr1/f;->d:Lp1/d;

    iget-object v2, v1, Lp1/d;->e:Ljava/util/List;

    iget-object v3, p0, Lr1/f;->f:Lr1/g;

    invoke-interface {v2, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    iget-object v3, v1, Lp1/d;->d:Ls1/c;

    :cond_2
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v4, 0x0

    :cond_3
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp1/q;

    if-nez v4, :cond_4

    if-ne v5, v3, :cond_3

    const/4 v4, 0x1

    goto :goto_0

    :cond_4
    invoke-interface {v5, v1, v0}, Lp1/q;->a(Lp1/d;Lw1/a;)Lp1/p;

    move-result-object v5

    if-eqz v5, :cond_3

    iput-object v5, p0, Lr1/f;->a:Lp1/p;

    move-object v0, v5

    :goto_1
    invoke-virtual {v0, p1}, Lp1/p;->a(Lx1/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "GSON cannot serialize "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b(Lx1/b;Ljava/lang/Object;)V
    .locals 6

    iget-boolean v0, p0, Lr1/f;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lx1/b;->o()Lx1/b;

    return-void

    :cond_0
    iget-object v0, p0, Lr1/f;->a:Lp1/p;

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lr1/f;->e:Lw1/a;

    iget-object v1, p0, Lr1/f;->d:Lp1/d;

    iget-object v2, v1, Lp1/d;->e:Ljava/util/List;

    iget-object v3, p0, Lr1/f;->f:Lr1/g;

    invoke-interface {v2, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    iget-object v3, v1, Lp1/d;->d:Ls1/c;

    :cond_2
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v4, 0x0

    :cond_3
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp1/q;

    if-nez v4, :cond_4

    if-ne v5, v3, :cond_3

    const/4 v4, 0x1

    goto :goto_0

    :cond_4
    invoke-interface {v5, v1, v0}, Lp1/q;->a(Lp1/d;Lw1/a;)Lp1/p;

    move-result-object v5

    if-eqz v5, :cond_3

    iput-object v5, p0, Lr1/f;->a:Lp1/p;

    move-object v0, v5

    :goto_1
    invoke-virtual {v0, p1, p2}, Lp1/p;->b(Lx1/b;Ljava/lang/Object;)V

    return-void

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "GSON cannot serialize "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
