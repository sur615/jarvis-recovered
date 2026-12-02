.class public final Lx2/e;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lw2/e;

.field public final synthetic e:LZ/g;


# direct methods
.method public constructor <init>(Lw2/e;LZ/g;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lx2/e;->d:Lw2/e;

    iput-object p2, p0, Lx2/e;->e:LZ/g;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance v0, Lx2/e;

    iget-object v1, p0, Lx2/e;->d:Lw2/e;

    iget-object v2, p0, Lx2/e;->e:LZ/g;

    invoke-direct {v0, v1, v2, p2}, Lx2/e;-><init>(Lw2/e;LZ/g;Lb2/d;)V

    iput-object p1, v0, Lx2/e;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Lx2/e;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Lx2/e;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Lx2/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, Lx2/e;->b:I

    sget-object v2, LX1/j;->a:LX1/j;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, Lx2/e;->c:Ljava/lang/Object;

    check-cast p1, Lt2/t;

    iget-object v1, p0, Lx2/e;->e:LZ/g;

    iget v4, v1, LZ/g;->c:I

    const/4 v5, -0x3

    if-ne v4, v5, :cond_2

    const/4 v4, -0x2

    :cond_2
    sget-object v5, Lt2/u;->d:Lt2/u;

    new-instance v6, Lx2/f;

    const/4 v7, 0x0

    invoke-direct {v6, v1, v7}, Lx2/f;-><init>(LZ/g;Lb2/d;)V

    const/4 v7, 0x4

    iget-object v8, v1, LZ/g;->e:Ljava/lang/Object;

    check-cast v8, Lv2/a;

    invoke-static {v4, v7, v8}, Lv2/j;->a(IILv2/a;)Lv2/e;

    move-result-object v4

    invoke-interface {p1}, Lt2/t;->g()Lb2/i;

    move-result-object p1

    iget-object v1, v1, LZ/g;->d:Ljava/lang/Object;

    check-cast v1, Lb2/i;

    invoke-static {p1, v1, v3}, Lt2/v;->i(Lb2/i;Lb2/i;Z)Lb2/i;

    move-result-object p1

    sget-object v1, Lt2/C;->a:LA2/e;

    if-eq p1, v1, :cond_3

    sget-object v7, Lb2/e;->b:Lb2/e;

    invoke-interface {p1, v7}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v7

    if-nez v7, :cond_3

    invoke-interface {p1, v1}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p1

    :cond_3
    new-instance v1, Lv2/t;

    invoke-direct {v1, p1, v4}, Lv2/t;-><init>(Lb2/i;Lv2/e;)V

    invoke-virtual {v1, v5, v1, v6}, Lt2/a;->T(Lt2/u;Lt2/a;Lk2/p;)V

    iput v3, p0, Lx2/e;->b:I

    iget-object p1, p0, Lx2/e;->d:Lw2/e;

    invoke-static {p1, v1, v3, p0}, Lw2/r;->d(Lw2/e;Lv2/i;ZLd2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_0

    :cond_4
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    return-object v2
.end method
