.class public final Lcom/jarvis/assistant/background/JarvisConversationService;
.super Landroid/app/Service;
.source "SourceFile"


# static fields
.field public static volatile C0:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public static final D0:Lw2/v;

.field public static final E0:Ll0/d;

.field public static final F0:Lw2/v;

.field public static final G0:Ll0/d;

.field public static final H0:Lw2/v;

.field public static final I0:Ll0/d;

.field public static final J0:Lw2/v;

.field public static final K0:Ll0/d;

.field public static final L0:Lw2/v;

.field public static final M0:Ll0/d;

.field public static final N0:Lw2/v;

.field public static final O0:Lw2/v;

.field public static final P0:Ll0/d;

.field public static final Q0:Lw2/v;

.field public static final R0:Lw2/v;

.field public static final S0:Lw2/q;

.field public static final T0:Ll0/d;

.field public static final U0:Lw2/q;

.field public static final V0:Ll0/d;


# instance fields
.field public volatile A:Ljava/lang/String;

.field public final A0:Ljava/util/Set;

.field public volatile B:J

.field public B0:Landroid/media/AudioFocusRequest;

.field public volatile C:Ljava/lang/String;

.field public volatile D:J

.field public volatile E:Z

.field public volatile F:Ljava/lang/String;

.field public volatile G:Z

.field public volatile H:I

.field public I:LB1/p;

.field public volatile J:I

.field public volatile K:I

.field public volatile L:Z

.field public volatile M:Z

.field public volatile N:Z

.field public final O:Ljava/lang/Object;

.field public final P:Ljava/util/ArrayList;

.field public Q:I

.field public final R:Ljava/util/ArrayList;

.field public S:I

.field public volatile T:Z

.field public volatile U:Z

.field public volatile V:Z

.field public volatile W:Z

.field public volatile X:Ljava/lang/String;

.field public Y:Lt2/m0;

.field public final Z:I

.field public final a0:F

.field public final b:Ly2/e;

.field public final b0:F

.field public c:LO1/c;

.field public final c0:I

.field public d:Lt2/m0;

.field public final d0:I

.field public e:Ljava/lang/String;

.field public volatile e0:Z

.field public final f:LX1/g;

.field public volatile f0:I

.field public g:Lz1/c;

.field public final g0:I

.field public h:LL1/h;

.field public h0:Ljava/lang/String;

.field public i:LM1/c;

.field public i0:I

.field public j:Lt2/m0;

.field public final j0:LB2/d;

.field public final k:Ljava/lang/StringBuilder;

.field public final k0:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final l:Ljava/lang/StringBuilder;

.field public l0:Lt2/m0;

.field public m:J

.field public final m0:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public n:J

.field public n0:Lorg/vosk/android/SpeechService;

.field public o:Z

.field public o0:Landroid/speech/tts/TextToSpeech;

.field public p:Z

.field public p0:Landroid/os/PowerManager$WakeLock;

.field public q:I

.field public q0:Landroid/net/wifi/WifiManager$WifiLock;

.field public r:I

.field public r0:J

.field public s:F

.field public volatile s0:Z

.field public t:Lt2/m0;

.field public t0:Lz1/e;

.field public volatile u:Z

.field public u0:Ljava/lang/String;

.field public final v:Ljava/io/ByteArrayOutputStream;

.field public v0:Ljava/lang/String;

.field public volatile w:Z

.field public volatile w0:Z

.field public volatile x:J

.field public volatile x0:J

.field public final y:Ljava/util/ArrayDeque;

.field public volatile y0:LS2/a;

