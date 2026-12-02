.class public final synthetic Lorg/vosk/android/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lorg/vosk/android/SpeechService$RecognizerThread;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, Lorg/vosk/android/b;->b:I

    iput-object p1, p0, Lorg/vosk/android/b;->c:Lorg/vosk/android/SpeechService$RecognizerThread;

    iput-object p2, p0, Lorg/vosk/android/b;->d:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lorg/vosk/android/b;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lorg/vosk/android/b;->c:Lorg/vosk/android/SpeechService$RecognizerThread;

    iget-object v1, p0, Lorg/vosk/android/b;->d:Ljava/lang/String;

    invoke-static {v0, v1}, Lorg/vosk/android/SpeechService$RecognizerThread;->c(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lorg/vosk/android/b;->c:Lorg/vosk/android/SpeechService$RecognizerThread;

    iget-object v1, p0, Lorg/vosk/android/b;->d:Ljava/lang/String;

    invoke-static {v0, v1}, Lorg/vosk/android/SpeechService$RecognizerThread;->e(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lorg/vosk/android/b;->c:Lorg/vosk/android/SpeechService$RecognizerThread;

    iget-object v1, p0, Lorg/vosk/android/b;->d:Ljava/lang/String;

    invoke-static {v0, v1}, Lorg/vosk/android/SpeechService$RecognizerThread;->b(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
