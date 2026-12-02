.class public final LQ2/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/i;


# instance fields
.field public final b:LQ2/v;

.field public final c:LQ2/h;

.field public d:Z


# direct methods
.method public constructor <init>(LQ2/v;)V
    .locals 1

    const-string v0, "sink"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ2/q;->b:LQ2/v;

    new-instance p1, LQ2/h;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ2/q;->c:LQ2/h;

    return-void
.end method


# virtual methods
.method public final a()LQ2/i;
    .locals 8

    iget-boolean v0, p0, LQ2/q;->d:Z

    if-nez v0, :cond_3

    iget-object v0, p0, LQ2/q;->c:LQ2/h;

    iget-wide v1, v0, LQ2/h;->c:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-nez v5, :cond_0

    move-wide v1, v3

    goto :goto_0

    :cond_0
    iget-object v5, v0, LQ2/h;->b:LQ2/s;

    invoke-static {v5}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v5, v5, LQ2/s;->g:LQ2/s;

    invoke-static {v5}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget v6, v5, LQ2/s;->c:I

    const/16 v7, 0x2000

    if-ge v6, v7, :cond_1

    iget-boolean v7, v5, LQ2/s;->e:Z

    if-eqz v7, :cond_1

    iget v5, v5, LQ2/s;->b:I

    sub-int/2addr v6, v5

    int-to-long v5, v6

    sub-long/2addr v1, v5

    :cond_1
    :goto_0
    cmp-long v3, v1, v3

    if-lez v3, :cond_2

    iget-object v3, p0, LQ2/q;->b:LQ2/v;

    invoke-interface {v3, v0, v1, v2}, LQ2/v;->d(LQ2/h;J)V

    :cond_2
    return-object p0

    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final b(I)LQ2/i;
    .locals 1

    iget-boolean v0, p0, LQ2/q;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LQ2/q;->c:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->z(I)V

    invoke-virtual {p0}, LQ2/q;->a()LQ2/i;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c()LQ2/z;
    .locals 1

    iget-object v0, p0, LQ2/q;->b:LQ2/v;

    invoke-interface {v0}, LQ2/v;->c()LQ2/z;

    move-result-object v0

    return-object v0
.end method

.method public final close()V
    .locals 6

    iget-object v0, p0, LQ2/q;->b:LQ2/v;

    iget-boolean v1, p0, LQ2/q;->d:Z

    if-nez v1, :cond_3

    :try_start_0
    iget-object v1, p0, LQ2/q;->c:LQ2/h;

    iget-wide v2, v1, LQ2/h;->c:J

    const-wide/16 v4, 0x0

    cmp-long v4, v2, v4

    if-lez v4, :cond_0

    invoke-interface {v0, v1, v2, v3}, LQ2/v;->d(LQ2/h;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_0

    :catchall_0
    move-exception v1

    :goto_0
    :try_start_1
    invoke-interface {v0}, LQ2/v;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    if-nez v1, :cond_1

    move-object v1, v0

    :cond_1
    :goto_1
    const/4 v0, 0x1

    iput-boolean v0, p0, LQ2/q;->d:Z

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    throw v1

    :cond_3
    :goto_2
    return-void
.end method

.method public final d(LQ2/h;J)V
    .locals 1

    const-string v0, "source"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, LQ2/q;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LQ2/q;->c:LQ2/h;

    invoke-virtual {v0, p1, p2, p3}, LQ2/h;->d(LQ2/h;J)V

    invoke-virtual {p0}, LQ2/q;->a()LQ2/i;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final f(I)LQ2/i;
    .locals 1

    iget-boolean v0, p0, LQ2/q;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LQ2/q;->c:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->B(I)V

    invoke-virtual {p0}, LQ2/q;->a()LQ2/i;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final flush()V
    .locals 5

    iget-boolean v0, p0, LQ2/q;->d:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LQ2/q;->c:LQ2/h;

    iget-wide v1, v0, LQ2/h;->c:J

    const-wide/16 v3, 0x0

    cmp-long v3, v1, v3

    iget-object v4, p0, LQ2/q;->b:LQ2/v;

    if-lez v3, :cond_0

    invoke-interface {v4, v0, v1, v2}, LQ2/v;->d(LQ2/h;J)V

    :cond_0
    invoke-interface {v4}, LQ2/v;->flush()V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final i(Ljava/lang/String;)LQ2/i;
    .locals 1

    const-string v0, "string"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, LQ2/q;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LQ2/q;->c:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->D(Ljava/lang/String;)V

    invoke-virtual {p0}, LQ2/q;->a()LQ2/i;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final isOpen()Z
    .locals 1

    iget-boolean v0, p0, LQ2/q;->d:Z

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "buffer("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LQ2/q;->b:LQ2/v;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final write(Ljava/nio/ByteBuffer;)I
    .locals 1

    const-string v0, "source"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, LQ2/q;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LQ2/q;->c:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->write(Ljava/nio/ByteBuffer;)I

    move-result p1

    invoke-virtual {p0}, LQ2/q;->a()LQ2/i;

    return p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
