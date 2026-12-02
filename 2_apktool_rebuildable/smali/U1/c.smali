.class public final LU1/c;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

.field public final synthetic d:Lk2/l;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lk2/l;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LU1/c;->c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    iput-object p2, p0, LU1/c;->d:Lk2/l;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance v0, LU1/c;

    iget-object v1, p0, LU1/c;->c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    iget-object v2, p0, LU1/c;->d:Lk2/l;

    invoke-direct {v0, v1, v2, p2}, LU1/c;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lk2/l;Lb2/d;)V

    iput-object p1, v0, LU1/c;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LU1/c;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LU1/c;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LU1/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LX1/j;->a:LX1/j;

    iget-object v1, p0, LU1/c;->c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    sget-object v2, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LU1/c;->b:Ljava/lang/Object;

    check-cast p1, Lt2/t;

    const/16 v4, 0x3e80

    const/16 v5, 0x10

    const/4 v6, 0x2

    invoke-static {v4, v5, v6}, Landroid/media/AudioRecord;->getMinBufferSize(III)I

    move-result v2

    mul-int/lit8 v2, v2, 0x2

    const/16 v3, 0x7d00

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v7

    const/4 v8, 0x0

    :try_start_0
    new-instance v9, Landroid/media/AudioRecord;

    const/4 v3, 0x7

    move-object v2, v9

    invoke-direct/range {v2 .. v7}, Landroid/media/AudioRecord;-><init>(IIIII)V

    invoke-virtual {v9}, Landroid/media/AudioRecord;->getState()I

    move-result v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_2

    invoke-virtual {v9}, Landroid/media/AudioRecord;->release()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object p1, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/media/AudioRecord;->stop()V

    :cond_0
    iget-object p1, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/media/AudioRecord;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    :cond_1
    iput-object v8, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    return-object v0

    :catchall_0
    move-exception p1

    goto :goto_4

    :catch_1
    move-exception p1

    goto :goto_2

    :cond_2
    :try_start_2
    invoke-virtual {v9}, Landroid/media/AudioRecord;->startRecording()V

    iput-object v9, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    const/16 v2, 0x280

    new-array v3, v2, [B

    :cond_3
    :goto_0
    invoke-static {p1}, Lt2/v;->o(Lt2/t;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/4 v4, 0x0

    invoke-virtual {v9, v3, v4, v2}, Landroid/media/AudioRecord;->read([BII)I

    move-result v4

    if-lez v4, :cond_3

    iget-object v5, p0, LU1/c;->d:Lk2/l;

    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v4

    const-string v6, "copyOf(...)"

    invoke-static {v6, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v5, v4}, Lk2/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :cond_4
    :try_start_3
    iget-object p1, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Landroid/media/AudioRecord;->stop()V

    :cond_5
    iget-object p1, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    if-eqz p1, :cond_6

    :goto_1
    invoke-virtual {p1}, Landroid/media/AudioRecord;->release()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    :cond_6
    iput-object v8, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    goto :goto_3

    :goto_2
    :try_start_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    iget-object p1, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    if-eqz p1, :cond_7

    invoke-virtual {p1}, Landroid/media/AudioRecord;->stop()V

    :cond_7
    iget-object p1, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    if-eqz p1, :cond_6

    goto :goto_1

    :goto_3
    return-object v0

    :goto_4
    :try_start_6
    iget-object v0, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Landroid/media/AudioRecord;->stop()V

    :cond_8
    iget-object v0, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/media/AudioRecord;->release()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    :catch_3
    :cond_9
    iput-object v8, v1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    throw p1
.end method
