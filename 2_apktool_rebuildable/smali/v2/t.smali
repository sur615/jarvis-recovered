.class public final Lv2/t;
.super Lt2/a;
.source "SourceFile"

# interfaces
.implements Lv2/u;
.implements Lv2/i;


# instance fields
.field public final e:Lv2/e;


# direct methods
.method public constructor <init>(Lb2/i;Lv2/e;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Lt2/a;-><init>(Lb2/i;Z)V

    iput-object p2, p0, Lv2/t;->e:Lv2/e;

    return-void
.end method


# virtual methods
.method public final R(Ljava/lang/Throwable;Z)V
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, Lv2/t;->e:Lv2/e;

    invoke-virtual {v1, p1, v0}, Lv2/e;->j(Ljava/lang/Throwable;Z)Z

    move-result v0

    if-nez v0, :cond_0

    if-nez p2, :cond_0

    iget-object p2, p0, Lt2/a;->d:Lb2/i;

    invoke-static {p2, p1}, Lt2/v;->m(Lb2/i;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public final S(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, LX1/j;

    iget-object p1, p0, Lv2/t;->e:Lv2/e;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Lv2/e;->j(Ljava/lang/Throwable;Z)Z

    return-void
.end method

.method public final U(LB2/g;)V
    .locals 5

    iget-object v0, p0, Lv2/t;->e:Lv2/e;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_0
    sget-object v1, Lv2/e;->l:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_0

    :goto_0
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Lv2/g;->q:LZ/p;

    if-ne v2, v3, :cond_4

    sget-object v4, Lv2/g;->r:LZ/p;

    :cond_2
    invoke-virtual {v1, v0, v3, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Lv2/e;->o()Ljava/lang/Throwable;

    move-result-object v0

    invoke-virtual {p1, v0}, LB2/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    return-void

    :cond_3
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v3, :cond_2

    goto :goto_0

    :cond_4
    sget-object p1, Lv2/g;->r:LZ/p;

    if-ne v2, p1, :cond_5

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Another handler was already registered and successfully invoked"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Another handler is already registered: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final a(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    invoke-virtual {p0}, Lt2/g0;->B()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lt2/m;

    if-nez v1, :cond_2

    instance-of v1, v0, Lt2/e0;

    if-eqz v1, :cond_0

    check-cast v0, Lt2/e0;

    invoke-virtual {v0}, Lt2/e0;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    new-instance p1, Lt2/Y;

    invoke-virtual {p0}, Lt2/a;->r()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1, p0}, Lt2/Y;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lt2/g0;)V

    :cond_1
    invoke-virtual {p0, p1}, Lv2/t;->p(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final c(Lb2/d;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lv2/t;->e:Lv2/e;

    invoke-interface {v0, p1, p2}, Lv2/x;->c(Lb2/d;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final d(Lx2/q;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lv2/t;->e:Lv2/e;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, p1}, Lv2/e;->y(Lv2/e;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lc2/a;->b:Lc2/a;

    return-object p1
.end method

.method public final e()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lv2/t;->e:Lv2/e;

    invoke-virtual {v0}, Lv2/e;->e()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lv2/t;->e:Lv2/e;

    invoke-interface {v0, p1}, Lv2/x;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final iterator()Lv2/b;
    .locals 2

    iget-object v0, p0, Lv2/t;->e:Lv2/e;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lv2/b;

    invoke-direct {v1, v0}, Lv2/b;-><init>(Lv2/e;)V

    return-object v1
.end method

.method public final p(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    const/4 v0, 0x1

    iget-object v1, p0, Lv2/t;->e:Lv2/e;

    invoke-virtual {v1, p1, v0}, Lv2/e;->j(Ljava/lang/Throwable;Z)Z

    invoke-virtual {p0, p1}, Lt2/g0;->o(Ljava/lang/Object;)Z

    return-void
.end method
