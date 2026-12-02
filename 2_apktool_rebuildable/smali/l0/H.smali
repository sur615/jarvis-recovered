.class public abstract Ll0/H;
.super Ll0/M;
.source "SourceFile"


# instance fields
.field public final d:Ll0/f;


# direct methods
.method public constructor <init>(Ll0/c;)V
    .locals 6

    invoke-direct {p0}, Ll0/M;-><init>()V

    new-instance v0, Ll0/G;

    invoke-direct {v0, p0}, Ll0/G;-><init>(Ll0/H;)V

    new-instance v1, Ll0/f;

    new-instance v2, LB/a;

    const/16 v3, 0x1d

    invoke-direct {v2, v3, p0}, LB/a;-><init>(ILjava/lang/Object;)V

    sget-object v3, Ll0/c;->a:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    sget-object v4, Ll0/c;->b:Ljava/util/concurrent/ExecutorService;

    if-nez v4, :cond_0

    const/4 v4, 0x2

    invoke-static {v4}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    move-result-object v4

    sput-object v4, Ll0/c;->b:Ljava/util/concurrent/ExecutorService;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v3, Ll0/c;->b:Ljava/util/concurrent/ExecutorService;

    new-instance v4, LE2/c;

    const/16 v5, 0xf

    invoke-direct {v4, v3, v5, p1}, LE2/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-direct {v1, v2, v4}, Ll0/f;-><init>(LB/a;LE2/c;)V

    iput-object v1, p0, Ll0/H;->d:Ll0/f;

    iget-object p1, v1, Ll0/f;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :goto_1
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, Ll0/H;->d:Ll0/f;

    iget-object v0, v0, Ll0/f;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method
