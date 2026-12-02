.class public final LW1/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final s:LU0/e;

.field public static volatile t:LW1/d;


# instance fields
.field public a:Landroid/media/projection/MediaProjection;

.field public b:Landroid/hardware/display/VirtualDisplay;

.field public c:Landroid/media/ImageReader;

.field public d:Landroid/os/HandlerThread;

.field public e:Landroid/os/Handler;

.field public f:LW1/c;

.field public final g:Lw2/v;

.field public final h:Ll0/d;

.field public final i:Lw2/v;

.field public final j:Ll0/d;

.field public k:LB1/a;

.field public l:LG1/b;

.field public m:J

.field public volatile n:J

.field public final o:J

.field public p:I

.field public volatile q:Landroid/graphics/Bitmap;

.field public final r:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LW1/d;->s:LU0/e;

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v1

    iput-object v1, p0, LW1/d;->g:Lw2/v;

    new-instance v2, Ll0/d;

    const/16 v3, 0xb

    invoke-direct {v2, v3, v1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    iput-object v2, p0, LW1/d;->h:Ll0/d;

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    iput-object v0, p0, LW1/d;->i:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v2, 0xb

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    iput-object v1, p0, LW1/d;->j:Ll0/d;

    const-wide/16 v0, 0x3e8

    iput-wide v0, p0, LW1/d;->o:J

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LW1/d;->r:Ljava/lang/Object;

    return-void
.end method

.method public static b(LW1/d;)Z
    .locals 4

    iget-object v0, p0, LW1/d;->g:Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LW1/d;->i:Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-wide v0, p0, LW1/d;->n:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-lez v0, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, LW1/d;->n:J

    sub-long/2addr v0, v2

    const-wide/16 v2, 0x7d0

    cmp-long p0, v0, v2

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method


# virtual methods
.method public final a(I)[B
    .locals 4

    iget-object v0, p0, LW1/d;->r:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LW1/d;->q:Landroid/graphics/Bitmap;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    if-nez v1, :cond_0

    monitor-exit v0

    return-object v2

    :cond_0
    :try_start_1
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v3, :cond_1

    monitor-exit v0

    return-object v2

    :cond_1
    :try_start_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, p0, LW1/d;->m:J

    new-instance v2, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    sget-object v3, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    invoke-virtual {v1, v3, p1, v2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p1

    const-string v1, "toByteArray(...)"

    invoke-static {v1, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final c()Ll0/d;
    .locals 1

    iget-object v0, p0, LW1/d;->h:Ll0/d;

    return-object v0
.end method

.method public final d()V
    .locals 4

    const-string v0, "ScreenCaptureManager"

    const-string v1, "Stopping screen capture..."

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LW1/d;->g:Lw2/v;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object v0, p0, LW1/d;->i:Lw2/v;

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    const/4 v0, 0x0

    iput-object v0, p0, LW1/d;->k:LB1/a;

    const/4 v1, 0x0

    iput v1, p0, LW1/d;->p:I

    :try_start_0
    iget-object v1, p0, LW1/d;->b:Landroid/hardware/display/VirtualDisplay;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/hardware/display/VirtualDisplay;->release()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    const-string v2, "ScreenCaptureManager"

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Error releasing virtual display: "

    invoke-static {v3, v1, v2}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    :goto_0
    iput-object v0, p0, LW1/d;->b:Landroid/hardware/display/VirtualDisplay;

    :try_start_1
    iget-object v1, p0, LW1/d;->c:Landroid/media/ImageReader;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/media/ImageReader;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v1

    const-string v2, "ScreenCaptureManager"

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Error closing image reader: "

    invoke-static {v3, v1, v2}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    :goto_1
    iput-object v0, p0, LW1/d;->c:Landroid/media/ImageReader;

    :try_start_2
    iget-object v1, p0, LW1/d;->f:LW1/c;

    if-eqz v1, :cond_2

    iget-object v2, p0, LW1/d;->a:Landroid/media/projection/MediaProjection;

    if-eqz v2, :cond_2

    invoke-virtual {v2, v1}, Landroid/media/projection/MediaProjection;->unregisterCallback(Landroid/media/projection/MediaProjection$Callback;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception v1

    const-string v2, "ScreenCaptureManager"

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Error unregistering projection callback: "

    invoke-static {v3, v1, v2}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    :goto_2
    iput-object v0, p0, LW1/d;->f:LW1/c;

    :try_start_3
    iget-object v1, p0, LW1/d;->a:Landroid/media/projection/MediaProjection;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Landroid/media/projection/MediaProjection;->stop()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_3

    :catch_3
    move-exception v1

    const-string v2, "ScreenCaptureManager"

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Error stopping media projection: "

    invoke-static {v3, v1, v2}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    :goto_3
    iput-object v0, p0, LW1/d;->a:Landroid/media/projection/MediaProjection;

    iget-object v1, p0, LW1/d;->d:Landroid/os/HandlerThread;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/os/HandlerThread;->quitSafely()Z

    :cond_4
    iput-object v0, p0, LW1/d;->d:Landroid/os/HandlerThread;

    iput-object v0, p0, LW1/d;->e:Landroid/os/Handler;

    iget-object v1, p0, LW1/d;->r:Ljava/lang/Object;

    monitor-enter v1

    :try_start_4
    iget-object v2, p0, LW1/d;->q:Landroid/graphics/Bitmap;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    goto :goto_4

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_5
    :goto_4
    iput-object v0, p0, LW1/d;->q:Landroid/graphics/Bitmap;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit v1

    const-string v0, "ScreenCaptureManager"

    const-string v1, "Screen capture stopped cleanly"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :goto_5
    monitor-exit v1

    throw v0
.end method
