.class public final Lx2/l;
.super LZ/g;
.source "SourceFile"


# instance fields
.field public final f:Lw2/d;

.field public final g:Lw2/g;


# direct methods
.method public constructor <init>(Lw2/g;Lw2/d;Lb2/i;ILv2/a;)V
    .locals 0

    invoke-direct {p0, p3, p4, p5}, LZ/g;-><init>(Lb2/i;ILv2/a;)V

    iput-object p2, p0, Lx2/l;->f:Lw2/d;

    iput-object p1, p0, Lx2/l;->g:Lw2/g;

    return-void
.end method


# virtual methods
.method public final a(Lv2/u;Lb2/d;)Ljava/lang/Object;
    .locals 1

    new-instance v0, Lx2/A;

    invoke-direct {v0, p1}, Lx2/A;-><init>(Lv2/u;)V

    check-cast p2, Ld2/c;

    invoke-virtual {p0, v0, p2}, Lx2/l;->s(Lw2/e;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    :goto_0
    return-object p1
.end method

.method public final h(Lw2/e;Lb2/d;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LX1/j;->a:LX1/j;

    iget v1, p0, LZ/g;->c:I

    const/4 v2, -0x3

    if-ne v1, v2, :cond_4

    invoke-interface {p2}, Lb2/d;->getContext()Lb2/i;

    move-result-object v1

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v3, Lt2/o;->d:Lt2/o;

    iget-object v4, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v4, Lb2/i;

    invoke-interface {v4, v2, v3}, Lb2/i;->fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-interface {v1, v4}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    invoke-static {v1, v4, v2}, Lt2/v;->i(Lb2/i;Lb2/i;Z)Lb2/i;

    move-result-object v2

    :goto_0
    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    check-cast p2, Ld2/c;

    invoke-virtual {p0, p1, p2}, Lx2/l;->s(Lw2/e;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_5

    :goto_1
    move-object v0, p1

    goto :goto_4

    :cond_1
    sget-object v3, Lb2/e;->b:Lb2/e;

    invoke-interface {v2, v3}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v4

    invoke-interface {v1, v3}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v1

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p2}, Lb2/d;->getContext()Lb2/i;

    move-result-object v1

    instance-of v3, p1, Lx2/A;

    if-eqz v3, :cond_2

    const/4 v3, 0x1

    goto :goto_2

    :cond_2
    instance-of v3, p1, Lx2/u;

    :goto_2
    if-eqz v3, :cond_3

    goto :goto_3

    :cond_3
    new-instance v3, Lx2/D;

    invoke-direct {v3, p1, v1}, Lx2/D;-><init>(Lw2/e;Lb2/i;)V

    move-object p1, v3

    :goto_3
    new-instance v1, Lx2/g;

    const/4 v3, 0x0

    invoke-direct {v1, p0, v3}, Lx2/g;-><init>(Lx2/l;Lb2/d;)V

    invoke-static {v2}, Ly2/a;->l(Lb2/i;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2, p1, v3, v1, p2}, Lx2/c;->b(Lb2/i;Ljava/lang/Object;Ljava/lang/Object;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_5

    goto :goto_1

    :cond_4
    invoke-super {p0, p1, p2}, LZ/g;->h(Lw2/e;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_5

    goto :goto_1

    :cond_5
    :goto_4
    return-object v0
.end method

.method public final s(Lw2/e;Ld2/c;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lx2/k;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lx2/k;-><init>(Lx2/l;Lw2/e;Lb2/d;)V

    invoke-static {v0, p2}, Lt2/v;->f(Lk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lx2/l;->f:Lw2/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-super {p0}, LZ/g;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
