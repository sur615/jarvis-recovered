.class public final Lx2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final synthetic b:Lkotlin/jvm/internal/t;

.field public final synthetic c:Lt2/t;

.field public final synthetic d:Lx2/l;

.field public final synthetic e:Lw2/e;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/t;Lt2/t;Lx2/l;Lw2/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx2/j;->b:Lkotlin/jvm/internal/t;

    iput-object p2, p0, Lx2/j;->c:Lt2/t;

    iput-object p3, p0, Lx2/j;->d:Lx2/l;

    iput-object p4, p0, Lx2/j;->e:Lw2/e;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p2, Lx2/i;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lx2/i;

    iget v1, v0, Lx2/i;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lx2/i;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Lx2/i;

    invoke-direct {v0, p0, p2}, Lx2/i;-><init>(Lx2/j;Lb2/d;)V

    :goto_0
    iget-object p2, v0, Lx2/i;->d:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lx2/i;->f:I

    sget-object v3, LX1/j;->a:LX1/j;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Lx2/i;->c:Ljava/lang/Object;

    iget-object v0, v0, Lx2/i;->b:Lx2/j;

    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p2, p0, Lx2/j;->b:Lkotlin/jvm/internal/t;

    iget-object p2, p2, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast p2, Lt2/X;

    if-eqz p2, :cond_7

    new-instance v2, Lx2/m;

    const-string v5, "Child of the scoped flow was cancelled"

    invoke-direct {v2, v5}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-interface {p2, v2}, Lt2/X;->a(Ljava/util/concurrent/CancellationException;)V

    iput-object p0, v0, Lx2/i;->b:Lx2/j;

    iput-object p1, v0, Lx2/i;->c:Ljava/lang/Object;

    iput v4, v0, Lx2/i;->f:I

    check-cast p2, Lt2/g0;

    :cond_3
    invoke-virtual {p2}, Lt2/g0;->B()Ljava/lang/Object;

    move-result-object v2

    instance-of v5, v2, Lt2/S;

    if-nez v5, :cond_5

    invoke-interface {v0}, Lb2/d;->getContext()Lb2/i;

    move-result-object p2

    invoke-static {p2}, Lt2/v;->h(Lb2/i;)V

    :cond_4
    move-object p2, v3

    goto :goto_2

    :cond_5
    invoke-virtual {p2, v2}, Lt2/g0;->O(Ljava/lang/Object;)I

    move-result v2

    if-ltz v2, :cond_3

    new-instance v2, Lt2/g;

    invoke-static {v0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v0

    invoke-direct {v2, v4, v0}, Lt2/g;-><init>(ILb2/d;)V

    invoke-virtual {v2}, Lt2/g;->r()V

    new-instance v0, Lt2/F;

    const/4 v5, 0x2

    invoke-direct {v0, v5, v2}, Lt2/F;-><init>(ILjava/lang/Object;)V

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static {p2, v6, v0, v5}, Lt2/v;->n(Lt2/X;ZLt2/c0;I)Lt2/E;

    move-result-object p2

    new-instance v0, Lt2/e;

    const/4 v5, 0x2

    invoke-direct {v0, v5, p2}, Lt2/e;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v2, v0}, Lt2/g;->u(Lt2/k0;)V

    invoke-virtual {v2}, Lt2/g;->q()Ljava/lang/Object;

    move-result-object p2

    sget-object v0, Lc2/a;->b:Lc2/a;

    if-ne p2, v0, :cond_6

    goto :goto_1

    :cond_6
    move-object p2, v3

    :goto_1
    if-ne p2, v0, :cond_4

    :goto_2
    if-ne p2, v1, :cond_7

    return-object v1

    :cond_7
    move-object v0, p0

    :goto_3
    iget-object p2, v0, Lx2/j;->b:Lkotlin/jvm/internal/t;

    sget-object v1, Lt2/u;->e:Lt2/u;

    new-instance v2, Lx2/h;

    iget-object v5, v0, Lx2/j;->e:Lw2/e;

    iget-object v6, v0, Lx2/j;->d:Lx2/l;

    const/4 v7, 0x0

    invoke-direct {v2, v6, v5, p1, v7}, Lx2/h;-><init>(Lx2/l;Lw2/e;Ljava/lang/Object;Lb2/d;)V

    iget-object p1, v0, Lx2/j;->c:Lt2/t;

    invoke-static {p1, v7, v1, v2, v4}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object p1

    iput-object p1, p2, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v3
.end method
