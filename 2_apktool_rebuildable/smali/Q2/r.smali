.class public final LQ2/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/j;


# instance fields
.field public final b:LQ2/x;

.field public final c:LQ2/h;

.field public d:Z


# direct methods
.method public constructor <init>(LQ2/x;)V
    .locals 1

    const-string v0, "source"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ2/r;->b:LQ2/x;

    new-instance p1, LQ2/h;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ2/r;->c:LQ2/h;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 4

    iget-boolean v0, p0, LQ2/r;->d:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    invoke-virtual {v0}, LQ2/h;->a()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, LQ2/r;->b:LQ2/x;

    const-wide/16 v2, 0x2000

    invoke-interface {v1, v0, v2, v3}, LQ2/x;->e(LQ2/h;J)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final b(JJB)J
    .locals 20

    move-object/from16 v0, p0

    move-wide/from16 v1, p3

    move/from16 v3, p5

    iget-boolean v4, v0, LQ2/r;->d:Z

    if-nez v4, :cond_11

    const-wide/16 v4, 0x0

    cmp-long v6, v4, v1

    if-gtz v6, :cond_10

    :goto_0
    cmp-long v6, v4, v1

    if-gez v6, :cond_f

    iget-object v6, v0, LQ2/r;->c:LQ2/h;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v9, 0x0

    cmp-long v11, v9, v4

    if-gtz v11, :cond_e

    cmp-long v11, v4, v1

    if-gtz v11, :cond_e

    iget-wide v11, v6, LQ2/h;->c:J

    cmp-long v13, v1, v11

    if-lez v13, :cond_0

    move-wide v13, v11

    goto :goto_1

    :cond_0
    move-wide v13, v1

    :goto_1
    cmp-long v15, v4, v13

    const-wide/16 v16, -0x1

    if-nez v15, :cond_2

    :cond_1
    :goto_2
    const-wide/16 v0, -0x1

    goto/16 :goto_9

    :cond_2
    iget-object v15, v6, LQ2/h;->b:LQ2/s;

    if-nez v15, :cond_3

    goto :goto_2

    :cond_3
    sub-long v18, v11, v4

    cmp-long v18, v18, v4

    if-gez v18, :cond_7

    :goto_3
    cmp-long v9, v11, v4

    if-lez v9, :cond_4

    iget-object v15, v15, LQ2/s;->g:LQ2/s;

    invoke-static {v15}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget v9, v15, LQ2/s;->c:I

    iget v10, v15, LQ2/s;->b:I

    sub-int/2addr v9, v10

    int-to-long v9, v9

    sub-long/2addr v11, v9

    goto :goto_3

    :cond_4
    move-wide v9, v4

    :goto_4
    cmp-long v18, v11, v13

    if-gez v18, :cond_1

    iget v7, v15, LQ2/s;->c:I

    int-to-long v7, v7

    iget v0, v15, LQ2/s;->b:I

    int-to-long v0, v0

    add-long/2addr v0, v13

    sub-long/2addr v0, v11

    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    long-to-int v0, v0

    iget v1, v15, LQ2/s;->b:I

    int-to-long v1, v1

    add-long/2addr v1, v9

    sub-long/2addr v1, v11

    long-to-int v1, v1

    :goto_5
    if-ge v1, v0, :cond_6

    iget-object v2, v15, LQ2/s;->a:[B

    aget-byte v2, v2, v1

    if-ne v2, v3, :cond_5

    iget v0, v15, LQ2/s;->b:I

    sub-int/2addr v1, v0

    int-to-long v0, v1

    add-long v16, v0, v11

    goto :goto_2

    :cond_5
    add-int/lit8 v1, v1, 0x1

    goto :goto_5

    :cond_6
    iget v0, v15, LQ2/s;->c:I

    iget v1, v15, LQ2/s;->b:I

    sub-int/2addr v0, v1

    int-to-long v0, v0

    add-long v9, v11, v0

    iget-object v15, v15, LQ2/s;->f:LQ2/s;

    invoke-static {v15}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    move-object/from16 v0, p0

    move-wide/from16 v1, p3

    move-wide v11, v9

    goto :goto_4

    :cond_7
    :goto_6
    iget v0, v15, LQ2/s;->c:I

    iget v1, v15, LQ2/s;->b:I

    sub-int/2addr v0, v1

    int-to-long v0, v0

    add-long/2addr v0, v9

    cmp-long v2, v0, v4

    if-gtz v2, :cond_8

    iget-object v15, v15, LQ2/s;->f:LQ2/s;

    invoke-static {v15}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    move-wide v9, v0

    goto :goto_6

    :cond_8
    move-wide v0, v4

    :goto_7
    cmp-long v2, v9, v13

    if-gez v2, :cond_1

    iget v2, v15, LQ2/s;->c:I

    int-to-long v7, v2

    iget v2, v15, LQ2/s;->b:I

    int-to-long v11, v2

    add-long/2addr v11, v13

    sub-long/2addr v11, v9

    invoke-static {v7, v8, v11, v12}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v7

    long-to-int v2, v7

    iget v7, v15, LQ2/s;->b:I

    int-to-long v7, v7

    add-long/2addr v7, v0

    sub-long/2addr v7, v9

    long-to-int v0, v7

    :goto_8
    if-ge v0, v2, :cond_a

    iget-object v1, v15, LQ2/s;->a:[B

    aget-byte v1, v1, v0

    if-ne v1, v3, :cond_9

    iget v1, v15, LQ2/s;->b:I

    sub-int/2addr v0, v1

    int-to-long v0, v0

    add-long v16, v0, v9

    goto/16 :goto_2

    :cond_9
    add-int/lit8 v0, v0, 0x1

    goto :goto_8

    :cond_a
    iget v0, v15, LQ2/s;->c:I

    iget v1, v15, LQ2/s;->b:I

    sub-int/2addr v0, v1

    int-to-long v0, v0

    add-long/2addr v0, v9

    iget-object v15, v15, LQ2/s;->f:LQ2/s;

    invoke-static {v15}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    move-wide v9, v0

    goto :goto_7

    :goto_9
    cmp-long v2, v16, v0

    if-eqz v2, :cond_b

    move-object/from16 v2, p0

    move-wide/from16 v7, v16

    goto :goto_b

    :cond_b
    iget-wide v7, v6, LQ2/h;->c:J

    move-wide/from16 v9, p3

    cmp-long v2, v7, v9

    if-gez v2, :cond_d

    move-object/from16 v2, p0

    iget-object v11, v2, LQ2/r;->b:LQ2/x;

    const-wide/16 v12, 0x2000

    invoke-interface {v11, v6, v12, v13}, LQ2/x;->e(LQ2/h;J)J

    move-result-wide v11

    cmp-long v6, v11, v0

    if-nez v6, :cond_c

    goto :goto_a

    :cond_c
    invoke-static {v4, v5, v7, v8}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    move-object v0, v2

    move-wide v1, v9

    goto/16 :goto_0

    :cond_d
    move-object/from16 v2, p0

    :goto_a
    move-wide v7, v0

    goto :goto_b

    :cond_e
    move-wide v9, v1

    move-object v2, v0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "size="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v6, v6, LQ2/h;->c:J

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, " fromIndex="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, " toIndex="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_f
    move-object v2, v0

    const-wide/16 v0, -0x1

    goto :goto_a

    :goto_b
    return-wide v7

    :cond_10
    move-wide v9, v1

    move-object v2, v0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "fromIndex=0 toIndex="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_11
    move-object v2, v0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c()LQ2/z;
    .locals 1

    iget-object v0, p0, LQ2/r;->b:LQ2/x;

    invoke-interface {v0}, LQ2/x;->c()LQ2/z;

    move-result-object v0

    return-object v0
.end method

.method public final close()V
    .locals 3

    iget-boolean v0, p0, LQ2/r;->d:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LQ2/r;->d:Z

    iget-object v0, p0, LQ2/r;->b:LQ2/x;

    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    iget-wide v1, v0, LQ2/h;->c:J

    invoke-virtual {v0, v1, v2}, LQ2/h;->s(J)V

    :cond_0
    return-void
.end method

.method public final e(LQ2/h;J)J
    .locals 5

    const-string v0, "sink"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-wide/16 v0, 0x0

    cmp-long v2, p2, v0

    if-ltz v2, :cond_2

    iget-boolean v2, p0, LQ2/r;->d:Z

    if-nez v2, :cond_1

    iget-object v2, p0, LQ2/r;->c:LQ2/h;

    iget-wide v3, v2, LQ2/h;->c:J

    cmp-long v0, v3, v0

    if-nez v0, :cond_0

    iget-object v0, p0, LQ2/r;->b:LQ2/x;

    const-wide/16 v3, 0x2000

    invoke-interface {v0, v2, v3, v4}, LQ2/x;->e(LQ2/h;J)J

    move-result-wide v0

    const-wide/16 v3, -0x1

    cmp-long v0, v0, v3

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v0, v2, LQ2/h;->c:J

    invoke-static {p2, p3, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p2

    invoke-virtual {v2, p1, p2, p3}, LQ2/h;->e(LQ2/h;J)J

    move-result-wide v3

    :goto_0
    return-wide v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "byteCount < 0: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final f()B
    .locals 2

    const-wide/16 v0, 0x1

    invoke-virtual {p0, v0, v1}, LQ2/r;->r(J)V

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    invoke-virtual {v0}, LQ2/h;->k()B

    move-result v0

    return v0
.end method

.method public final g(J)LQ2/k;
    .locals 1

    invoke-virtual {p0, p1, p2}, LQ2/r;->r(J)V

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    invoke-virtual {v0, p1, p2}, LQ2/h;->m(J)LQ2/k;

    move-result-object p1

    return-object p1
.end method

.method public final h(LQ2/p;)I
    .locals 6

    const-string v0, "options"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, LQ2/r;->d:Z

    if-nez v0, :cond_3

    :cond_0
    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    const/4 v1, 0x1

    invoke-static {v0, p1, v1}, LR2/a;->b(LQ2/h;LQ2/p;Z)I

    move-result v1

    const/4 v2, -0x2

    const/4 v3, -0x1

    if-eq v1, v2, :cond_2

    if-eq v1, v3, :cond_1

    iget-object p1, p1, LQ2/p;->b:[LQ2/k;

    aget-object p1, p1, v1

    invoke-virtual {p1}, LQ2/k;->c()I

    move-result p1

    int-to-long v2, p1

    invoke-virtual {v0, v2, v3}, LQ2/h;->s(J)V

    goto :goto_1

    :cond_1
    :goto_0
    move v1, v3

    goto :goto_1

    :cond_2
    iget-object v1, p0, LQ2/r;->b:LQ2/x;

    const-wide/16 v4, 0x2000

    invoke-interface {v1, v0, v4, v5}, LQ2/x;->e(LQ2/h;J)J

    move-result-wide v0

    const-wide/16 v4, -0x1

    cmp-long v0, v0, v4

    if-nez v0, :cond_0

    goto :goto_0

    :goto_1
    return v1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final isOpen()Z
    .locals 1

    iget-boolean v0, p0, LQ2/r;->d:Z

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final j(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    iget-object v1, p0, LQ2/r;->b:LQ2/x;

    invoke-virtual {v0, v1}, LQ2/h;->y(LQ2/x;)V

    iget-wide v1, v0, LQ2/h;->c:J

    invoke-virtual {v0, v1, v2, p1}, LQ2/h;->q(JLjava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final k(LQ2/h;J)V
    .locals 4

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    :try_start_0
    invoke-virtual {p0, p2, p3}, LQ2/r;->r(J)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    iget-wide v1, v0, LQ2/h;->c:J

    cmp-long v3, v1, p2

    if-ltz v3, :cond_0

    invoke-virtual {p1, v0, p2, p3}, LQ2/h;->d(LQ2/h;J)V

    return-void

    :cond_0
    invoke-virtual {p1, v0, v1, v2}, LQ2/h;->d(LQ2/h;J)V

    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :catch_0
    move-exception p2

    invoke-virtual {p1, v0}, LQ2/h;->y(LQ2/x;)V

    throw p2
.end method

.method public final l()J
    .locals 24

    move-object/from16 v0, p0

    const-string v2, "Expected leading [0-9a-fA-F] character but was 0x"

    const/16 v3, 0x46

    const/16 v4, 0x41

    const/16 v5, 0x66

    const/16 v6, 0x61

    const/16 v7, 0x39

    const/16 v8, 0x30

    const/4 v9, 0x1

    const-wide/16 v10, 0x1

    invoke-virtual {v0, v10, v11}, LQ2/r;->r(J)V

    const/4 v11, 0x0

    :goto_0
    add-int/lit8 v12, v11, 0x1

    int-to-long v13, v12

    invoke-virtual {v0, v13, v14}, LQ2/r;->q(J)Z

    move-result v13

    iget-object v14, v0, LQ2/r;->c:LQ2/h;

    if-eqz v13, :cond_5

    int-to-long v9, v11

    invoke-virtual {v14, v9, v10}, LQ2/h;->b(J)B

    move-result v9

    if-lt v9, v8, :cond_0

    if-le v9, v7, :cond_2

    :cond_0
    if-lt v9, v6, :cond_1

    if-le v9, v5, :cond_2

    :cond_1
    if-lt v9, v4, :cond_3

    if-le v9, v3, :cond_2

    goto :goto_1

    :cond_2
    move v11, v12

    const/4 v9, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    if-eqz v11, :cond_4

    goto :goto_2

    :cond_4
    new-instance v1, Ljava/lang/NumberFormatException;

    const/16 v3, 0x10

    invoke-static {v3}, LS2/a;->h(I)V

    invoke-static {v3}, LS2/a;->h(I)V

    invoke-static {v9, v3}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    move-result-object v3

    const-string v4, "toString(this, checkRadix(radix))"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_5
    :goto_2
    iget-wide v9, v14, LQ2/h;->c:J

    const-wide/16 v11, 0x0

    cmp-long v9, v9, v11

    if-eqz v9, :cond_f

    move-wide v9, v11

    const/16 v16, 0x0

    const/16 v17, 0x0

    :goto_3
    iget-object v13, v14, LQ2/h;->b:LQ2/s;

    invoke-static {v13}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget v15, v13, LQ2/s;->b:I

    iget v1, v13, LQ2/s;->c:I

    move/from16 v19, v16

    :goto_4
    if-ge v15, v1, :cond_b

    iget-object v11, v13, LQ2/s;->a:[B

    aget-byte v11, v11, v15

    if-lt v11, v8, :cond_6

    if-gt v11, v7, :cond_6

    add-int/lit8 v12, v11, -0x30

    goto :goto_5

    :cond_6
    if-lt v11, v6, :cond_7

    if-gt v11, v5, :cond_7

    add-int/lit8 v12, v11, -0x57

    goto :goto_5

    :cond_7
    if-lt v11, v4, :cond_9

    if-gt v11, v3, :cond_9

    add-int/lit8 v12, v11, -0x37

    :goto_5
    const-wide/high16 v22, -0x1000000000000000L    # -3.105036184601418E231

    and-long v22, v9, v22

    const-wide/16 v20, 0x0

    cmp-long v16, v22, v20

    if-nez v16, :cond_8

    const/16 v16, 0x4

    shl-long v9, v9, v16

    int-to-long v11, v12

    or-long/2addr v9, v11

    const/4 v11, 0x1

    add-int/2addr v15, v11

    move/from16 v12, v19

    add-int/lit8 v19, v12, 0x1

    move-wide/from16 v11, v20

    goto :goto_4

    :cond_8
    new-instance v1, LQ2/h;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v9, v10}, LQ2/h;->A(J)V

    invoke-virtual {v1, v11}, LQ2/h;->z(I)V

    new-instance v2, Ljava/lang/NumberFormatException;

    invoke-virtual {v1}, LQ2/h;->r()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Number too large: "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_9
    move/from16 v12, v19

    const-wide/16 v20, 0x0

    if-eqz v12, :cond_a

    const/4 v11, 0x0

    const/16 v16, 0x1

    const/16 v17, 0x1

    :goto_6
    const/16 v18, 0x4

    goto :goto_7

    :cond_a
    new-instance v1, Ljava/lang/NumberFormatException;

    sget-object v3, LR2/b;->a:[C

    const/16 v18, 0x4

    shr-int/lit8 v4, v11, 0x4

    and-int/lit8 v4, v4, 0xf

    aget-char v4, v3, v4

    and-int/lit8 v5, v11, 0xf

    aget-char v3, v3, v5

    const/4 v5, 0x2

    new-array v5, v5, [C

    const/4 v11, 0x0

    aput-char v4, v5, v11

    const/16 v16, 0x1

    aput-char v3, v5, v16

    new-instance v3, Ljava/lang/String;

    invoke-direct {v3, v5}, Ljava/lang/String;-><init>([C)V

    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_b
    move-wide/from16 v20, v11

    move/from16 v12, v19

    const/4 v11, 0x0

    const/16 v16, 0x1

    goto :goto_6

    :goto_7
    if-ne v15, v1, :cond_c

    invoke-virtual {v13}, LQ2/s;->a()LQ2/s;

    move-result-object v1

    iput-object v1, v14, LQ2/h;->b:LQ2/s;

    invoke-static {v13}, LQ2/t;->a(LQ2/s;)V

    goto :goto_8

    :cond_c
    iput v15, v13, LQ2/s;->b:I

    :goto_8
    if-nez v17, :cond_e

    iget-object v1, v14, LQ2/h;->b:LQ2/s;

    if-nez v1, :cond_d

    goto :goto_9

    :cond_d
    move/from16 v16, v12

    move-wide/from16 v11, v20

    goto/16 :goto_3

    :cond_e
    :goto_9
    iget-wide v1, v14, LQ2/h;->c:J

    int-to-long v3, v12

    sub-long/2addr v1, v3

    iput-wide v1, v14, LQ2/h;->c:J

    return-wide v9

    :cond_f
    new-instance v1, Ljava/io/EOFException;

    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    throw v1
.end method

.method public final m()I
    .locals 2

    const-wide/16 v0, 0x4

    invoke-virtual {p0, v0, v1}, LQ2/r;->r(J)V

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    invoke-virtual {v0}, LQ2/h;->o()I

    move-result v0

    return v0
.end method

.method public final n()I
    .locals 3

    const-wide/16 v0, 0x4

    invoke-virtual {p0, v0, v1}, LQ2/r;->r(J)V

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    invoke-virtual {v0}, LQ2/h;->o()I

    move-result v0

    const/high16 v1, -0x1000000

    and-int/2addr v1, v0

    ushr-int/lit8 v1, v1, 0x18

    const/high16 v2, 0xff0000

    and-int/2addr v2, v0

    ushr-int/lit8 v2, v2, 0x8

    or-int/2addr v1, v2

    const v2, 0xff00

    and-int/2addr v2, v0

    shl-int/lit8 v2, v2, 0x8

    or-int/2addr v1, v2

    and-int/lit16 v0, v0, 0xff

    shl-int/lit8 v0, v0, 0x18

    or-int/2addr v0, v1

    return v0
.end method

.method public final o()S
    .locals 2

    const-wide/16 v0, 0x2

    invoke-virtual {p0, v0, v1}, LQ2/r;->r(J)V

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    invoke-virtual {v0}, LQ2/h;->p()S

    move-result v0

    return v0
.end method

.method public final p(J)Ljava/lang/String;
    .locals 15

    move-object v6, p0

    move-wide/from16 v7, p1

    const-wide/16 v0, 0x0

    cmp-long v0, v7, v0

    if-ltz v0, :cond_6

    const-wide v9, 0x7fffffffffffffffL

    cmp-long v0, v7, v9

    const-wide/16 v11, 0x1

    if-nez v0, :cond_0

    move-wide v13, v9

    goto :goto_0

    :cond_0
    add-long v0, v7, v11

    move-wide v13, v0

    :goto_0
    const/16 v5, 0xa

    const-wide/16 v1, 0x0

    move-object v0, p0

    move-wide v3, v13

    invoke-virtual/range {v0 .. v5}, LQ2/r;->b(JJB)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long v2, v0, v2

    iget-object v3, v6, LQ2/r;->c:LQ2/h;

    if-eqz v2, :cond_1

    invoke-static {v3, v0, v1}, LR2/a;->a(LQ2/h;J)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    cmp-long v0, v13, v9

    if-gez v0, :cond_2

    invoke-virtual {p0, v13, v14}, LQ2/r;->q(J)Z

    move-result v0

    if-eqz v0, :cond_2

    sub-long v0, v13, v11

    invoke-virtual {v3, v0, v1}, LQ2/h;->b(J)B

    move-result v0

    const/16 v1, 0xd

    if-ne v0, v1, :cond_2

    add-long/2addr v11, v13

    invoke-virtual {p0, v11, v12}, LQ2/r;->q(J)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v3, v13, v14}, LQ2/h;->b(J)B

    move-result v0

    const/16 v1, 0xa

    if-ne v0, v1, :cond_2

    invoke-static {v3, v13, v14}, LR2/a;->a(LQ2/h;J)Ljava/lang/String;

    move-result-object v0

    :goto_1
    return-object v0

    :cond_2
    new-instance v0, LQ2/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-wide v1, v3, LQ2/h;->c:J

    const/16 v4, 0x20

    int-to-long v4, v4

    invoke-static {v4, v5, v1, v2}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v1

    const-wide/16 v4, 0x0

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v9, "out"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-wide v9, v3, LQ2/h;->c:J

    move-wide v11, v4

    move-wide v13, v1

    invoke-static/range {v9 .. v14}, LQ2/b;->d(JJJ)V

    const-wide/16 v9, 0x0

    cmp-long v11, v1, v9

    if-eqz v11, :cond_5

    iget-wide v11, v0, LQ2/h;->c:J

    add-long/2addr v11, v1

    iput-wide v11, v0, LQ2/h;->c:J

    iget-object v11, v3, LQ2/h;->b:LQ2/s;

    :goto_2
    invoke-static {v11}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget v12, v11, LQ2/s;->c:I

    iget v13, v11, LQ2/s;->b:I

    sub-int/2addr v12, v13

    int-to-long v12, v12

    cmp-long v14, v4, v12

    if-ltz v14, :cond_3

    sub-long/2addr v4, v12

    iget-object v11, v11, LQ2/s;->f:LQ2/s;

    goto :goto_2

    :cond_3
    :goto_3
    cmp-long v12, v1, v9

    if-lez v12, :cond_5

    invoke-static {v11}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v11}, LQ2/s;->c()LQ2/s;

    move-result-object v12

    iget v13, v12, LQ2/s;->b:I

    long-to-int v4, v4

    add-int/2addr v13, v4

    iput v13, v12, LQ2/s;->b:I

    long-to-int v4, v1

    add-int/2addr v13, v4

    iget v4, v12, LQ2/s;->c:I

    invoke-static {v13, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    iput v4, v12, LQ2/s;->c:I

    iget-object v4, v0, LQ2/h;->b:LQ2/s;

    if-nez v4, :cond_4

    iput-object v12, v12, LQ2/s;->g:LQ2/s;

    iput-object v12, v12, LQ2/s;->f:LQ2/s;

    iput-object v12, v0, LQ2/h;->b:LQ2/s;

    goto :goto_4

    :cond_4
    iget-object v4, v4, LQ2/s;->g:LQ2/s;

    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v4, v12}, LQ2/s;->b(LQ2/s;)V

    :goto_4
    iget v4, v12, LQ2/s;->c:I

    iget v5, v12, LQ2/s;->b:I

    sub-int/2addr v4, v5

    int-to-long v4, v4

    sub-long/2addr v1, v4

    iget-object v11, v11, LQ2/s;->f:LQ2/s;

    move-wide v4, v9

    goto :goto_3

    :cond_5
    new-instance v1, Ljava/io/EOFException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "\\n not found: limit="

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v3, v3, LQ2/h;->c:J

    invoke-static {v3, v4, v7, v8}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, " content="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, v0, LQ2/h;->c:J

    invoke-virtual {v0, v3, v4}, LQ2/h;->m(J)LQ2/k;

    move-result-object v0

    invoke-virtual {v0}, LQ2/k;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x2026

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "limit < 0: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final q(J)Z
    .locals 4

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_3

    iget-boolean v0, p0, LQ2/r;->d:Z

    if-nez v0, :cond_2

    :cond_0
    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    iget-wide v1, v0, LQ2/h;->c:J

    cmp-long v1, v1, p1

    if-gez v1, :cond_1

    iget-object v1, p0, LQ2/r;->b:LQ2/x;

    const-wide/16 v2, 0x2000

    invoke-interface {v1, v0, v2, v3}, LQ2/x;->e(LQ2/h;J)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    :goto_0
    return p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "byteCount < 0: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final r(J)V
    .locals 0

    invoke-virtual {p0, p1, p2}, LQ2/r;->q(J)Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1
.end method

.method public final read(Ljava/nio/ByteBuffer;)I
    .locals 5

    const-string v0, "sink"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LQ2/r;->c:LQ2/h;

    iget-wide v1, v0, LQ2/h;->c:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-nez v1, :cond_0

    iget-object v1, p0, LQ2/r;->b:LQ2/x;

    const-wide/16 v2, 0x2000

    invoke-interface {v1, v0, v2, v3}, LQ2/x;->e(LQ2/h;J)J

    move-result-wide v1

    const-wide/16 v3, -0x1

    cmp-long v1, v1, v3

    if-nez v1, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    invoke-virtual {v0, p1}, LQ2/h;->read(Ljava/nio/ByteBuffer;)I

    move-result p1

    return p1
.end method

.method public final s(J)V
    .locals 5

    iget-boolean v0, p0, LQ2/r;->d:Z

    if-nez v0, :cond_3

    :goto_0
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-lez v2, :cond_2

    iget-object v2, p0, LQ2/r;->c:LQ2/h;

    iget-wide v3, v2, LQ2/h;->c:J

    cmp-long v0, v3, v0

    if-nez v0, :cond_1

    iget-object v0, p0, LQ2/r;->b:LQ2/x;

    const-wide/16 v3, 0x2000

    invoke-interface {v0, v2, v3, v4}, LQ2/x;->e(LQ2/h;J)J

    move-result-wide v0

    const-wide/16 v3, -0x1

    cmp-long v0, v0, v3

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_1
    :goto_1
    iget-wide v0, v2, LQ2/h;->c:J

    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    invoke-virtual {v2, v0, v1}, LQ2/h;->s(J)V

    sub-long/2addr p1, v0

    goto :goto_0

    :cond_2
    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "buffer("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LQ2/r;->b:LQ2/x;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
