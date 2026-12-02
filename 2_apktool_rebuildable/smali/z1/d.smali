.class public final Lz1/d;
.super Landroid/media/AudioDeviceCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lz1/e;


# direct methods
.method public constructor <init>(Lz1/e;)V
    .locals 0

    iput-object p1, p0, Lz1/d;->a:Lz1/e;

    invoke-direct {p0}, Landroid/media/AudioDeviceCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAudioDevicesAdded([Landroid/media/AudioDeviceInfo;)V
    .locals 1

    const-string p1, "HeadsetAudioRouter"

    const-string v0, "Audio device added, re-routing audio..."

    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lz1/d;->a:Lz1/e;

    invoke-virtual {p1}, Lz1/e;->b()V

    return-void
.end method

.method public final onAudioDevicesRemoved([Landroid/media/AudioDeviceInfo;)V
    .locals 1

    const-string p1, "HeadsetAudioRouter"

    const-string v0, "Audio device removed, re-routing audio..."

    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lz1/d;->a:Lz1/e;

    invoke-virtual {p1}, Lz1/e;->b()V

    return-void
.end method
