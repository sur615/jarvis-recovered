.class public final Lz1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LH1/a;

.field public b:Landroid/media/AudioRecord;

.field public c:Landroid/media/audiofx/AcousticEchoCanceler;

.field public d:Landroid/media/audiofx/NoiseSuppressor;

.field public e:Landroid/media/audiofx/AutomaticGainControl;

.field public f:Lt2/m0;

.field public final g:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final h:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(LH1/a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz1/c;->a:LH1/a;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lz1/c;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lz1/c;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method
