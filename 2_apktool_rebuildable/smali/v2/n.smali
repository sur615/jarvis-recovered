.class public final Lv2/n;
.super Ly2/u;
.source "SourceFile"


# instance fields
.field public final e:Lv2/e;

.field public final synthetic f:Ljava/util/concurrent/atomic/AtomicReferenceArray;


# direct methods
.method public constructor <init>(JLv2/n;Lv2/e;I)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p5}, Ly2/u;-><init>(JLy2/u;I)V

    iput-object p4, p0, Lv2/n;->e:Lv2/e;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    sget p2, Lv2/g;->b:I

    mul-int/lit8 p2, p2, 0x2

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;-><init>(I)V

    iput-object p1, p0, Lv2/n;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    return-void
.end method


# virtual methods
.method public final f()I
    .locals 1

    sget v0, Lv2/g;->b:I

    return v0
.end method

.method public final g(ILb2/i;)V
    .locals 6

    sget v0, Lv2/g;->b:I

    if-lt p1, v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    sub-int/2addr p1, v0

    :cond_1
    iget-object v0, p0, Lv2/n;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    mul-int/lit8 v2, p1, 0x2

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    :cond_2
    :goto_1
    invoke-virtual {p0, p1}, Lv2/n;->k(I)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Lt2/v0;

    iget-object v4, p0, Lv2/n;->e:Lv2/e;

    const/4 v5, 0x0

    if-nez v3, :cond_b

    instance-of v3, v2, Lv2/y;

    if-eqz v3, :cond_3

    goto :goto_4

    :cond_3
    sget-object v3, Lv2/g;->j:LZ/p;

    if-eq v2, v3, :cond_9

    sget-object v3, Lv2/g;->k:LZ/p;

    if-ne v2, v3, :cond_4

    goto :goto_3

    :cond_4
    sget-object v3, Lv2/g;->g:LZ/p;

    if-eq v2, v3, :cond_2

    sget-object v3, Lv2/g;->f:LZ/p;

    if-ne v2, v3, :cond_5

    goto :goto_1

    :cond_5
    sget-object p1, Lv2/g;->i:LZ/p;

    if-eq v2, p1, :cond_8

    sget-object p1, Lv2/g;->d:LZ/p;

    if-ne v2, p1, :cond_6

    goto :goto_2

    :cond_6
    sget-object p1, Lv2/g;->l:LZ/p;

    if-ne v2, p1, :cond_7

    return-void

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "unexpected state: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    :goto_2
    return-void

    :cond_9
    :goto_3
    invoke-virtual {p0, p1, v5}, Lv2/n;->m(ILjava/lang/Object;)V

    if-eqz v1, :cond_a

    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, v4, Lv2/e;->c:Lk2/l;

    if-eqz p1, :cond_a

    invoke-static {p1, v0, v5}, Ly2/a;->a(Lk2/l;Ljava/lang/Object;LX1/b;)LX1/b;

    move-result-object p1

    if-eqz p1, :cond_a

    invoke-static {p2, p1}, Lt2/v;->m(Lb2/i;Ljava/lang/Throwable;)V

    :cond_a
    return-void

    :cond_b
    :goto_4
    if-eqz v1, :cond_c

    sget-object v3, Lv2/g;->j:LZ/p;

    goto :goto_5

    :cond_c
    sget-object v3, Lv2/g;->k:LZ/p;

    :goto_5
    invoke-virtual {p0, v2, p1, v3}, Lv2/n;->j(Ljava/lang/Object;ILjava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {p0, p1, v5}, Lv2/n;->m(ILjava/lang/Object;)V

    xor-int/lit8 v2, v1, 0x1

    invoke-virtual {p0, p1, v2}, Lv2/n;->l(IZ)V

    if-eqz v1, :cond_d

    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, v4, Lv2/e;->c:Lk2/l;

    if-eqz p1, :cond_d

    invoke-static {p1, v0, v5}, Ly2/a;->a(Lk2/l;Ljava/lang/Object;LX1/b;)LX1/b;

    move-result-object p1

    if-eqz p1, :cond_d

    invoke-static {p2, p1}, Lt2/v;->m(Lb2/i;Ljava/lang/Throwable;)V

    :cond_d
    return-void
.end method

.method public final j(Ljava/lang/Object;ILjava/lang/Object;)Z
    .locals 3

    iget-object v0, p0, Lv2/n;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    mul-int/lit8 p2, p2, 0x2

    const/4 v1, 0x1

    add-int/2addr p2, v1

    :cond_0
    invoke-virtual {v0, p2, p1, p3}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->compareAndSet(ILjava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, p1, :cond_0

    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public final k(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lv2/n;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    mul-int/lit8 p1, p1, 0x2

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final l(IZ)V
    .locals 4

    if-eqz p2, :cond_0

    iget-object p2, p0, Lv2/n;->e:Lv2/e;

    invoke-static {p2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    sget v0, Lv2/g;->b:I

    int-to-long v0, v0

    iget-wide v2, p0, Ly2/u;->c:J

    mul-long/2addr v2, v0

    int-to-long v0, p1

    add-long/2addr v2, v0

    invoke-virtual {p2, v2, v3}, Lv2/e;->F(J)V

    :cond_0
    invoke-virtual {p0}, Ly2/u;->h()V

    return-void
.end method

.method public final m(ILjava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lv2/n;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    mul-int/lit8 p1, p1, 0x2

    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    return-void
.end method

.method public final n(ILZ/p;)V
    .locals 1

    iget-object v0, p0, Lv2/n;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    mul-int/lit8 p1, p1, 0x2

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {v0, p1, p2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    return-void
.end method
