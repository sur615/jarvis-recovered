.class public final Lt2/d0;
.super Lt2/c0;
.source "SourceFile"


# instance fields
.field public final f:Lt2/g0;

.field public final g:Lt2/e0;

.field public final h:Lt2/k;

.field public final i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lt2/g0;Lt2/e0;Lt2/k;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ly2/k;-><init>()V

    iput-object p1, p0, Lt2/d0;->f:Lt2/g0;

    iput-object p2, p0, Lt2/d0;->g:Lt2/e0;

    iput-object p3, p0, Lt2/d0;->h:Lt2/k;

    iput-object p4, p0, Lt2/d0;->i:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Throwable;)V
    .locals 7

    iget-object p1, p0, Lt2/d0;->h:Lt2/k;

    iget-object v0, p0, Lt2/d0;->f:Lt2/g0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lt2/g0;->J(Ly2/k;)Lt2/k;

    move-result-object p1

    iget-object v1, p0, Lt2/d0;->g:Lt2/e0;

    iget-object v2, p0, Lt2/d0;->i:Ljava/lang/Object;

    if-eqz p1, :cond_2

    :cond_0
    iget-object v3, p1, Lt2/k;->f:Lt2/g0;

    new-instance v4, Lt2/d0;

    invoke-direct {v4, v0, v1, p1, v2}, Lt2/d0;-><init>(Lt2/g0;Lt2/e0;Lt2/k;Ljava/lang/Object;)V

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-static {v3, v5, v4, v6}, Lt2/v;->n(Lt2/X;ZLt2/c0;I)Lt2/E;

    move-result-object v3

    sget-object v4, Lt2/j0;->b:Lt2/j0;

    if-eq v3, v4, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lt2/g0;->J(Ly2/k;)Lt2/k;

    move-result-object p1

    if-nez p1, :cond_0

    :cond_2
    invoke-virtual {v0, v1, v2}, Lt2/g0;->v(Lt2/e0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, Lt2/g0;->m(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
