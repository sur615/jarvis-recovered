.class public final Ly2/i;
.super Lt2/r;
.source "SourceFile"

# interfaces
.implements Lt2/y;


# static fields
.field public static final synthetic i:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final d:LA2/m;

.field public final e:I

.field public final synthetic f:Lt2/y;

.field public final g:Ly2/l;

.field public final h:Ljava/lang/Object;

.field private volatile synthetic runningWorkers$volatile:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, Ly2/i;

    const-string v1, "runningWorkers$volatile"

    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    move-result-object v0

    sput-object v0, Ly2/i;->i:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    return-void
.end method

.method public constructor <init>(LA2/m;I)V
    .locals 0

    invoke-direct {p0}, Lt2/r;-><init>()V

    iput-object p1, p0, Ly2/i;->d:LA2/m;

    iput p2, p0, Ly2/i;->e:I

    instance-of p2, p1, Lt2/y;

    if-eqz p2, :cond_0

    check-cast p1, Lt2/y;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    sget-object p1, Lt2/x;->a:Lt2/y;

    :cond_1
    iput-object p1, p0, Ly2/i;->f:Lt2/y;

    new-instance p1, Ly2/l;

    invoke-direct {p1}, Ly2/l;-><init>()V

    iput-object p1, p0, Ly2/i;->g:Ly2/l;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly2/i;->h:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final f(JLt2/q0;Lb2/i;)Lt2/E;
    .locals 1

    iget-object v0, p0, Ly2/i;->f:Lt2/y;

    invoke-interface {v0, p1, p2, p3, p4}, Lt2/y;->f(JLt2/q0;Lb2/i;)Lt2/E;

    move-result-object p1

    return-object p1
.end method

.method public final g(JLt2/g;)V
    .locals 1

    iget-object v0, p0, Ly2/i;->f:Lt2/y;

    invoke-interface {v0, p1, p2, p3}, Lt2/y;->g(JLt2/g;)V

    return-void
.end method

.method public final k(Lb2/i;Ljava/lang/Runnable;)V
    .locals 2

    iget-object p1, p0, Ly2/i;->g:Ly2/l;

    invoke-virtual {p1, p2}, Ly2/l;->a(Ljava/lang/Runnable;)Z

    sget-object p1, Ly2/i;->i:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result p1

    iget p2, p0, Ly2/i;->e:I

    if-ge p1, p2, :cond_1

    invoke-virtual {p0}, Ly2/i;->o()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Ly2/i;->n()Ljava/lang/Runnable;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p2, LD/c;

    const/16 v0, 0x8

    const/4 v1, 0x0

    invoke-direct {p2, p0, p1, v0, v1}, LD/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    iget-object p1, p0, Ly2/i;->d:LA2/m;

    invoke-virtual {p1, p0, p2}, LA2/m;->k(Lb2/i;Ljava/lang/Runnable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final l(Lb2/i;Ljava/lang/Runnable;)V
    .locals 2

    iget-object p1, p0, Ly2/i;->g:Ly2/l;

    invoke-virtual {p1, p2}, Ly2/l;->a(Ljava/lang/Runnable;)Z

    sget-object p1, Ly2/i;->i:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result p1

    iget p2, p0, Ly2/i;->e:I

    if-ge p1, p2, :cond_1

    invoke-virtual {p0}, Ly2/i;->o()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Ly2/i;->n()Ljava/lang/Runnable;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p2, LD/c;

    const/16 v0, 0x8

    const/4 v1, 0x0

    invoke-direct {p2, p0, p1, v0, v1}, LD/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    iget-object p1, p0, Ly2/i;->d:LA2/m;

    invoke-virtual {p1, p0, p2}, LA2/m;->l(Lb2/i;Ljava/lang/Runnable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final n()Ljava/lang/Runnable;
    .locals 3

    :goto_0
    iget-object v0, p0, Ly2/i;->g:Ly2/l;

    invoke-virtual {v0}, Ly2/l;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Runnable;

    if-nez v0, :cond_1

    iget-object v0, p0, Ly2/i;->h:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Ly2/i;->i:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->decrementAndGet(Ljava/lang/Object;)I

    iget-object v2, p0, Ly2/i;->g:Ly2/l;

    invoke-virtual {v2}, Ly2/l;->c()I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_0

    monitor-exit v0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    :try_start_1
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->incrementAndGet(Ljava/lang/Object;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_1
    return-object v0
.end method

.method public final o()Z
    .locals 4

    iget-object v0, p0, Ly2/i;->h:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Ly2/i;->i:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result v2

    iget v3, p0, Ly2/i;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lt v2, v3, :cond_0

    monitor-exit v0

    const/4 v0, 0x0

    return v0

    :cond_0
    :try_start_1
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->incrementAndGet(Ljava/lang/Object;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    const/4 v0, 0x1

    return v0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
