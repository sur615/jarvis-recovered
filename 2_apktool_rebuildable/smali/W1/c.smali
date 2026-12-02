.class public final LW1/c;
.super Landroid/media/projection/MediaProjection$Callback;
.source "SourceFile"


# instance fields
.field public final synthetic a:LW1/d;


# direct methods
.method public constructor <init>(LW1/d;)V
    .locals 0

    iput-object p1, p0, LW1/c;->a:LW1/d;

    invoke-direct {p0}, Landroid/media/projection/MediaProjection$Callback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onStop()V
    .locals 2

    const-string v0, "ScreenCaptureManager"

    const-string v1, "MediaProjection stopped by system"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LW1/c;->a:LW1/d;

    invoke-virtual {v0}, LW1/d;->d()V

    iget-object v0, v0, LW1/d;->l:LG1/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LG1/b;->invoke()Ljava/lang/Object;

    :cond_0
    return-void
.end method
