.class public final LE1/b;
.super Landroid/hardware/camera2/CameraManager$TorchCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:LE1/e;


# direct methods
.method public constructor <init>(LE1/e;)V
    .locals 0

    iput-object p1, p0, LE1/b;->a:LE1/e;

    invoke-direct {p0}, Landroid/hardware/camera2/CameraManager$TorchCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onTorchModeChanged(Ljava/lang/String;Z)V
    .locals 1

    const-string v0, "cameraId"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LE1/b;->a:LE1/e;

    invoke-virtual {v0}, LE1/e;->d()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    iget-object p1, p0, LE1/b;->a:LE1/e;

    iput-boolean p2, p1, LE1/e;->e:Z

    :cond_1
    return-void
.end method
