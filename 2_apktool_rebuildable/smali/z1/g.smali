.class public final Lz1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lz1/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lz1/g;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lz1/g;->a:Lz1/g;

    return-void
.end method

.method public static a([F[F)F
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "v2"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    array-length v2, v0

    const/high16 v3, 0x3f800000    # 1.0f

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    array-length v2, v1

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    array-length v2, v0

    array-length v4, v1

    if-eq v2, v4, :cond_2

    :goto_0
    return v3

    :cond_2
    array-length v2, v0

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    const-wide/16 v10, 0x0

    :goto_1
    if-ge v5, v2, :cond_3

    aget v12, v0, v5

    float-to-double v12, v12

    aget v14, v1, v5

    float-to-double v3, v14

    mul-double v15, v12, v3

    add-double/2addr v8, v15

    mul-double/2addr v12, v12

    add-double/2addr v6, v12

    mul-double/2addr v3, v3

    add-double/2addr v10, v3

    add-int/lit8 v5, v5, 0x1

    const/high16 v3, 0x3f800000    # 1.0f

    goto :goto_1

    :cond_3
    const-wide/16 v3, 0x0

    cmpg-double v0, v6, v3

    if-lez v0, :cond_4

    cmpg-double v0, v10, v3

    if-gtz v0, :cond_5

    :cond_4
    const/high16 v0, 0x3f800000    # 1.0f

    goto :goto_2

    :cond_5
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v2

    mul-double/2addr v2, v0

    div-double/2addr v8, v2

    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    invoke-static {v8, v9, v0, v1}, La/a;->k(DD)D

    move-result-wide v0

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    sub-double/2addr v2, v0

    double-to-float v0, v2

    const/4 v1, 0x0

    const/high16 v2, 0x40000000    # 2.0f

    invoke-static {v0, v1, v2}, La/a;->l(FFF)F

    move-result v0

    :goto_2
    return v0
.end method

.method public static d([FLJ1/b;)Lz1/h;
    .locals 13

    const-string v0, "prefs"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p1, LJ1/b;->a:Landroid/content/SharedPreferences;

    const-string v1, "key_owner_voice_profile"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    :catch_0
    move-object v5, v2

    goto :goto_1

    :cond_0
    :try_start_0
    new-instance v4, Lorg/json/JSONArray;

    invoke-direct {v4, v1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v1

    new-array v5, v1, [F

    move v6, v3

    :goto_0
    if-ge v6, v1, :cond_1

    invoke-virtual {v4, v6}, Lorg/json/JSONArray;->getDouble(I)D

    move-result-wide v7

    double-to-float v7, v7

    aput v7, v5, v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    const-string v1, "key_owner_voice_samples"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, LY1/r;->b:LY1/r;

    if-nez v0, :cond_2

    goto :goto_5

    :cond_2
    :try_start_1
    new-instance v2, Lorg/json/JSONArray;

    invoke-direct {v2, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v4

    move v6, v3

    :goto_2
    if-ge v6, v4, :cond_5

    invoke-virtual {v2, v6}, Lorg/json/JSONArray;->getJSONArray(I)Lorg/json/JSONArray;

    move-result-object v7

    invoke-virtual {v7}, Lorg/json/JSONArray;->length()I

    move-result v8

    new-array v9, v8, [F

    move v10, v3

    :goto_3
    if-ge v10, v8, :cond_3

    invoke-virtual {v7, v10}, Lorg/json/JSONArray;->getDouble(I)D

    move-result-wide v11

    double-to-float v11, v11

    aput v11, v9, v10

    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    :cond_3
    if-nez v8, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :goto_4
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_5
    move-object v1, v0

    :catch_1
    :goto_5
    invoke-virtual {p1}, LJ1/b;->h()F

    move-result v10

    if-eqz v5, :cond_6

    array-length p1, v5

    if-nez p1, :cond_7

    :cond_6
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_7

    new-instance p0, Lz1/h;

    const/4 v11, 0x1

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/16 v9, 0x64

    move-object v6, p0

    invoke-direct/range {v6 .. v11}, Lz1/h;-><init>(ZFIFZ)V

    return-object p0

    :cond_7
    const/high16 p1, 0x40000000    # 2.0f

    if-eqz v5, :cond_9

    array-length v0, v5

    if-nez v0, :cond_8

    goto :goto_6

    :cond_8
    invoke-static {p0, v5}, Lz1/g;->a([F[F)F

    move-result v0

    cmpg-float v2, v0, p1

    if-gez v2, :cond_9

    move p1, v0

    :cond_9
    :goto_6
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    move v8, p1

    :cond_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [F

    invoke-static {p0, p1}, Lz1/g;->a([F[F)F

    move-result p1

    cmpg-float v1, p1, v8

    if-gez v1, :cond_a

    goto :goto_7

    :cond_b
    cmpg-float p0, v8, v10

    if-gtz p0, :cond_c

    const/4 p0, 0x1

    move v7, p0

    goto :goto_8

    :cond_c
    move v7, v3

    :goto_8
    const p0, 0x3faccccd    # 1.35f

    div-float p0, v8, p0

    const/high16 p1, 0x3f800000    # 1.0f

    sub-float/2addr p1, p0

    const/high16 p0, 0x42c80000    # 100.0f

    mul-float/2addr p1, p0

    float-to-int p0, p1

    const/16 p1, 0x64

    invoke-static {p0, v3, p1}, La/a;->m(III)I

    move-result v9

    new-instance p0, Lz1/h;

    const/4 v11, 0x1

    move-object v6, p0

    invoke-direct/range {v6 .. v11}, Lz1/h;-><init>(ZFIFZ)V

    return-object p0
.end method


# virtual methods
.method public final declared-synchronized b([B)[F
    .locals 7

    const-string v0, "Audio buffer too short for speaker extraction ("

    monitor-enter p0

    :try_start_0
    sget-object v1, Lz1/j;->a:Lw2/v;

    sget-object v1, Lz1/j;->d:Lorg/vosk/Model;

    sget-object v2, Lz1/j;->e:Lorg/vosk/SpeakerModel;

    const/4 v3, 0x0

    if-eqz v1, :cond_a

    if-nez v2, :cond_0

    goto/16 :goto_6

    :cond_0
    array-length v4, p1

    const/16 v5, 0xc80

    if-ge v4, v5, :cond_1

    const-string v1, "OwnerVoiceManager"

    array-length p1, p1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " bytes)"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v3

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_1
    :try_start_1
    new-instance v0, Lorg/vosk/Recognizer;

    const/high16 v4, 0x467a0000    # 16000.0f

    invoke-direct {v0, v1, v4, v2}, Lorg/vosk/Recognizer;-><init>(Lorg/vosk/Model;FLorg/vosk/SpeakerModel;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    :try_start_2
    array-length v4, p1

    if-ge v2, v4, :cond_2

    array-length v4, p1

    sub-int/2addr v4, v2

    const/16 v5, 0x1000

    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    add-int v5, v2, v4

    invoke-static {v2, v5, p1}, LY1/h;->X(II[B)[B

    move-result-object v2

    invoke-virtual {v0, v2, v4}, Lorg/vosk/Recognizer;->acceptWaveForm([BI)Z

    move v2, v5

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_4

    :cond_2
    const/16 p1, 0x3200

    new-array v2, p1, [B

    invoke-virtual {v0, v2, p1}, Lorg/vosk/Recognizer;->acceptWaveForm([BI)Z

    invoke-virtual {v0}, Lorg/vosk/Recognizer;->getFinalResult()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-static {p1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_3

    :cond_3
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v4, "spk"

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_6

    const-string p1, "spk"

    invoke-virtual {v2, p1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v2

    new-array v4, v2, [F

    :goto_1
    if-ge v1, v2, :cond_4

    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->getDouble(I)D

    move-result-wide v5

    double-to-float v5, v5

    aput v5, v4, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    if-nez v2, :cond_5

    goto :goto_2

    :cond_5
    move-object v3, v4

    goto :goto_2

    :cond_6
    const-string v1, "OwnerVoiceManager"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "No \'spk\' field found in Vosk final result: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_2
    :try_start_3
    invoke-virtual {v0}, Lorg/vosk/Recognizer;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_5

    :cond_7
    :goto_3
    :try_start_4
    invoke-virtual {v0}, Lorg/vosk/Recognizer;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :catch_0
    monitor-exit p0

    return-object v3

    :catchall_2
    move-exception p1

    move-object v0, v3

    :goto_4
    :try_start_5
    const-string v1, "OwnerVoiceManager"

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Error extracting speaker vector from PCM: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    if-eqz v0, :cond_8

    goto :goto_2

    :catch_1
    :cond_8
    :goto_5
    monitor-exit p0

    return-object v3

    :catchall_3
    move-exception p1

    if-eqz v0, :cond_9

    :try_start_6
    invoke-virtual {v0}, Lorg/vosk/Recognizer;->close()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :catch_2
    :cond_9
    :try_start_7
    throw p1

    :cond_a
    :goto_6
    const-string p1, "OwnerVoiceManager"

    const-string v0, "Cannot extract speaker vector: Vosk model or speaker model is not ready"

    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    monitor-exit p0

    return-object v3

    :goto_7
    :try_start_8
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    throw p1
.end method

.method public final c([BLJ1/b;)Lz1/h;
    .locals 7

    const-string v0, "prefs"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p2}, LJ1/b;->p()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p2}, LJ1/b;->o()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Lz1/g;->b([B)[F

    move-result-object p1

    if-nez p1, :cond_1

    const-string p1, "OwnerVoiceManager"

    const-string v0, "Could not extract speaker vector from audio; insufficient voiced frames"

    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    new-instance p1, Lz1/h;

    invoke-virtual {p2}, LJ1/b;->h()F

    move-result v5

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v2, 0x0

    const/4 v6, 0x0

    move-object v1, p1

    invoke-direct/range {v1 .. v6}, Lz1/h;-><init>(ZFIFZ)V

    return-object p1

    :cond_1
    invoke-static {p1, p2}, Lz1/g;->d([FLJ1/b;)Lz1/h;

    move-result-object p1

    return-object p1

    :cond_2
    :goto_0
    new-instance p1, Lz1/h;

    invoke-virtual {p2}, LJ1/b;->h()F

    move-result v4

    const/4 v5, 0x1

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/16 v3, 0x64

    move-object v0, p1

    invoke-direct/range {v0 .. v5}, Lz1/h;-><init>(ZFIFZ)V

    return-object p1
.end method
