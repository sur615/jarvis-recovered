.class public abstract Lt2/v;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LZ/p;

.field public static final b:LZ/p;

.field public static final c:LZ/p;

.field public static final d:LZ/p;

.field public static final e:LZ/p;

.field public static final f:LZ/p;

.field public static final g:LZ/p;

.field public static final h:LZ/p;

.field public static final i:Lt2/G;

.field public static final j:Lt2/G;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LZ/p;

    const-string v1, "RESUME_TOKEN"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lt2/v;->a:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "REMOVED_TASK"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lt2/v;->b:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "CLOSED_EMPTY"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lt2/v;->c:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "COMPLETING_ALREADY"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lt2/v;->d:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "COMPLETING_WAITING_CHILDREN"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lt2/v;->e:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "COMPLETING_RETRY"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lt2/v;->f:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "TOO_LATE_TO_CANCEL"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lt2/v;->g:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "SEALED"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lt2/v;->h:LZ/p;

    new-instance v0, Lt2/G;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lt2/G;-><init>(Z)V

    sput-object v0, Lt2/v;->i:Lt2/G;

    new-instance v0, Lt2/G;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lt2/G;-><init>(Z)V

    sput-object v0, Lt2/v;->j:Lt2/G;

    return-void
.end method

.method public static final A(JLk2/p;Ld2/c;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p3, Lt2/r0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lt2/r0;

    iget v1, v0, Lt2/r0;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lt2/r0;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Lt2/r0;

    invoke-direct {v0, p3}, Ld2/c;-><init>(Lb2/d;)V

    :goto_0
    iget-object p3, v0, Lt2/r0;->c:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lt2/r0;->d:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, Lt2/r0;->b:Lkotlin/jvm/internal/t;

    :try_start_0
    invoke-static {p3}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catch Lt2/p0; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, LS2/a;->P(Ljava/lang/Object;)V

    const-wide/16 v5, 0x0

    cmp-long p3, p0, v5

    if-gtz p3, :cond_3

    return-object v3

    :cond_3
    new-instance p3, Lkotlin/jvm/internal/t;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    :try_start_1
    iput-object p3, v0, Lt2/r0;->b:Lkotlin/jvm/internal/t;

    iput v4, v0, Lt2/r0;->d:I

    new-instance v2, Lt2/q0;

    invoke-direct {v2, p0, p1, v0}, Lt2/q0;-><init>(JLd2/c;)V

    iput-object v2, p3, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    invoke-static {v2, p2}, Lt2/v;->u(Lt2/q0;Lk2/p;)Ljava/lang/Object;

    move-result-object p3
    :try_end_1
    .catch Lt2/p0; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p3, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    return-object p3

    :catch_1
    move-exception p1

    move-object p0, p3

    :goto_2
    iget-object p2, p1, Lt2/p0;->b:Lt2/q0;

    iget-object p0, p0, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    if-ne p2, p0, :cond_5

    return-object v3

    :cond_5
    throw p1
.end method

.method public static final a(Lb2/i;)Ly2/e;
    .locals 3

    new-instance v0, Ly2/e;

    sget-object v1, Lt2/s;->c:Lt2/s;

    invoke-interface {p0, v1}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Lt2/a0;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lt2/a0;-><init>(Lt2/X;)V

    invoke-interface {p0, v1}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p0

    :goto_0
    invoke-direct {v0, p0}, Ly2/e;-><init>(Lb2/i;)V

    return-object v0
.end method

.method public static b()Lt2/n0;
    .locals 2

    new-instance v0, Lt2/n0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lt2/a0;-><init>(Lt2/X;)V

    return-object v0
.end method

.method public static final c(Ld2/c;)V
    .locals 4

    instance-of v0, p0, Lt2/z;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Lt2/z;

    iget v1, v0, Lt2/z;->c:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lt2/z;->c:I

    goto :goto_0

    :cond_0
    new-instance v0, Lt2/z;

    invoke-direct {v0, p0}, Ld2/c;-><init>(Lb2/d;)V

    :goto_0
    iget-object p0, v0, Lt2/z;->b:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lt2/z;->c:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v3, :cond_1

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p0}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p0}, LS2/a;->P(Ljava/lang/Object;)V

    iput v3, v0, Lt2/z;->c:I

    new-instance p0, Lt2/g;

    invoke-static {v0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v0

    invoke-direct {p0, v3, v0}, Lt2/g;-><init>(ILb2/d;)V

    invoke-virtual {p0}, Lt2/g;->r()V

    invoke-virtual {p0}, Lt2/g;->q()Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_3

    return-void

    :cond_3
    :goto_1
    new-instance p0, LX1/b;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0
.end method

.method public static final d(Lb2/i;Ljava/util/concurrent/CancellationException;)V
    .locals 1

    sget-object v0, Lt2/s;->c:Lt2/s;

    invoke-interface {p0, v0}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object p0

    check-cast p0, Lt2/X;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, Lt2/X;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method

.method public static synthetic e(Lt2/X;)V
    .locals 1

    const/4 v0, 0x0

    invoke-interface {p0, v0}, Lt2/X;->a(Ljava/util/concurrent/CancellationException;)V

    return-void
.end method

.method public static final f(Lk2/p;Ld2/c;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ly2/t;

    invoke-interface {p1}, Lb2/d;->getContext()Lb2/i;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Ly2/t;-><init>(Lb2/d;Lb2/i;)V

    invoke-static {v0, v0, p0}, Lv2/s;->c(Ly2/t;Ly2/t;Lk2/p;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lc2/a;->b:Lc2/a;

    return-object p0
.end method

.method public static final g(JLb2/d;)Ljava/lang/Object;
    .locals 4

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    sget-object v1, LX1/j;->a:LX1/j;

    if-gtz v0, :cond_0

    return-object v1

    :cond_0
    new-instance v0, Lt2/g;

    invoke-static {p2}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object p2

    const/4 v2, 0x1

    invoke-direct {v0, v2, p2}, Lt2/g;-><init>(ILb2/d;)V

    invoke-virtual {v0}, Lt2/g;->r()V

    const-wide v2, 0x7fffffffffffffffL

    cmp-long p2, p0, v2

    if-gez p2, :cond_1

    iget-object p2, v0, Lt2/g;->f:Lb2/i;

    invoke-static {p2}, Lt2/v;->j(Lb2/i;)Lt2/y;

    move-result-object p2

    invoke-interface {p2, p0, p1, v0}, Lt2/y;->g(JLt2/g;)V

    :cond_1
    invoke-virtual {v0}, Lt2/g;->q()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lc2/a;->b:Lc2/a;

    if-ne p0, p1, :cond_2

    return-object p0

    :cond_2
    return-object v1
.end method

.method public static final h(Lb2/i;)V
    .locals 1

    sget-object v0, Lt2/s;->c:Lt2/s;

    invoke-interface {p0, v0}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object p0

    check-cast p0, Lt2/X;

    if-eqz p0, :cond_1

    invoke-interface {p0}, Lt2/X;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    check-cast p0, Lt2/g0;

    invoke-virtual {p0}, Lt2/g0;->w()Ljava/util/concurrent/CancellationException;

    move-result-object p0

    throw p0

    :cond_1
    :goto_0
    return-void
.end method

.method public static final i(Lb2/i;Lb2/i;Z)Lb2/i;
    .locals 4

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v0, Lt2/o;->d:Lt2/o;

    invoke-interface {p0, p2, v0}, Lb2/i;->fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-interface {p1, p2, v0}, Lb2/i;->fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez v1, :cond_0

    if-nez p2, :cond_0

    invoke-interface {p0, p1}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object v0, Lb2/j;->b:Lb2/j;

    new-instance v1, Lt2/o;

    const/4 v2, 0x2

    const/4 v3, 0x2

    invoke-direct {v1, v2, v3}, Lt2/o;-><init>(II)V

    invoke-interface {p0, v0, v1}, Lb2/i;->fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lb2/i;

    if-eqz p2, :cond_1

    check-cast p1, Lb2/i;

    sget-object p2, Lt2/o;->c:Lt2/o;

    invoke-interface {p1, v0, p2}, Lb2/i;->fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;

    move-result-object p1

    :cond_1
    check-cast p1, Lb2/i;

    invoke-interface {p0, p1}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p0

    return-object p0
.end method

.method public static final j(Lb2/i;)Lt2/y;
    .locals 1

    sget-object v0, Lb2/e;->b:Lb2/e;

    invoke-interface {p0, v0}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object p0

    instance-of v0, p0, Lt2/y;

    if-eqz v0, :cond_0

    check-cast p0, Lt2/y;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-nez p0, :cond_1

    sget-object p0, Lt2/x;->a:Lt2/y;

    :cond_1
    return-object p0
.end method

.method public static final k(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final l(Lb2/d;)Lt2/g;
    .locals 6

    instance-of v0, p0, Ly2/h;

    if-nez v0, :cond_0

    new-instance v0, Lt2/g;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p0}, Lt2/g;-><init>(ILb2/d;)V

    return-object v0

    :cond_0
    move-object v0, p0

    check-cast v0, Ly2/h;

    :cond_1
    :goto_0
    sget-object v1, Ly2/h;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Ly2/a;->d:LZ/p;

    const/4 v4, 0x0

    if-nez v2, :cond_2

    invoke-virtual {v1, v0, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v2, v4

    goto :goto_1

    :cond_2
    instance-of v5, v2, Lt2/g;

    if-eqz v5, :cond_8

    :cond_3
    invoke-virtual {v1, v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    check-cast v2, Lt2/g;

    :goto_1
    if-eqz v2, :cond_6

    sget-object v0, Lt2/g;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v3, v1, Lt2/l;

    if-eqz v3, :cond_4

    check-cast v1, Lt2/l;

    iget-object v1, v1, Lt2/l;->d:Ljava/lang/Object;

    if-eqz v1, :cond_4

    invoke-virtual {v2}, Lt2/g;->o()V

    goto :goto_2

    :cond_4
    const v1, 0x1fffffff

    sget-object v3, Lt2/g;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v3, v2, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    sget-object v1, Lt2/b;->a:Lt2/b;

    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v4, v2

    :goto_2
    if-nez v4, :cond_5

    goto :goto_3

    :cond_5
    return-object v4

    :cond_6
    :goto_3
    new-instance v0, Lt2/g;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p0}, Lt2/g;-><init>(ILb2/d;)V

    return-object v0

    :cond_7
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eq v5, v2, :cond_3

    goto :goto_0

    :cond_8
    if-eq v2, v3, :cond_1

    instance-of v1, v2, Ljava/lang/Throwable;

    if-eqz v1, :cond_9

    goto :goto_0

    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Inconsistent state "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final m(Lb2/i;Ljava/lang/Throwable;)V
    .locals 3

    :try_start_0
    sget-object v0, Lt2/s;->b:Lt2/s;

    invoke-interface {p0, v0}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v0

    check-cast v0, Lu2/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0, p1}, Lu2/b;->k(Lb2/i;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :cond_0
    invoke-static {p0, p1}, Ly2/a;->d(Lb2/i;Ljava/lang/Throwable;)V

    return-void

    :catchall_0
    move-exception v0

    if-ne p1, v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Exception while trying to handle coroutine exception"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v1, p1}, LK2/l;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    move-object p1, v1

    :goto_0
    invoke-static {p0, p1}, Ly2/a;->d(Lb2/i;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static n(Lt2/X;ZLt2/c0;I)Lt2/E;
    .locals 9

    and-int/lit8 v0, p3, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    const/4 v1, 0x1

    :cond_1
    instance-of p3, p0, Lt2/g0;

    if-eqz p3, :cond_2

    check-cast p0, Lt2/g0;

    invoke-virtual {p0, p1, v1, p2}, Lt2/g0;->F(ZZLt2/V;)Lt2/E;

    move-result-object p0

    goto :goto_0

    :cond_2
    new-instance p3, Lt2/b0;

    const-string v7, "invoke(Ljava/lang/Throwable;)V"

    const/4 v8, 0x0

    const/4 v3, 0x1

    const-class v5, Lt2/V;

    const-string v6, "invoke"

    move-object v2, p3

    move-object v4, p2

    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/g;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    check-cast p0, Lt2/g0;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, Lt2/U;

    invoke-direct {p2, p3}, Lt2/U;-><init>(Lk2/l;)V

    invoke-virtual {p0, p1, v1, p2}, Lt2/g0;->F(ZZLt2/V;)Lt2/E;

    move-result-object p0

    :goto_0
    return-object p0
.end method

.method public static final o(Lt2/t;)Z
    .locals 1

    invoke-interface {p0}, Lt2/t;->g()Lb2/i;

    move-result-object p0

    sget-object v0, Lt2/s;->c:Lt2/s;

    invoke-interface {p0, v0}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object p0

    check-cast p0, Lt2/X;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lt2/X;->b()Z

    move-result p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x1

    :goto_0
    return p0
.end method

.method public static final p(I)Z
    .locals 2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v1, 0x2

    if-ne p0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :cond_1
    :goto_0
    return v0
.end method

.method public static q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;
    .locals 1

    and-int/lit8 v0, p4, 0x1

    if-eqz v0, :cond_0

    sget-object p1, Lb2/j;->b:Lb2/j;

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    sget-object p2, Lt2/u;->b:Lt2/u;

    :cond_1
    invoke-interface {p0}, Lt2/t;->g()Lb2/i;

    move-result-object p0

    const/4 p4, 0x1

    invoke-static {p0, p1, p4}, Lt2/v;->i(Lb2/i;Lb2/i;Z)Lb2/i;

    move-result-object p0

    sget-object p1, Lt2/C;->a:LA2/e;

    if-eq p0, p1, :cond_2

    sget-object v0, Lb2/e;->b:Lb2/e;

    invoke-interface {p0, v0}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-interface {p0, p1}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p0

    :cond_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, Lt2/u;->c:Lt2/u;

    if-ne p2, p1, :cond_3

    new-instance p1, Lt2/h0;

    invoke-direct {p1, p0, p3}, Lt2/h0;-><init>(Lb2/i;Lk2/p;)V

    goto :goto_0

    :cond_3
    new-instance p1, Lt2/m0;

    invoke-direct {p1, p0, p4}, Lt2/a;-><init>(Lb2/i;Z)V

    :goto_0
    invoke-virtual {p1, p2, p1, p3}, Lt2/a;->T(Lt2/u;Lt2/a;Lk2/p;)V

    return-object p1
.end method

.method public static final r(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p0, Lt2/m;

    if-eqz v0, :cond_0

    check-cast p0, Lt2/m;

    iget-object p0, p0, Lt2/m;->a:Ljava/lang/Throwable;

    invoke-static {p0}, LS2/a;->s(Ljava/lang/Throwable;)LX1/e;

    move-result-object p0

    :cond_0
    return-object p0
.end method

.method public static final s(Lt2/g;Lb2/d;Z)V
    .locals 2

    sget-object v0, Lt2/g;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Lt2/g;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {v1}, LS2/a;->s(Ljava/lang/Throwable;)LX1/e;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, Lt2/g;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :goto_0
    if-eqz p2, :cond_5

    const-string p2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Ly2/h;

    iget-object p2, p1, Ly2/h;->f:Ld2/c;

    invoke-interface {p2}, Lb2/d;->getContext()Lb2/i;

    move-result-object v0

    iget-object p1, p1, Ly2/h;->h:Ljava/lang/Object;

    invoke-static {v0, p1}, Ly2/a;->m(Lb2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object v1, Ly2/a;->f:LZ/p;

    if-eq p1, v1, :cond_1

    invoke-static {p2, v0, p1}, Lt2/v;->x(Lb2/d;Lb2/i;Ljava/lang/Object;)Lt2/t0;

    move-result-object v1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    :try_start_0
    invoke-interface {p2, p0}, Lb2/d;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lt2/t0;->U()Z

    move-result p0

    if-eqz p0, :cond_6

    :cond_2
    invoke-static {v0, p1}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    goto :goto_2

    :catchall_0
    move-exception p0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lt2/t0;->U()Z

    move-result p2

    if-eqz p2, :cond_4

    :cond_3
    invoke-static {v0, p1}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    :cond_4
    throw p0

    :cond_5
    invoke-interface {p1, p0}, Lb2/d;->resumeWith(Ljava/lang/Object;)V

    :cond_6
    :goto_2
    return-void
.end method

.method public static final t(Lb2/i;Lk2/p;)V
    .locals 6

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    sget-object v1, Lb2/e;->b:Lb2/e;

    invoke-interface {p0, v1}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v2

    check-cast v2, Lb2/f;

    sget-object v3, Lb2/j;->b:Lb2/j;

    const/4 v4, 0x1

    if-nez v2, :cond_0

    invoke-static {}, Lt2/o0;->a()Lt2/M;

    move-result-object v2

    invoke-interface {p0, v2}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p0

    invoke-static {v3, p0, v4}, Lt2/v;->i(Lb2/i;Lb2/i;Z)Lb2/i;

    move-result-object p0

    sget-object v3, Lt2/C;->a:LA2/e;

    if-eq p0, v3, :cond_2

    invoke-interface {p0, v1}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-interface {p0, v3}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p0

    goto :goto_0

    :cond_0
    instance-of v5, v2, Lt2/M;

    if-eqz v5, :cond_1

    check-cast v2, Lt2/M;

    :cond_1
    sget-object v2, Lt2/o0;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lt2/M;

    invoke-static {v3, p0, v4}, Lt2/v;->i(Lb2/i;Lb2/i;Z)Lb2/i;

    move-result-object p0

    sget-object v3, Lt2/C;->a:LA2/e;

    if-eq p0, v3, :cond_2

    invoke-interface {p0, v1}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-interface {p0, v3}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p0

    :cond_2
    :goto_0
    new-instance v1, Lt2/c;

    invoke-direct {v1, p0, v0, v2}, Lt2/c;-><init>(Lb2/i;Ljava/lang/Thread;Lt2/M;)V

    sget-object p0, Lt2/u;->b:Lt2/u;

    invoke-virtual {v1, p0, v1, p1}, Lt2/a;->T(Lt2/u;Lt2/a;Lk2/p;)V

    const/4 p0, 0x0

    iget-object p1, v1, Lt2/c;->f:Lt2/M;

    if-eqz p1, :cond_3

    sget v0, Lt2/M;->g:I

    invoke-virtual {p1, p0}, Lt2/M;->q(Z)V

    :cond_3
    :goto_1
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v0

    if-nez v0, :cond_9

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lt2/M;->s()J

    move-result-wide v2

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_4
    const-wide v2, 0x7fffffffffffffffL

    :goto_2
    invoke-virtual {v1}, Lt2/g0;->B()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lt2/S;

    if-eqz v0, :cond_5

    invoke-static {v1, v2, v3}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(Ljava/lang/Object;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_5
    if-eqz p1, :cond_6

    sget v0, Lt2/M;->g:I

    invoke-virtual {p1, p0}, Lt2/M;->n(Z)V

    :cond_6
    invoke-virtual {v1}, Lt2/g0;->B()Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lt2/v;->w(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of p1, p0, Lt2/m;

    if-eqz p1, :cond_7

    check-cast p0, Lt2/m;

    goto :goto_3

    :cond_7
    const/4 p0, 0x0

    :goto_3
    if-nez p0, :cond_8

    return-void

    :cond_8
    iget-object p0, p0, Lt2/m;->a:Ljava/lang/Throwable;

    throw p0

    :cond_9
    :try_start_1
    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    invoke-virtual {v1, v0}, Lt2/g0;->o(Ljava/lang/Object;)Z

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_4
    if-eqz p1, :cond_a

    sget v1, Lt2/M;->g:I

    invoke-virtual {p1, p0}, Lt2/M;->n(Z)V

    :cond_a
    throw v0
.end method

.method public static final u(Lt2/q0;Lk2/p;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Ly2/t;->e:Lb2/d;

    invoke-interface {v0}, Lb2/d;->getContext()Lb2/i;

    move-result-object v0

    invoke-static {v0}, Lt2/v;->j(Lb2/i;)Lt2/y;

    move-result-object v0

    iget-wide v1, p0, Lt2/q0;->f:J

    iget-object v3, p0, Lt2/a;->d:Lb2/i;

    invoke-interface {v0, v1, v2, p0, v3}, Lt2/y;->f(JLt2/q0;Lb2/i;)Lt2/E;

    move-result-object v0

    new-instance v1, Lt2/F;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v0}, Lt2/F;-><init>(ILjava/lang/Object;)V

    const/4 v0, 0x3

    invoke-static {p0, v2, v1, v0}, Lt2/v;->n(Lt2/X;ZLt2/c0;I)Lt2/E;

    :try_start_0
    instance-of v0, p1, Ld2/a;

    if-nez v0, :cond_0

    invoke-static {p1, p0, p0}, LK2/d;->t0(Lk2/p;Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    invoke-static {v0, p1}, Lkotlin/jvm/internal/w;->a(ILjava/lang/Object;)V

    invoke-interface {p1, p0, p0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :goto_0
    new-instance v0, Lt2/m;

    invoke-direct {v0, p1, v2}, Lt2/m;-><init>(Ljava/lang/Throwable;Z)V

    move-object p1, v0

    :goto_1
    sget-object v0, Lc2/a;->b:Lc2/a;

    if-ne p1, v0, :cond_1

    goto :goto_3

    :cond_1
    invoke-virtual {p0, p1}, Lt2/g0;->H(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, Lt2/v;->e:LZ/p;

    if-ne v1, v2, :cond_2

    goto :goto_3

    :cond_2
    instance-of v0, v1, Lt2/m;

    if-eqz v0, :cond_5

    check-cast v1, Lt2/m;

    iget-object v0, v1, Lt2/m;->a:Ljava/lang/Throwable;

    instance-of v1, v0, Lt2/p0;

    if-eqz v1, :cond_4

    move-object v1, v0

    check-cast v1, Lt2/p0;

    iget-object v1, v1, Lt2/p0;->b:Lt2/q0;

    if-ne v1, p0, :cond_4

    instance-of p0, p1, Lt2/m;

    if-nez p0, :cond_3

    goto :goto_2

    :cond_3
    check-cast p1, Lt2/m;

    iget-object p0, p1, Lt2/m;->a:Ljava/lang/Throwable;

    throw p0

    :cond_4
    throw v0

    :cond_5
    invoke-static {v1}, Lt2/v;->w(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_2
    move-object v0, p1

    :goto_3
    return-object v0
.end method

.method public static final v(Lb2/d;)Ljava/lang/String;
    .locals 3

    instance-of v0, p0, Ly2/h;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    goto :goto_2

    :cond_0
    const/16 v0, 0x40

    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lt2/v;->k(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, LS2/a;->s(Ljava/lang/Throwable;)LX1/e;

    move-result-object v1

    :goto_0
    invoke-static {v1}, LX1/f;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lt2/v;->k(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_1
    move-object p0, v1

    check-cast p0, Ljava/lang/String;

    :goto_2
    return-object p0
.end method

.method public static final w(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p0, Lt2/T;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Lt2/T;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    iget-object v0, v0, Lt2/T;->a:Lt2/S;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    move-object p0, v0

    :cond_2
    :goto_1
    return-object p0
.end method

.method public static final x(Lb2/d;Lb2/i;Ljava/lang/Object;)Lt2/t0;
    .locals 2

    instance-of v0, p0, Ld2/d;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lt2/u0;->b:Lt2/u0;

    invoke-interface {p1, v0}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v0

    if-eqz v0, :cond_4

    check-cast p0, Ld2/d;

    :cond_1
    instance-of v0, p0, Lt2/A;

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-interface {p0}, Ld2/d;->getCallerFrame()Ld2/d;

    move-result-object p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    instance-of v0, p0, Lt2/t0;

    if-eqz v0, :cond_1

    move-object v1, p0

    check-cast v1, Lt2/t0;

    :goto_0
    if-eqz v1, :cond_4

    invoke-virtual {v1, p1, p2}, Lt2/t0;->V(Lb2/i;Ljava/lang/Object;)V

    :cond_4
    return-object v1
.end method

.method public static final y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;
    .locals 4

    invoke-interface {p2}, Lb2/d;->getContext()Lb2/i;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v2, Lt2/o;->d:Lt2/o;

    invoke-interface {p0, v1, v2}, Lb2/i;->fold(Ljava/lang/Object;Lk2/p;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    invoke-interface {v0, p0}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-static {v0, p0, v2}, Lt2/v;->i(Lb2/i;Lb2/i;Z)Lb2/i;

    move-result-object p0

    :goto_0
    invoke-static {p0}, Lt2/v;->h(Lb2/i;)V

    if-ne p0, v0, :cond_1

    new-instance v0, Ly2/t;

    invoke-direct {v0, p2, p0}, Ly2/t;-><init>(Lb2/d;Lb2/i;)V

    invoke-static {v0, v0, p1}, Lv2/s;->c(Ly2/t;Ly2/t;Lk2/p;)Ljava/lang/Object;

    move-result-object p0

    goto :goto_1

    :cond_1
    sget-object v1, Lb2/e;->b:Lb2/e;

    invoke-interface {p0, v1}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v3

    invoke-interface {v0, v1}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v0

    invoke-static {v3, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lt2/t0;

    invoke-direct {v0, p2, p0}, Lt2/t0;-><init>(Lb2/d;Lb2/i;)V

    const/4 p0, 0x0

    iget-object p2, v0, Lt2/a;->d:Lb2/i;

    invoke-static {p2, p0}, Ly2/a;->m(Lb2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :try_start_0
    invoke-static {v0, v0, p1}, Lv2/s;->c(Ly2/t;Ly2/t;Lk2/p;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {p2, p0}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    move-object p0, p1

    goto :goto_1

    :catchall_0
    move-exception p1

    invoke-static {p2, p0}, Ly2/a;->g(Lb2/i;Ljava/lang/Object;)V

    throw p1

    :cond_2
    new-instance v0, Lt2/A;

    invoke-direct {v0, p2, p0}, Ly2/t;-><init>(Lb2/d;Lb2/i;)V

    invoke-static {p1, v0, v0}, Lv2/j;->c(Lk2/p;Lt2/a;Lt2/a;)V

    :cond_3
    sget-object p0, Lt2/A;->f:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_6

    const/4 p0, 0x2

    if-ne p1, p0, :cond_5

    invoke-virtual {v0}, Lt2/g0;->B()Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lt2/v;->w(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of p1, p0, Lt2/m;

    if-nez p1, :cond_4

    goto :goto_1

    :cond_4
    check-cast p0, Lt2/m;

    iget-object p0, p0, Lt2/m;->a:Ljava/lang/Throwable;

    throw p0

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Already suspended"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    const/4 p1, 0x1

    invoke-virtual {p0, v0, v2, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    move-result p0

    if-eqz p0, :cond_3

    sget-object p0, Lc2/a;->b:Lc2/a;

    :goto_1
    sget-object p1, Lc2/a;->b:Lc2/a;

    return-object p0
.end method

.method public static final z(JLH1/A;LH1/B;)Ljava/lang/Object;
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    if-lez v0, :cond_0

    new-instance v0, Lt2/q0;

    invoke-direct {v0, p0, p1, p3}, Lt2/q0;-><init>(JLd2/c;)V

    invoke-static {v0, p2}, Lt2/v;->u(Lt2/q0;Lk2/p;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lc2/a;->b:Lc2/a;

    return-object p0

    :cond_0
    new-instance p0, Lt2/p0;

    const/4 p1, 0x0

    const-string p2, "Timed out immediately"

    invoke-direct {p0, p2, p1}, Lt2/p0;-><init>(Ljava/lang/String;Lt2/q0;)V

    throw p0
.end method
