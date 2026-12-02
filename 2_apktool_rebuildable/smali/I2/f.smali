.class public final LI2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/v;


# instance fields
.field public final synthetic b:I

.field public c:Z

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LG2/p;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LI2/f;->b:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI2/f;->e:Ljava/lang/Object;

    .line 5
    new-instance v0, LQ2/l;

    .line 6
    iget-object p1, p1, LG2/p;->e:Ljava/lang/Object;

    check-cast p1, LQ2/q;

    .line 7
    iget-object p1, p1, LQ2/q;->b:LQ2/v;

    .line 8
    invoke-interface {p1}, LQ2/v;->c()LQ2/z;

    move-result-object p1

    .line 9
    invoke-direct {v0, p1}, LQ2/l;-><init>(LQ2/z;)V

    iput-object v0, p0, LI2/f;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LQ2/h;Ljava/util/zip/Deflater;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LI2/f;->b:I

    .line 1
    new-instance v0, LQ2/q;

    invoke-direct {v0, p1}, LQ2/q;-><init>(LQ2/v;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object v0, p0, LI2/f;->d:Ljava/lang/Object;

    iput-object p2, p0, LI2/f;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 8

    iget-object v0, p0, LI2/f;->d:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    iget-object v1, v0, LQ2/q;->c:LQ2/h;

    :cond_0
    :goto_0
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LQ2/h;->u(I)LQ2/s;

    move-result-object v2

    iget-object v3, p0, LI2/f;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/zip/Deflater;

    iget-object v4, v2, LQ2/s;->a:[B

    if-eqz p1, :cond_1

    :try_start_0
    iget v5, v2, LQ2/s;->c:I

    rsub-int v6, v5, 0x2000

    const/4 v7, 0x2

    invoke-virtual {v3, v4, v5, v6, v7}, Ljava/util/zip/Deflater;->deflate([BIII)I

    move-result v4

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    iget v5, v2, LQ2/s;->c:I

    rsub-int v6, v5, 0x2000

    invoke-virtual {v3, v4, v5, v6}, Ljava/util/zip/Deflater;->deflate([BII)I

    move-result v4
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_1
    if-lez v4, :cond_2

    iget v3, v2, LQ2/s;->c:I

    add-int/2addr v3, v4

    iput v3, v2, LQ2/s;->c:I

    iget-wide v2, v1, LQ2/h;->c:J

    int-to-long v4, v4

    add-long/2addr v2, v4

    iput-wide v2, v1, LQ2/h;->c:J

    invoke-virtual {v0}, LQ2/q;->a()LQ2/i;

    goto :goto_0

    :cond_2
    invoke-virtual {v3}, Ljava/util/zip/Deflater;->needsInput()Z

    move-result v3

    if-eqz v3, :cond_0

    iget p1, v2, LQ2/s;->b:I

    iget v0, v2, LQ2/s;->c:I

    if-ne p1, v0, :cond_3

    invoke-virtual {v2}, LQ2/s;->a()LQ2/s;

    move-result-object p1

    iput-object p1, v1, LQ2/h;->b:LQ2/s;

    invoke-static {v2}, LQ2/t;->a(LQ2/s;)V

    :cond_3
    return-void

    :goto_2
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Deflater already closed"

    invoke-direct {v0, v1, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final c()LQ2/z;
    .locals 1

    iget v0, p0, LI2/f;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LI2/f;->d:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    iget-object v0, v0, LQ2/q;->b:LQ2/v;

    invoke-interface {v0}, LQ2/v;->c()LQ2/z;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LI2/f;->d:Ljava/lang/Object;

    check-cast v0, LQ2/l;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final close()V
    .locals 4

    iget v0, p0, LI2/f;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LI2/f;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/zip/Deflater;

    iget-boolean v1, p0, LI2/f;->c:Z

    if-eqz v1, :cond_0

    goto :goto_3

    :cond_0
    :try_start_0
    invoke-virtual {v0}, Ljava/util/zip/Deflater;->finish()V

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, LI2/f;->a(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    goto :goto_0

    :catchall_0
    move-exception v1

    :goto_0
    :try_start_1
    invoke-virtual {v0}, Ljava/util/zip/Deflater;->end()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    if-nez v1, :cond_1

    move-object v1, v0

    :cond_1
    :goto_1
    :try_start_2
    iget-object v0, p0, LI2/f;->d:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    invoke-virtual {v0}, LQ2/q;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    if-nez v1, :cond_2

    move-object v1, v0

    :cond_2
    :goto_2
    const/4 v0, 0x1

    iput-boolean v0, p0, LI2/f;->c:Z

    if-nez v1, :cond_3

    :goto_3
    return-void

    :cond_3
    throw v1

    :pswitch_0
    iget-boolean v0, p0, LI2/f;->c:Z

    if-eqz v0, :cond_4

    goto :goto_4

    :cond_4
    const/4 v0, 0x1

    iput-boolean v0, p0, LI2/f;->c:Z

    iget-object v0, p0, LI2/f;->e:Ljava/lang/Object;

    check-cast v0, LG2/p;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, LI2/f;->d:Ljava/lang/Object;

    check-cast v1, LQ2/l;

    iget-object v2, v1, LQ2/l;->e:LQ2/z;

    sget-object v3, LQ2/z;->d:LQ2/y;

    iput-object v3, v1, LQ2/l;->e:LQ2/z;

    invoke-virtual {v2}, LQ2/z;->a()LQ2/z;

    invoke-virtual {v2}, LQ2/z;->b()LQ2/z;

    const/4 v1, 0x3

    iput v1, v0, LG2/p;->a:I

    :goto_4
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d(LQ2/h;J)V
    .locals 10

    iget-object v0, p0, LI2/f;->e:Ljava/lang/Object;

    const-wide/16 v1, 0x0

    iget v3, p0, LI2/f;->b:I

    packed-switch v3, :pswitch_data_0

    iget-wide v4, p1, LQ2/h;->c:J

    const-wide/16 v6, 0x0

    move-wide v8, p2

    invoke-static/range {v4 .. v9}, LQ2/b;->d(JJJ)V

    :goto_0
    cmp-long v3, p2, v1

    if-lez v3, :cond_1

    iget-object v3, p1, LQ2/h;->b:LQ2/s;

    invoke-static {v3}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget v4, v3, LQ2/s;->c:I

    iget v5, v3, LQ2/s;->b:I

    sub-int/2addr v4, v5

    int-to-long v4, v4

    invoke-static {p2, p3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v4

    long-to-int v4, v4

    iget v5, v3, LQ2/s;->b:I

    move-object v6, v0

    check-cast v6, Ljava/util/zip/Deflater;

    iget-object v7, v3, LQ2/s;->a:[B

    invoke-virtual {v6, v7, v5, v4}, Ljava/util/zip/Deflater;->setInput([BII)V

    const/4 v5, 0x0

    invoke-virtual {p0, v5}, LI2/f;->a(Z)V

    iget-wide v5, p1, LQ2/h;->c:J

    int-to-long v7, v4

    sub-long/2addr v5, v7

    iput-wide v5, p1, LQ2/h;->c:J

    iget v5, v3, LQ2/s;->b:I

    add-int/2addr v5, v4

    iput v5, v3, LQ2/s;->b:I

    iget v4, v3, LQ2/s;->c:I

    if-ne v5, v4, :cond_0

    invoke-virtual {v3}, LQ2/s;->a()LQ2/s;

    move-result-object v4

    iput-object v4, p1, LQ2/h;->b:LQ2/s;

    invoke-static {v3}, LQ2/t;->a(LQ2/s;)V

    :cond_0
    sub-long/2addr p2, v7

    goto :goto_0

    :cond_1
    return-void

    :pswitch_0
    iget-boolean v3, p0, LI2/f;->c:Z

    if-nez v3, :cond_3

    iget-wide v3, p1, LQ2/h;->c:J

    sget-object v5, LD2/c;->a:[B

    cmp-long v5, p2, v1

    if-ltz v5, :cond_2

    cmp-long v1, v1, v3

    if-gtz v1, :cond_2

    cmp-long v1, v3, p2

    if-ltz v1, :cond_2

    check-cast v0, LG2/p;

    iget-object v0, v0, LG2/p;->e:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    invoke-virtual {v0, p1, p2, p3}, LQ2/q;->d(LQ2/h;J)V

    return-void

    :cond_2
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final flush()V
    .locals 1

    iget v0, p0, LI2/f;->b:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LI2/f;->a(Z)V

    iget-object v0, p0, LI2/f;->d:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    invoke-virtual {v0}, LQ2/q;->flush()V

    return-void

    :pswitch_0
    iget-boolean v0, p0, LI2/f;->c:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LI2/f;->e:Ljava/lang/Object;

    check-cast v0, LG2/p;

    iget-object v0, v0, LG2/p;->e:Ljava/lang/Object;

    check-cast v0, LQ2/q;

    invoke-virtual {v0}, LQ2/q;->flush()V

    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, LI2/f;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DeflaterSink("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LI2/f;->d:Ljava/lang/Object;

    check-cast v1, LQ2/q;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
