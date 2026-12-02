.class public final Lt2/H;
.super Lt2/J;
.source "SourceFile"


# instance fields
.field public final d:Lt2/g;

.field public final synthetic e:Lt2/L;


# direct methods
.method public constructor <init>(Lt2/L;JLt2/g;)V
    .locals 0

    iput-object p1, p0, Lt2/H;->e:Lt2/L;

    invoke-direct {p0, p2, p3}, Lt2/J;-><init>(J)V

    iput-object p4, p0, Lt2/H;->d:Lt2/g;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lt2/H;->d:Lt2/g;

    iget-object v1, p0, Lt2/H;->e:Lt2/L;

    invoke-virtual {v0, v1}, Lt2/g;->z(Lt2/r;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Lt2/J;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lt2/H;->d:Lt2/g;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
