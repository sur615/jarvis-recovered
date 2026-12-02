.class public final synthetic LU1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;I)V
    .locals 0

    iput p2, p0, LU1/a;->b:I

    iput-object p1, p0, LU1/a;->c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 13

    const-string p1, "android.permission.RECORD_AUDIO"

    const-wide/high16 v0, 0x40c9000000000000L    # 12800.0

    const v2, 0x7f060315

    const-string v3, "binding"

    const v4, 0x7f060325

    const/4 v5, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v8, 0x1

    iget-object v9, p0, LU1/a;->c:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    iget v10, p0, LU1/a;->b:I

    packed-switch v10, :pswitch_data_0

    sget p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->M:I

    new-instance p1, LL0/b;

    invoke-direct {p1, v9}, LL0/b;-><init>(Landroid/content/Context;)V

    const-string v0, "Reset Voice Profile?"

    iget-object v1, p1, LE0/e;->c:Ljava/lang/Object;

    check-cast v1, Lh/b;

    iput-object v0, v1, Lh/b;->d:Ljava/lang/CharSequence;

    const-string v0, "This will remove your enrolled voiceprint. Jarvis will respond to all voices until you re-train."

    iput-object v0, v1, Lh/b;->f:Ljava/lang/String;

    new-instance v0, LQ1/x;

    const/4 v2, 0x3

    invoke-direct {v0, v9, v2}, LQ1/x;-><init>(Lh/i;I)V

    const-string v2, "RESET"

    invoke-virtual {p1, v2, v0}, LL0/b;->e(Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V

    const-string v0, "CANCEL"

    iput-object v0, v1, Lh/b;->i:Ljava/lang/String;

    invoke-virtual {p1}, LE0/e;->d()V

    return-void

    :pswitch_0
    iget-boolean v10, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->H:Z

    iget-object v11, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->K:Ljava/io/ByteArrayOutputStream;

    if-eqz v10, :cond_a

    iput-boolean v7, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->H:Z

    invoke-virtual {v9}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->x()V

    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p1

    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->reset()V

    iget-object v10, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v10, :cond_9

    iget-object v10, v10, LL1/c;->k:Landroid/view/View;

    check-cast v10, Lcom/google/android/material/button/MaterialButton;

    const-string v11, "TEST VOICE MATCH (SPEAK NOW)"

    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v10, Landroid/util/TypedValue;

    invoke-direct {v10}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v9}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v11

    const v12, 0x7f04046e

    invoke-virtual {v11, v12, v10, v8}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v8, v10, Landroid/util/TypedValue;->data:I

    if-eqz v8, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v9, v2}, LE/b;->a(Landroid/content/Context;I)I

    move-result v8

    :goto_0
    iget-object v2, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v2, :cond_8

    iget-object v2, v2, LL1/c;->k:Landroid/view/View;

    check-cast v2, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v2, v8}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v2, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v2, :cond_7

    iget-object v2, v2, LL1/c;->k:Landroid/view/View;

    check-cast v2, Lcom/google/android/material/button/MaterialButton;

    invoke-static {v8}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v8

    invoke-virtual {v2, v8}, Lcom/google/android/material/button/MaterialButton;->setStrokeColor(Landroid/content/res/ColorStateList;)V

    array-length v2, p1

    int-to-double v10, v2

    cmpg-double v0, v10, v0

    if-gez v0, :cond_5

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_4

    iget-object p1, p1, LL1/c;->b:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v7}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_3

    iget-object p1, p1, LL1/c;->u:Landroid/view/View;

    check-cast p1, Landroid/widget/TextView;

    const-string v0, "RECORDING TOO SHORT"

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_2

    invoke-virtual {v9, v4}, Landroid/content/Context;->getColor(I)I

    move-result v0

    iget-object p1, p1, LL1/c;->u:Landroid/view/View;

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_1

    iget-object p1, p1, LL1/c;->t:Landroid/view/View;

    check-cast p1, Landroid/widget/TextView;

    const-string v0, "Please speak a full sentence (at least 1-2 seconds) to verify voice match."

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto/16 :goto_1

    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_4
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_5
    iget-object v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_6

    iget-object v0, v0, LL1/c;->k:Landroid/view/View;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v0, v7}, Landroid/view/View;->setEnabled(Z)V

    invoke-static {v9}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v0

    sget-object v1, Lt2/C;->a:LA2/e;

    new-instance v2, LU1/g;

    invoke-direct {v2, p1, v9, v5}, LU1/g;-><init>([BLcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lb2/d;)V

    invoke-static {v0, v1, v5, v2, v6}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto/16 :goto_1

    :cond_6
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_7
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_8
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_9
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_a
    invoke-virtual {v9}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->v()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->o()Z

    move-result v0

    if-nez v0, :cond_b

    const-string p1, "Please enroll your voice samples first!"

    invoke-static {v9, p1, v7}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_1

    :cond_b
    invoke-static {v9, p1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_c

    invoke-static {v9, p1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->L:Ld/h;

    invoke-virtual {v0, p1}, Ld/h;->a(Ljava/lang/Object;)V

    goto :goto_1

    :cond_c
    iput-boolean v8, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->H:Z

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_11

    iget-object p1, p1, LL1/c;->k:Landroid/view/View;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    const-string v0, "STOP & VERIFY NOW"

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-static {v9, v4}, LE/b;->a(Landroid/content/Context;I)I

    move-result p1

    iget-object v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_10

    iget-object v0, v0, LL1/c;->k:Landroid/view/View;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_f

    iget-object v0, v0, LL1/c;->k:Landroid/view/View;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/android/material/button/MaterialButton;->setStrokeColor(Landroid/content/res/ColorStateList;)V

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_e

    iget-object p1, p1, LL1/c;->b:Landroid/widget/LinearLayout;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    new-instance p1, LU1/b;

    invoke-direct {p1, v9, v8}, LU1/b;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;I)V

    invoke-virtual {v9}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->x()V

    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->reset()V

    invoke-static {v9}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v0

    sget-object v1, Lt2/C;->b:LA2/d;

    new-instance v2, LU1/c;

    invoke-direct {v2, v9, p1, v5}, LU1/c;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lk2/l;Lb2/d;)V

    invoke-static {v0, v1, v5, v2, v6}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object p1

    iput-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->I:Lt2/m0;

    :cond_d
    :goto_1
    return-void

    :cond_e
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_f
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_10
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_11
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :pswitch_1
    iget-boolean v10, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->G:Z

    iget-object v11, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->K:Ljava/io/ByteArrayOutputStream;

    if-eqz v10, :cond_19

    iput-boolean v7, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->G:Z

    invoke-virtual {v9}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->x()V

    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p1

    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->reset()V

    array-length v4, p1

    int-to-double v10, v4

    cmpg-double v0, v10, v0

    if-gez v0, :cond_16

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_15

    iget-object p1, p1, LL1/c;->j:Landroid/view/View;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p1, v8}, Landroid/view/View;->setEnabled(Z)V

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_14

    invoke-virtual {v9, v2}, Landroid/content/Context;->getColor(I)I

    move-result v0

    iget-object p1, p1, LL1/c;->j:Landroid/view/View;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p1, v0}, Lcom/google/android/material/button/MaterialButton;->setBackgroundColor(I)V

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_13

    iget-object p1, p1, LL1/c;->e:Landroid/widget/TextView;

    const-string v0, "Recording was too short. Please speak the full phrase and tap Stop."

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_12

    iget v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    add-int/2addr v0, v8

    const-string v1, "RETRY SAMPLE "

    invoke-static {v0, v1}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object p1, p1, LL1/c;->j:Landroid/view/View;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto/16 :goto_2

    :cond_12
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_13
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_14
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_15
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_16
    iget-object v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_18

    iget-object v0, v0, LL1/c;->j:Landroid/view/View;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v0, v7}, Landroid/view/View;->setEnabled(Z)V

    iget-object v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_17

    iget-object v0, v0, LL1/c;->e:Landroid/widget/TextView;

    const-string v1, "Analyzing vocal acoustic signature..."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-static {v9}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v0

    sget-object v1, Lt2/C;->a:LA2/e;

    new-instance v2, LU1/e;

    invoke-direct {v2, p1, v9, v5}, LU1/e;-><init>([BLcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lb2/d;)V

    invoke-static {v0, v1, v5, v2, v6}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    goto :goto_2

    :cond_17
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_18
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_19
    iget v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    iget-object v1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->D:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-lt v0, v1, :cond_1a

    iget-object v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iput v7, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    invoke-virtual {v9}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->y()V

    :cond_1a
    invoke-static {v9, p1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_1b

    invoke-static {v9, p1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_1c

    iget-object v0, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->L:Ld/h;

    invoke-virtual {v0, p1}, Ld/h;->a(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1b
    iput-boolean v8, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->G:Z

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_1f

    iget-object p1, p1, LL1/c;->j:Landroid/view/View;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    const-string v0, "STOP & PROCESS"

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_1e

    invoke-virtual {v9, v4}, Landroid/content/Context;->getColor(I)I

    move-result v0

    iget-object p1, p1, LL1/c;->j:Landroid/view/View;

    check-cast p1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {p1, v0}, Lcom/google/android/material/button/MaterialButton;->setBackgroundColor(I)V

    iget-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_1d

    iget-object p1, p1, LL1/c;->e:Landroid/widget/TextView;

    const-string v0, "Listening... Speak the phrase above now!"

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance p1, LU1/b;

    invoke-direct {p1, v9, v7}, LU1/b;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;I)V

    invoke-virtual {v9}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->x()V

    invoke-virtual {v11}, Ljava/io/ByteArrayOutputStream;->reset()V

    invoke-static {v9}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v0

    sget-object v1, Lt2/C;->b:LA2/d;

    new-instance v2, LU1/c;

    invoke-direct {v2, v9, p1, v5}, LU1/c;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lk2/l;Lb2/d;)V

    invoke-static {v0, v1, v5, v2, v6}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object p1

    iput-object p1, v9, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->I:Lt2/m0;

    :cond_1c
    :goto_2
    return-void

    :cond_1d
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_1e
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :cond_1f
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v5

    :pswitch_2
    sget p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->M:I

    invoke-virtual {v9}, Landroid/app/Activity;->finish()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
