.class public final synthetic Lu2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/E;


# instance fields
.field public final synthetic b:Lu2/d;

.field public final synthetic c:Lt2/q0;


# direct methods
.method public synthetic constructor <init>(Lu2/d;Lt2/q0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu2/c;->b:Lu2/d;

    iput-object p2, p0, Lu2/c;->c:Lt2/q0;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lu2/c;->b:Lu2/d;

    iget-object v0, v0, Lu2/d;->d:Landroid/os/Handler;

    iget-object v1, p0, Lu2/c;->c:Lt2/q0;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    return-void
.end method
