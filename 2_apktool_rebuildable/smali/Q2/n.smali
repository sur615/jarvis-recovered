.class public final LQ2/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/x;


# instance fields
.field public final b:LQ2/r;

.field public final c:Ljava/util/zip/Inflater;

.field public d:I

.field public e:Z


# direct methods
.method public constructor <init>(LQ2/r;Ljava/util/zip/Inflater;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ2/n;->b:LQ2/r;

    iput-object p2, p0, LQ2/n;->c:Ljava/util/zip/Inflater;

    return-void
.end method


# virtual methods
.method public final a(LQ2/h;J)J
    .locals 7

    iget-object v0, p0, LQ2/n;->c:Ljava/util/zip/Inflater;

    const-string v1, "sink"

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-wide/16 v1, 0x0

    cmp-long v3, p2, v1

    if-ltz v3, :cond_7

    iget-boolean v4, p0, LQ2/n;->e:Z

    if-nez v4, :cond_6

    if-nez v3, :cond_0

    return-wide v1

    :cond_0
    const/4 v3, 0x1

    :try_start_0
    invoke-virtual {p1, v3}, LQ2/h;->u(I)LQ2/s;

    move-result-object v3

    iget v4, v3, LQ2/s;->c:I

    rsub-int v4, v4, 0x2000

    int-to-long v4, v4

    invoke-static {p2, p3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p2

    long-to-int p2, p2

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->needsInput()Z

    move-result p3
    :try_end_0
    .catch Ljava/util/zip/DataFormatException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v4, p0, LQ2/n;->b:LQ2/r;

    if-nez p3, :cond_1

    goto :goto_0

    :cond_1
    :try_start_1
    invoke-virtual {v4}, LQ2/r;->a()Z

    move-result p3

    if-eqz p3, :cond_2

    goto :goto_0

    :cond_2
    iget-object p3, v4, LQ2/r;->c:LQ2/h;

    iget-object p3, p3, LQ2/h;->b:LQ2/s;

    invoke-static {p3}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget v5, p3, LQ2/s;->c:I

    iget v6, p3, LQ2/s;->b:I

    sub-int/2addr v5, v6

    iput v5, p0, LQ2/n;->d:I

    iget-object p3, p3, LQ2/s;->a:[B

    invoke-virtual {v0, p3, v6, v5}, Ljava/util/zip/Inflater;->setInput([BII)V

    :goto_0
    iget-object p3, v3, LQ2/s;->a:[B

    iget v5, v3, LQ2/s;->c:I

    invoke-virtual {v0, p3, v5, p2}, Ljava/util/zip/Inflater;->inflate([BII)I

    move-result p2

    iget p3, p0, LQ2/n;->d:I

    if-nez p3, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v0}, Ljava/util/zip/Inflater;->getRemaining()I

    move-result v0

    sub-int/2addr p3, v0

    iget v0, p0, LQ2/n;->d:I

    sub-int/2addr v0, p3

    iput v0, p0, LQ2/n;->d:I

    int-to-long v5, p3

    invoke-virtual {v4, v5, v6}, LQ2/r;->s(J)V

    :goto_1
    if-lez p2, :cond_4

    iget p3, v3, LQ2/s;->c:I

    add-int/2addr p3, p2

    iput p3, v3, LQ2/s;->c:I

    iget-wide v0, p1, LQ2/h;->c:J

    int-to-long p2, p2

    add-long/2addr v0, p2

    iput-wide v0, p1, LQ2/h;->c:J

    return-wide p2

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_4
    iget p2, v3, LQ2/s;->b:I

    iget p3, v3, LQ2/s;->c:I

    if-ne p2, p3, :cond_5

    invoke-virtual {v3}, LQ2/s;->a()LQ2/s;

    move-result-object p2

    iput-object p2, p1, LQ2/h;->b:LQ2/s;

    invoke-static {v3}, LQ2/t;->a(LQ2/s;)V
    :try_end_1
    .catch Ljava/util/zip/DataFormatException; {:try_start_1 .. :try_end_1} :catch_0

    :cond_5
    return-wide v1

    :goto_2
    new-instance p2, Ljava/io/IOException;

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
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

.method public final c()LQ2/z;
    .locals 1

    iget-object v0, p0, LQ2/n;->b:LQ2/r;

    iget-object v0, v0, LQ2/r;->b:LQ2/x;

    invoke-interface {v0}, LQ2/x;->c()LQ2/z;

    move-result-object v0

    return-object v0
.end method

.method public final close()V
    .locals 1

    iget-boolean v0, p0, LQ2/n;->e:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LQ2/n;->c:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->end()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LQ2/n;->e:Z

    iget-object v0, p0, LQ2/n;->b:LQ2/r;

    invoke-virtual {v0}, LQ2/r;->close()V

    return-void
.end method

.method public final e(LQ2/h;J)J
    .locals 2

    const-string p2, "sink"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    const-wide/16 p2, 0x2000

    invoke-virtual {p0, p1, p2, p3}, LQ2/n;->a(LQ2/h;J)J

    move-result-wide p2

    const-wide/16 v0, 0x0

    cmp-long v0, p2, v0

    if-lez v0, :cond_0

    return-wide p2

    :cond_0
    iget-object p2, p0, LQ2/n;->c:Ljava/util/zip/Inflater;

    invoke-virtual {p2}, Ljava/util/zip/Inflater;->finished()Z

    move-result p3

    if-nez p3, :cond_3

    invoke-virtual {p2}, Ljava/util/zip/Inflater;->needsDictionary()Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    iget-object p2, p0, LQ2/n;->b:LQ2/r;

    invoke-virtual {p2}, LQ2/r;->a()Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/io/EOFException;

    const-string p2, "source exhausted prematurely"

    invoke-direct {p1, p2}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_1
    const-wide/16 p1, -0x1

    return-wide p1
.end method
