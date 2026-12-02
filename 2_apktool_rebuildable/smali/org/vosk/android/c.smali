.class public final synthetic Lorg/vosk/android/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Thread;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Thread;I)V
    .locals 0

    iput p2, p0, Lorg/vosk/android/c;->b:I

    iput-object p1, p0, Lorg/vosk/android/c;->c:Ljava/lang/Thread;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, Lorg/vosk/android/c;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lorg/vosk/android/c;->c:Ljava/lang/Thread;

    check-cast v0, Lorg/vosk/android/SpeechStreamService$RecognizerThread;

    invoke-static {v0}, Lorg/vosk/android/SpeechStreamService$RecognizerThread;->b(Lorg/vosk/android/SpeechStreamService$RecognizerThread;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lorg/vosk/android/c;->c:Ljava/lang/Thread;

    check-cast v0, Lorg/vosk/android/SpeechService$RecognizerThread;

    invoke-static {v0}, Lorg/vosk/android/SpeechService$RecognizerThread;->a(Lorg/vosk/android/SpeechService$RecognizerThread;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
