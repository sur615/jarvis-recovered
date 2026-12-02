.class public final Lt2/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/S;


# instance fields
.field public final b:Lt2/i0;


# direct methods
.method public constructor <init>(Lt2/i0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lt2/Q;->b:Lt2/i0;

    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final e()Lt2/i0;
    .locals 1

    iget-object v0, p0, Lt2/Q;->b:Lt2/i0;

    return-object v0
.end method
