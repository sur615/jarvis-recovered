.class public final synthetic LG1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LG1/b;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 33

    const v13, 0xac44

    const/16 v14, 0x108

    const/16 v15, -0x7fff

    const/16 v0, 0x7fff

    const/16 v1, 0xdc8

    const-wide/high16 v18, 0x3ff0000000000000L    # 1.0

    move-object/from16 v4, p0

    iget v5, v4, LG1/b;->b:I

    packed-switch v5, :pswitch_data_0

    const/16 v5, 0x5622

    new-array v5, v5, [B

    const/4 v6, 0x0

    const/16 v16, 0x0

    :goto_0
    const/16 v7, 0x2b11

    if-ge v6, v7, :cond_4

    if-ge v6, v1, :cond_1

    int-to-double v8, v6

    int-to-double v11, v13

    div-double v10, v8, v11

    int-to-double v2, v14

    div-double/2addr v8, v2

    cmpl-double v2, v8, v18

    if-lez v2, :cond_0

    move-wide/from16 v8, v18

    :cond_0
    rsub-int v2, v6, 0xdc8

    int-to-double v2, v2

    const/16 v12, 0x607

    int-to-double v13, v12

    div-double/2addr v2, v13

    const-wide/16 v12, 0x0

    invoke-static {v2, v3, v12, v13}, La/a;->k(DD)D

    move-result-wide v2

    mul-double/2addr v2, v8

    const-wide v8, 0x40b59933fc6a96c1L    # 5529.203070318036

    mul-double v12, v10, v8

    invoke-static {v12, v13}, Ljava/lang/Math;->sin(D)D

    move-result-wide v8

    const-wide v12, 0x40c59933fc6a96c1L    # 11058.406140636072

    mul-double/2addr v10, v12

    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    move-result-wide v10

    const-wide/high16 v12, 0x3fd0000000000000L    # 0.25

    mul-double/2addr v10, v12

    add-double/2addr v10, v8

    mul-double/2addr v10, v2

    const-wide v2, 0x40d3880000000000L    # 20000.0

    mul-double/2addr v10, v2

    double-to-int v2, v10

    invoke-static {v2, v15, v0}, La/a;->m(III)I

    move-result v2

    int-to-short v2, v2

    const/4 v1, 0x1

    :goto_1
    const/16 v11, 0x19d7

    goto :goto_2

    :cond_1
    const/16 v2, 0x113a

    if-ge v6, v2, :cond_2

    const/4 v1, 0x1

    const/4 v2, 0x0

    goto :goto_1

    :cond_2
    add-int/lit16 v3, v6, -0x113a

    int-to-double v7, v3

    const v9, 0xac44

    int-to-double v10, v9

    div-double v9, v7, v10

    const/16 v11, 0x108

    int-to-double v12, v11

    div-double/2addr v7, v12

    cmpl-double v11, v7, v18

    if-lez v11, :cond_3

    move-wide/from16 v7, v18

    :cond_3
    const/16 v11, 0x19d7

    rsub-int v3, v3, 0x19d7

    int-to-double v12, v3

    int-to-double v1, v11

    const-wide v31, 0x3fe6666666666666L    # 0.7

    mul-double v1, v1, v31

    div-double/2addr v12, v1

    const-wide/16 v1, 0x0

    invoke-static {v12, v13, v1, v2}, La/a;->k(DD)D

    move-result-wide v12

    mul-double/2addr v7, v12

    mul-double/2addr v7, v12

    const-wide v1, 0x40acd49b407fd3acL    # 3690.303226465787

    mul-double v12, v9, v1

    invoke-static {v12, v13}, Ljava/lang/Math;->sin(D)D

    move-result-wide v1

    const-wide v12, 0x40bcd49b407fd3acL    # 7380.606452931574

    mul-double/2addr v9, v12

    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    move-result-wide v9

    const-wide v12, 0x3fc999999999999aL    # 0.2

    mul-double/2addr v9, v12

    add-double/2addr v9, v1

    mul-double/2addr v9, v7

    const-wide v1, 0x40d4820000000000L    # 21000.0

    mul-double/2addr v9, v1

    double-to-int v1, v9

    invoke-static {v1, v15, v0}, La/a;->m(III)I

    move-result v1

    int-to-short v2, v1

    const/4 v1, 0x1

    :goto_2
    add-int/lit8 v7, v16, 0x1

    and-int/lit16 v8, v2, 0xff

    int-to-byte v8, v8

    aput-byte v8, v5, v16

    add-int/lit8 v16, v16, 0x2

    shr-int/lit8 v2, v2, 0x8

    and-int/lit16 v2, v2, 0xff

    int-to-byte v2, v2

    aput-byte v2, v5, v7

    add-int/2addr v6, v1

    const/16 v1, 0xdc8

    const v13, 0xac44

    const/16 v14, 0x108

    goto/16 :goto_0

    :cond_4
    return-object v5

    :pswitch_0
    const/16 v1, 0x5d06

    new-array v1, v1, [B

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_3
    const/16 v5, 0x2e83

    if-ge v2, v5, :cond_9

    const/16 v5, 0xf81

    if-ge v2, v5, :cond_6

    int-to-double v5, v2

    const v7, 0xac44

    int-to-double v8, v7

    div-double v7, v5, v8

    const/16 v9, 0x160

    int-to-double v9, v9

    div-double/2addr v5, v9

    cmpl-double v9, v5, v18

    if-lez v9, :cond_5

    move-wide/from16 v5, v18

    :cond_5
    const/16 v9, 0xf81

    rsub-int v10, v2, 0xf81

    int-to-double v10, v10

    const/16 v12, 0x52b

    int-to-double v12, v12

    div-double/2addr v10, v12

    const-wide/16 v12, 0x0

    invoke-static {v10, v11, v12, v13}, La/a;->k(DD)D

    move-result-wide v10

    mul-double/2addr v10, v5

    const-wide v5, 0x40acd49b407fd3acL    # 3690.303226465787

    mul-double v12, v7, v5

    invoke-static {v12, v13}, Ljava/lang/Math;->sin(D)D

    move-result-wide v12

    const-wide v20, 0x40bcd49b407fd3acL    # 7380.606452931574

    mul-double v7, v7, v20

    invoke-static {v7, v8}, Ljava/lang/Math;->sin(D)D

    move-result-wide v7

    const-wide v22, 0x3fd3333333333333L    # 0.3

    mul-double v7, v7, v22

    add-double/2addr v7, v12

    mul-double/2addr v7, v10

    const-wide v10, 0x40d57c0000000000L    # 22000.0

    mul-double/2addr v7, v10

    double-to-int v7, v7

    invoke-static {v7, v15, v0}, La/a;->m(III)I

    move-result v7

    int-to-short v7, v7

    move v11, v0

    move-object/from16 v17, v1

    move v10, v7

    const/16 v0, 0x1b90

    const-wide v5, 0x40b59933fc6a96c1L    # 5529.203070318036

    const-wide/16 v7, 0x0

    :goto_4
    const v12, 0xac44

    const/4 v13, 0x1

    const-wide v24, 0x40c59933fc6a96c1L    # 11058.406140636072

    goto/16 :goto_5

    :cond_6
    move v9, v5

    const-wide v5, 0x40acd49b407fd3acL    # 3690.303226465787

    const/16 v7, 0x12f3

    const-wide v20, 0x40bcd49b407fd3acL    # 7380.606452931574

    if-ge v2, v7, :cond_7

    move v11, v0

    move-object/from16 v17, v1

    const/16 v0, 0x1b90

    const-wide v5, 0x40b59933fc6a96c1L    # 5529.203070318036

    const-wide/16 v7, 0x0

    const/4 v10, 0x0

    goto :goto_4

    :cond_7
    add-int/lit16 v8, v2, -0x12f3

    int-to-double v10, v8

    const v12, 0xac44

    int-to-double v13, v12

    div-double v13, v10, v13

    move-object/from16 v17, v1

    const/16 v5, 0x108

    int-to-double v0, v5

    div-double/2addr v10, v0

    cmpl-double v0, v10, v18

    if-lez v0, :cond_8

    move-wide/from16 v10, v18

    :cond_8
    const/16 v0, 0x1b90

    rsub-int v1, v8, 0x1b90

    int-to-double v5, v1

    int-to-double v7, v0

    const-wide/high16 v31, 0x3fe8000000000000L    # 0.75

    mul-double v7, v7, v31

    div-double/2addr v5, v7

    const-wide/16 v7, 0x0

    invoke-static {v5, v6, v7, v8}, La/a;->k(DD)D

    move-result-wide v5

    mul-double/2addr v10, v5

    mul-double/2addr v10, v5

    const-wide v5, 0x40b59933fc6a96c1L    # 5529.203070318036

    mul-double v27, v13, v5

    invoke-static/range {v27 .. v28}, Ljava/lang/Math;->sin(D)D

    move-result-wide v27

    const-wide v24, 0x40c59933fc6a96c1L    # 11058.406140636072

    mul-double v29, v13, v24

    invoke-static/range {v29 .. v30}, Ljava/lang/Math;->sin(D)D

    move-result-wide v29

    const-wide v31, 0x3fd6666666666666L    # 0.35

    mul-double v29, v29, v31

    add-double v29, v29, v27

    const-wide v26, 0x40d032e6fd4ff110L    # 16587.609210954106

    mul-double v13, v13, v26

    invoke-static {v13, v14}, Ljava/lang/Math;->sin(D)D

    move-result-wide v13

    const-wide v26, 0x3fc3333333333333L    # 0.15

    mul-double v13, v13, v26

    add-double v13, v13, v29

    mul-double/2addr v13, v10

    const-wide v10, 0x40d86a0000000000L    # 25000.0

    mul-double/2addr v13, v10

    double-to-int v10, v13

    const/16 v11, 0x7fff

    invoke-static {v10, v15, v11}, La/a;->m(III)I

    move-result v10

    int-to-short v10, v10

    const/4 v13, 0x1

    :goto_5
    add-int/lit8 v14, v3, 0x1

    and-int/lit16 v0, v10, 0xff

    int-to-byte v0, v0

    aput-byte v0, v17, v3

    add-int/lit8 v3, v3, 0x2

    shr-int/lit8 v0, v10, 0x8

    and-int/lit16 v0, v0, 0xff

    int-to-byte v0, v0

    aput-byte v0, v17, v14

    add-int/2addr v2, v13

    move v0, v11

    move-object/from16 v1, v17

    goto/16 :goto_3

    :cond_9
    move-object/from16 v17, v1

    return-object v17

    :pswitch_1
    const/4 v13, 0x1

    new-instance v0, LC2/s;

    invoke-direct {v0}, LC2/s;-><init>()V

    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v2, 0xa

    invoke-virtual {v0, v2, v3, v1}, LC2/s;->a(JLjava/util/concurrent/TimeUnit;)V

    invoke-virtual {v0, v2, v3, v1}, LC2/s;->b(JLjava/util/concurrent/TimeUnit;)V

    iput-boolean v13, v0, LC2/s;->h:Z

    new-instance v1, LC2/t;

    invoke-direct {v1, v0}, LC2/t;-><init>(LC2/s;)V

    return-object v1

    :pswitch_2
    sget v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->M:I

    sget-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v0

    invoke-virtual {v0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    return-object v0

    :pswitch_3
    sget-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v0

    invoke-virtual {v0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    return-object v0

    :pswitch_4
    sget-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v0

    invoke-virtual {v0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    return-object v0

    :pswitch_5
    sget v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->E:I

    sget-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v0

    invoke-virtual {v0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    return-object v0

    :pswitch_6
    sget v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->E:I

    sget-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v0

    invoke-virtual {v0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    return-object v0

    :pswitch_7
    sget v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->H:I

    sget-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v0

    iget-object v0, v0, Lcom/jarvis/assistant/JarvisApp;->e:LI1/t;

    if-eqz v0, :cond_a

    return-object v0

    :cond_a
    const-string v0, "memoryRepository"

    invoke-static {v0}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :pswitch_8
    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    new-instance v0, LQ1/X;

    invoke-direct {v0}, LQ1/X;-><init>()V

    return-object v0

    :pswitch_9
    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    new-instance v0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;

    invoke-direct {v0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;-><init>()V

    return-object v0

    :pswitch_a
    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    new-instance v0, LP1/e;

    invoke-direct {v0}, LP1/e;-><init>()V

    return-object v0

    :pswitch_b
    sget v0, Lcom/jarvis/assistant/ui/home/MainActivity;->P:I

    new-instance v0, LQ1/v;

    invoke-direct {v0}, LQ1/v;-><init>()V

    return-object v0

    :pswitch_c
    sget-object v0, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v0

    invoke-virtual {v0}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v0

    return-object v0

    :pswitch_d
    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->R()V

    :cond_b
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :pswitch_e
    new-instance v0, LC2/s;

    invoke-direct {v0}, LC2/s;-><init>()V

    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v2, 0x8

    invoke-virtual {v0, v2, v3, v1}, LC2/s;->a(JLjava/util/concurrent/TimeUnit;)V

    invoke-virtual {v0, v2, v3, v1}, LC2/s;->b(JLjava/util/concurrent/TimeUnit;)V

    new-instance v1, LC2/t;

    invoke-direct {v1, v0}, LC2/t;-><init>(LC2/s;)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
