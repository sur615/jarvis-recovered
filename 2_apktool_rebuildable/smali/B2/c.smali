.class public final LB2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/f;
.implements Lt2/v0;


# instance fields
.field public final b:Lt2/g;

.field public final synthetic c:LB2/d;


# direct methods
.method public constructor <init>(LB2/d;Lt2/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB2/c;->c:LB2/d;

    iput-object p2, p0, LB2/c;->b:Lt2/g;

    return-void
.end method


# virtual methods
.method public final a(Ly2/u;I)V
    .locals 1

    iget-object v0, p0, LB2/c;->b:Lt2/g;

    invoke-virtual {v0, p1, p2}, Lt2/g;->a(Ly2/u;I)V

    return-void
.end method

.method public final getContext()Lb2/i;
    .locals 1

    iget-object v0, p0, LB2/c;->b:Lt2/g;

    iget-object v0, v0, Lt2/g;->f:Lb2/i;

    return-object v0
.end method

.method public final h(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LB2/c;->b:Lt2/g;

    invoke-virtual {v0, p1}, Lt2/g;->h(Ljava/lang/Object;)V

    return-void
.end method

.method public final i(Ljava/lang/Object;Lk2/l;)LZ/p;
    .locals 2

    check-cast p1, LX1/j;

    new-instance p2, LB2/b;

    iget-object v0, p0, LB2/c;->c:LB2/d;

    const/4 v1, 0x1

    invoke-direct {p2, v0, v1, p0}, LB2/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    iget-object v1, p0, LB2/c;->b:Lt2/g;

    invoke-virtual {v1, p1, p2}, Lt2/g;->i(Ljava/lang/Object;Lk2/l;)LZ/p;

    move-result-object p1

    if-eqz p1, :cond_0

    sget-object p2, LB2/d;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    return-object p1
.end method

.method public final j(Ljava/lang/Object;Lk2/l;)V
    .locals 2

    check-cast p1, LX1/j;

    sget-object p2, LB2/d;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    iget-object v0, p0, LB2/c;->c:LB2/d;

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p2, LB2/b;

    const/4 v1, 0x0

    invoke-direct {p2, v0, v1, p0}, LB2/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    iget-object v0, p0, LB2/c;->b:Lt2/g;

    invoke-virtual {v0, p1, p2}, Lt2/g;->j(Ljava/lang/Object;Lk2/l;)V

    return-void
.end method

.method public final k(Ljava/lang/Throwable;)Z
    .locals 1

    iget-object v0, p0, LB2/c;->b:Lt2/g;

    invoke-virtual {v0, p1}, Lt2/g;->k(Ljava/lang/Throwable;)Z

    move-result p1

    return p1
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LB2/c;->b:Lt2/g;

    invoke-virtual {v0, p1}, Lt2/g;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
