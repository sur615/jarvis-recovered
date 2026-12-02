.class public final Lt2/d;
.super Lt2/L;
.source "SourceFile"


# instance fields
.field public final k:Ljava/lang/Thread;


# direct methods
.method public constructor <init>(Ljava/lang/Thread;)V
    .locals 0

    invoke-direct {p0}, Lt2/L;-><init>()V

    iput-object p1, p0, Lt2/d;->k:Ljava/lang/Thread;

    return-void
.end method


# virtual methods
.method public final p()Ljava/lang/Thread;
    .locals 1

    iget-object v0, p0, Lt2/d;->k:Ljava/lang/Thread;

    return-object v0
.end method
