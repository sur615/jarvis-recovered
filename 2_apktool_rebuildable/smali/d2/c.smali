.class public abstract Ld2/c;
.super Ld2/a;
.source "SourceFile"


# instance fields
.field private final _context:Lb2/i;

.field private transient intercepted:Lb2/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb2/d;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb2/d;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Lb2/d;->getContext()Lb2/i;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, p1, v0}, Ld2/c;-><init>(Lb2/d;Lb2/i;)V

    return-void
.end method

.method public constructor <init>(Lb2/d;Lb2/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ld2/a;-><init>(Lb2/d;)V

    .line 2
    iput-object p2, p0, Ld2/c;->_context:Lb2/i;

    return-void
.end method


# virtual methods
.method public getContext()Lb2/i;
    .locals 1

    iget-object v0, p0, Ld2/c;->_context:Lb2/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final intercepted()Lb2/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lb2/d;"
        }
    .end annotation

    iget-object v0, p0, Ld2/c;->intercepted:Lb2/d;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Ld2/c;->getContext()Lb2/i;

    move-result-object v0

    sget-object v1, Lb2/e;->b:Lb2/e;

    invoke-interface {v0, v1}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v0

    check-cast v0, Lb2/f;

    if-eqz v0, :cond_0

    check-cast v0, Lt2/r;

    new-instance v1, Ly2/h;

    invoke-direct {v1, v0, p0}, Ly2/h;-><init>(Lt2/r;Ld2/c;)V

    move-object v0, v1

    goto :goto_0

    :cond_0
    move-object v0, p0

    :goto_0
    iput-object v0, p0, Ld2/c;->intercepted:Lb2/d;

    :cond_1
    return-object v0
.end method

.method public releaseIntercepted()V
    .locals 4

    iget-object v0, p0, Ld2/c;->intercepted:Lb2/d;

    if-eqz v0, :cond_2

    if-eq v0, p0, :cond_2

    invoke-virtual {p0}, Ld2/c;->getContext()Lb2/i;

    move-result-object v1

    sget-object v2, Lb2/e;->b:Lb2/e;

    invoke-interface {v1, v2}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    check-cast v1, Lb2/f;

    check-cast v0, Ly2/h;

    :cond_0
    sget-object v1, Ly2/h;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Ly2/a;->d:LZ/p;

    if-eq v2, v3, :cond_0

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lt2/g;

    if-eqz v1, :cond_1

    check-cast v0, Lt2/g;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lt2/g;->o()V

    :cond_2
    sget-object v0, Ld2/b;->b:Ld2/b;

    iput-object v0, p0, Ld2/c;->intercepted:Lb2/d;

    return-void
.end method
