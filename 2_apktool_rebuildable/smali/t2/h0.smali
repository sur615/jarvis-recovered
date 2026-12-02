.class public final Lt2/h0;
.super Lt2/m0;
.source "SourceFile"


# instance fields
.field public final e:Lb2/d;


# direct methods
.method public constructor <init>(Lb2/i;Lk2/p;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lt2/a;-><init>(Lb2/i;Z)V

    invoke-static {p0, p0, p2}, LK2/d;->p(Lb2/d;Lb2/d;Lk2/p;)Lb2/d;

    move-result-object p1

    iput-object p1, p0, Lt2/h0;->e:Lb2/d;

    return-void
.end method


# virtual methods
.method public final M()V
    .locals 3

    iget-object v0, p0, Lt2/h0;->e:Lb2/d;

    :try_start_0
    invoke-static {v0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v0

    sget-object v1, LX1/j;->a:LX1/j;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Ly2/a;->h(Lb2/d;Ljava/lang/Object;Lk2/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    invoke-static {v0}, LS2/a;->s(Ljava/lang/Throwable;)LX1/e;

    move-result-object v1

    invoke-virtual {p0, v1}, Lt2/a;->resumeWith(Ljava/lang/Object;)V

    throw v0
.end method