.field public final z:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public final z0:LB/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v1

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    new-instance v2, Ll0/d;

    const/16 v3, 0xb

    invoke-direct {v2, v3, v1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->E0:Ll0/d;

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v2, 0xb

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->G0:Ll0/d;

    const/4 v0, 0x0

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v2, 0xb

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->I0:Ll0/d;

    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v2, 0xb

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->K0:Ll0/d;

    const-string v0, "READY"

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->L0:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v2, 0xb

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->M0:Ll0/d;

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v1}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v1

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->N0:Lw2/v;

    new-instance v2, Ll0/d;

    const/16 v3, 0xb

    invoke-direct {v2, v3, v1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    new-instance v1, Lz1/a;

    const/16 v2, 0x1f

    invoke-direct {v1, v2, v0}, Lz1/a;-><init>(IF)V

    invoke-static {v1}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->O0:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v2, 0xb

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->P0:Ll0/d;

    const-string v0, ""

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v1

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->Q0:Lw2/v;

    new-instance v2, Ll0/d;

    const/16 v3, 0xb

    invoke-direct {v2, v3, v1}, Ll0/d;-><init>(ILjava/lang/Object;)V

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->R0:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v2, 0xb

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    const/16 v0, 0x8

    const/4 v1, 0x5

    invoke-static {v0, v1}, Lw2/r;->a(II)Lw2/q;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->S0:Lw2/q;

    new-instance v2, Ll0/d;

    const/16 v3, 0xa

    invoke-direct {v2, v3, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->T0:Ll0/d;

    const/4 v0, 0x4

    invoke-static {v0, v1}, Lw2/r;->a(II)Lw2/q;

    move-result-object v0

    sput-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->U0:Lw2/q;

    new-instance v1, Ll0/d;

    const/16 v2, 0xa

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->V0:Ll0/d;

    sget-object v0, LW1/d;->s:LU0/e;

    invoke-virtual {v0}, LU0/e;->p()LW1/d;

    return-void
.end method

.method public constructor <init>()V
    .locals 12

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    invoke-static {}, Lt2/v;->b()Lt2/n0;

    move-result-object v0

    sget-object v1, Lt2/C;->a:LA2/e;

    invoke-static {v0, v1}, LS2/a;->M(Lb2/g;Lb2/i;)Lb2/i;

    move-result-object v0

    invoke-static {v0}, Lt2/v;->a(Lb2/i;)Ly2/e;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v0, LH1/d;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LH1/d;-><init>(Landroid/content/ComponentCallbacks;I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->f:LX1/g;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    const v0, 0x3cf5c28f    # 0.03f

    iput v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->s:F

    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    new-instance v0, Ljava/util/ArrayDeque;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Ljava/util/ArrayDeque;-><init>(I)V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->y:Ljava/util/ArrayDeque;

    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->z:Ljava/util/concurrent/ConcurrentLinkedQueue;

    const-string v0, ""

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->O:Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->P:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->X:Ljava/lang/String;

    const/16 v1, 0x19

    iput v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->Z:I

    const v1, 0x3d4ccccd    # 0.05f

    iput v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->a0:F

    const/high16 v1, 0x40000000    # 2.0f

    iput v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b0:F

    const/4 v1, 0x5

    iput v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->c0:I

    const/16 v1, 0xa

    iput v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->d0:I

    const/4 v1, 0x4

    iput v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->g0:I

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->h0:Ljava/lang/String;

    invoke-static {}, LB2/e;->a()LB2/d;

    move-result-object v1

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->j0:LB2/d;

    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k0:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v1, Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->m0:Ljava/util/concurrent/ConcurrentLinkedQueue;

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->u0:Ljava/lang/String;

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->v0:Ljava/lang/String;

    new-instance v0, LB/a;

    const/16 v1, 0x8

    invoke-direct {v0, v1, p0}, LB/a;-><init>(ILjava/lang/Object;)V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->z0:LB/a;

    const-string v8, "wake up jarvis"

    const-string v9, "sun jarvis"

    const-string v2, "jarvis"

    const-string v3, "hey jarvis"

    const-string v4, "hi jarvis"

    const-string v5, "hello jarvis"

    const-string v6, "ok jarvis"

    const-string v7, "okay jarvis"

    const-string v10, "suno jarvis"

    const-string v11, "jarvis jarvis"

    filled-new-array/range {v2 .. v11}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->A0:Ljava/util/Set;

    return-void
.end method

.method public static final synthetic A(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic B(Lcom/jarvis/assistant/background/JarvisConversationService;Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->G:Z

    return-void
.end method

.method public static final synthetic C(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->w0:Z

    return-void
.end method

.method public static final synthetic D(Lcom/jarvis/assistant/background/JarvisConversationService;J)V
    .locals 0

    iput-wide p1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->x0:J

    return-void
.end method

.method public static final synthetic E(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->h0:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic F(Lcom/jarvis/assistant/background/JarvisConversationService;J)V
    .locals 0

    iput-wide p1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->B:J

    return-void
.end method

.method public static final G(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 7

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->n0:Lorg/vosk/android/SpeechService;

    if-eqz v0, :cond_1

    goto/16 :goto_2

    :cond_1
    sget-object v0, Lz1/j;->a:Lw2/v;

    sget-object v0, Lz1/j;->d:Lorg/vosk/Model;

    const/4 v1, 0x3

    const/4 v2, 0x0

    const-string v3, "JarvisService"

    if-nez v0, :cond_2

    const-string v0, "Vosk model still loading; triggering init and will start once ready"

    invoke-static {v3, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v3, "getApplicationContext(...)"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    invoke-static {v0, v3}, Lz1/j;->b(Landroid/content/Context;Lt2/t;)V

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v3, LH1/K;

    invoke-direct {v3, p0, v2}, LH1/K;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    invoke-static {v0, v2, v2, v3, v1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto :goto_2

    :cond_2
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->r0:J

    const-string v4, "[\"jarvis\", \"hey jarvis\", \"hi jarvis\", \"hello jarvis\", \"ok jarvis\", \"okay jarvis\", \"wake up jarvis\", \"sun jarvis\", \"suno jarvis\", \"jarvis jarvis\", \"[unk]\"]"

    new-instance v5, Lorg/vosk/Recognizer;

    const/high16 v6, 0x467a0000    # 16000.0f

    invoke-direct {v5, v0, v6, v4}, Lorg/vosk/Recognizer;-><init>(Lorg/vosk/Model;FLjava/lang/String;)V

    const/4 v0, 0x1

    invoke-virtual {v5, v0}, Lorg/vosk/Recognizer;->setWords(Z)V

    sget-object v0, Lz1/j;->e:Lorg/vosk/SpeakerModel;

    if-eqz v0, :cond_3

    invoke-virtual {v5, v0}, Lorg/vosk/Recognizer;->setSpeakerModel(Lorg/vosk/SpeakerModel;)V

    const-string v0, "Attached SpeakerModel to Vosk wake recognizer for owner voice gating"

    invoke-static {v3, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_3
    :goto_0
    new-instance v0, Lorg/vosk/android/SpeechService;

    invoke-direct {v0, v5, v6}, Lorg/vosk/android/SpeechService;-><init>(Lorg/vosk/Recognizer;F)V

    iget-object v4, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->z0:LB/a;

    invoke-virtual {v0, v4}, Lorg/vosk/android/SpeechService;->startListening(Lorg/vosk/android/RecognitionListener;)Z

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->n0:Lorg/vosk/android/SpeechService;

    const-string v0, "Vosk wake-word listening active (strict multi-syllable phrase grammar)"

    invoke-static {v3, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    const-string v5, "Failed to start Vosk SpeechService: "

    invoke-static {v5, v4, v3, v0}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :try_start_1
    iget-object v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->n0:Lorg/vosk/android/SpeechService;

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Lorg/vosk/android/SpeechService;->stop()Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_4
    iput-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->n0:Lorg/vosk/android/SpeechService;

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v3, LH1/L;

    invoke-direct {v3, v0, v2}, LH1/L;-><init>(Ljava/lang/Exception;Lb2/d;)V

    invoke-static {p0, v2, v2, v3, v1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    :goto_2
    return-void
.end method

.method public static final H(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)LX1/d;
    .locals 63

    move-object/from16 v0, p0

    iget-boolean v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    iget-boolean v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    if-eqz v1, :cond_0

    iget-boolean v1, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    if-eqz v1, :cond_0

    const/4 v2, 0x1

    :cond_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    iget-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    if-eqz v2, :cond_1

    iget-boolean v0, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    if-eqz v0, :cond_1

    const-string v0, "Flow prompt and generated/processing item were verified"

    goto :goto_0

    :cond_1
    const-string v0, "Flow output evidence is incomplete"

    :goto_0
    new-instance v2, LX1/d;

    invoke-direct {v2, v1, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :cond_2
    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-nez v0, :cond_3

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, LX1/d;

    const-string v1, "Accessibility service is unavailable"

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :cond_3
    invoke-virtual {v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    if-nez v0, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, LX1/d;

    const-string v1, "The active application screen is unavailable"

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :cond_4
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v1

    const/4 v4, 0x0

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_5
    move-object v1, v4

    :goto_1
    const-string v5, ""

    if-nez v1, :cond_6

    move-object v1, v5

    :cond_6
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v7, "ROOT"

    const-string v8, "toLowerCase(...)"

    invoke-static {v6, v7, v1, v6, v8}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v9, LU0/e;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v9, v0}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v9

    invoke-static {v0}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v10

    invoke-static {v0, v9}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    sget-object v11, LB1/n;->a:LB1/n;

    invoke-virtual {v11, v10, v1, v0}, LB1/n;->k(LB1/p;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, LB1/n;->i()Z

    move-result v0

    if-eqz v0, :cond_7

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, LX1/d;

    const-string v1, "The task was cancelled"

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :cond_7
    invoke-static/range {p1 .. p1}, LB1/n;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v10, LB1/t;->f:Ljava/util/List;

    invoke-static/range {p1 .. p1}, LK2/l;->a0(Ljava/lang/String;)LB1/t;

    move-result-object v10

    iget-boolean v10, v10, LB1/t;->b:Z

    if-eqz v10, :cond_d

    sget-object v0, LB1/n;->b:LB1/e;

    if-eqz v0, :cond_8

    iget-object v4, v0, LB1/e;->H:LB1/d;

    :cond_8
    sget-object v1, LB1/d;->e:LB1/d;

    if-ne v4, v1, :cond_9

    const/4 v1, 0x1

    goto :goto_2

    :cond_9
    move v1, v2

    :goto_2
    if-eqz v0, :cond_a

    iget-object v0, v0, LB1/e;->r:Ljava/util/Set;

    if-eqz v0, :cond_a

    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v0

    goto :goto_3

    :cond_a
    move v0, v2

    :goto_3
    if-eqz v1, :cond_b

    if-lez v0, :cond_b

    const/4 v2, 0x1

    :cond_b
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    if-eqz v1, :cond_c

    if-lez v0, :cond_c

    const-string v1, "Reached list end after verifying "

    const-string v3, " unique items"

    :goto_4
    invoke-static {v0, v1, v3}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_5

    :cond_c
    const-string v1, "Bulk completion lacks verified per-item outcomes and end-of-list evidence (tracked items: "

    const-string v3, ")"

    goto :goto_4

    :goto_5
    new-instance v1, LX1/d;

    invoke-direct {v1, v2, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v2, v1

    goto/16 :goto_1f

    :cond_d
    invoke-static/range {p1 .. p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->W(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_e

    invoke-virtual {v10, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v8, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_e
    if-eqz v4, :cond_f

    invoke-static {v1, v4, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-nez v6, :cond_f

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v2, "Foreground app is \'"

    const-string v3, "\'; expected an app matching \'"

    const-string v5, "\'"

    invoke-static {v2, v1, v3, v4, v5}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, LX1/d;

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :cond_f
    const-string v14, "khol do"

    const-string v15, "app kholo"

    const-string v10, "open"

    const-string v11, "launch"

    const-string v12, "start"

    const-string v13, "kholo"

    filled-new-array/range {v10 .. v15}, [Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_11

    :cond_10
    move v6, v2

    goto :goto_6

    :cond_11
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_12
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_10

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v0, v10, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-eqz v10, :cond_12

    const/4 v6, 0x1

    :goto_6
    const-string v10, "spotify"

    if-eqz v4, :cond_17

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v11

    sparse-switch v11, :sswitch_data_0

    goto :goto_7

    :sswitch_0
    const-string v11, "instagram"

    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_13

    goto :goto_7

    :cond_13
    const-string v5, "insta"

    filled-new-array {v11, v5}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    goto :goto_9

    :sswitch_1
    const-string v11, "com.google.android.gm"

    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_14

    goto :goto_7

    :cond_14
    const-string v5, "gmail"

    const-string v11, "email"

    filled-new-array {v5, v11}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    goto :goto_9

    :sswitch_2
    const-string v11, "chrome"

    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_15

    goto :goto_7

    :cond_15
    const-string v5, "browser"

    const-string v12, "google"

    filled-new-array {v11, v5, v12}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    goto :goto_9

    :sswitch_3
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_16

    goto :goto_7

    :cond_16
    invoke-static {v10}, LK2/l;->E0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    goto :goto_9

    :cond_17
    :goto_7
    if-nez v4, :cond_18

    goto :goto_8

    :cond_18
    move-object v5, v4

    :goto_8
    invoke-static {v5}, Ls2/j;->e1(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LK2/l;->E0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    :goto_9
    const-string v11, "[^\\p{L}\\p{N}]+"

    invoke-static {v11}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v12

    const-string v13, "compile(...)"

    invoke-static {v13, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, Ls2/j;->Y0(I)V

    invoke-virtual {v12, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v12

    invoke-virtual {v12}, Ljava/util/regex/Matcher;->find()Z

    move-result v14

    const/16 v15, 0xa

    if-nez v14, :cond_19

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto :goto_b

    :cond_19
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    move v3, v2

    :goto_a
    invoke-static {v12, v0, v3, v14}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v3

    invoke-virtual {v12}, Ljava/util/regex/Matcher;->find()Z

    move-result v17

    if-nez v17, :cond_40

    invoke-static {v0, v3, v14}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v12, v14

    :goto_b
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_c
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    const/4 v15, 0x3

    if-eqz v14, :cond_1b

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v17, v14

    check-cast v17, Ljava/lang/String;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->length()I

    move-result v2

    if-lt v2, v15, :cond_1a

    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1a
    const/4 v2, 0x0

    const/16 v15, 0xa

    goto :goto_c

    :cond_1b
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_1e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v14, v12

    check-cast v14, Ljava/lang/String;

    invoke-interface {v5, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v17

    if-nez v17, :cond_1d

    const-string v27, "kholo"

    const-string v28, "do"

    const-string v19, "jarvis"

    const-string v20, "please"

    const-string v21, "open"

    const-string v22, "launch"

    const-string v23, "start"

    const-string v24, "app"

    const-string v25, "the"

    const-string v26, "khol"

    filled-new-array/range {v19 .. v28}, [Ljava/lang/String;

    move-result-object v17

    invoke-static/range {v17 .. v17}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v15

    invoke-interface {v15, v14}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_1c

    goto :goto_e

    :cond_1c
    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1d
    :goto_e
    const/4 v15, 0x3

    goto :goto_d

    :cond_1e
    if-eqz v4, :cond_25

    if-eqz v6, :cond_25

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1f

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v2, "Expected application is foreground: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, LX1/d;

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :cond_1f
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_20

    goto :goto_13

    :cond_20
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_25

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LW1/f;

    iget-boolean v12, v5, LW1/f;->j:Z

    if-nez v12, :cond_24

    invoke-virtual {v5}, LW1/f;->d()Z

    move-result v12

    if-eqz v12, :cond_24

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_21

    goto :goto_11

    :cond_21
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_10
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_23

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v5}, LW1/f;->f()Ljava/lang/String;

    move-result-object v15

    move-object/from16 v17, v2

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v2, v7, v15, v2, v8}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v15, 0x0

    invoke-static {v2, v14, v15}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_22

    goto :goto_12

    :cond_22
    move-object/from16 v2, v17

    goto :goto_10

    :cond_23
    :goto_11
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v2, LX1/d;

    const-string v1, "Expected app is foreground and requested destination is visible"

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :cond_24
    move-object/from16 v17, v2

    :goto_12
    move-object/from16 v2, v17

    goto :goto_f

    :cond_25
    :goto_13
    invoke-static {v11}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    invoke-static {v13, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v3, 0x0

    invoke-static {v3}, Ls2/j;->Y0(I)V

    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    move-result v3

    if-nez v3, :cond_26

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    goto :goto_14

    :cond_26
    new-instance v15, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-direct {v15, v3}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v3, 0x0

    :cond_27
    invoke-static {v2, v0, v3, v15}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v3

    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    move-result v5

    if-nez v5, :cond_27

    invoke-static {v0, v3, v15}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v2, v15

    :goto_14
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_28
    :goto_15
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_29

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v11, v5

    check-cast v11, Ljava/lang/String;

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v11

    const/4 v12, 0x3

    if-lt v11, v12, :cond_28

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_15

    :cond_29
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2a
    :goto_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2b

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v11, v5

    check-cast v11, Ljava/lang/String;

    const-string v61, "wale"

    const-string v62, "wali"

    const-string v19, "jarvis"

    const-string v20, "please"

    const-string v21, "open"

    const-string v22, "launch"

    const-string v23, "start"

    const-string v24, "spotify"

    const-string v25, "youtube"

    const-string v26, "instagram"

    const-string v27, "playlist"

    const-string v28, "meri"

    const-string v29, "mera"

    const-string v30, "par"

    const-string v31, "mein"

    const-string v32, "find"

    const-string v33, "search"

    const-string v34, "look"

    const-string v35, "song"

    const-string v36, "track"

    const-string v37, "play"

    const-string v38, "karo"

    const-string v39, "kar"

    const-string v40, "do"

    const-string v41, "dhundo"

    const-string v42, "dhoondh"

    const-string v43, "liked"

    const-string v44, "reels"

    const-string v45, "posts"

    const-string v46, "unlike"

    const-string v47, "all"

    const-string v48, "every"

    const-string v49, "the"

    const-string v50, "for"

    const-string v51, "and"

    const-string v52, "with"

    const-string v53, "aur"

    const-string v54, "ko"

    const-string v55, "pe"

    const-string v56, "se"

    const-string v57, "ke"

    const-string v58, "ki"

    const-string v59, "ka"

    const-string v60, "bajao"

    filled-new-array/range {v19 .. v62}, [Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v12

    invoke-interface {v12, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_2a

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_16

    :cond_2b
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_17
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_30

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, LW1/f;

    iget-boolean v13, v12, LW1/f;->j:Z

    if-nez v13, :cond_2f

    invoke-virtual {v12}, LW1/f;->d()Z

    move-result v13

    if-eqz v13, :cond_2f

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v13

    if-nez v13, :cond_2f

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_2d

    :cond_2c
    move-object/from16 p0, v2

    goto :goto_19

    :cond_2d
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_18
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_2c

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v12}, LW1/f;->f()Ljava/lang/String;

    move-result-object v15

    move-object/from16 p0, v2

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v2, v7, v15, v2, v8}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v15, 0x0

    invoke-static {v2, v14, v15}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_2e

    goto :goto_1a

    :cond_2e
    move-object/from16 v2, p0

    goto :goto_18

    :goto_19
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1a
    move-object/from16 v2, p0

    goto :goto_17

    :cond_2f
    move-object/from16 p0, v2

    goto :goto_1a

    :cond_30
    const-string v2, "play it"

    const-string v5, "bajao"

    const-string v11, "play"

    const-string v12, "play karo"

    filled-new-array {v11, v12, v2, v5}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_31

    goto/16 :goto_1d

    :cond_31
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_32
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    const/4 v11, 0x0

    invoke-static {v0, v5, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-eqz v5, :cond_32

    invoke-static {v1, v10, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_33

    const-string v0, "youtube"

    invoke-static {v1, v0, v11}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_34

    :cond_33
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_35

    :cond_34
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, LX1/d;

    const-string v1, "Could not uniquely match the requested track in the active player"

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1f

    :cond_35
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_37

    :cond_36
    const/4 v2, 0x0

    goto :goto_1b

    :cond_37
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_38
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_36

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/f;

    invoke-virtual {v1}, LW1/f;->f()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v2, v7, v1, v2, v8}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "pause"

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_39

    const-string v2, "now playing"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_39

    const-string v2, "currently playing"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_38

    :cond_39
    const/4 v2, 0x1

    :goto_1b
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v2, :cond_3a

    const-string v1, "Unique requested track is visible and player exposes a pause/playing state"

    goto :goto_1c

    :cond_3a
    const-string v1, "Requested track is visible, but active playback is not confirmed"

    :goto_1c
    new-instance v2, LX1/d;

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1f

    :cond_3b
    :goto_1d
    const-string v11, "dhoondh"

    const-string v12, "talaash"

    const-string v7, "search"

    const-string v8, "find"

    const-string v9, "look for"

    const-string v10, "dhundo"

    filled-new-array/range {v7 .. v12}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_3c

    goto :goto_1e

    :cond_3c
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    const/4 v5, 0x0

    invoke-static {v0, v2, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_3d

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v11, 0x1

    if-ne v0, v11, :cond_3e

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v2, LX1/d;

    const-string v1, "One visible, non-editable result matches the requested terms"

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1f

    :cond_3e
    :goto_1e
    if-eqz v6, :cond_3f

    if-eqz v4, :cond_3f

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, LX1/d;

    const-string v1, "The app is foreground, but the requested destination is not verified"

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1f

    :cond_3f
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, LX1/d;

    const-string v1, "No local verifier is available for this goal type"

    invoke-direct {v2, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_1f
    return-object v2

    :cond_40
    const/16 v17, 0x1

    goto/16 :goto_a

    nop

    :sswitch_data_0
    .sparse-switch
        -0x77221946 -> :sswitch_3
        -0x51212d86 -> :sswitch_2
        -0x2067cf93 -> :sswitch_1
        0x1b907b2 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final I(Lcom/jarvis/assistant/background/JarvisConversationService;LW1/A;Ljava/lang/String;Ld2/c;)Ljava/io/Serializable;
    .locals 16

    move-object/from16 v0, p3

    const/4 v1, 0x0

    instance-of v2, v0, LH1/N;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, LH1/N;

    iget v3, v2, LH1/N;->k:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LH1/N;->k:I

    goto :goto_0

    :cond_0
    new-instance v2, LH1/N;

    move-object/from16 v3, p0

    invoke-direct {v2, v3, v0}, LH1/N;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ld2/c;)V

    :goto_0
    iget-object v0, v2, LH1/N;->i:Ljava/lang/Object;

    sget-object v3, Lc2/a;->b:Lc2/a;

    iget v4, v2, LH1/N;->k:I

    const-string v5, "toLowerCase(...)"

    const-string v6, "ROOT"

    const-string v7, ""

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v4, :cond_3

    if-eq v4, v9, :cond_2

    if-ne v4, v8, :cond_1

    iget v4, v2, LH1/N;->h:I

    iget v11, v2, LH1/N;->g:I

    iget v12, v2, LH1/N;->f:I

    iget-object v13, v2, LH1/N;->e:Lkotlin/jvm/internal/t;

    iget-object v14, v2, LH1/N;->d:Lkotlin/jvm/internal/t;

    iget-object v15, v2, LH1/N;->c:Ljava/lang/String;

    iget-object v8, v2, LH1/N;->b:LW1/A;

    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 p0, v15

    move-object v15, v14

    move-object v14, v0

    const/4 v0, 0x2

    goto/16 :goto_9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v4, v2, LH1/N;->h:I

    iget v8, v2, LH1/N;->g:I

    iget v11, v2, LH1/N;->f:I

    iget-object v12, v2, LH1/N;->d:Lkotlin/jvm/internal/t;

    iget-object v13, v2, LH1/N;->c:Ljava/lang/String;

    iget-object v14, v2, LH1/N;->b:LW1/A;

    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v15, v13

    move-object v13, v12

    move v12, v11

    move v11, v8

    move-object v8, v14

    goto/16 :goto_5

    :cond_3
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V

    invoke-static/range {p2 .. p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v0}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v4, v6, v0, v4, v5}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_4
    move-object v0, v10

    :goto_1
    if-nez v0, :cond_5

    move-object v0, v7

    :cond_5
    const-string v4, "flow.google"

    invoke-static {v0, v4, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v8

    if-nez v8, :cond_7

    move-object/from16 v8, p2

    invoke-static {v8, v4, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_2

    :cond_6
    move v4, v1

    goto :goto_3

    :cond_7
    :goto_2
    move v4, v9

    :goto_3
    new-instance v8, Lkotlin/jvm/internal/t;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    iput-object v7, v8, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    const/16 v11, 0xc

    move v13, v1

    move v12, v11

    move-object v11, v8

    move v8, v4

    move-object v4, v2

    move-object v2, v0

    move-object/from16 v0, p1

    :goto_4
    if-ge v13, v12, :cond_16

    iput-object v0, v4, LH1/N;->b:LW1/A;

    iput-object v2, v4, LH1/N;->c:Ljava/lang/String;

    iput-object v11, v4, LH1/N;->d:Lkotlin/jvm/internal/t;

    iput-object v10, v4, LH1/N;->e:Lkotlin/jvm/internal/t;

    iput v8, v4, LH1/N;->f:I

    iput v12, v4, LH1/N;->g:I

    iput v13, v4, LH1/N;->h:I

    iput v9, v4, LH1/N;->k:I

    const-wide/16 v14, 0x12c

    invoke-static {v14, v15, v4}, Lt2/v;->g(JLb2/d;)Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v3, :cond_8

    goto/16 :goto_e

    :cond_8
    move-object v15, v2

    move-object v2, v4

    move v4, v13

    move-object v13, v11

    move v11, v12

    move v12, v8

    move-object v8, v0

    :goto_5
    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    goto :goto_6

    :cond_9
    move-object v0, v10

    :goto_6
    if-eqz v0, :cond_a

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v0

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_7

    :cond_a
    move-object v0, v10

    :goto_7
    if-nez v0, :cond_b

    move-object v0, v7

    :cond_b
    const-string v14, "chrome"

    invoke-static {v0, v14, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v14

    if-nez v14, :cond_d

    const-string v14, "browser"

    invoke-static {v0, v14, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_c

    goto :goto_8

    :cond_c
    move-object v0, v8

    move v10, v9

    move v8, v12

    move v9, v1

    move-object v1, v2

    move v12, v11

    move-object v11, v13

    move-object v2, v15

    goto/16 :goto_c

    :cond_d
    :goto_8
    iput-object v8, v2, LH1/N;->b:LW1/A;

    iput-object v15, v2, LH1/N;->c:Ljava/lang/String;

    iput-object v13, v2, LH1/N;->d:Lkotlin/jvm/internal/t;

    iput-object v13, v2, LH1/N;->e:Lkotlin/jvm/internal/t;

    iput v12, v2, LH1/N;->f:I

    iput v11, v2, LH1/N;->g:I

    iput v4, v2, LH1/N;->h:I

    const/4 v0, 0x2

    iput v0, v2, LH1/N;->k:I

    invoke-virtual {v8, v2}, LW1/A;->t(Ld2/c;)Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v3, :cond_e

    goto/16 :goto_e

    :cond_e
    move-object/from16 p0, v15

    move-object v15, v13

    :goto_9
    iput-object v14, v13, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    iget-object v13, v15, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    sget-object v14, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v14, v6, v13, v14, v5}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v12, :cond_12

    const-string v14, "google flow can make mistakes"

    const-string v0, "new project"

    const-string v10, "what do you want to create"

    const-string v9, "start creating or drop media"

    const-string v1, "long live the process"

    filled-new-array {v10, v9, v1, v14, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_f

    move-object/from16 v0, p0

    const/4 v9, 0x0

    goto :goto_b

    :cond_f
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_11

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v9, 0x0

    invoke-static {v13, v1, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_10

    goto :goto_d

    :cond_11
    const/4 v9, 0x0

    move-object/from16 v0, p0

    goto :goto_b

    :cond_12
    move v9, v1

    invoke-static/range {p0 .. p0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_15

    move-object/from16 v0, p0

    invoke-static {v13, v0, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_15

    const/16 v1, 0x2e

    const-string v10, "<this>"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "missingDelimiterValue"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v10, 0x6

    invoke-static {v0, v1, v9, v9, v10}, Ls2/j;->N0(Ljava/lang/CharSequence;CIZI)I

    move-result v1

    const/4 v10, -0x1

    if-ne v1, v10, :cond_13

    move-object v1, v0

    goto :goto_a

    :cond_13
    invoke-virtual {v0, v9, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    const-string v10, "substring(...)"

    invoke-static {v10, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_a
    invoke-static {v13, v1, v9}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_14

    goto :goto_d

    :cond_14
    :goto_b
    move-object v1, v2

    const/4 v10, 0x1

    move-object v2, v0

    move-object v0, v8

    move v8, v12

    move v12, v11

    move-object v11, v15

    :goto_c
    add-int/lit8 v13, v4, 0x1

    move-object v4, v1

    move v1, v9

    move v9, v10

    const/4 v10, 0x0

    goto/16 :goto_4

    :cond_15
    :goto_d
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v1, v15, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    new-instance v3, LX1/d;

    invoke-direct {v3, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_e

    :cond_16
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object v1, v11, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    new-instance v3, LX1/d;

    invoke-direct {v3, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_e
    return-object v3
.end method

.method public static K(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 6

    const/4 v0, 0x0

    invoke-static {p0, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    return v2

    :cond_0
    const/16 v1, 0x20

    new-array v3, v2, [C

    aput-char v1, v3, v0

    invoke-static {p0, v3}, Ls2/j;->a1(Ljava/lang/String;[C)Ljava/util/List;

    move-result-object p0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Ljava/lang/String;

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-static {v3}, LY1/i;->G0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p0

    new-array v3, v2, [C

    aput-char v1, v3, v0

    invoke-static {p1, v3}, Ls2/j;->a1(Ljava/lang/String;[C)Ljava/util/List;

    move-result-object p1

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_3
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    invoke-static {v1}, LY1/i;->G0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    invoke-interface {p0}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6

    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_2

    :cond_5
    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1, p0}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    invoke-interface {v1, p1}, Ljava/util/Collection;->retainAll(Ljava/util/Collection;)Z

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v1

    int-to-float v1, v1

    new-instance v3, Ljava/util/LinkedHashSet;

    invoke-direct {v3, p0}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    invoke-static {v3, p1}, LY1/o;->l0(Ljava/util/Collection;Ljava/lang/Iterable;)V

    invoke-interface {v3}, Ljava/util/Set;->size()I

    move-result p0

    int-to-float p0, p0

    div-float/2addr v1, p0

    const p0, 0x3f1eb852    # 0.62f

    cmpl-float p0, v1, p0

    if-ltz p0, :cond_6

    move v0, v2

    :cond_6
    :goto_2
    return v0
.end method

.method public static L(Ljava/lang/String;)Z
    .locals 11

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    const-string v2, "toLowerCase(...)"

    invoke-static {v0, v1, p0, v0, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v7, "enter the code"

    const-string v8, "enter otp"

    const-string v0, "need your permission"

    const-string v1, "need permission"

    const-string v2, "please confirm"

    const-string v3, "please provide"

    const-string v4, "which account"

    const-string v5, "which one"

    const-string v6, "what should i"

    const-string v9, "verification code"

    const-string v10, "approve this"

    filled-new-array/range {v0 .. v10}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {p0, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v2, 0x1

    :cond_2
    :goto_0
    return v2
.end method

.method public static M(Ljava/lang/String;)Ljava/lang/String;
    .locals 23

    const/4 v0, 0x0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v2, "ROOT"

    const-string v3, "toLowerCase(...)"

    move-object/from16 v4, p0

    invoke-static {v1, v2, v4, v1, v3}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "[^\\p{L}\\p{N} ]+"

    const-string v3, "compile(...)"

    const-string v4, " "

    const-string v5, "replaceAll(...)"

    invoke-static {v2, v3, v1, v4, v5}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\\s+"

    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_0

    const-string v0, ""

    return-object v0

    :cond_0
    const-string v2, "screen"

    invoke-static {v1, v2, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_2

    const-string v2, "share"

    invoke-static {v1, v2, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "sharing"

    invoke-static {v1, v2, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_2

    :cond_1
    const-string v0, "screen share status"

    return-object v0

    :cond_2
    const-string v2, "accessibility"

    invoke-static {v1, v2, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_8

    const-string v2, "permission"

    invoke-static {v1, v2, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_3

    goto/16 :goto_2

    :cond_3
    const-string v2, "not visible"

    invoke-static {v1, v2, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_7

    const-string v2, "can\'t see"

    invoke-static {v1, v2, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_7

    const-string v2, "cannot see"

    invoke-static {v1, v2, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_7

    const-string v2, "nothing is showing"

    invoke-static {v1, v2, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_1

    :cond_4
    const-string v19, "on"

    const-string v20, "in"

    const-string v3, "the"

    const-string v4, "a"

    const-string v5, "an"

    const-string v6, "i"

    const-string v7, "am"

    const-string v8, "is"

    const-string v9, "are"

    const-string v10, "it"

    const-string v11, "to"

    const-string v12, "and"

    const-string v13, "now"

    const-string v14, "just"

    const-string v15, "please"

    const-string v16, "your"

    const-string v17, "this"

    const-string v18, "that"

    const-string v21, "for"

    const-string v22, "with"

    filled-new-array/range {v3 .. v22}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    const/4 v3, 0x1

    new-array v3, v3, [C

    const/16 v4, 0x20

    aput-char v4, v3, v0

    invoke-static {v1, v3}, Ls2/j;->a1(Ljava/lang/String;[C)Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    const/4 v6, 0x2

    if-le v5, v6, :cond_5

    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_6
    invoke-static {v1}, LY1/i;->n0(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LY1/i;->y0(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-string v2, " "

    const/4 v3, 0x0

    const/16 v6, 0x3e

    invoke-static/range {v1 .. v6}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_7
    :goto_1
    const-string v0, "screen visibility status"

    return-object v0

    :cond_8
    :goto_2
    const-string v0, "permission status"

    return-object v0
.end method

.method public static Q(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    const-string v0, "literal"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "quote(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "(?<![\\p{L}\\p{N}])"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "(?![\\p{L}\\p{N}])"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "pattern"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p1

    const-string v0, "compile(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "input"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    move-result p0

    return p0
.end method

.method public static W(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    const-string v2, "toLowerCase(...)"

    invoke-static {v0, v1, p0, v0, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "instagram"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_0

    goto/16 :goto_3

    :cond_0
    const-string v0, "spotify"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_1

    goto/16 :goto_3

    :cond_1
    const-string v0, "youtube"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_2

    goto/16 :goto_3

    :cond_2
    const-string v0, "amazon"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_3

    goto/16 :goto_3

    :cond_3
    const-string v0, "gmail"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_b

    const-string v0, "email"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_4

    goto/16 :goto_2

    :cond_4
    const-string v0, "whatsapp"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_5

    goto/16 :goto_3

    :cond_5
    const-string v0, "where is my train"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_a

    const-string v0, "train"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    const-string v0, "station"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_a

    const-string v0, "route"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_a

    const-string v0, "secunderabad"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_a

    const-string v0, "kagaznagar"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_1

    :cond_6
    const-string v0, "google photos"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_9

    const-string v0, "photos app"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_0

    :cond_7
    const-string v0, "chrome"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_c

    const-string v2, "browser"

    invoke-static {p0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_c

    const-string v2, "github"

    invoke-static {p0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_c

    const-string v2, "repository"

    invoke-static {p0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_c

    const-string v2, "google search"

    invoke-static {p0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_8

    goto :goto_3

    :cond_8
    const/4 v0, 0x0

    goto :goto_3

    :cond_9
    :goto_0
    const-string v0, "photos"

    goto :goto_3

    :cond_a
    :goto_1
    const-string v0, "whereismytrain"

    goto :goto_3

    :cond_b
    :goto_2
    const-string v0, "com.google.android.gm"

    :cond_c
    :goto_3
    return-object v0
.end method

.method public static final a(Lcom/jarvis/assistant/background/JarvisConversationService;)J
    .locals 4

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string p0, "toString(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    const-string v2, "toLowerCase(...)"

    invoke-static {p0, v1, v0, p0, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object v0, LB1/t;->f:Ljava/util/List;

    invoke-static {p0}, LK2/l;->a0(Ljava/lang/String;)LB1/t;

    move-result-object v0

    iget-boolean v0, v0, LB1/t;->b:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const-string v0, "instagram"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const-wide/32 v0, 0x75300

    goto :goto_1

    :cond_1
    const-string v0, "spotify"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_4

    const-string v0, "play"

    const-string v2, "bajao"

    const-string v3, "chalao"

    filled-new-array {v0, v2, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {p0, v2, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_3

    const-wide/32 v0, 0x1d4c0

    goto :goto_1

    :cond_4
    :goto_0
    const-wide/16 v0, 0x61a8

    :goto_1
    return-wide v0
.end method

.method public static final b(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)V
    .locals 13

    const/4 v0, 0x2

    iget-boolean v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->w0:Z

    if-nez v1, :cond_2c

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iget-wide v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->x0:J

    sub-long/2addr v1, v3

    const-wide/16 v3, 0xdac

    cmp-long v1, v1, v3

    if-gez v1, :cond_0

    goto/16 :goto_d

    :cond_0
    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v2, "ROOT"

    const-string v3, "toLowerCase(...)"

    invoke-static {v1, v2, p1, v1, v3}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x5

    new-array v2, v2, [C

    fill-array-data v2, :array_0

    invoke-static {v1, v2}, Ls2/j;->i1(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_2c

    iget-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->v0:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto/16 :goto_d

    :cond_1
    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v2

    instance-of v3, v2, Lcom/jarvis/assistant/JarvisApp;

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    check-cast v2, Lcom/jarvis/assistant/JarvisApp;

    goto :goto_0

    :cond_2
    move-object v2, v4

    :goto_0
    const/4 v3, 0x0

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lcom/jarvis/assistant/JarvisApp;->c()LE1/e;

    move-result-object v2

    iget-boolean v2, v2, LE1/e;->e:Z

    goto :goto_1

    :cond_3
    move v2, v3

    :goto_1
    const-string v5, "turning on"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    const-string v6, "torch"

    const-string v7, "flash"

    const-string v8, "it"

    const/4 v9, 0x1

    if-nez v5, :cond_5

    const-string v5, "turned on"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_5

    const-string v5, "torch on"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_5

    const-string v5, "flash on"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_5

    const-string v5, "already on"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_4

    const-string v5, "already turned on"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-eqz v5, :cond_6

    :cond_4
    if-nez v2, :cond_6

    :cond_5
    invoke-static {v1, v7, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_2b

    invoke-static {v1, v6, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_2b

    invoke-static {v1, v8, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-eqz v5, :cond_6

    goto/16 :goto_b

    :cond_6
    const-string v5, "turning off"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_8

    const-string v5, "turned off"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_8

    const-string v5, "torch off"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_8

    const-string v5, "flash off"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_8

    const-string v5, "already off"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_7

    const-string v5, "already turned off"

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-eqz v5, :cond_9

    :cond_7
    if-eqz v2, :cond_9

    :cond_8
    invoke-static {v1, v7, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_2a

    invoke-static {v1, v6, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_2a

    invoke-static {v1, v8, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_9

    goto/16 :goto_a

    :cond_9
    const-string v2, "setting brightness"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    const-string v5, "decreas"

    const-string v6, "increas"

    const/16 v7, 0x32

    const-string v10, "(\\d{1,3})\\s*(?:%|percent)?\\b"

    const-string v11, "matcher(...)"

    const-string v12, "compile(...)"

    if-nez v2, :cond_25

    const-string v2, "adjusting brightness"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_25

    const-string v2, "increasing brightness"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_25

    const-string v2, "decreasing brightness"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_a

    goto/16 :goto_9

    :cond_a
    const-string v2, "setting volume"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_20

    const-string v2, "adjusting volume"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_20

    const-string v2, "increasing volume"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_20

    const-string v2, "decreasing volume"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_20

    const-string v2, "muting"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_b

    goto/16 :goto_8

    :cond_b
    const-string v2, "searching for "

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_1f

    const-string v2, "searching google for "

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_c

    goto/16 :goto_7

    :cond_c
    const-string v2, "playing "

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_11

    const-string p1, "^(?:playing\\s+(?:your\\s+favou?rite\\s+song,\\s+)?)(.+?)(?:\\s*,?\\s*on\\s+youtube)?$"

    invoke-static {p1, v12, v1, v11}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-static {p1, v3, v1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object p1

    if-eqz p1, :cond_29

    invoke-virtual {p1}, Ls2/e;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ls2/d;

    invoke-virtual {p1, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    new-array v0, v0, [C

    fill-array-data v0, :array_1

    invoke-static {p1, v0}, Ls2/j;->i1(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_29

    const-string v0, "music"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d

    const-string v0, "video"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d

    const-string v0, "a video"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d

    const-string v0, "a song"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_10

    :cond_d
    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object p1

    instance-of v0, p1, Lcom/jarvis/assistant/JarvisApp;

    if-eqz v0, :cond_e

    move-object v4, p1

    check-cast v4, Lcom/jarvis/assistant/JarvisApp;

    :cond_e
    const-string p1, "my favorite song"

    if-eqz v4, :cond_10

    invoke-virtual {v4}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v0

    invoke-virtual {v0, p1}, Lh1/o;->n(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_f

    goto :goto_2

    :cond_f
    move-object p1, v0

    :cond_10
    :goto_2
    new-instance v4, LC1/o;

    invoke-direct {v4, p1}, LC1/o;-><init>(Ljava/lang/String;)V

    const-string p1, "ASSISTANT_YOUTUBE_PLAY"

    goto/16 :goto_c

    :cond_11
    const-string v2, "subscribing"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_12

    sget-object v4, LC1/x;->a:LC1/x;

    const-string p1, "ASSISTANT_YOUTUBE_SUBSCRIBE"

    goto/16 :goto_c

    :cond_12
    const-string v2, "full screen"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_1e

    const-string v2, "fullscreen"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_13

    goto/16 :goto_6

    :cond_13
    const-string v2, "deleting"

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_15

    const-string p1, "everyone"

    invoke-static {v1, p1, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    const-string v2, "(?:to|for|from)\\s+([a-zA-Z0-9\\s]+?)(?:\\s+(?:for|from)\\s+everyone)?$"

    invoke-static {v2, v12, v1, v11}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v2

    invoke-static {v2, v3, v1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v2

    if-eqz v2, :cond_14

    invoke-virtual {v2}, Ls2/e;->a()Ljava/util/List;

    move-result-object v2

    invoke-static {v2, v9}, LY1/i;->r0(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_14

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_14

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_14

    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_14

    const-string p1, "me"

    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_14

    move-object v4, v2

    :cond_14
    new-instance p1, LC1/C;

    invoke-direct {p1, v4, v0}, LC1/C;-><init>(Ljava/lang/String;Z)V

    const-string v0, "ASSISTANT_WHATSAPP_DELETE"

    move-object v4, p1

    move-object p1, v0

    goto/16 :goto_c

    :cond_15
    const-string v2, "sending whatsapp message to "

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_1d

    const-string v2, "sending message to "

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_16

    goto/16 :goto_5

    :cond_16
    const-string p1, "opening "

    invoke-static {v1, p1, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    const-string v5, "website"

    if-eqz v2, :cond_18

    const-string v2, "in browser"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_17

    const-string v2, "in chrome"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_17

    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_17

    const-string v2, ".com"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_17

    const-string v2, ".org"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_17

    const-string v2, ".dev"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_17

    const-string v2, ".in"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_17

    const-string v2, ".net"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_17

    const-string v2, ".io"

    invoke-static {v1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_18

    :cond_17
    const-string p1, "^(?:opening\\s+website\\s+|opening\\s+)(.+?)(?:\\s+in\\s+browser|\\s+in\\s+chrome|\\s+website)?$"

    invoke-static {p1, v12, v1, v11}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-static {p1, v3, v1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object p1

    if-eqz p1, :cond_29

    invoke-virtual {p1}, Ls2/e;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ls2/d;

    invoke-virtual {p1, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LE1/a;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v4, LC1/l;

    invoke-static {p1}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-direct {v4, p1}, LC1/l;-><init>(Ljava/util/List;)V

    const-string p1, "ASSISTANT_OPEN_WEBSITE"

    goto/16 :goto_c

    :cond_18
    const-string v2, "calling "

    invoke-static {v1, v2, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_1a

    const-string p1, "^calling\\s+([a-zA-Z0-9\\s+]+?)(?:\\s+on\\s+whatsapp)?$"

    invoke-static {p1, v12, v1, v11}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-static {p1, v3, v1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object p1

    if-eqz p1, :cond_29

    invoke-virtual {p1}, Ls2/e;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ls2/d;

    invoke-virtual {p1, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_29

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-lt v2, v0, :cond_29

    const-string v0, "that"

    const-string v2, "you"

    const-string v5, "someone"

    filled-new-array {v8, v0, v2, v5}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_29

    const-string v0, "whatsapp"

    invoke-static {v1, v0, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_19

    new-instance v0, LC1/B;

    invoke-direct {v0, p1, v3}, LC1/B;-><init>(Ljava/lang/String;Z)V

    :goto_3
    move-object v4, v0

    goto :goto_4

    :cond_19
    new-instance v0, LC1/n;

    invoke-direct {v0, p1}, LC1/n;-><init>(Ljava/lang/String;)V

    goto :goto_3

    :goto_4
    const-string p1, "ASSISTANT_CALL"

    goto/16 :goto_c

    :cond_1a
    invoke-static {v1, p1, v3}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_1b

    const-string p1, "^opening\\s+([a-zA-Z0-9\\s]+?)(?:\\s+app)?$"

    invoke-static {p1, v12, v1, v11}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-static {p1, v3, v1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object p1

    if-eqz p1, :cond_29

    invoke-virtual {p1}, Ls2/e;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ls2/d;

    invoke-virtual {p1, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_29

    const-string v0, "tab"

    const-string v2, "browser"

    const-string v3, "chrome"

    filled-new-array {v5, v0, v2, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_29

    new-instance v4, LC1/k;

    invoke-direct {v4, p1}, LC1/k;-><init>(Ljava/lang/String;)V

    const-string p1, "ASSISTANT_OPEN_APP"

    goto/16 :goto_c

    :cond_1b
    const-string p1, "going to the background"

    invoke-static {v1, p1, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1c

    const-string p1, "going in the background"

    invoke-static {v1, p1, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1c

    const-string p1, "going to background"

    invoke-static {v1, p1, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-eqz p1, :cond_29

    :cond_1c
    sget-object v4, LC1/i;->a:LC1/i;

    const-string p1, "ASSISTANT_BACKGROUND"

    goto/16 :goto_c

    :cond_1d
    :goto_5
    sget-object v2, Ls2/i;->b:[Ls2/i;

    const/16 v2, 0x42

    const-string v5, "^(?:sending\\s+whatsapp\\s+message\\s+to\\s+|sending\\s+message\\s+to\\s+)([a-zA-Z0-9\\s]+?):\\s*(.+)$"

    invoke-static {v5, v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    move-result-object v2

    invoke-static {v12, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    invoke-static {v11, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2, v3, p1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object p1

    if-eqz p1, :cond_29

    invoke-virtual {p1}, Ls2/e;->a()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ls2/d;

    invoke-virtual {v2, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Ls2/e;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ls2/d;

    invoke-virtual {p1, v0}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_29

    invoke-static {p1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_29

    new-instance v4, LC1/D;

    invoke-direct {v4, v2, p1}, LC1/D;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "ASSISTANT_WHATSAPP_SEND"

    goto/16 :goto_c

    :cond_1e
    :goto_6
    sget-object v4, LC1/y;->a:LC1/y;

    const-string p1, "ASSISTANT_YOUTUBE_FULLSCREEN"

    goto/16 :goto_c

    :cond_1f
    :goto_7
    const-string p1, "^(?:searching\\s+for\\s+|searching\\s+google\\s+for\\s+)(.+?)(?:\\s+(?:on\\s+google|in\\s+browser))?$"

    invoke-static {p1, v12, v1, v11}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-static {p1, v3, v1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object p1

    if-eqz p1, :cond_29

    invoke-virtual {p1}, Ls2/e;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ls2/d;

    invoke-virtual {p1, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_29

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-le v0, v9, :cond_29

    new-instance v4, LC1/v;

    invoke-direct {v4, p1}, LC1/v;-><init>(Ljava/lang/String;)V

    const-string p1, "ASSISTANT_WEB_SEARCH"

    goto/16 :goto_c

    :cond_20
    :goto_8
    invoke-static {v10, v12, v1, v11}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-static {p1, v3, v1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object p1

    if-eqz p1, :cond_22

    invoke-virtual {p1}, Ls2/e;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ls2/d;

    invoke-virtual {p1, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ls2/q;->x0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_21

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v7

    :cond_21
    new-instance v4, LC1/z;

    invoke-direct {v4, v7, v3, v3}, LC1/z;-><init>(IIZ)V

    const-string p1, "ASSISTANT_VOLUME_SET"

    goto/16 :goto_c

    :cond_22
    invoke-static {v1, v6, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-eqz p1, :cond_23

    new-instance v4, LC1/z;

    invoke-direct {v4, v3, v9, v9}, LC1/z;-><init>(IIZ)V

    const-string p1, "ASSISTANT_VOLUME_UP"

    goto/16 :goto_c

    :cond_23
    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-eqz p1, :cond_24

    new-instance v4, LC1/z;

    const/4 p1, -0x1

    invoke-direct {v4, v3, p1, v9}, LC1/z;-><init>(IIZ)V

    const-string p1, "ASSISTANT_VOLUME_DOWN"

    goto :goto_c

    :cond_24
    const-string p1, "mut"

    invoke-static {v1, p1, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-eqz p1, :cond_29

    new-instance v4, LC1/z;

    invoke-direct {v4, v3, v3, v3}, LC1/z;-><init>(IIZ)V

    const-string p1, "ASSISTANT_VOLUME_MUTE"

    goto :goto_c

    :cond_25
    :goto_9
    invoke-static {v10, v12, v1, v11}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-static {p1, v3, v1}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object p1

    if-eqz p1, :cond_27

    invoke-virtual {p1}, Ls2/e;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ls2/d;

    invoke-virtual {p1, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ls2/q;->x0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_26

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v7

    :cond_26
    new-instance v4, LC1/d;

    invoke-direct {v4, v7, v3, v3}, LC1/d;-><init>(IIZ)V

    const-string p1, "ASSISTANT_BRIGHTNESS_SET"

    goto :goto_c

    :cond_27
    invoke-static {v1, v6, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-eqz p1, :cond_28

    new-instance v4, LC1/d;

    const/16 p1, 0x14

    invoke-direct {v4, v3, p1, v9}, LC1/d;-><init>(IIZ)V

    const-string p1, "ASSISTANT_BRIGHTNESS_UP"

    goto :goto_c

    :cond_28
    invoke-static {v1, v5, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-eqz p1, :cond_29

    new-instance v4, LC1/d;

    const/16 p1, -0x14

    invoke-direct {v4, v3, p1, v9}, LC1/d;-><init>(IIZ)V

    const-string p1, "ASSISTANT_BRIGHTNESS_DOWN"

    goto :goto_c

    :cond_29
    const-string p1, ""

    goto :goto_c

    :cond_2a
    :goto_a
    new-instance v4, LC1/g;

    invoke-direct {v4, v3}, LC1/g;-><init>(Z)V

    const-string p1, "ASSISTANT_FLASH_OFF"

    goto :goto_c

    :cond_2b
    :goto_b
    new-instance v4, LC1/g;

    invoke-direct {v4, v9}, LC1/g;-><init>(Z)V

    const-string p1, "ASSISTANT_FLASH_ON"

    :goto_c
    if-eqz v4, :cond_2c

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->v0:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "ASSISTANT TEXT \u2192 Detected hardware command ["

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "]: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "JarvisService"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const-string p1, "assistant: "

    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v4, p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->U(LS2/a;Ljava/lang/String;)V

    :cond_2c
    :goto_d
    return-void

    nop

    :array_0
    .array-data 2
        0x2es
        0x21s
        0x3fs
        0x2cs
        0x20s
    .end array-data

    nop

    :array_1
    .array-data 2
        0x2cs
        0x21s
    .end array-data
.end method

.method public static final c(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "s)"

    const-string v3, ", duration="

    const-string v4, "[unk]"

    const-string v5, "toLowerCase(...)"

    const-string v6, "ROOT"

    const-string v7, "optString(...)"

    const-string v8, ""

    const-string v9, "WAKE REJECTED: No word-level result array for \'"

    if-eqz v1, :cond_1e

    invoke-static/range {p1 .. p1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_0

    goto/16 :goto_c

    :cond_0
    sget-object v10, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {v10}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-nez v10, :cond_1

    goto/16 :goto_c

    :cond_1
    const-string v10, "audio"

    invoke-virtual {v0, v10}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v10

    instance-of v11, v10, Landroid/media/AudioManager;

    const/4 v12, 0x0

    if-eqz v11, :cond_2

    check-cast v10, Landroid/media/AudioManager;

    goto :goto_0

    :cond_2
    move-object v10, v12

    :goto_0
    if-nez v10, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v10}, Landroid/media/AudioManager;->getMode()I

    move-result v10

    const/4 v11, 0x2

    if-ne v10, v11, :cond_4

    goto/16 :goto_c

    :cond_4
    :try_start_0
    const-string v10, "phone"

    invoke-virtual {v0, v10}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v10

    instance-of v11, v10, Landroid/telephony/TelephonyManager;

    if-eqz v11, :cond_5

    move-object v12, v10

    check-cast v12, Landroid/telephony/TelephonyManager;

    :cond_5
    if-eqz v12, :cond_6

    invoke-virtual {v12}, Landroid/telephony/TelephonyManager;->getCallState()I

    move-result v10
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v10, :cond_6

    goto/16 :goto_c

    :catch_0
    :cond_6
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    iget-wide v12, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->r0:J

    sub-long/2addr v10, v12

    const-wide/16 v12, 0x320

    cmp-long v10, v10, v12

    const-string v11, "JarvisService"

    if-gez v10, :cond_7

    const-string v0, "Ignored hypothesis during standby cooldown"

    invoke-static {v11, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_7
    :try_start_1
    new-instance v10, Lorg/json/JSONObject;

    invoke-direct {v10, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v1, "text"

    invoke-virtual {v10, v1, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v6, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v12

    if-nez v12, :cond_8

    goto/16 :goto_c

    :cond_8
    invoke-static {v1}, Lcom/jarvis/assistant/BuddyBridge;->user(Ljava/lang/String;)V

    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_9

    goto/16 :goto_c

    :cond_9
    const-string v12, "result"

    invoke-virtual {v10, v12}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v12

    if-eqz v12, :cond_1d

    invoke-virtual {v12}, Lorg/json/JSONArray;->length()I

    move-result v13

    if-nez v13, :cond_a

    goto/16 :goto_a

    :cond_a
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    new-instance v9, Ljava/util/LinkedHashMap;

    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {v12}, Lorg/json/JSONArray;->length()I

    move-result v13

    move-object/from16 v20, v2

    move-object/from16 v21, v3

    const-wide/16 v2, 0x0

    move-wide/from16 v22, v2

    const/4 v14, 0x0

    :goto_2
    if-ge v14, v13, :cond_d

    invoke-virtual {v12, v14}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v15

    move/from16 v16, v13

    const-string v13, "conf"

    move-object/from16 v24, v12

    invoke-virtual {v15, v13, v2, v3}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v12

    const-string v2, "word"

    invoke-virtual {v15, v2, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v7, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v2}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v6, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v5, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_c

    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    add-double v22, v22, v12

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v9, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Double;

    if-eqz v3, :cond_b

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v17

    move-object v15, v4

    move-wide/from16 v3, v17

    goto :goto_3

    :catch_1
    move-exception v0

    goto/16 :goto_b

    :cond_b
    move-object v15, v4

    const-wide/16 v3, 0x0

    :goto_3
    invoke-static {v3, v4, v12, v13}, Ljava/lang/Math;->max(DD)D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    invoke-interface {v9, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_c
    move-object v15, v4

    :goto_4
    add-int/lit8 v14, v14, 0x1

    move-object v4, v15

    move/from16 v13, v16

    move-object/from16 v12, v24

    const-wide/16 v2, 0x0

    goto :goto_2

    :cond_d
    move-object/from16 v24, v12

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_e

    goto/16 :goto_c

    :cond_e
    const-string v15, " "

    const/16 v18, 0x0

    const/16 v19, 0x3e

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object v14, v1

    const/4 v2, 0x0

    invoke-static/range {v14 .. v19}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v3

    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->A0:Ljava/util/Set;

    invoke-interface {v4, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    const-string v5, "jarvis"

    if-nez v4, :cond_13

    :try_start_2
    iget-object v4, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->A0:Ljava/util/Set;

    if-eqz v4, :cond_f

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_f

    goto :goto_5

    :cond_f
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_10
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_11

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v3, v6, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-eqz v6, :cond_10

    goto :goto_6

    :cond_11
    :goto_5
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_12

    goto :goto_6

    :cond_12
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "WAKE REJECTED: \'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' is not an exact valid wake phrase."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_13
    :goto_6
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v4

    int-to-double v6, v4

    div-double v6, v22, v6

    move-object/from16 v4, v24

    invoke-virtual {v4, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v8

    const-string v12, "start"

    const-wide/16 v13, 0x0

    invoke-virtual {v8, v12, v13, v14}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v15

    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v8

    const/4 v12, 0x1

    sub-int/2addr v8, v12

    invoke-virtual {v4, v8}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v4

    const-string v8, "end"

    invoke-virtual {v4, v8, v13, v14}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v17

    sub-double v13, v17, v15

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Vosk candidate hypothesis: \'"

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "\' (words="

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v8, ", avgConf="

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-object/from16 v8, v21

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13, v14}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-object/from16 v15, v20

    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v11, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v9, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    if-eqz v4, :cond_14

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v16

    move-object v4, v3

    move-wide/from16 v2, v16

    goto :goto_7

    :cond_14
    move-object v4, v3

    const-wide/16 v2, 0x0

    :goto_7
    const-wide v16, 0x3fe6666666666666L    # 0.7

    cmpg-double v9, v2, v16

    if-gez v9, :cond_15

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "WAKE REJECTED: \'jarvis\' word confidence too low ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, " < 0.70). Ignored."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_15
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    const-string v3, "). Ignored."

    if-ne v2, v12, :cond_16

    const/4 v2, 0x0

    :try_start_3
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v5}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_17

    const-wide/high16 v16, 0x3fe8000000000000L    # 0.75

    cmpg-double v1, v6, v16

    if-gez v1, :cond_18

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "WAKE REJECTED: Standalone \'jarvis\' failed checks (conf="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_16
    const/4 v2, 0x0

    :cond_17
    const-wide v16, 0x3fe4cccccccccccdL    # 0.65

    cmpg-double v1, v6, v16

    if-gez v1, :cond_18

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "WAKE REJECTED: Wake phrase failed checks (conf="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_18
    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->Z()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->p()Z

    move-result v1

    if-eqz v1, :cond_1c

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->Z()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->o()Z

    move-result v1

    if-eqz v1, :cond_1c

    const-string v1, "spk"

    invoke-virtual {v10, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    if-eqz v1, :cond_1b

    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v3

    if-lez v3, :cond_1b

    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v3

    new-array v5, v3, [F

    :goto_8
    if-ge v2, v3, :cond_19

    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->getDouble(I)D

    move-result-wide v9

    double-to-float v9, v9

    aput v9, v5, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_8

    :cond_19
    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->Z()LJ1/b;

    move-result-object v1

    invoke-static {v5, v1}, Lz1/g;->d([FLJ1/b;)Lz1/h;

    move-result-object v1

    iget-boolean v2, v1, Lz1/h;->a:Z

    if-nez v2, :cond_1a

    iget v0, v1, Lz1/h;->b:F

    iget v1, v1, Lz1/h;->d:F

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "WAKE REJECTED: Heard \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\', but speaker distance ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ") > threshold ("

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, "). Non-owner ignored!"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_c

    :cond_1a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    iput-boolean v12, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    iget v2, v1, Lz1/h;->b:F

    iget v1, v1, Lz1/h;->c:I

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "WAKE VERIFIED: Owner voice confirmed for \'"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\'! (Distance: "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, ", Similarity: "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "%)"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v11, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_9

    :cond_1b
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "WAKE REJECTED: No speaker vector found in hypothesis for \'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' while owner voice is enabled. Non-owner ignored!"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_c

    :cond_1c
    :goto_9
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Vosk confirmed wake word: \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\' (conf="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v13, v14}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v11, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->c0()V

    goto :goto_c

    :cond_1d
    :goto_a
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\'. Ignored."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_c

    :goto_b
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Error in checkVoskHypothesis: "

    invoke-static {v1, v0, v11}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1e
    :goto_c
    return-void
.end method

.method public static final synthetic d(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 0

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->T()V

    return-void
.end method

.method public static final synthetic e(Lcom/jarvis/assistant/background/JarvisConversationService;)LL1/h;
    .locals 0

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    return-object p0
.end method

.method public static final synthetic f(Lcom/jarvis/assistant/background/JarvisConversationService;)Lt2/X;
    .locals 0

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    return-object p0
.end method

.method public static final synthetic g(Lcom/jarvis/assistant/background/JarvisConversationService;)I
    .locals 0

    iget p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    return p0
.end method

.method public static final synthetic h(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic i(Lcom/jarvis/assistant/background/JarvisConversationService;)LB1/p;
    .locals 0

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->I:LB1/p;

    return-object p0
.end method

.method public static final synthetic j(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->A:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic k(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->h0:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic l(Lcom/jarvis/assistant/background/JarvisConversationService;)J
    .locals 2

    iget-wide v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->B:J

    return-wide v0
.end method

.method public static final synthetic m(Lcom/jarvis/assistant/background/JarvisConversationService;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->X:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic n(Lcom/jarvis/assistant/background/JarvisConversationService;)I
    .locals 0

    iget p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->g0:I

    return p0
.end method

.method public static final synthetic o(Lcom/jarvis/assistant/background/JarvisConversationService;)Landroid/speech/tts/TextToSpeech;
    .locals 0

    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    return-object p0
.end method

.method public static final synthetic p(Lcom/jarvis/assistant/background/JarvisConversationService;)Z
    .locals 0

    iget-boolean p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    return p0
.end method

.method public static final q(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z
    .locals 12

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v0, "ROOT"

    const-string v1, "toLowerCase(...)"

    invoke-static {p0, v0, p1, p0, v1}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "[^\\p{L}\\p{N} ]+"

    const-string v0, "compile(...)"

    const-string v1, " "

    const-string v2, "replaceAll(...)"

    invoke-static {p1, v0, p0, v1, v2}, LC1/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "\\s+"

    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p1

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    invoke-virtual {p0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v9, "resume"

    const-string v10, "go on"

    const-string v0, "yes"

    const-string v1, "yeah"

    const-string v2, "yep"

    const-string v3, "haan"

    const-string v4, "han"

    const-string v5, "ok"

    const-string v6, "okay"

    const-string v7, "theek hai"

    const-string v8, "continue"

    filled-new-array/range {v0 .. v10}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    goto/16 :goto_2

    :cond_0
    const-string v5, "aage badho"

    const-string v6, "aage karo"

    const-string v1, "continue"

    const-string v2, "resume"

    const-string v3, "go on"

    const-string v4, "keep going"

    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    :cond_1
    move p1, v2

    goto :goto_0

    :cond_2
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {p0, v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->Q(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    move p1, v0

    :goto_0
    const-string v10, "message"

    const-string v11, "type"

    const-string v3, "open"

    const-string v4, "search"

    const-string v5, "send"

    const-string v6, "play"

    const-string v7, "unlike"

    const-string v8, "delete"

    const-string v9, "call"

    filled-new-array/range {v3 .. v11}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_5

    :cond_4
    move p0, v2

    goto :goto_1

    :cond_5
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {p0, v3}, Lcom/jarvis/assistant/background/JarvisConversationService;->Q(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_6

    move p0, v0

    :goto_1
    if-eqz p1, :cond_7

    if-nez p0, :cond_7

    goto :goto_2

    :cond_7
    move v0, v2

    :goto_2
    return v0
.end method

.method public static final r(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z
    .locals 20

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v1, p1

    invoke-virtual {v1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "toLowerCase(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v18, "take a break"

    const-string v19, "so jao"

    const-string v1, "go to background"

    const-string v2, "go background"

    const-string v3, "go in background"

    const-string v4, "go in the background"

    const-string v5, "background me jao"

    const-string v6, "background mein jao"

    const-string v7, "send to background"

    const-string v8, "move to background"

    const-string v9, "minimize"

    const-string v10, "go home"

    const-string v11, "go to home"

    const-string v12, "go to home screen"

    const-string v13, "go to sleep"

    const-string v14, "sleep jarvis"

    const-string v15, "enter standby"

    const-string v16, "standby mode"

    const-string v17, "go to standby"

    filled-new-array/range {v1 .. v19}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v0, v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->Q(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v3, 0x1

    :cond_2
    :goto_0
    return v3
.end method

.method public static final s(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;)Z
    .locals 7

    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v0, "ROOT"

    const-string v1, "toLowerCase(...)"

    invoke-static {p0, v0, p1, p0, v1}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v5, "submit"

    const-string v6, "film"

    const-string v0, "create"

    const-string v1, "make"

    const-string v2, "generate"

    const-string v3, "video"

    const-string v4, "prompt"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    :cond_2
    :goto_0
    return v1
.end method

.method public static final synthetic t(Lcom/jarvis/assistant/background/JarvisConversationService;)Z
    .locals 0

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->a0()Z

    move-result p0

    return p0
.end method

.method public static final synthetic u(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 0

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->b0()V

    return-void
.end method

.method public static final v(Lcom/jarvis/assistant/background/JarvisConversationService;Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    const-string v2, "next(...)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p0

    const/4 v1, 0x1

    if-le p0, v1, :cond_1

    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    :cond_1
    new-instance v4, LH1/c;

    const/4 p0, 0x0

    invoke-direct {v4, p0, p1}, LH1/c;-><init>(ILjava/lang/Object;)V

    const/4 v3, 0x0

    const/16 v5, 0x1e

    const-string v1, ","

    const/4 v2, 0x0

    invoke-static/range {v0 .. v5}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic w(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->K:I

    return-void
.end method

.method public static final synthetic x(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->e0:Z

    return-void
.end method

.method public static final synthetic y(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    return-void
.end method

.method public static final synthetic z(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->S:I

    return-void
.end method


# virtual methods
.method public final J()V
    .locals 5

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->p0:Landroid/os/PowerManager$WakeLock;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result v0

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "power"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type android.os.PowerManager"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Landroid/os/PowerManager;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":JarvisConversation"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object v0

    const-wide/32 v2, 0x1499700

    invoke-virtual {v0, v2, v3}, Landroid/os/PowerManager$WakeLock;->acquire(J)V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->p0:Landroid/os/PowerManager$WakeLock;

    :goto_0
    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->q0:Landroid/net/wifi/WifiManager$WifiLock;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->isHeld()Z

    move-result v0

    if-ne v0, v1, :cond_1

    goto :goto_3

    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "wifi"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Landroid/net/wifi/WifiManager;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    check-cast v0, Landroid/net/wifi/WifiManager;

    goto :goto_1

    :cond_2
    move-object v0, v2

    :goto_1
    if-eqz v0, :cond_4

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v1, v3, :cond_3

    const/4 v1, 0x4

    goto :goto_2

    :cond_3
    const/4 v1, 0x3

    :goto_2
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ":JarvisWifi"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Landroid/net/wifi/WifiManager;->createWifiLock(ILjava/lang/String;)Landroid/net/wifi/WifiManager$WifiLock;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->acquire()V

    move-object v2, v0

    :cond_4
    iput-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->q0:Landroid/net/wifi/WifiManager$WifiLock;

    :goto_3
    return-void
.end method

.method public final N(Z)V
    .locals 22

    move-object/from16 v7, p0

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    sget-object v1, LB1/n;->a:LB1/n;

    invoke-virtual {v1}, LB1/n;->u()V

    const/4 v8, 0x0

    iput-boolean v8, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->N:Z

    iget-object v1, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->O:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->P:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iput v8, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->Q:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v1

    iget-object v1, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    monitor-enter v1

    :try_start_1
    iget-object v2, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->R:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iput v8, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->S:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v1

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->V()V

    move/from16 v1, p1

    iput-boolean v1, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->s0:Z

    invoke-virtual/range {p0 .. p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type com.jarvis.assistant.JarvisApp"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v5, v1

    check-cast v5, Lcom/jarvis/assistant/JarvisApp;

    invoke-virtual {v5}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v9

    invoke-virtual {v9}, LJ1/b;->b()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    const/4 v2, 0x3

    const/4 v10, 0x2

    const/4 v11, 0x0

    if-eqz v1, :cond_1

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    new-instance v1, LH1/O;

    const-string v3, "API KEY MISSING"

    const-string v4, "No Gemini API Key configured. Please enter your API Key in Settings to activate Jarvis."

    const-string v5, "API_KEY_MISSING"

    const-string v6, "OPEN SETTINGS"

    invoke-direct {v1, v3, v4, v5, v6}, LH1/O;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v1, LH1/g;

    invoke-direct {v1, v10, v11}, Ld2/h;-><init>(ILb2/d;)V

    invoke-static {v0, v11, v11, v1, v2}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->Y()V

    return-void

    :cond_1
    invoke-static/range {p0 .. p0}, LK2/l;->j0(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_12

    invoke-static/range {p0 .. p0}, LK2/l;->i0(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_12

    invoke-static/range {p0 .. p0}, LK2/l;->h0(Landroid/content/ContextWrapper;)Z

    move-result v1

    if-eqz v1, :cond_12

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    invoke-virtual {v1, v11}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    iput-boolean v8, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->T:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->m:J

    iput-wide v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    invoke-virtual {v9}, LJ1/b;->p()Z

    move-result v0

    const/4 v12, 0x1

    if-eqz v0, :cond_3

    invoke-virtual {v9}, LJ1/b;->o()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    move v0, v8

    goto :goto_1

    :cond_3
    :goto_0
    move v0, v12

    :goto_1
    iput-boolean v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    iget-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->m0:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    iput-boolean v8, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v8, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    iget-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->j:Lt2/m0;

    if-eqz v0, :cond_4

    invoke-virtual {v0, v11}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_4
    iget-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v1, LH1/J;

    invoke-direct {v1, v7, v11}, LH1/J;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    invoke-static {v0, v11, v11, v1, v2}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object v0

    iput-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->j:Lt2/m0;

    sget-object v0, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {v7, v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    iget-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->t0:Lz1/e;

    if-eqz v0, :cond_7

    :try_start_2
    iget-boolean v1, v0, Lz1/e;->c:Z

    if-nez v1, :cond_6

    new-instance v1, Landroid/content/IntentFilter;

    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    const-string v2, "android.media.ACTION_SCO_AUDIO_STATE_UPDATED"

    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v2, "android.intent.action.HEADSET_PLUG"

    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v2, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"

    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v2, "android.bluetooth.adapter.action.STATE_CHANGED"

    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    iget-object v2, v0, Lz1/e;->a:Landroid/content/Context;

    iget-object v4, v0, Lz1/e;->f:Lh/y;

    invoke-virtual {v2, v4, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    iget-object v1, v0, Lz1/e;->g:Lz1/d;

    if-eqz v1, :cond_5

    iget-object v2, v0, Lz1/e;->b:Landroid/media/AudioManager;

    invoke-virtual {v2, v1, v11}, Landroid/media/AudioManager;->registerAudioDeviceCallback(Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_3

    :cond_5
    :goto_2
    iput-boolean v12, v0, Lz1/e;->c:Z

    :cond_6
    invoke-virtual {v0}, Lz1/e;->b()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_4

    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Error starting HeadsetAudioRouter: "

    const-string v4, "HeadsetAudioRouter"

    invoke-static {v2, v1, v4, v0}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_7
    :goto_4
    new-instance v0, LL1/h;

    new-instance v1, LH1/c;

    const/4 v2, 0x1

    invoke-direct {v1, v2, v7}, LH1/c;-><init>(ILjava/lang/Object;)V

    new-instance v2, LB1/a;

    const/4 v4, 0x2

    invoke-direct {v2, v4}, LB1/a;-><init>(I)V

    invoke-direct {v0, v1, v2}, LL1/h;-><init>(LH1/c;LB1/a;)V

    iget-object v1, v0, LL1/h;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-eqz v2, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {v1, v12}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    new-instance v1, Ljava/lang/Thread;

    new-instance v2, LD/a;

    const/16 v4, 0x11

    invoke-direct {v2, v4, v0}, LD/a;-><init>(ILjava/lang/Object;)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    const/16 v2, 0xa

    invoke-virtual {v1, v2}, Ljava/lang/Thread;->setPriority(I)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    iput-object v1, v0, LL1/h;->h:Ljava/lang/Object;

    :goto_5
    iput-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    iget-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    sget-object v13, Lt2/C;->b:LA2/d;

    new-instance v14, LH1/o;

    const/4 v6, 0x0

    move-object v1, v14

    move-object/from16 v2, p0

    move-object v4, v9

    invoke-direct/range {v1 .. v6}, LH1/o;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;LJ1/b;Lcom/jarvis/assistant/JarvisApp;Lb2/d;)V

    invoke-static {v0, v13, v11, v14, v10}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    new-instance v1, Lz1/c;

    new-instance v0, LH1/a;

    invoke-direct {v0, v7, v9}, LH1/a;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;LJ1/b;)V

    invoke-direct {v1, v0}, Lz1/c;-><init>(LH1/a;)V

    const-string v0, "key_mic_muted"

    iget-object v2, v9, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v2, v0, v8}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iget-object v2, v1, Lz1/c;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v2, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    const-string v3, "Failed to enable AutomaticGainControl: "

    const-string v4, "Hardware AutomaticGainControl enabled on session "

    const-string v5, "Failed to enable NoiseSuppressor: "

    const-string v6, "Hardware NoiseSuppressor enabled on session "

    const-string v8, "Failed to enable AcousticEchoCanceler: "

    const-string v0, "Hardware AcousticEchoCanceler enabled on session "

    const-string v9, "scope"

    invoke-static {v9, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v9, v1, Lz1/c;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v13

    if-eqz v13, :cond_9

    goto/16 :goto_10

    :cond_9
    const/16 v13, 0x10

    const/16 v14, 0x3e80

    invoke-static {v14, v13, v10}, Landroid/media/AudioRecord;->getMinBufferSize(III)I

    move-result v13

    const-string v14, "AudioRecorder"

    const/4 v15, -0x2

    if-eq v13, v15, :cond_11

    const/4 v15, -0x1

    if-eq v13, v15, :cond_11

    mul-int/lit8 v13, v13, 0x4

    const/16 v15, 0x7d00

    invoke-static {v13, v15}, Ljava/lang/Math;->max(II)I

    move-result v13

    :try_start_3
    new-instance v15, Landroid/media/AudioRecord;

    const/16 v19, 0x10

    const/16 v20, 0x2

    const/16 v17, 0x7

    const/16 v18, 0x3e80

    move-object/from16 v16, v15

    move/from16 v21, v13

    invoke-direct/range {v16 .. v21}, Landroid/media/AudioRecord;-><init>(IIIII)V

    invoke-virtual {v15}, Landroid/media/AudioRecord;->getState()I

    move-result v10

    if-eq v10, v12, :cond_a

    const-string v0, "AudioRecord initialization failed"

    invoke-static {v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v15}, Landroid/media/AudioRecord;->release()V

    goto/16 :goto_10

    :catch_1
    move-exception v0

    goto/16 :goto_f

    :cond_a
    invoke-virtual {v15}, Landroid/media/AudioRecord;->getAudioSessionId()I

    move-result v10

    invoke-static {}, Landroid/media/audiofx/AcousticEchoCanceler;->isAvailable()Z

    move-result v16
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    if-eqz v16, :cond_c

    :try_start_4
    invoke-static {v10}, Landroid/media/audiofx/AcousticEchoCanceler;->create(I)Landroid/media/audiofx/AcousticEchoCanceler;

    move-result-object v11

    if-eqz v11, :cond_b

    invoke-virtual {v11, v12}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I

    goto :goto_6

    :catch_2
    move-exception v0

    goto :goto_7

    :cond_b
    const/4 v11, 0x0

    :goto_6
    iput-object v11, v1, Lz1/c;->c:Landroid/media/audiofx/AcousticEchoCanceler;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_8

    :goto_7
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_c
    :goto_8
    invoke-static {}, Landroid/media/audiofx/NoiseSuppressor;->isAvailable()Z

    move-result v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    if-eqz v0, :cond_e

    :try_start_6
    invoke-static {v10}, Landroid/media/audiofx/NoiseSuppressor;->create(I)Landroid/media/audiofx/NoiseSuppressor;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-virtual {v0, v12}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I

    goto :goto_9

    :catch_3
    move-exception v0

    goto :goto_a

    :cond_d
    const/4 v0, 0x0

    :goto_9
    iput-object v0, v1, Lz1/c;->d:Landroid/media/audiofx/NoiseSuppressor;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    goto :goto_b

    :goto_a
    :try_start_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_e
    :goto_b
    invoke-static {}, Landroid/media/audiofx/AutomaticGainControl;->isAvailable()Z

    move-result v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    if-eqz v0, :cond_10

    :try_start_8
    invoke-static {v10}, Landroid/media/audiofx/AutomaticGainControl;->create(I)Landroid/media/audiofx/AutomaticGainControl;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-virtual {v0, v12}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I

    goto :goto_c

    :catch_4
    move-exception v0

    goto :goto_d

    :cond_f
    const/4 v0, 0x0

    :goto_c
    iput-object v0, v1, Lz1/c;->e:Landroid/media/audiofx/AutomaticGainControl;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4

    goto :goto_e

    :goto_d
    :try_start_9
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_10
    :goto_e
    invoke-virtual {v15}, Landroid/media/AudioRecord;->startRecording()V

    iput-object v15, v1, Lz1/c;->b:Landroid/media/AudioRecord;

    invoke-virtual {v9, v12}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    sget-object v0, Lt2/C;->b:LA2/d;

    new-instance v3, Lz1/b;

    const/4 v4, 0x0

    invoke-direct {v3, v15, v1, v13, v4}, Lz1/b;-><init>(Landroid/media/AudioRecord;Lz1/c;ILb2/d;)V

    const/4 v5, 0x2

    invoke-static {v2, v0, v4, v3, v5}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object v0

    iput-object v0, v1, Lz1/c;->f:Lt2/m0;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1

    goto :goto_10

    :goto_f
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Error starting AudioRecord: "

    invoke-static {v3, v2, v14, v0}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    goto :goto_10

    :cond_11
    const-string v0, "Unable to get valid min buffer size"

    invoke-static {v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_10
    iput-object v1, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->g:Lz1/c;

    return-void

    :cond_12
    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    new-instance v1, LH1/O;

    const-string v3, "PERMISSIONS REQUIRED"

    const-string v4, "Jarvis requires Microphone and Notification permissions to run. Please grant them in Authorizations."

    const-string v5, "PERMISSIONS_MISSING"

    const-string v6, "GRANT PERMISSIONS"

    invoke-direct {v1, v3, v4, v5, v6}, LH1/O;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object v0, v7, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v1, LH1/h;

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-direct {v1, v3, v4}, Ld2/h;-><init>(ILb2/d;)V

    invoke-static {v0, v4, v4, v1, v2}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->Y()V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0

    :catchall_1
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method public final O()Landroid/app/Notification;
    .locals 17

    move-object/from16 v0, p0

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, LX1/d;

    const-string v2, "Jarvis is in the background"

    const-string v3, "Say \"Hey Jarvis\" to wake me up"

    invoke-direct {v1, v2, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_0

    :cond_0
    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->L0:Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v4, "LIVE"

    invoke-static {v3, v4}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Connection: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ". Requests may not be heard yet."

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, LX1/d;

    const-string v3, "Jarvis is reconnecting"

    invoke-direct {v2, v3, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v1, v2

    goto/16 :goto_0

    :cond_1
    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_2

    iget-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->T:Z

    if-eqz v2, :cond_2

    new-instance v1, LX1/d;

    const-string v2, "Jarvis did not reply"

    const-string v3, "Connection is active. Repeat your request."

    invoke-direct {v1, v2, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_0

    :cond_2
    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_3

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Lcom/jarvis/assistant/data/model/ConversationState;->SPEAKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v2, v3, :cond_3

    new-instance v1, LX1/d;

    const-string v2, "Jarvis is replying"

    const-string v3, "Audio response is playing"

    invoke-direct {v1, v2, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_4

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Lcom/jarvis/assistant/data/model/ConversationState;->THINKING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v2, v3, :cond_4

    new-instance v1, LX1/d;

    const-string v2, "Jarvis is thinking"

    const-string v3, "Processing your request"

    invoke-direct {v1, v2, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_5

    sget-object v2, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v2}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Lcom/jarvis/assistant/data/model/ConversationState;->LISTENING:Lcom/jarvis/assistant/data/model/ConversationState;

    if-ne v2, v3, :cond_5

    new-instance v1, LX1/d;

    const-string v2, "Jarvis is listening"

    const-string v3, "Speak your request now"

    invoke-direct {v1, v2, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_5
    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_6

    new-instance v1, LX1/d;

    const-string v2, "Jarvis is ready"

    const-string v3, "Connected. Say your request or \"Hey Jarvis\"."

    invoke-direct {v1, v2, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_6
    new-instance v1, LX1/d;

    const-string v2, "Jarvis"

    const-string v3, "Starting up\u2026"

    invoke-direct {v1, v2, v3}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    iget-object v2, v1, LX1/d;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v1, v1, LX1/d;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    new-instance v3, Landroid/content/Intent;

    const-class v4, Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-direct {v3, v0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/4 v4, 0x0

    const/high16 v5, 0xc000000

    invoke-static {v0, v4, v3, v5}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v3

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    new-instance v9, Landroid/app/Notification;

    invoke-direct {v9}, Landroid/app/Notification;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    iput-wide v10, v9, Landroid/app/Notification;->when:J

    const/4 v10, -0x1

    iput v10, v9, Landroid/app/Notification;->audioStreamType:I

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    const v11, 0x10800a4

    iput v11, v9, Landroid/app/Notification;->icon:I

    invoke-static {v2}, LD/f;->d(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v1}, LD/f;->d(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v1

    iget v11, v9, Landroid/app/Notification;->flags:I

    or-int/lit8 v11, v11, 0x2

    iput v11, v9, Landroid/app/Notification;->flags:I

    new-instance v11, Landroid/content/Intent;

    const-class v12, Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {v11, v0, v12}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v12, "com.jarvis.assistant.STOP_ALL"

    invoke-virtual {v11, v12}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v11

    invoke-static {v0, v4, v11, v5}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v5

    new-instance v11, LD/j;

    invoke-direct {v11, v5}, LD/j;-><init>(Landroid/app/PendingIntent;)V

    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    const-string v11, "jarvis_conversation"

    invoke-static {v0, v11}, LD/o;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    move-result-object v12

    iget-wide v13, v9, Landroid/app/Notification;->when:J

    invoke-virtual {v12, v13, v14}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    move-result-object v13

    iget v14, v9, Landroid/app/Notification;->icon:I

    iget v15, v9, Landroid/app/Notification;->iconLevel:I

    invoke-virtual {v13, v14, v15}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    move-result-object v13

    iget-object v14, v9, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    invoke-virtual {v13, v14}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v13

    iget-object v14, v9, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    const/4 v15, 0x0

    invoke-virtual {v13, v14, v15}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v13

    iget-object v14, v9, Landroid/app/Notification;->vibrate:[J

    invoke-virtual {v13, v14}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    move-result-object v13

    iget v14, v9, Landroid/app/Notification;->ledARGB:I

    iget v4, v9, Landroid/app/Notification;->ledOnMS:I

    iget v15, v9, Landroid/app/Notification;->ledOffMS:I

    invoke-virtual {v13, v14, v4, v15}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v4

    iget v13, v9, Landroid/app/Notification;->flags:I

    and-int/lit8 v13, v13, 0x2

    if-eqz v13, :cond_7

    const/4 v13, 0x1

    goto :goto_1

    :cond_7
    const/4 v13, 0x0

    :goto_1
    invoke-virtual {v4, v13}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v4

    iget v13, v9, Landroid/app/Notification;->flags:I

    and-int/lit8 v13, v13, 0x8

    if-eqz v13, :cond_8

    const/4 v13, 0x1

    goto :goto_2

    :cond_8
    const/4 v13, 0x0

    :goto_2
    invoke-virtual {v4, v13}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    move-result-object v4

    iget v13, v9, Landroid/app/Notification;->flags:I

    and-int/lit8 v13, v13, 0x10

    if-eqz v13, :cond_9

    const/4 v13, 0x1

    goto :goto_3

    :cond_9
    const/4 v13, 0x0

    :goto_3
    invoke-virtual {v4, v13}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    move-result-object v4

    iget v13, v9, Landroid/app/Notification;->defaults:I

    invoke-virtual {v4, v13}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v1

    iget-object v3, v9, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    invoke-virtual {v1, v3}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v1

    iget v3, v9, Landroid/app/Notification;->flags:I

    and-int/lit16 v3, v3, 0x80

    if-eqz v3, :cond_a

    const/4 v3, 0x1

    goto :goto_4

    :cond_a
    const/4 v3, 0x0

    :goto_4
    invoke-virtual {v1, v2, v3}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    move-result-object v1

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    move-result-object v1

    invoke-virtual {v1, v3, v3, v3}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    invoke-static {v12, v2}, LD/m;->b(Landroid/app/Notification$Builder;Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    invoke-virtual {v12, v2}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/16 v4, 0x1c

    const-string v6, "android.support.allowGeneratedReplies"

    if-eqz v2, :cond_10

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD/j;

    iget-object v13, v2, LD/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    iget-object v13, v2, LD/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    if-eqz v13, :cond_b

    const/4 v15, 0x0

    invoke-static {v13, v15}, LH/c;->c(Landroidx/core/graphics/drawable/IconCompat;Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    move-result-object v13

    goto :goto_6

    :cond_b
    const/4 v13, 0x0

    :goto_6
    iget-object v15, v2, LD/j;->e:Ljava/lang/CharSequence;

    iget-object v14, v2, LD/j;->f:Landroid/app/PendingIntent;

    invoke-static {v13, v15, v14}, LD/m;->a(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    move-result-object v13

    iget-object v14, v2, LD/j;->a:Landroid/os/Bundle;

    if-eqz v14, :cond_c

    new-instance v15, Landroid/os/Bundle;

    invoke-direct {v15, v14}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_7

    :cond_c
    new-instance v15, Landroid/os/Bundle;

    invoke-direct {v15}, Landroid/os/Bundle;-><init>()V

    :goto_7
    iget-boolean v14, v2, LD/j;->c:Z

    invoke-virtual {v15, v6, v14}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v13, v14}, LD/n;->a(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    const-string v14, "android.support.action.semanticAction"

    const/4 v3, 0x0

    invoke-virtual {v15, v14, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    if-lt v6, v4, :cond_d

    invoke-static {v13, v3}, LD/p;->b(Landroid/app/Notification$Action$Builder;I)Landroid/app/Notification$Action$Builder;

    :cond_d
    const/16 v4, 0x1d

    if-lt v6, v4, :cond_e

    invoke-static {v13, v3}, LD/q;->c(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    :cond_e
    const/16 v4, 0x1f

    if-lt v6, v4, :cond_f

    invoke-static {v13, v3}, LD/r;->a(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    :cond_f
    const-string v3, "android.support.action.showsUserInterface"

    iget-boolean v2, v2, LD/j;->d:Z

    invoke-virtual {v15, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    invoke-static {v13, v15}, LD/k;->b(Landroid/app/Notification$Action$Builder;Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    invoke-static {v13}, LD/k;->d(Landroid/app/Notification$Action$Builder;)Landroid/app/Notification$Action;

    move-result-object v2

    invoke-static {v12, v2}, LD/k;->a(Landroid/app/Notification$Builder;Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    goto :goto_5

    :cond_10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v2, 0x1

    invoke-virtual {v12, v2}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    const/4 v2, 0x0

    invoke-static {v12, v2}, LD/k;->i(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    const/4 v3, 0x0

    invoke-static {v12, v3}, LD/k;->g(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    invoke-static {v12, v3}, LD/k;->j(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    invoke-static {v12, v2}, LD/k;->h(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    const-string v13, "service"

    invoke-static {v12, v13}, LD/l;->b(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    invoke-static {v12, v2}, LD/l;->c(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    invoke-static {v12, v2}, LD/l;->f(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    invoke-static {v12, v3}, LD/l;->d(Landroid/app/Notification$Builder;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    iget-object v2, v9, Landroid/app/Notification;->sound:Landroid/net/Uri;

    iget-object v3, v9, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    invoke-static {v12, v2, v3}, LD/l;->e(Landroid/app/Notification$Builder;Landroid/net/Uri;Ljava/lang/Object;)Landroid/app/Notification$Builder;

    if-ge v1, v4, :cond_12

    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_11

    new-instance v2, Ls/c;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v9

    add-int/2addr v9, v3

    invoke-direct {v2, v9}, Ls/c;-><init>(I)V

    invoke-virtual {v2, v1}, Ls/c;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v2, v10}, Ls/c;->addAll(Ljava/util/Collection;)Z

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_8

    :cond_11
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/lang/ClassCastException;

    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    throw v1

    :cond_12
    :goto_8
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_13

    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_13

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v12, v2}, LD/l;->a(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    goto :goto_9

    :cond_13
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_18

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v2, "android.car.EXTENSIONS"

    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v3

    if-nez v3, :cond_14

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    :cond_14
    new-instance v9, Landroid/os/Bundle;

    invoke-direct {v9, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    new-instance v10, Landroid/os/Bundle;

    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    const/4 v13, 0x0

    :goto_a
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v14

    if-ge v13, v14, :cond_17

    invoke-static {v13}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LD/j;

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    iget-object v0, v15, LD/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    iget-object v0, v15, LD/j;->b:Landroidx/core/graphics/drawable/IconCompat;

    if-eqz v0, :cond_15

    invoke-virtual {v0}, Landroidx/core/graphics/drawable/IconCompat;->b()I

    move-result v0

    move-object/from16 v16, v8

    goto :goto_b

    :cond_15
    move-object/from16 v16, v8

    const/4 v0, 0x0

    :goto_b
    const-string v8, "icon"

    invoke-virtual {v4, v8, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v0, "title"

    iget-object v8, v15, LD/j;->e:Ljava/lang/CharSequence;

    invoke-virtual {v4, v0, v8}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    const-string v0, "actionIntent"

    iget-object v8, v15, LD/j;->f:Landroid/app/PendingIntent;

    invoke-virtual {v4, v0, v8}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    iget-object v0, v15, LD/j;->a:Landroid/os/Bundle;

    if-eqz v0, :cond_16

    new-instance v8, Landroid/os/Bundle;

    invoke-direct {v8, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_c

    :cond_16
    new-instance v8, Landroid/os/Bundle;

    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    :goto_c
    iget-boolean v0, v15, LD/j;->c:Z

    invoke-virtual {v8, v6, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const-string v0, "extras"

    invoke-virtual {v4, v0, v8}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v0, "remoteInputs"

    const/4 v8, 0x0

    invoke-virtual {v4, v0, v8}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    const-string v0, "showsUserInterface"

    iget-boolean v8, v15, LD/j;->d:Z

    invoke-virtual {v4, v0, v8}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const-string v0, "semanticAction"

    const/4 v8, 0x0

    invoke-virtual {v4, v0, v8}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-virtual {v10, v14, v4}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    add-int/lit8 v13, v13, 0x1

    move-object/from16 v0, p0

    move-object/from16 v8, v16

    const/16 v4, 0x1c

    goto :goto_a

    :cond_17
    const-string v0, "invisible_actions"

    invoke-virtual {v3, v0, v10}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-virtual {v9, v0, v10}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-virtual {v5, v2, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_d

    :cond_18
    const/4 v1, 0x0

    :goto_d
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v12, v1}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    const/4 v1, 0x0

    invoke-static {v12, v1}, LD/n;->e(Landroid/app/Notification$Builder;[Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    const/4 v2, 0x0

    invoke-static {v12, v2}, LD/o;->b(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    invoke-static {v12, v1}, LD/o;->e(Landroid/app/Notification$Builder;Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    invoke-static {v12, v1}, LD/o;->f(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    const-wide/16 v3, 0x0

    invoke-static {v12, v3, v4}, LD/o;->g(Landroid/app/Notification$Builder;J)Landroid/app/Notification$Builder;

    invoke-static {v12, v2}, LD/o;->d(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_19

    invoke-virtual {v12, v1}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v3

    invoke-virtual {v3, v2, v2, v2}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    :cond_19
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_1a

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_1b

    :cond_1a
    const/16 v1, 0x1d

    goto :goto_e

    :cond_1b
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :goto_e
    if-lt v0, v1, :cond_1c

    const/4 v0, 0x1

    invoke-static {v12, v0}, LD/q;->a(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    const/4 v0, 0x0

    invoke-static {v12, v0}, LD/q;->b(Landroid/app/Notification$Builder;Landroid/app/Notification$BubbleMetadata;)Landroid/app/Notification$Builder;

    :cond_1c
    invoke-virtual {v12}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    move-result-object v0

    const-string v1, "build(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final P()V
    .locals 4

    const-string v0, "JarvisService"

    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->size()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "cancelAllActiveTools: Aborting all active and pending tool calls ("

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " jobs)"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, LB1/n;->a:LB1/n;

    invoke-static {}, LB1/n;->t()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->N:Z

    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->O:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->P:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iput v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->Q:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->E:Z

    iput v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->J:I

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->U:Z

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->V:Z

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->W:Z

    const-string v1, ""

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->X:Ljava/lang/String;

    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1, v2}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->Y:Lt2/m0;

    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const-string v3, "iterator(...)"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lt2/X;

    invoke-interface {v3, v2}, Lt2/X;->a(Ljava/util/concurrent/CancellationException;)V

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k0:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->clear()V

    iput-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->l0:Lt2/m0;

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->u:Z

    sget-object v0, LB1/s;->a:LB2/d;

    invoke-static {}, LB1/s;->a()V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0
.end method

.method public final R()V
    .locals 4

    const-string v0, "JarvisService"

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1d

    if-lt v1, v2, :cond_0

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->O()Landroid/app/Notification;

    move-result-object v1

    :try_start_0
    invoke-static {p0, v1}, LA1/l;->A(Lcom/jarvis/assistant/background/JarvisConversationService;Landroid/app/Notification;)V

    const-string v1, "Foreground service demoted from MEDIA_PROJECTION"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Failed to demote from MEDIA_PROJECTION: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    :goto_0
    return-void
.end method

.method public final S()V
    .locals 7

    const-string v0, "JarvisService"

    const-string v1, "startForeground elevated to types="

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->O()Landroid/app/Notification;

    move-result-object v2

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1d

    if-lt v3, v4, :cond_0

    const/16 v5, 0x82

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    :goto_0
    if-lt v3, v4, :cond_1

    sget-object v6, LW1/d;->s:LU0/e;

    invoke-virtual {v6}, LU0/e;->p()LW1/d;

    move-result-object v6

    iget-object v6, v6, LW1/d;->h:Ll0/d;

    iget-object v6, v6, Ll0/d;->c:Ljava/lang/Object;

    check-cast v6, Lw2/n;

    check-cast v6, Lw2/v;

    invoke-virtual {v6}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_1

    or-int/lit8 v5, v5, 0x20

    :cond_1
    const/16 v6, 0x29

    if-lt v3, v4, :cond_2

    :try_start_0
    invoke-static {p0, v2, v5}, LA1/l;->o(Lcom/jarvis/assistant/background/JarvisConversationService;Landroid/app/Notification;I)V

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "startForeground with combined types failed: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_1
    invoke-static {p0, v2}, LA1/l;->n(Lcom/jarvis/assistant/background/JarvisConversationService;Landroid/app/Notification;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    :try_start_2
    invoke-virtual {p0, v6, v2}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_1

    :cond_2
    invoke-virtual {p0, v6, v2}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    :catch_2
    :goto_1
    return-void
.end method

.method public final T()V
    .locals 6

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    :try_start_0
    const-string v2, "audio"

    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Landroid/media/AudioManager;

    if-eqz v3, :cond_1

    check-cast v2, Landroid/media/AudioManager;

    goto :goto_0

    :cond_1
    move-object v2, v1

    :goto_0
    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    iget-object v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->B0:Landroid/media/AudioFocusRequest;

    if-eqz v3, :cond_3

    goto :goto_1

    :cond_3
    move-object v3, v1

    :goto_1
    if-eqz v3, :cond_4

    invoke-virtual {v2, v3}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I

    :cond_4
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->B0:Landroid/media/AudioFocusRequest;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_2
    sget-object v2, Lz1/f;->b:LX1/g;

    invoke-virtual {v2}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    new-instance v3, Ljava/lang/Thread;

    new-instance v4, LD/a;

    const/16 v5, 0x12

    invoke-direct {v4, v5, v2}, LD/a;-><init>(ILjava/lang/Object;)V

    invoke-direct {v3, v4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->g0()V

    iget-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v2}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v2}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    const/4 v2, 0x0

    iput-boolean v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v2}, Lw2/v;->g(Ljava/lang/Object;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->r0:J

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    sget-object v0, Lt2/C;->a:LA2/e;

    sget-object v0, Ly2/o;->a:Lu2/d;

    new-instance v2, LH1/s;

    invoke-direct {v2, p0, v1}, LH1/s;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    const/4 v3, 0x2

    iget-object v4, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    invoke-static {v4, v0, v1, v2, v3}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    return-void
.end method

.method public final U(LS2/a;Ljava/lang/String;)V
    .locals 4

    instance-of v0, p1, LC1/i;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->b0()V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->T()V

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->w0:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->x0:J

    instance-of v0, p1, LC1/o;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LL1/h;->b()V

    :cond_1
    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v0

    instance-of v1, v0, Lcom/jarvis/assistant/JarvisApp;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    check-cast v0, Lcom/jarvis/assistant/JarvisApp;

    goto :goto_0

    :cond_2
    move-object v0, v2

    :goto_0
    if-nez v0, :cond_3

    return-void

    :cond_3
    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    new-instance v3, LH1/t;

    invoke-direct {v3, v0, p1, p2, v2}, LH1/t;-><init>(Lcom/jarvis/assistant/JarvisApp;LS2/a;Ljava/lang/String;Lb2/d;)V

    const/4 p1, 0x3

    invoke-static {v1, v2, v2, v3, p1}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    return-void
.end method

.method public final V()V
    .locals 3

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {v1, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    :try_start_0
    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->n0:Lorg/vosk/android/SpeechService;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lorg/vosk/android/SpeechService;->stop()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Error stopping Vosk SpeechService: "

    const-string v2, "JarvisService"

    invoke-static {v1, v0, v2}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->n0:Lorg/vosk/android/SpeechService;

    return-void
.end method

.method public final X()V
    .locals 7

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "\\s+"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    const-string v2, "compile(...)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, " "

    const-string v3, "input"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "replaceAll(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "\\s+"

    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    const-string v3, "compile(...)"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, " "

    const-string v4, "input"

    invoke-static {v4, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "replaceAll(...)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v2

    instance-of v3, v2, Lcom/jarvis/assistant/JarvisApp;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    check-cast v2, Lcom/jarvis/assistant/JarvisApp;

    goto :goto_0

    :cond_0
    move-object v2, v4

    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_1

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v3

    invoke-virtual {v3, v1}, Lh1/o;->l(Ljava/lang/String;)V

    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_5

    if-eqz v2, :cond_5

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->Z()LJ1/b;

    move-result-object v3

    invoke-virtual {v3}, LJ1/b;->p()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->Z()LJ1/b;

    move-result-object v3

    invoke-virtual {v3}, LJ1/b;->o()Z

    move-result v3

    if-eqz v3, :cond_2

    iget-boolean v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    if-eqz v3, :cond_5

    :cond_2
    invoke-virtual {v2}, Lcom/jarvis/assistant/JarvisApp;->a()LG1/h;

    move-result-object v3

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_3

    const-string v5, "Spoken user query"

    goto :goto_1

    :cond_3
    move-object v5, v1

    :goto_1
    invoke-virtual {v3, v5, v0}, LG1/h;->b(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/jarvis/assistant/JarvisApp;->b()Lh1/o;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_4

    const-string v1, "Spoken user query"

    :cond_4
    invoke-virtual {v2, v1, v0}, Lh1/o;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->Q0:Lw2/v;

    const-string v1, ""

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->R0:Lw2/v;

    const-string v1, ""

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    iput v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->q:I

    iput v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->r:I

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->w0:Z

    const-string v1, ""

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->u0:Ljava/lang/String;

    const-string v1, ""

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->v0:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v1

    instance-of v2, v1, Lcom/jarvis/assistant/JarvisApp;

    if-eqz v2, :cond_6

    check-cast v1, Lcom/jarvis/assistant/JarvisApp;

    goto :goto_2

    :cond_6
    move-object v1, v4

    :goto_2
    if-eqz v1, :cond_7

    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v4

    :cond_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iget-wide v5, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    sub-long/2addr v1, v5

    const-wide/16 v5, 0x7530

    cmp-long v1, v1, v5

    const/4 v2, 0x1

    if-gez v1, :cond_8

    move v1, v2

    goto :goto_3

    :cond_8
    move v1, v0

    :goto_3
    if-eqz v4, :cond_9

    invoke-virtual {v4}, LJ1/b;->p()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-virtual {v4}, LJ1/b;->o()Z

    move-result v3

    if-eqz v3, :cond_9

    if-eqz v1, :cond_a

    :cond_9
    move v0, v2

    :cond_a
    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->m0:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->v:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->reset()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public final Y()V
    .locals 2

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->g0()V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->V()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {v1, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->e0()V

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(I)V

    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    return-void
.end method

.method public final Z()LJ1/b;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->f:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ1/b;

    return-object v0
.end method

.method public final a0()Z
    .locals 4

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->F:Ljava/lang/String;

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v2, "ROOT"

    const-string v3, "toLowerCase(...)"

    invoke-static {v1, v2, v0, v1, v3}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, LB1/t;->f:Ljava/util/List;

    invoke-static {v0}, LK2/l;->a0(Ljava/lang/String;)LB1/t;

    move-result-object v1

    iget-boolean v1, v1, LB1/t;->b:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    const-string v1, "instagram"

    invoke-static {v0, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "like"

    invoke-static {v0, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "liked"

    invoke-static {v0, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "reel"

    invoke-static {v0, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v2, 0x1

    :cond_1
    return v2
.end method

.method public final b0()V
    .locals 3

    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v0

    instance-of v1, v0, Lcom/jarvis/assistant/JarvisApp;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/jarvis/assistant/JarvisApp;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, Lcom/jarvis/assistant/JarvisApp;->m:Landroid/app/Activity;

    const/4 v2, 0x1

    if-nez v0, :cond_1

    :catch_0
    move v0, v1

    goto :goto_1

    :cond_1
    :try_start_0
    invoke-virtual {v0, v2}, Landroid/app/Activity;->moveTaskToBack(Z)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_1
    if-ne v0, v2, :cond_2

    move v1, v2

    :cond_2
    const-string v0, "JarvisService"

    if-eqz v1, :cond_3

    const-string v1, "JARVIS foreground activity moved to back safely"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    :cond_3
    const-string v1, "JARVIS going to background standby; leaving active foreground app intact"

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :goto_2
    return-void
.end method

.method public final c0()V
    .locals 7

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x1

    :try_start_0
    const-string v3, "audio"

    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Landroid/media/AudioManager;

    if-eqz v4, :cond_1

    check-cast v3, Landroid/media/AudioManager;

    goto :goto_0

    :catch_0
    move-exception v3

    goto :goto_1

    :cond_1
    move-object v3, v1

    :goto_0
    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    new-instance v4, Landroid/media/AudioFocusRequest$Builder;

    invoke-direct {v4, v0}, Landroid/media/AudioFocusRequest$Builder;-><init>(I)V

    new-instance v5, Landroid/media/AudioAttributes$Builder;

    invoke-direct {v5}, Landroid/media/AudioAttributes$Builder;-><init>()V

    const/16 v6, 0x10

    invoke-virtual {v5, v6}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v5

    invoke-virtual {v5, v2}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/media/AudioFocusRequest$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroid/media/AudioFocusRequest$Builder;->build()Landroid/media/AudioFocusRequest;

    move-result-object v4

    iput-object v4, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->B0:Landroid/media/AudioFocusRequest;

    invoke-virtual {v3, v4}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioFocusRequest;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Failed to request audio duck focus: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "JarvisService"

    invoke-static {v4, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :goto_2
    :try_start_1
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1f

    if-lt v3, v4, :cond_5

    const-string v3, "vibrator_manager"

    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, LE0/a;->r(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-static {v3}, LE0/a;->g(Ljava/lang/Object;)Landroid/os/VibratorManager;

    move-result-object v3

    goto :goto_3

    :cond_3
    move-object v3, v1

    :goto_3
    if-eqz v3, :cond_4

    invoke-static {v3}, LE0/a;->f(Landroid/os/VibratorManager;)Landroid/os/Vibrator;

    move-result-object v3

    goto :goto_4

    :cond_4
    move-object v3, v1

    goto :goto_4

    :cond_5
    const-string v3, "vibrator"

    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Landroid/os/Vibrator;

    if-eqz v4, :cond_4

    check-cast v3, Landroid/os/Vibrator;

    :goto_4
    if-eqz v3, :cond_6

    const-wide/16 v4, 0x28

    const/4 v6, -0x1

    invoke-static {v4, v5, v6}, Landroid/os/VibrationEffect;->createOneShot(JI)Landroid/os/VibrationEffect;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/os/Vibrator;->vibrate(Landroid/os/VibrationEffect;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_6
    sget-object v3, Lz1/f;->a:LX1/g;

    invoke-virtual {v3}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    new-instance v4, Ljava/lang/Thread;

    new-instance v5, LD/a;

    const/16 v6, 0x12

    invoke-direct {v5, v6, v3}, LD/a;-><init>(ILjava/lang/Object;)V

    invoke-direct {v4, v5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v4}, Ljava/lang/Thread;->start()V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->V()V

    iget-object v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v3}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v3}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    const/4 v3, 0x0

    iput-boolean v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    new-instance v3, LH1/I;

    const/4 v4, 0x2

    invoke-direct {v3, v4, v1}, Ld2/h;-><init>(ILb2/d;)V

    iget-object v4, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    invoke-static {v4, v1, v1, v3, v0}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    invoke-virtual {p0, v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->N(Z)V

    return-void
.end method

.method public final d0(Z)V
    .locals 9

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->m0:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH1/e;

    :goto_0
    if-eqz v1, :cond_2

    iget-object v5, v1, LH1/e;->a:Ljava/lang/String;

    iget-object v4, v1, LH1/e;->b:Ljava/lang/String;

    const-string v2, "\' (callId="

    const-string v3, "JarvisService"

    if-eqz p1, :cond_0

    const-string v6, "EXECUTING queued tool call \'"

    const-string v7, "): Owner verified."

    invoke-static {v6, v4, v2, v5, v7}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v6, v1, LH1/e;->c:Lorg/json/JSONObject;

    sget-object v1, Lt2/C;->b:LA2/d;

    new-instance v8, LH1/B;

    const/4 v7, 0x0

    move-object v2, v8

    move-object v3, p0

    invoke-direct/range {v2 .. v7}, LH1/B;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lb2/d;)V

    const/4 v2, 0x0

    iget-object v3, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    const/4 v4, 0x2

    invoke-static {v3, v1, v2, v8, v4}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object v1

    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->l0:Lt2/m0;

    goto :goto_1

    :cond_0
    const-string v1, "REJECTED queued tool call \'"

    const-string v6, "): Speaker is NOT verified owner."

    invoke-static {v1, v4, v2, v5, v6}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v1, :cond_1

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "error"

    const-string v6, "Access denied: Voice does not match owner."

    invoke-virtual {v2, v3, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v3, "put(...)"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v5, v4, v2}, LM1/c;->h(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    :cond_1
    :goto_1
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH1/e;

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final e0()V
    .locals 3

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->p0:Landroid/os/PowerManager$WakeLock;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    :cond_1
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->p0:Landroid/os/PowerManager$WakeLock;

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->q0:Landroid/net/wifi/WifiManager$WifiLock;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->isHeld()Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    move-object v0, v1

    :goto_1
    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/net/wifi/WifiManager$WifiLock;->release()V

    :cond_3
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->q0:Landroid/net/wifi/WifiManager$WifiLock;

    return-void
.end method

.method public final f0(Lcom/jarvis/assistant/data/model/ConversationState;)V
    .locals 2

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->J0:Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    if-eq v1, p1, :cond_0

    invoke-virtual {v0, p1}, Lw2/v;->g(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/jarvis/assistant/BuddyBridge;->state(Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    :cond_0
    return-void
.end method

.method public final g0()V
    .locals 9

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->j:Lt2/m0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->j:Lt2/m0;

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->P()V

    sget-object v0, LB1/n;->a:LB1/n;

    invoke-virtual {v0}, LB1/n;->u()V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v2}, Lw2/v;->g(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->X()V

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->k:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->l:Ljava/lang/StringBuilder;

    invoke-static {v0}, Ls2/n;->w0(Ljava/lang/StringBuilder;)V

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->z:Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->o:Z

    iput-boolean v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->p:Z

    iget-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->g:Lz1/c;

    const/4 v3, 0x1

    if-eqz v2, :cond_7

    const-string v4, "AudioRecorder"

    const-string v5, "Error stopping AudioRecord: "

    const-string v6, "Error releasing audio effects: "

    iget-object v7, v2, Lz1/c;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v7, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v7, v2, Lz1/c;->f:Lt2/m0;

    if-eqz v7, :cond_1

    invoke-virtual {v7, v1}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    iput-object v1, v2, Lz1/c;->f:Lt2/m0;

    :try_start_0
    iget-object v7, v2, Lz1/c;->c:Landroid/media/audiofx/AcousticEchoCanceler;

    if-eqz v7, :cond_2

    invoke-virtual {v7}, Landroid/media/audiofx/AudioEffect;->release()V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_8

    :catch_0
    move-exception v7

    goto :goto_2

    :cond_2
    :goto_0
    iget-object v7, v2, Lz1/c;->d:Landroid/media/audiofx/NoiseSuppressor;

    if-eqz v7, :cond_3

    invoke-virtual {v7}, Landroid/media/audiofx/AudioEffect;->release()V

    :cond_3
    iget-object v7, v2, Lz1/c;->e:Landroid/media/audiofx/AutomaticGainControl;

    if-eqz v7, :cond_4

    invoke-virtual {v7}, Landroid/media/audiofx/AudioEffect;->release()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    :goto_1
    iput-object v1, v2, Lz1/c;->c:Landroid/media/audiofx/AcousticEchoCanceler;

    iput-object v1, v2, Lz1/c;->d:Landroid/media/audiofx/NoiseSuppressor;

    iput-object v1, v2, Lz1/c;->e:Landroid/media/audiofx/AutomaticGainControl;

    goto :goto_3

    :goto_2
    :try_start_1
    invoke-virtual {v7}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :goto_3
    :try_start_2
    iget-object v6, v2, Lz1/c;->b:Landroid/media/AudioRecord;

    if-eqz v6, :cond_6

    invoke-virtual {v6}, Landroid/media/AudioRecord;->getState()I

    move-result v7

    if-ne v7, v3, :cond_5

    invoke-virtual {v6}, Landroid/media/AudioRecord;->stop()V

    goto :goto_4

    :catchall_1
    move-exception v0

    goto :goto_7

    :catch_1
    move-exception v6

    goto :goto_6

    :cond_5
    :goto_4
    invoke-virtual {v6}, Landroid/media/AudioRecord;->release()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_6
    :goto_5
    iput-object v1, v2, Lz1/c;->b:Landroid/media/AudioRecord;

    goto :goto_9

    :goto_6
    :try_start_3
    invoke-virtual {v6}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_5

    :goto_7
    iput-object v1, v2, Lz1/c;->b:Landroid/media/AudioRecord;

    throw v0

    :goto_8
    iput-object v1, v2, Lz1/c;->c:Landroid/media/audiofx/AcousticEchoCanceler;

    iput-object v1, v2, Lz1/c;->d:Landroid/media/audiofx/NoiseSuppressor;

    iput-object v1, v2, Lz1/c;->e:Landroid/media/audiofx/AutomaticGainControl;

    throw v0

    :cond_7
    :goto_9
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->g:Lz1/c;

    iget-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v2, :cond_8

    invoke-virtual {v2}, LL1/h;->b()V

    :cond_8
    iget-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    if-eqz v2, :cond_c

    const-string v4, "Error releasing AudioTrack: "

    iget-object v5, v2, LL1/h;->a:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v5, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v5, v2, LL1/h;->h:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Thread;

    if-eqz v5, :cond_9

    invoke-virtual {v5}, Ljava/lang/Thread;->interrupt()V

    :cond_9
    iput-object v1, v2, LL1/h;->h:Ljava/lang/Object;

    iget-object v5, v2, LL1/h;->g:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v5}, Ljava/util/concurrent/LinkedBlockingQueue;->clear()V

    iget-object v5, v2, LL1/h;->f:Ljava/lang/Object;

    monitor-enter v5

    :try_start_4
    iget-object v6, v2, LL1/h;->e:Ljava/lang/Object;

    check-cast v6, Landroid/media/AudioTrack;

    if-eqz v6, :cond_b

    invoke-virtual {v6}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v7

    const/4 v8, 0x3

    if-ne v7, v8, :cond_a

    invoke-virtual {v6}, Landroid/media/AudioTrack;->stop()V

    goto :goto_a

    :catchall_2
    move-exception v0

    goto :goto_e

    :catch_2
    move-exception v6

    goto :goto_c

    :cond_a
    :goto_a
    invoke-virtual {v6}, Landroid/media/AudioTrack;->release()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :cond_b
    :goto_b
    :try_start_5
    iput-object v1, v2, LL1/h;->e:Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_d

    :catchall_3
    move-exception v0

    goto :goto_f

    :goto_c
    :try_start_6
    const-string v7, "AudioPlayer"

    invoke-virtual {v6}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v6

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v7, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    goto :goto_b

    :goto_d
    monitor-exit v5

    goto :goto_10

    :goto_e
    :try_start_7
    iput-object v1, v2, LL1/h;->e:Ljava/lang/Object;

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :goto_f
    monitor-exit v5

    throw v0

    :cond_c
    :goto_10
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->h:LL1/h;

    iget-object v2, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-eqz v2, :cond_10

    const-string v4, "Error closing webSocket: "

    iget-object v5, v2, LM1/c;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v5, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v5, v2, LM1/c;->l:Lt2/m0;

    if-eqz v5, :cond_d

    invoke-virtual {v5, v1}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_d
    iput-object v1, v2, LM1/c;->l:Lt2/m0;

    iget-object v5, v2, LM1/c;->m:Lt2/m0;

    if-eqz v5, :cond_e

    invoke-virtual {v5, v1}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_e
    iput-object v1, v2, LM1/c;->m:Lt2/m0;

    iget-object v5, v2, LM1/c;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v5, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :try_start_8
    iget-object v5, v2, LM1/c;->g:LP2/f;

    if-eqz v5, :cond_f

    const-string v6, "Client stopped session"

    const/16 v7, 0x3e8

    invoke-virtual {v5, v7, v6}, LP2/f;->b(ILjava/lang/String;)Z
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    goto :goto_11

    :catchall_4
    move-exception v0

    goto :goto_14

    :catch_3
    move-exception v5

    goto :goto_12

    :cond_f
    :goto_11
    iput-object v1, v2, LM1/c;->g:LP2/f;

    goto :goto_13

    :goto_12
    :try_start_9
    const-string v6, "GeminiLiveWebSocket"

    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v6, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    goto :goto_11

    :goto_13
    iget-object v2, v2, LM1/c;->d:LH1/m;

    const-string v4, "OFFLINE"

    invoke-virtual {v2, v4}, LH1/m;->d(Ljava/lang/String;)V

    goto :goto_15

    :goto_14
    iput-object v1, v2, LM1/c;->g:LP2/f;

    throw v0

    :cond_10
    :goto_15
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    sget-object v1, Lcom/jarvis/assistant/data/model/ConversationState;->IDLE:Lcom/jarvis/assistant/data/model/ConversationState;

    invoke-virtual {p0, v1}, Lcom/jarvis/assistant/background/JarvisConversationService;->f0(Lcom/jarvis/assistant/data/model/ConversationState;)V

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->L0:Lw2/v;

    const-string v2, "READY"

    invoke-virtual {v1, v2}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->N0:Lw2/v;

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v1, v2}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->t0:Lz1/e;

    if-eqz v1, :cond_15

    const-string v2, "HeadsetAudioRouter"

    :try_start_a
    iget-boolean v4, v1, Lz1/e;->c:Z
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_6

    if-eqz v4, :cond_12

    :try_start_b
    iget-object v4, v1, Lz1/e;->a:Landroid/content/Context;

    iget-object v5, v1, Lz1/e;->f:Lh/y;

    invoke-virtual {v4, v5}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_4

    :catch_4
    :try_start_c
    iget-object v4, v1, Lz1/e;->g:Lz1/d;
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_6

    if-eqz v4, :cond_11

    :try_start_d
    iget-object v5, v1, Lz1/e;->b:Landroid/media/AudioManager;

    invoke-virtual {v5, v4}, Landroid/media/AudioManager;->unregisterAudioDeviceCallback(Landroid/media/AudioDeviceCallback;)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_5

    :catch_5
    :cond_11
    :try_start_e
    iput-boolean v0, v1, Lz1/e;->c:Z

    goto :goto_16

    :catch_6
    move-exception v0

    goto :goto_17

    :cond_12
    :goto_16
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1f

    if-lt v4, v5, :cond_13

    iget-object v4, v1, Lz1/e;->b:Landroid/media/AudioManager;

    invoke-static {v4}, LE0/a;->m(Landroid/media/AudioManager;)V

    :cond_13
    iget-boolean v4, v1, Lz1/e;->d:Z
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_6

    if-eqz v4, :cond_14

    :try_start_f
    iget-object v4, v1, Lz1/e;->b:Landroid/media/AudioManager;

    invoke-virtual {v4}, Landroid/media/AudioManager;->stopBluetoothSco()V

    iget-object v4, v1, Lz1/e;->b:Landroid/media/AudioManager;

    invoke-virtual {v4, v0}, Landroid/media/AudioManager;->setBluetoothScoOn(Z)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_7

    :catch_7
    :try_start_10
    iput-boolean v0, v1, Lz1/e;->d:Z

    :cond_14
    iget-object v4, v1, Lz1/e;->b:Landroid/media/AudioManager;

    invoke-virtual {v4, v0}, Landroid/media/AudioManager;->setMode(I)V

    iget-object v4, v1, Lz1/e;->b:Landroid/media/AudioManager;

    invoke-virtual {v4, v3}, Landroid/media/AudioManager;->setSpeakerphoneOn(Z)V

    iput-boolean v0, v1, Lz1/e;->e:Z

    const-string v0, "HeadsetAudioRouter stopped, audio mode reset to NORMAL (speakerphone active)."

    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_6

    goto :goto_18

    :goto_17
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Error stopping HeadsetAudioRouter: "

    invoke-static {v3, v1, v2, v0}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_15
    :goto_18
    return-void
.end method

.method public final h0()V
    .locals 3

    const-string v0, "notification"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.app.NotificationManager"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Landroid/app/NotificationManager;

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->O()Landroid/app/Notification;

    move-result-object v1

    const/16 v2, 0x29

    invoke-virtual {v0, v2, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    return-void
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public final onCreate()V
    .locals 6

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    sput-object p0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    const-string v0, "notification"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.app.NotificationManager"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Landroid/app/NotificationManager;

    new-instance v1, Landroid/app/NotificationChannel;

    const-string v2, "jarvis_conversation"

    const-string v3, "Jarvis"

    const/4 v4, 0x2

    invoke-direct {v1, v2, v3, v4}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    :try_start_0
    new-instance v0, Landroid/speech/tts/TextToSpeech;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    new-instance v2, LH1/b;

    invoke-direct {v2, p0}, LH1/b;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    invoke-direct {v0, v1, v2}, Landroid/speech/tts/TextToSpeech;-><init>(Landroid/content/Context;Landroid/speech/tts/TextToSpeech$OnInitListener;)V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to init TTS: "

    const-string v2, "JarvisService"

    invoke-static {v1, v0, v2}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    new-instance v0, Lz1/e;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getApplicationContext(...)"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Lz1/e;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->t0:Lz1/e;

    new-instance v0, LO1/c;

    invoke-direct {v0, p0}, LO1/c;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;)V

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->c:LO1/c;

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    sget-object v1, Lt2/C;->a:LA2/e;

    sget-object v1, Ly2/o;->a:Lu2/d;

    iget-object v2, v1, Lu2/d;->g:Lu2/d;

    new-instance v3, LH1/F;

    const/4 v5, 0x0

    invoke-direct {v3, p0, v5}, LH1/F;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    invoke-static {v0, v2, v5, v3, v4}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->d:Lt2/m0;

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    iget-object v1, v1, Lu2/d;->g:Lu2/d;

    new-instance v2, LH1/H;

    invoke-direct {v2, p0, v5}, LH1/H;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    invoke-static {v0, v1, v5, v2, v4}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    return-void
.end method

.method public final onDestroy()V
    .locals 4

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->d:Lt2/m0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->d:Lt2/m0;

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->c:LO1/c;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LO1/c;->f()V

    :cond_1
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->c:LO1/c;

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->g0()V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->V()V

    :try_start_0
    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/speech/tts/TextToSpeech;->stop()I

    :cond_2
    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/speech/tts/TextToSpeech;->shutdown()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_3
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->o0:Landroid/speech/tts/TextToSpeech;

    :try_start_1
    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->n0:Lorg/vosk/android/SpeechService;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lorg/vosk/android/SpeechService;->stop()Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_4
    iput-object v1, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->n0:Lorg/vosk/android/SpeechService;

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->e0()V

    iget-object v0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->b:Ly2/e;

    iget-object v2, v0, Ly2/e;->b:Lb2/i;

    sget-object v3, Lt2/s;->c:Lt2/s;

    invoke-interface {v2, v3}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object v2

    check-cast v2, Lt2/X;

    if-eqz v2, :cond_6

    invoke-interface {v2, v1}, Lt2/X;->a(Ljava/util/concurrent/CancellationException;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-ne v0, p0, :cond_5

    sput-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    :cond_5
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void

    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Scope cannot be cancelled because it does not have a job: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 1

    const/4 v0, 0x2

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->S()V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->J()V

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_6

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result p2

    const p3, -0x7d16e7c6

    if-eq p2, p3, :cond_4

    const p3, -0x31ef7e54    # -6.061043E8f

    if-eq p2, p3, :cond_3

    const p3, -0x2d5650f0

    if-eq p2, p3, :cond_1

    goto :goto_2

    :cond_1
    const-string p2, "com.jarvis.assistant.STOP_ALL"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->Y()V

    return v0

    :cond_3
    const-string p2, "com.jarvis.assistant.START_CONVERSATION"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    sget-object p1, Lz1/f;->a:LX1/g;

    invoke-virtual {p1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    new-instance p2, Ljava/lang/Thread;

    new-instance p3, LD/a;

    const/16 v0, 0x12

    invoke-direct {p3, v0, p1}, LD/a;-><init>(ILjava/lang/Object;)V

    invoke-direct {p2, p3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->N(Z)V

    goto :goto_3

    :cond_4
    const-string p2, "com.jarvis.assistant.ENTER_STANDBY"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->T()V

    goto :goto_3

    :cond_6
    :goto_2
    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_7

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_7

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->T()V

    :cond_7
    :goto_3
    const/4 p1, 0x1

    return p1
.end method

.method public final onTaskRemoved(Landroid/content/Intent;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/app/Service;->onTaskRemoved(Landroid/content/Intent;)V

    const-string p1, "JarvisService"

    const-string v0, "onTaskRemoved: App removed from recents. Keeping service alive in foreground."

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->J()V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->S()V

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->h0()V

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, Lcom/jarvis/assistant/background/JarvisConversationService;->F0:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lcom/jarvis/assistant/background/JarvisConversationService;->T()V

    :cond_0
    return-void
.end method
