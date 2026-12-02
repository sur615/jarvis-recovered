.class public final Lt2/k;
.super Lt2/Z;
.source "SourceFile"

# interfaces
.implements Lt2/j;


# instance fields
.field public final f:Lt2/g0;


# direct methods
.method public constructor <init>(Lt2/g0;)V
    .locals 0

    invoke-direct {p0}, Ly2/k;-><init>()V

    iput-object p1, p0, Lt2/k;->f:Lt2/g0;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Throwable;)Z
    .locals 1

    invoke-virtual {p0}, Lt2/c0;->k()Lt2/g0;

    move-result-object v0

    invoke-virtual {v0, p1}, Lt2/g0;->s(Ljava/lang/Throwable;)Z

    move-result p1

    return p1
.end method

.method public final d(Ljava/lang/Throwable;)V
    .locals 1

    invoke-virtual {p0}, Lt2/c0;->k()Lt2/g0;

    move-result-object p1

    iget-object v0, p0, Lt2/k;->f:Lt2/g0;

    invoke-virtual {v0, p1}, Lt2/g0;->o(Ljava/lang/Object;)Z

    return-void
.end method
