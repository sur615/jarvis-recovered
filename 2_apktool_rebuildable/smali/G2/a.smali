.class public final LG2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC2/q;


# static fields
.field public static final a:LG2/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LG2/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LG2/a;->a:LG2/a;

    return-void
.end method


# virtual methods
.method public final a(LH2/g;)LC2/w;
    .locals 11

    iget-object v0, p1, LH2/g;->a:LG2/j;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, v0, LG2/j;->o:Z

    if-eqz v1, :cond_3

    iget-boolean v1, v0, LG2/j;->n:Z

    if-nez v1, :cond_2

    iget-boolean v1, v0, LG2/j;->m:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v1, :cond_1

    monitor-exit v0

    iget-object v1, v0, LG2/j;->i:LG2/f;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v9, v0, LG2/j;->b:LC2/t;

    const-string v2, "client"

    invoke-static {v2, v9}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_1
    iget v3, p1, LH2/g;->f:I

    iget v4, p1, LH2/g;->g:I

    iget v5, p1, LH2/g;->h:I

    iget v6, v9, LC2/t;->z:I

    iget-boolean v7, v9, LC2/t;->g:Z

    iget-object v2, p1, LH2/g;->e:LI1/g;

    iget-object v2, v2, LI1/g;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const-string v8, "GET"

    invoke-static {v2, v8}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v10, 0x1

    xor-int/lit8 v8, v2, 0x1

    move-object v2, v1

    invoke-virtual/range {v2 .. v8}, LG2/f;->a(IIIIZZ)LG2/m;

    move-result-object v2

    invoke-virtual {v2, v9, p1}, LG2/m;->j(LC2/t;LH2/g;)LH2/e;

    move-result-object v2
    :try_end_1
    .catch LG2/o; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    new-instance v3, LG2/e;

    invoke-direct {v3, v0, v1, v2}, LG2/e;-><init>(LG2/j;LG2/f;LH2/e;)V

    iput-object v3, v0, LG2/j;->l:LG2/e;

    iput-object v3, v0, LG2/j;->q:LG2/e;

    monitor-enter v0

    :try_start_2
    iput-boolean v10, v0, LG2/j;->m:Z

    iput-boolean v10, v0, LG2/j;->n:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    iget-boolean v0, v0, LG2/j;->p:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/16 v2, 0x3d

    invoke-static {p1, v0, v3, v1, v2}, LH2/g;->a(LH2/g;ILG2/e;LI1/g;I)LH2/g;

    move-result-object v0

    iget-object p1, p1, LH2/g;->e:LI1/g;

    invoke-virtual {v0, p1}, LH2/g;->b(LI1/g;)LC2/w;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string v0, "Canceled"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_1

    :goto_0
    invoke-virtual {v1, p1}, LG2/f;->c(Ljava/io/IOException;)V

    new-instance v0, LG2/o;

    invoke-direct {v0, p1}, LG2/o;-><init>(Ljava/io/IOException;)V

    throw v0

    :goto_1
    iget-object v0, p1, LG2/o;->c:Ljava/io/IOException;

    invoke-virtual {v1, v0}, LG2/f;->c(Ljava/io/IOException;)V

    throw p1

    :cond_1
    :try_start_3
    const-string p1, "Check failed."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_2
    const-string p1, "Check failed."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    const-string p1, "released"

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_2
    monitor-exit v0

    throw p1
.end method
