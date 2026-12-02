.class public abstract Lt2/a;
.super Lt2/g0;
.source "SourceFile"

# interfaces
.implements Lb2/d;
.implements Lt2/t;


# instance fields
.field public final d:Lb2/i;


# direct methods
.method public constructor <init>(Lb2/i;Z)V
    .locals 0

    invoke-direct {p0, p2}, Lt2/g0;-><init>(Z)V

    sget-object p2, Lt2/s;->c:Lt2/s;

    invoke-interface {p1, p2}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object p2

    check-cast p2, Lt2/X;

    invoke-virtual {p0, p2}, Lt2/g0;->E(Lt2/X;)V

    invoke-interface {p1, p0}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p1

    iput-object p1, p0, Lt2/a;->d:Lb2/i;

    return-void
.end method


# virtual methods
.method public final D(LX1/b;)V
    .locals 1

    iget-object v0, p0, Lt2/a;->d:Lb2/i;

    invoke-static {v0, p1}, Lt2/v;->m(Lb2/i;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final L(Ljava/lang/Object;)V
    .locals 2

    instance-of v0, p1, Lt2/m;

    if-eqz v0, :cond_1

    check-cast p1, Lt2/m;

    iget-object v0, p1, Lt2/m;->a:Ljava/lang/Throwable;

    sget-object v1, Lt2/m;->b:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, v0, p1}, Lt2/a;->R(Ljava/lang/Throwable;Z)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0, p1}, Lt2/a;->S(Ljava/lang/Object;)V

    :goto_1
    return-void
.end method

.method public R(Ljava/lang/Throwable;Z)V
    .locals 0

    return-void
.end method

.method public S(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public final T(Lt2/u;Lt2/a;Lk2/p;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_2

    const/4 v0, 0x1

    if-eq p1, v0, :cond_3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v1, 0x3

    if-ne p1, v1, :cond_0

    :try_start_0
    iget-object p1, p0, Lt2/a;->d:Lb2/i;

    const/4 v1, 0x0

    invoke-static {p1, v1}, Ly2/a;->m(Lb2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-static {v0, p3}, Lkotlin/jvm/internal/w;->a(ILjava/lang/Object;)V

    invoke-interface {p3, p2, p0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {p1, v1}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    sget-object p1, Lc2/a;->b:Lc2/a;

    if-eq p2, p1, :cond_3

    invoke-virtual {p0, p2}, Lt2/a;->resumeWith(Ljava/lang/Object;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_0

    :catchall_1
    move-exception p2

    :try_start_3
    invoke-static {p1, v1}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_0
    invoke-static {p1}, LS2/a;->s(Ljava/lang/Throwable;)LX1/e;

    move-result-object p1

    invoke-virtual {p0, p1}, Lt2/a;->resumeWith(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, LX1/b;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_1
    invoke-static {p2, p0, p3}, LK2/d;->p(Lb2/d;Lb2/d;Lk2/p;)Lb2/d;

    move-result-object p1

    invoke-static {p1}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object p1

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-interface {p1, p2}, Lb2/d;->resumeWith(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p3, p2, p0}, Lv2/j;->c(Lk2/p;Lt2/a;Lt2/a;)V

    :cond_3
    :goto_1
    return-void
.end method

.method public final g()Lb2/i;
    .locals 1

    iget-object v0, p0, Lt2/a;->d:Lb2/i;

    return-object v0
.end method

.method public final getContext()Lb2/i;
    .locals 1

    iget-object v0, p0, Lt2/a;->d:Lb2/i;

    return-object v0
.end method

.method public final r()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, " was cancelled"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 2

    invoke-static {p1}, LX1/f;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lt2/m;

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Lt2/m;-><init>(Ljava/lang/Throwable;Z)V

    :goto_0
    invoke-virtual {p0, p1}, Lt2/g0;->H(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lt2/v;->e:LZ/p;

    if-ne p1, v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0, p1}, Lt2/a;->n(Ljava/lang/Object;)V

    return-void
.end method
