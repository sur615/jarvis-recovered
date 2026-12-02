.class public final LU1/d;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public final synthetic b:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

.field public final synthetic c:[F


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;[FLb2/d;)V
    .locals 0

    iput-object p1, p0, LU1/d;->b:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    iput-object p2, p0, LU1/d;->c:[F

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LU1/d;

    iget-object v0, p0, LU1/d;->b:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    iget-object v1, p0, LU1/d;->c:[F

    invoke-direct {p1, v0, v1, p2}, LU1/d;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;[FLb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LU1/d;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LU1/d;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LU1/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    const/4 v0, 0x1

    sget-object v1, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LU1/d;->b:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    iget-object v1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    const/4 v2, 0x0

    const-string v3, "binding"

    if-eqz v1, :cond_10

    iget-object v1, v1, LL1/c;->j:Landroid/view/View;

    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1, v0}, Landroid/view/View;->setEnabled(Z)V

    iget-object v1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v1, :cond_f

    const v4, 0x7f060315

    invoke-virtual {p1, v4}, Landroid/content/Context;->getColor(I)I

    move-result v4

    iget-object v1, v1, LL1/c;->j:Landroid/view/View;

    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1, v4}, Lcom/google/android/material/button/MaterialButton;->setBackgroundColor(I)V

    iget-object v1, p0, LU1/d;->c:[F

    if-eqz v1, :cond_c

    array-length v4, v1

    if-nez v4, :cond_0

    goto/16 :goto_8

    :cond_0
    iget-object v3, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    add-int/2addr v1, v0

    iput v1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    iget-object v4, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->D:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    if-lt v1, v4, :cond_b

    const-string v1, "vectors"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_4

    :cond_1
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [F

    array-length v1, v1

    new-array v2, v1, [F

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [F

    array-length v7, v6

    if-ne v7, v1, :cond_2

    move v7, v5

    :goto_0
    if-ge v7, v1, :cond_2

    aget v8, v2, v7

    aget v9, v6, v7

    add-float/2addr v8, v9

    aput v8, v2, v7

    add-int/2addr v7, v0

    goto :goto_0

    :cond_3
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    int-to-float v4, v4

    move v6, v5

    :goto_1
    if-ge v6, v1, :cond_4

    aget v7, v2, v6

    div-float/2addr v7, v4

    aput v7, v2, v6

    add-int/2addr v6, v0

    goto :goto_1

    :cond_4
    const-wide/16 v6, 0x0

    move v4, v5

    :goto_2
    if-ge v4, v1, :cond_5

    aget v8, v2, v4

    float-to-double v8, v8

    mul-double/2addr v8, v8

    add-double/2addr v6, v8

    add-int/2addr v4, v0

    goto :goto_2

    :cond_5
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v6

    double-to-float v4, v6

    const/4 v6, 0x0

    cmpl-float v6, v4, v6

    if-lez v6, :cond_6

    move v6, v5

    :goto_3
    if-ge v6, v1, :cond_6

    aget v7, v2, v6

    div-float/2addr v7, v4

    aput v7, v2, v6

    add-int/2addr v6, v0

    goto :goto_3

    :cond_6
    :goto_4
    if-eqz v2, :cond_a

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->v()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "sampleVectors"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v4, Lorg/json/JSONArray;

    invoke-direct {v4}, Lorg/json/JSONArray;-><init>()V

    array-length v6, v2

    move v7, v5

    :goto_5
    if-ge v7, v6, :cond_7

    aget v8, v2, v7

    float-to-double v8, v8

    invoke-virtual {v4, v8, v9}, Lorg/json/JSONArray;->put(D)Lorg/json/JSONArray;

    add-int/2addr v7, v0

    goto :goto_5

    :cond_7
    new-instance v2, Lorg/json/JSONArray;

    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_9

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [F

    new-instance v8, Lorg/json/JSONArray;

    invoke-direct {v8}, Lorg/json/JSONArray;-><init>()V

    array-length v9, v7

    move v10, v5

    :goto_7
    if-ge v10, v9, :cond_8

    aget v11, v7, v10

    float-to-double v11, v11

    invoke-virtual {v8, v11, v12}, Lorg/json/JSONArray;->put(D)Lorg/json/JSONArray;

    add-int/2addr v10, v0

    goto :goto_7

    :cond_8
    invoke-virtual {v2, v8}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_6

    :cond_9
    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v5, "key_owner_voice_profile"

    invoke-virtual {v4}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v5, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v4, "key_owner_voice_samples"

    invoke-virtual {v2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v4, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "key_owner_voice_sample_count"

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "key_owner_voice_enabled"

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->v()LJ1/b;

    move-result-object v1

    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    const-string v1, "Voice profile trained successfully!"

    invoke-static {p1, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->w()V

    goto :goto_9

    :cond_a
    const-string v0, "Failed to average voice vectors. Please retry."

    invoke-static {p1, v0, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_9

    :cond_b
    iget v0, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Sample "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " saved! Say next phrase."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    invoke-virtual {p1}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->y()V

    goto :goto_9

    :cond_c
    :goto_8
    iget-object v1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v1, :cond_e

    iget-object v1, v1, LL1/c;->e:Landroid/widget/TextView;

    const-string v4, "Could not detect clear speech. Please speak louder and retry."

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v1, :cond_d

    iget p1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    add-int/2addr p1, v0

    const-string v0, "RETRY SAMPLE "

    invoke-static {p1, v0}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, v1, LL1/c;->j:Landroid/view/View;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_9
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :cond_d
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_e
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_f
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_10
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2
.end method
