.class public final Lx2/p;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:[Lw2/d;

.field public final synthetic d:I

.field public final synthetic e:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic f:Lv2/e;


# direct methods
.method public constructor <init>([Lw2/d;ILjava/util/concurrent/atomic/AtomicInteger;Lv2/e;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lx2/p;->c:[Lw2/d;

    iput p2, p0, Lx2/p;->d:I

    iput-object p3, p0, Lx2/p;->e:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p4, p0, Lx2/p;->f:Lv2/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 6

    new-instance p1, Lx2/p;

    iget-object v3, p0, Lx2/p;->e:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v4, p0, Lx2/p;->f:Lv2/e;

    iget-object v1, p0, Lx2/p;->c:[Lw2/d;

    iget v2, p0, Lx2/p;->d:I

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lx2/p;-><init>([Lw2/d;ILjava/util/concurrent/atomic/AtomicInteger;Lv2/e;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Lx2/p;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Lx2/p;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Lx2/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, Lx2/p;->b:I

    iget-object v2, p0, Lx2/p;->e:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v3, p0, Lx2/p;->f:Lv2/e;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v6, :cond_0

    :try_start_0
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, p0, Lx2/p;->c:[Lw2/d;

    iget v1, p0, Lx2/p;->d:I

    aget-object p1, p1, v1

    new-instance v7, Lx2/o;

    invoke-direct {v7, v3, v1}, Lx2/o;-><init>(Lv2/e;I)V

    iput v6, p0, Lx2/p;->b:I

    invoke-interface {p1, v7, p0}, Lw2/d;->h(Lw2/e;Lb2/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result p1

    if-nez p1, :cond_3

    invoke-virtual {v3, v4, v5}, Lv2/e;->j(Ljava/lang/Throwable;Z)Z

    :cond_3
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :goto_1
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {v3, v4, v5}, Lv2/e;->j(Ljava/lang/Throwable;Z)Z

    :cond_4
    throw p1
.end method
