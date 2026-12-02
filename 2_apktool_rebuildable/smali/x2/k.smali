.class public final Lx2/k;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lx2/l;

.field public final synthetic e:Lw2/e;


# direct methods
.method public constructor <init>(Lx2/l;Lw2/e;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lx2/k;->d:Lx2/l;

    iput-object p2, p0, Lx2/k;->e:Lw2/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance v0, Lx2/k;

    iget-object v1, p0, Lx2/k;->d:Lx2/l;

    iget-object v2, p0, Lx2/k;->e:Lw2/e;

    invoke-direct {v0, v1, v2, p2}, Lx2/k;-><init>(Lx2/l;Lw2/e;Lb2/d;)V

    iput-object p1, v0, Lx2/k;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Lx2/k;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Lx2/k;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Lx2/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, Lx2/k;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, Lx2/k;->c:Ljava/lang/Object;

    check-cast p1, Lt2/t;

    new-instance v1, Lkotlin/jvm/internal/t;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object v3, p0, Lx2/k;->d:Lx2/l;

    iget-object v4, v3, Lx2/l;->f:Lw2/d;

    new-instance v5, Lx2/j;

    iget-object v6, p0, Lx2/k;->e:Lw2/e;

    invoke-direct {v5, v1, p1, v3, v6}, Lx2/j;-><init>(Lkotlin/jvm/internal/t;Lt2/t;Lx2/l;Lw2/e;)V

    iput v2, p0, Lx2/k;->b:I

    invoke-interface {v4, v5, p0}, Lw2/d;->h(Lw2/e;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
