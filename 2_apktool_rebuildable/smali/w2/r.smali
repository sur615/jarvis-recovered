.class public abstract Lw2/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LZ/p;

.field public static final b:LZ/p;

.field public static final c:LZ/p;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LZ/p;

    const-string v1, "NO_VALUE"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lw2/r;->a:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "NONE"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lw2/r;->b:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "PENDING"

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lw2/r;->c:LZ/p;

    return-void
.end method

.method public static a(II)Lw2/q;
    .locals 2

    and-int/lit8 p1, p1, 0x2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    move p0, v0

    :cond_0
    sget-object p1, Lv2/a;->b:Lv2/a;

    if-ltz p0, :cond_2

    if-gez p0, :cond_1

    const p0, 0x7fffffff

    :cond_1
    new-instance v1, Lw2/q;

    invoke-direct {v1, v0, p0, p1}, Lw2/q;-><init>(IILv2/a;)V

    return-object v1

    :cond_2
    const-string p1, "extraBufferCapacity cannot be negative, but was "

    invoke-static {p0, p1}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final b(Ljava/lang/Object;)Lw2/v;
    .locals 1

    new-instance v0, Lw2/v;

    if-nez p0, :cond_0

    sget-object p0, Lx2/c;->b:LZ/p;

    :cond_0
    invoke-direct {v0, p0}, Lw2/v;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final c([Ljava/lang/Object;JLjava/lang/Object;)V
    .locals 0

    long-to-int p1, p1

    array-length p2, p0

    add-int/lit8 p2, p2, -0x1

    and-int/2addr p1, p2

    aput-object p3, p0, p1

    return-void
.end method

.method public static final d(Lw2/e;Lv2/i;ZLd2/c;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p3, Lw2/f;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lw2/f;

    iget v1, v0, Lw2/f;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lw2/f;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lw2/f;

    invoke-direct {v0, p3}, Ld2/c;-><init>(Lb2/d;)V

    :goto_0
    iget-object p3, v0, Lw2/f;->f:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lw2/f;->g:I

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-ne v2, v4, :cond_2

    iget-boolean p2, v0, Lw2/f;->e:Z

    iget-object p0, v0, Lw2/f;->d:Lv2/b;

    iget-object p1, v0, Lw2/f;->c:Lv2/w;

    iget-object v2, v0, Lw2/f;->b:Lw2/e;

    :try_start_0
    invoke-static {p3}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    move-object p3, p0

    move-object p0, v2

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_3

    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    iget-boolean p2, v0, Lw2/f;->e:Z

    iget-object p0, v0, Lw2/f;->d:Lv2/b;

    iget-object p1, v0, Lw2/f;->c:Lv2/w;

    iget-object v2, v0, Lw2/f;->b:Lw2/e;

    :try_start_1
    invoke-static {p3}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :cond_4
    invoke-static {p3}, LS2/a;->P(Ljava/lang/Object;)V

    :try_start_2
    invoke-interface {p1}, Lv2/w;->iterator()Lv2/b;

    move-result-object p3

    :goto_1
    iput-object p0, v0, Lw2/f;->b:Lw2/e;

    iput-object p1, v0, Lw2/f;->c:Lv2/w;

    iput-object p3, v0, Lw2/f;->d:Lv2/b;

    iput-boolean p2, v0, Lw2/f;->e:Z

    iput v5, v0, Lw2/f;->g:I

    invoke-virtual {p3, v0}, Lv2/b;->b(Ld2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_5

    return-object v1

    :cond_5
    move-object v6, v2

    move-object v2, p0

    move-object p0, p3

    move-object p3, v6

    :goto_2
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-virtual {p0}, Lv2/b;->c()Ljava/lang/Object;

    move-result-object p3

    iput-object v2, v0, Lw2/f;->b:Lw2/e;

    iput-object p1, v0, Lw2/f;->c:Lv2/w;

    iput-object p0, v0, Lw2/f;->d:Lv2/b;

    iput-boolean p2, v0, Lw2/f;->e:Z

    iput v4, v0, Lw2/f;->g:I

    invoke-interface {v2, p3, v0}, Lw2/e;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p3, v1, :cond_1

    return-object v1

    :cond_6
    if-eqz p2, :cond_7

    invoke-interface {p1, v3}, Lv2/w;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_7
    sget-object p0, LX1/j;->a:LX1/j;

    return-object p0

    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p3

    if-eqz p2, :cond_a

    instance-of p2, p0, Ljava/util/concurrent/CancellationException;

    if-eqz p2, :cond_8

    move-object v3, p0

    check-cast v3, Ljava/util/concurrent/CancellationException;

    :cond_8
    if-nez v3, :cond_9

    new-instance v3, Ljava/util/concurrent/CancellationException;

    const-string p2, "Channel was consumed, consumer had failed"

    invoke-direct {v3, p2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    :cond_9
    invoke-interface {p1, v3}, Lv2/w;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_a
    throw p3
.end method

.method public static final e(Lw2/t;Lk2/p;Ld2/c;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, Lw2/k;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lw2/k;

    iget v1, v0, Lw2/k;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lw2/k;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Lw2/k;

    invoke-direct {v0, p2}, Ld2/c;-><init>(Lb2/d;)V

    :goto_0
    iget-object p2, v0, Lw2/k;->e:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lw2/k;->f:I

    sget-object v3, Lx2/c;->b:LZ/p;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, Lw2/k;->d:Lw2/j;

    iget-object p1, v0, Lw2/k;->c:Lkotlin/jvm/internal/t;

    iget-object v0, v0, Lw2/k;->b:Lk2/p;

    :try_start_0
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catch Lx2/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p2

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    new-instance p2, Lkotlin/jvm/internal/t;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object v3, p2, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    new-instance v2, Lw2/j;

    invoke-direct {v2, p1, p2}, Lw2/j;-><init>(Lk2/p;Lkotlin/jvm/internal/t;)V

    :try_start_1
    iput-object p1, v0, Lw2/k;->b:Lk2/p;

    iput-object p2, v0, Lw2/k;->c:Lkotlin/jvm/internal/t;

    iput-object v2, v0, Lw2/k;->d:Lw2/j;

    iput v4, v0, Lw2/k;->f:I

    invoke-interface {p0, v2, v0}, Lw2/d;->h(Lw2/e;Lb2/d;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Lx2/a; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p0, v1, :cond_3

    goto :goto_3

    :cond_3
    move-object v0, p1

    move-object p1, p2

    goto :goto_2

    :catch_1
    move-exception p0

    move-object v0, p1

    move-object p1, p2

    move-object p2, p0

    move-object p0, v2

    :goto_1
    iget-object v1, p2, Lx2/a;->b:Lw2/j;

    if-ne v1, p0, :cond_5

    :goto_2
    iget-object v1, p1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    if-eq v1, v3, :cond_4

    :goto_3
    return-object v1

    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Expected at least one element matching the predicate "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    throw p2
.end method
