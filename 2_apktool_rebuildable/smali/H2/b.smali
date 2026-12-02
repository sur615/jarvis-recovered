.class public final LH2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC2/q;


# instance fields
.field public final a:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LH2/b;->a:Z

    return-void
.end method


# virtual methods
.method public final a(LH2/g;)LC2/w;
    .locals 16

    move-object/from16 v0, p1

    const-string v1, "Connection"

    const-string v2, "close"

    const-string v3, "call"

    const-string v4, "HTTP "

    iget-object v5, v0, LH2/g;->d:LG2/e;

    invoke-static {v5}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v6, v5, LG2/e;->a:LG2/j;

    iget-object v7, v5, LG2/e;->c:LH2/e;

    iget-object v8, v5, LG2/e;->e:LG2/m;

    iget-object v9, v0, LH2/g;->e:LI1/g;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    const/4 v12, 0x0

    const/4 v0, 0x1

    const/4 v13, 0x0

    :try_start_0
    invoke-static {v3, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v7, v9}, LH2/e;->f(LI1/g;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2

    :try_start_1
    iget-object v14, v9, LI1/g;->d:Ljava/lang/Object;

    check-cast v14, Ljava/lang/String;

    invoke-static {v14}, LS2/a;->L(Ljava/lang/String;)Z

    invoke-virtual {v6, v5, v0, v13, v12}, LG2/j;->h(LG2/e;ZZLjava/io/IOException;)Ljava/io/IOException;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    invoke-interface {v7}, LH2/e;->d()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    move-object v14, v12

    goto :goto_1

    :catch_0
    move-exception v0

    move-object v14, v0

    :try_start_3
    invoke-virtual {v5, v14}, LG2/e;->e(Ljava/io/IOException;)V

    throw v14

    :catch_1
    move-exception v0

    goto :goto_0

    :catch_2
    move-exception v0

    invoke-static {v3, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v5, v0}, LG2/e;->e(Ljava/io/IOException;)V

    throw v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    :goto_0
    instance-of v14, v0, LJ2/a;

    if-nez v14, :cond_b

    iget-boolean v14, v5, LG2/e;->d:Z

    if-eqz v14, :cond_a

    move-object v14, v0

    :goto_1
    :try_start_4
    invoke-virtual {v5, v13}, LG2/e;->d(Z)LC2/v;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v3, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v9, v0, LC2/v;->a:LI1/g;

    iget-object v15, v8, LG2/m;->e:LC2/l;

    iput-object v15, v0, LC2/v;->e:LC2/l;

    iput-wide v10, v0, LC2/v;->k:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    iput-wide v12, v0, LC2/v;->l:J

    invoke-virtual {v0}, LC2/v;->a()LC2/w;

    move-result-object v0

    iget v12, v0, LC2/w;->e:I

    const/16 v13, 0x64

    if-ne v12, v13, :cond_0

    :goto_2
    const/4 v12, 0x0

    goto :goto_3

    :cond_0
    const/16 v13, 0x66

    if-gt v13, v12, :cond_1

    const/16 v13, 0xc8

    if-ge v12, v13, :cond_1

    goto :goto_2

    :goto_3
    invoke-virtual {v5, v12}, LG2/e;->d(Z)LC2/v;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iput-object v9, v0, LC2/v;->a:LI1/g;

    iget-object v8, v8, LG2/m;->e:LC2/l;

    iput-object v8, v0, LC2/v;->e:LC2/l;

    iput-wide v10, v0, LC2/v;->k:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iput-wide v8, v0, LC2/v;->l:J

    invoke-virtual {v0}, LC2/v;->a()LC2/w;

    move-result-object v0

    iget v12, v0, LC2/w;->e:I

    goto :goto_5

    :goto_4
    move-object/from16 v3, p0

    goto/16 :goto_9

    :catch_3
    move-exception v0

    goto :goto_4

    :cond_1
    :goto_5
    invoke-static {v3, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    move-object/from16 v3, p0

    :try_start_5
    iget-boolean v6, v3, LH2/b;->a:Z

    if-eqz v6, :cond_2

    const/16 v6, 0x65

    if-ne v12, v6, :cond_2

    invoke-virtual {v0}, LC2/w;->f()LC2/v;

    move-result-object v0

    sget-object v5, LD2/c;->c:LC2/x;

    iput-object v5, v0, LC2/v;->g:LC2/x;

    invoke-virtual {v0}, LC2/v;->a()LC2/w;

    move-result-object v0

    goto :goto_6

    :catch_4
    move-exception v0

    goto :goto_9

    :cond_2
    invoke-virtual {v0}, LC2/w;->f()LC2/v;

    move-result-object v6

    invoke-virtual {v5, v0}, LG2/e;->c(LC2/w;)LC2/x;

    move-result-object v0

    iput-object v0, v6, LC2/v;->g:LC2/x;

    invoke-virtual {v6}, LC2/v;->a()LC2/w;

    move-result-object v0

    :goto_6
    iget-object v5, v0, LC2/w;->b:LI1/g;

    iget-object v5, v5, LI1/g;->e:Ljava/lang/Object;

    check-cast v5, LC2/n;

    invoke-virtual {v5, v1}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_3

    invoke-static {v0, v1}, LC2/w;->a(LC2/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    :cond_3
    invoke-interface {v7}, LH2/e;->h()LG2/m;

    move-result-object v1

    invoke-virtual {v1}, LG2/m;->k()V

    :cond_4
    const/16 v1, 0xcc

    if-eq v12, v1, :cond_5

    const/16 v1, 0xcd

    if-ne v12, v1, :cond_8

    :cond_5
    iget-object v1, v0, LC2/w;->h:LC2/x;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, LC2/x;->a()J

    move-result-wide v1

    goto :goto_7

    :cond_6
    const-wide/16 v1, -0x1

    :goto_7
    const-wide/16 v5, 0x0

    cmp-long v1, v1, v5

    if-lez v1, :cond_8

    new-instance v1, Ljava/net/ProtocolException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " had non-zero Content-Length: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v0, LC2/w;->h:LC2/x;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, LC2/x;->a()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    goto :goto_8

    :cond_7
    const/4 v12, 0x0

    :goto_8
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    :cond_8
    return-object v0

    :goto_9
    if-eqz v14, :cond_9

    invoke-static {v14, v0}, LK2/l;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    throw v14

    :cond_9
    throw v0

    :cond_a
    move-object/from16 v3, p0

    throw v0

    :cond_b
    move-object/from16 v3, p0

    throw v0
.end method
