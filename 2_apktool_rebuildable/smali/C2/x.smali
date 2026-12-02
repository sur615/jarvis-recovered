.class public final LC2/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final synthetic b:I

.field public final c:J

.field public final d:Ljava/lang/Object;

.field public final e:LQ2/j;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;JLQ2/j;I)V
    .locals 0

    iput p5, p0, LC2/x;->b:I

    iput-object p1, p0, LC2/x;->d:Ljava/lang/Object;

    iput-wide p2, p0, LC2/x;->c:J

    iput-object p4, p0, LC2/x;->e:LQ2/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    iget v0, p0, LC2/x;->b:I

    packed-switch v0, :pswitch_data_0

    iget-wide v0, p0, LC2/x;->c:J

    return-wide v0

    :pswitch_0
    iget-wide v0, p0, LC2/x;->c:J

    return-wide v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b()LQ2/j;
    .locals 1

    iget v0, p0, LC2/x;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC2/x;->e:LQ2/j;

    check-cast v0, LQ2/r;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LC2/x;->e:LQ2/j;

    check-cast v0, LQ2/h;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final close()V
    .locals 1

    invoke-virtual {p0}, LC2/x;->b()LQ2/j;

    move-result-object v0

    invoke-static {v0}, LD2/c;->c(Ljava/io/Closeable;)V

    return-void
.end method

.method public final f()Ljava/lang/String;
    .locals 9

    const/4 v0, 0x2

    iget-object v1, p0, LC2/x;->d:Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-virtual {p0}, LC2/x;->b()LQ2/j;

    move-result-object v3

    :try_start_0
    iget v4, p0, LC2/x;->b:I

    packed-switch v4, :pswitch_data_0

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_0

    sget-object v4, LC2/r;->c:Ljava/util/regex/Pattern;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-static {v1}, La/a;->w(Ljava/lang/String;)LC2/r;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    :cond_0
    move-object v1, v2

    goto :goto_0

    :pswitch_0
    :try_start_2
    check-cast v1, LC2/r;

    :goto_0
    if-eqz v1, :cond_4

    sget-object v4, Ls2/a;->a:Ljava/nio/charset/Charset;

    iget-object v1, v1, LC2/r;->b:[Ljava/lang/String;

    array-length v5, v1

    add-int/lit8 v5, v5, -0x1

    const/4 v6, 0x0

    invoke-static {v6, v5, v0}, LS2/a;->z(III)I

    move-result v5

    if-ltz v5, :cond_2

    :goto_1
    aget-object v7, v1, v6

    const-string v8, "charset"

    invoke-static {v7, v8}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_1

    add-int/lit8 v6, v6, 0x1

    aget-object v0, v1, v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :cond_1
    if-eq v6, v5, :cond_2

    add-int/2addr v6, v0

    goto :goto_1

    :cond_2
    move-object v0, v2

    :goto_2
    if-nez v0, :cond_3

    goto :goto_3

    :cond_3
    :try_start_3
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v4
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catch_1
    :goto_3
    if-nez v4, :cond_5

    :cond_4
    :try_start_4
    sget-object v4, Ls2/a;->a:Ljava/nio/charset/Charset;

    :cond_5
    invoke-static {v3, v4}, LD2/c;->s(LQ2/j;Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;

    move-result-object v0

    invoke-interface {v3, v0}, LQ2/j;->j(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-static {v3, v2}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :catchall_1
    move-exception v1

    invoke-static {v3, v0}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
