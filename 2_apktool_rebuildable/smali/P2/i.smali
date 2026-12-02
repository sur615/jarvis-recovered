.class public final LP2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final b:LQ2/q;

.field public final c:Ljava/util/Random;

.field public final d:Z

.field public final e:Z

.field public final f:J

.field public final g:LQ2/h;

.field public final h:LQ2/h;

.field public i:Z

.field public j:LP2/a;

.field public final k:[B

.field public final l:LQ2/g;


# direct methods
.method public constructor <init>(LQ2/q;Ljava/util/Random;ZZJ)V
    .locals 1

    const-string v0, "sink"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP2/i;->b:LQ2/q;

    iput-object p2, p0, LP2/i;->c:Ljava/util/Random;

    iput-boolean p3, p0, LP2/i;->d:Z

    iput-boolean p4, p0, LP2/i;->e:Z

    iput-wide p5, p0, LP2/i;->f:J

    new-instance p2, LQ2/h;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LP2/i;->g:LQ2/h;

    iget-object p1, p1, LQ2/q;->c:LQ2/h;

    iput-object p1, p0, LP2/i;->h:LQ2/h;

    const/4 p1, 0x4

    new-array p1, p1, [B

    iput-object p1, p0, LP2/i;->k:[B

    new-instance p1, LQ2/g;

    invoke-direct {p1}, LQ2/g;-><init>()V

    iput-object p1, p0, LP2/i;->l:LQ2/g;

    return-void
.end method


# virtual methods
.method public final a(ILQ2/k;)V
    .locals 5

    iget-boolean v0, p0, LP2/i;->i:Z

    if-nez v0, :cond_2

    invoke-virtual {p2}, LQ2/k;->c()I

    move-result v0

    int-to-long v1, v0

    const-wide/16 v3, 0x7d

    cmp-long v1, v1, v3

    if-gtz v1, :cond_1

    or-int/lit16 p1, p1, 0x80

    iget-object v1, p0, LP2/i;->h:LQ2/h;

    invoke-virtual {v1, p1}, LQ2/h;->z(I)V

    or-int/lit16 p1, v0, 0x80

    invoke-virtual {v1, p1}, LQ2/h;->z(I)V

    iget-object p1, p0, LP2/i;->k:[B

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v2, p0, LP2/i;->c:Ljava/util/Random;

    invoke-virtual {v2, p1}, Ljava/util/Random;->nextBytes([B)V

    invoke-virtual {v1, p1}, LQ2/h;->x([B)V

    if-lez v0, :cond_0

    iget-wide v2, v1, LQ2/h;->c:J

    invoke-virtual {v1, p2}, LQ2/h;->w(LQ2/k;)V

    iget-object p2, p0, LP2/i;->l:LQ2/g;

    invoke-static {p2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v1, p2}, LQ2/h;->g(LQ2/g;)LQ2/g;

    invoke-virtual {p2, v2, v3}, LQ2/g;->b(J)I

    invoke-static {p2, p1}, LK2/l;->I0(LQ2/g;[B)V

    invoke-virtual {p2}, LQ2/g;->close()V

    :cond_0
    iget-object p1, p0, LP2/i;->b:LQ2/q;

    invoke-virtual {p1}, LQ2/q;->flush()V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Payload size must be less than or equal to 125"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/io/IOException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b(LQ2/k;)V
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-boolean v2, v1, LP2/i;->i:Z

    const-string v3, "closed"

    if-nez v2, :cond_d

    iget-object v2, v1, LP2/i;->g:LQ2/h;

    invoke-virtual {v2, v0}, LQ2/h;->w(LQ2/k;)V

    const-wide/16 v4, 0x0

    iget-boolean v6, v1, LP2/i;->d:Z

    if-eqz v6, :cond_7

    iget-object v0, v0, LQ2/k;->b:[B

    array-length v0, v0

    int-to-long v6, v0

    iget-wide v8, v1, LP2/i;->f:J

    cmp-long v0, v6, v8

    if-ltz v0, :cond_7

    iget-object v0, v1, LP2/i;->j:LP2/a;

    if-nez v0, :cond_0

    new-instance v0, LP2/a;

    iget-boolean v6, v1, LP2/i;->e:Z

    const/4 v7, 0x0

    invoke-direct {v0, v7, v6}, LP2/a;-><init>(IZ)V

    iput-object v0, v1, LP2/i;->j:LP2/a;

    :cond_0
    iget-object v6, v0, LP2/a;->d:LQ2/h;

    iget-wide v7, v6, LQ2/h;->c:J

    cmp-long v7, v7, v4

    if-nez v7, :cond_6

    iget-boolean v7, v0, LP2/a;->c:Z

    if-eqz v7, :cond_1

    iget-object v7, v0, LP2/a;->e:Ljava/lang/Object;

    check-cast v7, Ljava/util/zip/Deflater;

    invoke-virtual {v7}, Ljava/util/zip/Deflater;->reset()V

    :cond_1
    iget-wide v7, v2, LQ2/h;->c:J

    iget-object v0, v0, LP2/a;->f:Ljava/io/Closeable;

    check-cast v0, LI2/f;

    invoke-virtual {v0, v2, v7, v8}, LI2/f;->d(LQ2/h;J)V

    invoke-virtual {v0}, LI2/f;->flush()V

    sget-object v0, LP2/b;->a:LQ2/k;

    iget-wide v7, v6, LQ2/h;->c:J

    iget-object v9, v0, LQ2/k;->b:[B

    array-length v10, v9

    int-to-long v10, v10

    sub-long v10, v7, v10

    array-length v12, v9

    cmp-long v13, v10, v4

    const/4 v14, 0x0

    if-ltz v13, :cond_5

    if-ltz v12, :cond_5

    sub-long/2addr v7, v10

    int-to-long v4, v12

    cmp-long v4, v7, v4

    if-ltz v4, :cond_5

    array-length v4, v9

    if-ge v4, v12, :cond_2

    goto :goto_1

    :cond_2
    move v4, v14

    :goto_0
    if-ge v4, v12, :cond_4

    int-to-long v7, v4

    add-long/2addr v7, v10

    invoke-virtual {v6, v7, v8}, LQ2/h;->b(J)B

    move-result v5

    iget-object v7, v0, LQ2/k;->b:[B

    aget-byte v7, v7, v4

    if-eq v5, v7, :cond_3

    goto :goto_1

    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_4
    iget-wide v4, v6, LQ2/h;->c:J

    const/4 v0, 0x4

    int-to-long v7, v0

    sub-long/2addr v4, v7

    sget-object v0, LQ2/b;->a:LQ2/g;

    invoke-virtual {v6, v0}, LQ2/h;->g(LQ2/g;)LQ2/g;

    move-result-object v7

    :try_start_0
    invoke-virtual {v7, v4, v5}, LQ2/g;->a(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    invoke-static {v7, v0}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    goto :goto_2

    :catchall_0
    move-exception v0

    move-object v2, v0

    :try_start_1
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    move-object v3, v0

    invoke-static {v7, v2}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v3

    :cond_5
    :goto_1
    invoke-virtual {v6, v14}, LQ2/h;->z(I)V

    :goto_2
    iget-wide v4, v6, LQ2/h;->c:J

    invoke-virtual {v2, v6, v4, v5}, LQ2/h;->d(LQ2/h;J)V

    const/16 v0, 0xc1

    goto :goto_3

    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "Failed requirement."

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    const/16 v0, 0x81

    :goto_3
    iget-wide v4, v2, LQ2/h;->c:J

    iget-object v6, v1, LP2/i;->h:LQ2/h;

    invoke-virtual {v6, v0}, LQ2/h;->z(I)V

    const-wide/16 v7, 0x7d

    cmp-long v0, v4, v7

    if-gtz v0, :cond_8

    long-to-int v0, v4

    const/16 v7, 0x80

    or-int/2addr v0, v7

    invoke-virtual {v6, v0}, LQ2/h;->z(I)V

    goto/16 :goto_4

    :cond_8
    const-wide/32 v7, 0xffff

    cmp-long v0, v4, v7

    if-gtz v0, :cond_9

    const/16 v0, 0xfe

    invoke-virtual {v6, v0}, LQ2/h;->z(I)V

    long-to-int v0, v4

    invoke-virtual {v6, v0}, LQ2/h;->C(I)V

    goto :goto_4

    :cond_9
    const/16 v0, 0xff

    invoke-virtual {v6, v0}, LQ2/h;->z(I)V

    const/16 v0, 0x8

    invoke-virtual {v6, v0}, LQ2/h;->u(I)LQ2/s;

    move-result-object v7

    iget v8, v7, LQ2/s;->c:I

    add-int/lit8 v9, v8, 0x1

    const/16 v10, 0x38

    ushr-long v10, v4, v10

    const-wide/16 v12, 0xff

    and-long/2addr v10, v12

    long-to-int v10, v10

    int-to-byte v10, v10

    iget-object v11, v7, LQ2/s;->a:[B

    aput-byte v10, v11, v8

    add-int/lit8 v10, v8, 0x2

    const/16 v14, 0x30

    ushr-long v16, v4, v14

    and-long v0, v16, v12

    long-to-int v0, v0

    int-to-byte v0, v0

    aput-byte v0, v11, v9

    add-int/lit8 v0, v8, 0x3

    const/16 v1, 0x28

    ushr-long v16, v4, v1

    and-long v14, v16, v12

    long-to-int v1, v14

    int-to-byte v1, v1

    aput-byte v1, v11, v10

    add-int/lit8 v1, v8, 0x4

    const/16 v9, 0x20

    ushr-long v9, v4, v9

    and-long/2addr v9, v12

    long-to-int v9, v9

    int-to-byte v9, v9

    aput-byte v9, v11, v0

    add-int/lit8 v0, v8, 0x5

    const/16 v9, 0x18

    ushr-long v9, v4, v9

    and-long/2addr v9, v12

    long-to-int v9, v9

    int-to-byte v9, v9

    aput-byte v9, v11, v1

    add-int/lit8 v1, v8, 0x6

    const/16 v9, 0x10

    ushr-long v9, v4, v9

    and-long/2addr v9, v12

    long-to-int v9, v9

    int-to-byte v9, v9

    aput-byte v9, v11, v0

    add-int/lit8 v0, v8, 0x7

    const/16 v9, 0x8

    ushr-long v14, v4, v9

    and-long/2addr v14, v12

    long-to-int v10, v14

    int-to-byte v10, v10

    aput-byte v10, v11, v1

    add-int/2addr v8, v9

    and-long v9, v4, v12

    long-to-int v1, v9

    int-to-byte v1, v1

    aput-byte v1, v11, v0

    iput v8, v7, LQ2/s;->c:I

    iget-wide v0, v6, LQ2/h;->c:J

    const-wide/16 v7, 0x8

    add-long/2addr v0, v7

    iput-wide v0, v6, LQ2/h;->c:J

    move-object/from16 v1, p0

    :goto_4
    iget-object v0, v1, LP2/i;->k:[B

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v7, v1, LP2/i;->c:Ljava/util/Random;

    invoke-virtual {v7, v0}, Ljava/util/Random;->nextBytes([B)V

    invoke-virtual {v6, v0}, LQ2/h;->x([B)V

    const-wide/16 v7, 0x0

    cmp-long v9, v4, v7

    if-lez v9, :cond_a

    iget-object v9, v1, LP2/i;->l:LQ2/g;

    invoke-static {v9}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v2, v9}, LQ2/h;->g(LQ2/g;)LQ2/g;

    invoke-virtual {v9, v7, v8}, LQ2/g;->b(J)I

    invoke-static {v9, v0}, LK2/l;->I0(LQ2/g;[B)V

    invoke-virtual {v9}, LQ2/g;->close()V

    :cond_a
    invoke-virtual {v6, v2, v4, v5}, LQ2/h;->d(LQ2/h;J)V

    iget-object v0, v1, LP2/i;->b:LQ2/q;

    iget-boolean v2, v0, LQ2/q;->d:Z

    if-nez v2, :cond_c

    iget-object v2, v0, LQ2/q;->c:LQ2/h;

    iget-wide v3, v2, LQ2/h;->c:J

    const-wide/16 v5, 0x0

    cmp-long v5, v3, v5

    if-lez v5, :cond_b

    iget-object v0, v0, LQ2/q;->b:LQ2/v;

    invoke-interface {v0, v2, v3, v4}, LQ2/v;->d(LQ2/h;J)V

    :cond_b
    return-void

    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    new-instance v0, Ljava/io/IOException;

    invoke-direct {v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, LP2/i;->j:LP2/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LP2/a;->close()V

    :cond_0
    return-void
.end method
