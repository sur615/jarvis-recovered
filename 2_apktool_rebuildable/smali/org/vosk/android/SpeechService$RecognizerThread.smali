.class final Lorg/vosk/android/SpeechService$RecognizerThread;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vosk/android/SpeechService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "RecognizerThread"
.end annotation


# static fields
.field private static final NO_TIMEOUT:I = -0x1


# instance fields
.field listener:Lorg/vosk/android/RecognitionListener;

.field private volatile paused:Z

.field private remainingSamples:I

.field private volatile reset:Z

.field final synthetic this$0:Lorg/vosk/android/SpeechService;

.field private final timeoutSamples:I


# direct methods
.method public constructor <init>(Lorg/vosk/android/SpeechService;Lorg/vosk/android/RecognitionListener;)V
    .locals 1

    const/4 v0, -0x1

    .line 8
    invoke-direct {p0, p1, p2, v0}, Lorg/vosk/android/SpeechService$RecognizerThread;-><init>(Lorg/vosk/android/SpeechService;Lorg/vosk/android/RecognitionListener;I)V

    return-void
.end method

.method public constructor <init>(Lorg/vosk/android/SpeechService;Lorg/vosk/android/RecognitionListener;I)V
    .locals 1

    .line 1
    iput-object p1, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->paused:Z

    .line 3
    iput-boolean v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->reset:Z

    .line 4
    iput-object p2, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->listener:Lorg/vosk/android/RecognitionListener;

    const/4 p2, -0x1

    if-eq p3, p2, :cond_0

    .line 5
    invoke-static {p1}, Lorg/vosk/android/SpeechService;->access$000(Lorg/vosk/android/SpeechService;)I

    move-result p1

    mul-int/2addr p1, p3

    div-int/lit16 p1, p1, 0x3e8

    iput p1, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->timeoutSamples:I

    goto :goto_0

    .line 6
    :cond_0
    iput p2, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->timeoutSamples:I

    .line 7
    :goto_0
    iget p1, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->timeoutSamples:I

    iput p1, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->remainingSamples:I

    return-void
.end method

.method public static synthetic a(Lorg/vosk/android/SpeechService$RecognizerThread;)V
    .locals 0

    invoke-direct {p0}, Lorg/vosk/android/SpeechService$RecognizerThread;->lambda$run$3()V

    return-void
.end method

