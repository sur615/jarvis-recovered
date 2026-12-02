.class public final LW1/b;
.super Landroid/hardware/display/VirtualDisplay$Callback;
.source "SourceFile"


# virtual methods
.method public final onPaused()V
    .locals 2

    const-string v0, "ScreenCaptureManager"

    const-string v1, "VirtualDisplay paused"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final onResumed()V
    .locals 2

    const-string v0, "ScreenCaptureManager"

    const-string v1, "VirtualDisplay resumed"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final onStopped()V
    .locals 2

    const-string v0, "ScreenCaptureManager"

    const-string v1, "VirtualDisplay stopped"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method
