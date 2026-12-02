.class public final Lt2/t0;
.super Ly2/t;
.source "SourceFile"


# instance fields
.field public final f:Ljava/lang/ThreadLocal;

.field private volatile threadLocalIsSet:Z


# direct methods
.method public constructor <init>(Lb2/d;Lb2/i;)V
    .locals 2

    sget-object v0, Lt2/u0;->b:Lt2/u0;

    invoke-interface {p2, v0}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-interface {p2, v0}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, p2

    :goto_0
    invoke-direct {p0, p1, v0}, Ly2/t;-><init>(Lb2/d;Lb2/i;)V

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Lt2/t0;->f:Ljava/lang/ThreadLocal;

    invoke-interface {p1}, Lb2/d;->getContext()Lb2/i;

    move-result-object p1

    sget-object v0, Lb2/e;->b:Lb2/e;

    invoke-interface {p1, v0}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object p1

    instance-of p1, p1, Lt2/r;

    if-nez p1, :cond_1

    const/4 p1, 0x0

    invoke-static {p2, p1}, Ly2/a;->m(Lb2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, p1}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    invoke-virtual {p0, p2, p1}, Lt2/t0;->V(Lb2/i;Ljava/lang/Object;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public final U()Z
    .locals 3

    iget-boolean v0, p0, Lt2/t0;->threadLocalIsSet:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lt2/t0;->f:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v2, p0, Lt2/t0;->f:Ljava/lang/ThreadLocal;

    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->remove()V

    xor-int/2addr v0, v1

    return v0
.end method

.method public final V(Lb2/i;Ljava/lang/Object;)V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lt2/t0;->threadLocalIsSet:Z

    iget-object v0, p0, Lt2/t0;->f:Ljava/lang/ThreadLocal;

    new-instance v1, LX1/d;

    invoke-direct {v1, p1, p2}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-void
.end method

.method public final n(Ljava/lang/Object;)V
    .locals 5

    iget-boolean v0, p0, Lt2/t0;->threadLocalIsSet:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lt2/t0;->f:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LX1/d;

    if-eqz v0, :cond_0

    iget-object v1, v0, LX1/d;->b:Ljava/lang/Object;

    check-cast v1, Lb2/i;

    iget-object v0, v0, LX1/d;->c:Ljava/lang/Object;

    invoke-static {v1, v0}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    :cond_0
    iget-object v0, p0, Lt2/t0;->f:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->remove()V

    :cond_1
    invoke-static {p1}, Lt2/v;->r(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, Ly2/t;->e:Lb2/d;

    invoke-interface {v0}, Lb2/d;->getContext()Lb2/i;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, Ly2/a;->m(Lb2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Ly2/a;->f:LZ/p;

    if-eq v3, v4, :cond_2

    invoke-static {v0, v1, v3}, Lt2/v;->x(Lb2/d;Lb2/i;Ljava/lang/Object;)Lt2/t0;

    move-result-object v2

    :cond_2
    :try_start_0
    iget-object v0, p0, Ly2/t;->e:Lb2/d;

    invoke-interface {v0, p1}, Lb2/d;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lt2/t0;->U()Z

    move-result p1

    if-eqz p1, :cond_4

    :cond_3
    invoke-static {v1, v3}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    :cond_4
    return-void

    :catchall_0
    move-exception p1

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Lt2/t0;->U()Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_5
    invoke-static {v1, v3}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    :cond_6
    throw p1
.end method