.method public static synthetic b(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lorg/vosk/android/SpeechService$RecognizerThread;->lambda$run$1(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic c(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lorg/vosk/android/SpeechService$RecognizerThread;->lambda$run$4(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic d(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/io/IOException;)V
    .locals 0

    invoke-direct {p0, p1}, Lorg/vosk/android/SpeechService$RecognizerThread;->lambda$run$0(Ljava/io/IOException;)V

    return-void
.end method

.method public static synthetic e(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lorg/vosk/android/SpeechService$RecognizerThread;->lambda$run$2(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$run$0(Ljava/io/IOException;)V
    .locals 1

    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->listener:Lorg/vosk/android/RecognitionListener;

    invoke-interface {v0, p1}, Lorg/vosk/android/RecognitionListener;->onError(Ljava/lang/Exception;)V

    return-void
.end method

.method private synthetic lambda$run$1(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->listener:Lorg/vosk/android/RecognitionListener;

    invoke-interface {v0, p1}, Lorg/vosk/android/RecognitionListener;->onResult(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$run$2(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->listener:Lorg/vosk/android/RecognitionListener;

    invoke-interface {v0, p1}, Lorg/vosk/android/RecognitionListener;->onPartialResult(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic lambda$run$3()V
    .locals 1

    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->listener:Lorg/vosk/android/RecognitionListener;

    invoke-interface {v0}, Lorg/vosk/android/RecognitionListener;->onTimeout()V

    return-void
.end method

.method private synthetic lambda$run$4(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->listener:Lorg/vosk/android/RecognitionListener;

    invoke-interface {v0, p1}, Lorg/vosk/android/RecognitionListener;->onFinalResult(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public reset()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->reset:Z

    return-void
.end method

.method public run()V
    .locals 8

    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v0}, Lorg/vosk/android/SpeechService;->access$100(Lorg/vosk/android/SpeechService;)Landroid/media/AudioRecord;

    move-result-object v0

    invoke-virtual {v0}, Landroid/media/AudioRecord;->startRecording()V

    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v0}, Lorg/vosk/android/SpeechService;->access$100(Lorg/vosk/android/SpeechService;)Landroid/media/AudioRecord;

    move-result-object v0

    invoke-virtual {v0}, Landroid/media/AudioRecord;->getRecordingState()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v0}, Lorg/vosk/android/SpeechService;->access$100(Lorg/vosk/android/SpeechService;)Landroid/media/AudioRecord;

    move-result-object v0

    invoke-virtual {v0}, Landroid/media/AudioRecord;->stop()V

    new-instance v0, Ljava/io/IOException;

    const-string v1, "Failed to start recording. Microphone might be already in use."

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v1}, Lorg/vosk/android/SpeechService;->access$200(Lorg/vosk/android/SpeechService;)Landroid/os/Handler;

    move-result-object v1

    new-instance v2, Lorg/vosk/android/a;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3, v0}, Lorg/vosk/android/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v0}, Lorg/vosk/android/SpeechService;->access$300(Lorg/vosk/android/SpeechService;)I

    move-result v0

    new-array v1, v0, [S

    :cond_1
    :goto_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v2

    const/4 v3, -0x1

    if-nez v2, :cond_7

    iget v2, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->timeoutSamples:I

    if-eq v2, v3, :cond_2

    iget v2, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->remainingSamples:I

    if-lez v2, :cond_7

    :cond_2
    iget-object v2, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v2}, Lorg/vosk/android/SpeechService;->access$100(Lorg/vosk/android/SpeechService;)Landroid/media/AudioRecord;

    move-result-object v2

    const/4 v4, 0x0

    invoke-virtual {v2, v1, v4, v0}, Landroid/media/AudioRecord;->read([SII)I

    move-result v2

    iget-boolean v5, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->paused:Z

    if-eqz v5, :cond_3

    goto :goto_0

    :cond_3
    iget-boolean v5, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->reset:Z

    if-eqz v5, :cond_4

    iget-object v5, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v5}, Lorg/vosk/android/SpeechService;->access$400(Lorg/vosk/android/SpeechService;)Lorg/vosk/Recognizer;

    move-result-object v5

    invoke-virtual {v5}, Lorg/vosk/Recognizer;->reset()V

    iput-boolean v4, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->reset:Z

    :cond_4
    if-ltz v2, :cond_6

    iget-object v4, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v4}, Lorg/vosk/android/SpeechService;->access$400(Lorg/vosk/android/SpeechService;)Lorg/vosk/Recognizer;

    move-result-object v4

    invoke-virtual {v4, v1, v2}, Lorg/vosk/Recognizer;->acceptWaveForm([SI)Z

    move-result v4

    if-eqz v4, :cond_5

    iget-object v4, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v4}, Lorg/vosk/android/SpeechService;->access$400(Lorg/vosk/android/SpeechService;)Lorg/vosk/Recognizer;

    move-result-object v4

    invoke-virtual {v4}, Lorg/vosk/Recognizer;->getResult()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v5}, Lorg/vosk/android/SpeechService;->access$200(Lorg/vosk/android/SpeechService;)Landroid/os/Handler;

    move-result-object v5

    new-instance v6, Lorg/vosk/android/b;

    const/4 v7, 0x0

    invoke-direct {v6, p0, v4, v7}, Lorg/vosk/android/b;-><init>(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;I)V

    invoke-virtual {v5, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_1

    :cond_5
    iget-object v4, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v4}, Lorg/vosk/android/SpeechService;->access$400(Lorg/vosk/android/SpeechService;)Lorg/vosk/Recognizer;

    move-result-object v4

    invoke-virtual {v4}, Lorg/vosk/Recognizer;->getPartialResult()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v5}, Lorg/vosk/android/SpeechService;->access$200(Lorg/vosk/android/SpeechService;)Landroid/os/Handler;

    move-result-object v5

    new-instance v6, Lorg/vosk/android/b;

    const/4 v7, 0x1

    invoke-direct {v6, p0, v4, v7}, Lorg/vosk/android/b;-><init>(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;I)V

    invoke-virtual {v5, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_1
    iget v4, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->timeoutSamples:I

    if-eq v4, v3, :cond_1

    iget v3, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->remainingSamples:I

    sub-int/2addr v3, v2

    iput v3, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->remainingSamples:I

    goto :goto_0

    :cond_6
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "error reading audio buffer"

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v0}, Lorg/vosk/android/SpeechService;->access$100(Lorg/vosk/android/SpeechService;)Landroid/media/AudioRecord;

    move-result-object v0

    invoke-virtual {v0}, Landroid/media/AudioRecord;->stop()V

    iget-boolean v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->paused:Z

    if-nez v0, :cond_9

    iget v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->timeoutSamples:I

    if-eq v0, v3, :cond_8

    iget v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->remainingSamples:I

    if-gtz v0, :cond_8

    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v0}, Lorg/vosk/android/SpeechService;->access$200(Lorg/vosk/android/SpeechService;)Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lorg/vosk/android/c;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lorg/vosk/android/c;-><init>(Ljava/lang/Thread;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_2

    :cond_8
    iget-object v0, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v0}, Lorg/vosk/android/SpeechService;->access$400(Lorg/vosk/android/SpeechService;)Lorg/vosk/Recognizer;

    move-result-object v0

    invoke-virtual {v0}, Lorg/vosk/Recognizer;->getFinalResult()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->this$0:Lorg/vosk/android/SpeechService;

    invoke-static {v1}, Lorg/vosk/android/SpeechService;->access$200(Lorg/vosk/android/SpeechService;)Landroid/os/Handler;

    move-result-object v1

    new-instance v2, Lorg/vosk/android/b;

    const/4 v3, 0x2

    invoke-direct {v2, p0, v0, v3}, Lorg/vosk/android/b;-><init>(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;I)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_9
    :goto_2
    return-void
.end method

.method public setPause(Z)V
    .locals 0

    iput-boolean p1, p0, Lorg/vosk/android/SpeechService$RecognizerThread;->paused:Z

    return-void
.end method
