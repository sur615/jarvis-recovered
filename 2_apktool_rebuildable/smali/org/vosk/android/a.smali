.class public final synthetic Lorg/vosk/android/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    iput p2, p0, Lorg/vosk/android/a;->b:I

    iput-object p1, p0, Lorg/vosk/android/a;->d:Ljava/lang/Object;

    iput-object p3, p0, Lorg/vosk/android/a;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lorg/vosk/android/a;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lorg/vosk/android/a;->c:Ljava/lang/Object;

    check-cast v0, Ljava/io/IOException;

    iget-object v1, p0, Lorg/vosk/android/a;->d:Ljava/lang/Object;

    check-cast v1, Lorg/vosk/android/StorageService$Callback;

    invoke-static {v1, v0}, Lorg/vosk/android/StorageService;->c(Lorg/vosk/android/StorageService$Callback;Ljava/io/IOException;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lorg/vosk/android/a;->c:Ljava/lang/Object;

    check-cast v0, Lorg/vosk/Model;

    iget-object v1, p0, Lorg/vosk/android/a;->d:Ljava/lang/Object;

    check-cast v1, Lorg/vosk/android/StorageService$Callback;

    invoke-static {v1, v0}, Lorg/vosk/android/StorageService;->b(Lorg/vosk/android/StorageService$Callback;Lorg/vosk/Model;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lorg/vosk/android/a;->c:Ljava/lang/Object;

    check-cast v0, Ljava/io/IOException;

    iget-object v1, p0, Lorg/vosk/android/a;->d:Ljava/lang/Object;

    check-cast v1, Lorg/vosk/android/SpeechStreamService$RecognizerThread;

    invoke-static {v1, v0}, Lorg/vosk/android/SpeechStreamService$RecognizerThread;->d(Lorg/vosk/android/SpeechStreamService$RecognizerThread;Ljava/io/IOException;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lorg/vosk/android/a;->c:Ljava/lang/Object;

    check-cast v0, Ljava/io/IOException;

    iget-object v1, p0, Lorg/vosk/android/a;->d:Ljava/lang/Object;

    check-cast v1, Lorg/vosk/android/SpeechService$RecognizerThread;

    invoke-static {v1, v0}, Lorg/vosk/android/SpeechService$RecognizerThread;->d(Lorg/vosk/android/SpeechService$RecognizerThread;Ljava/io/IOException;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
