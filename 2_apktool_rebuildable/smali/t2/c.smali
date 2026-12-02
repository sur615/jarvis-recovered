.class public final Lt2/c;
.super Lt2/a;
.source "SourceFile"


# instance fields
.field public final e:Ljava/lang/Thread;

.field public final f:Lt2/M;


# direct methods
.method public constructor <init>(Lb2/i;Ljava/lang/Thread;Lt2/M;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Lt2/a;-><init>(Lb2/i;Z)V

    iput-object p2, p0, Lt2/c;->e:Ljava/lang/Thread;

    iput-object p3, p0, Lt2/c;->f:Lt2/M;

    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;)V
    .locals 1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    iget-object v0, p0, Lt2/c;->e:Ljava/lang/Thread;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    invoke-static {v0}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    :cond_0
    return-void
.end method
