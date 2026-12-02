.class public final LU1/f;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public final synthetic b:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

.field public final synthetic c:Lz1/h;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lz1/h;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LU1/f;->b:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    iput-object p2, p0, LU1/f;->c:Lz1/h;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LU1/f;

    iget-object v0, p0, LU1/f;->b:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    iget-object v1, p0, LU1/f;->c:Lz1/h;

    invoke-direct {p1, v0, v1, p2}, LU1/f;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;Lz1/h;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LU1/f;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LU1/f;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LU1/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LU1/f;->b:Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;

    iget-object v0, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-eqz v0, :cond_8

    iget-object v0, v0, LL1/c;->k:Landroid/view/View;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, Landroid/view/View;->setEnabled(Z)V

    iget-object v0, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_7

    iget-object v0, v0, LL1/c;->b:Landroid/widget/LinearLayout;

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LU1/f;->c:Lz1/h;

    iget-boolean v4, v0, Lz1/h;->a:Z

    const-string v5, ")"

    const-string v6, ", Threshold: "

    const-string v7, "%.2f"

    const-string v8, "% MATCH)"

    if-eqz v4, :cond_3

    iget-object v4, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v4, :cond_2

    iget v9, v0, Lz1/h;->c:I

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "VERIFIED: OWNER ("

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    iget-object v4, v4, LL1/c;->u:Landroid/view/View;

    check-cast v4, Landroid/widget/TextView;

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v4, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v4, :cond_1

    const v8, 0x7f060326

    invoke-virtual {p1, v8}, Landroid/content/Context;->getColor(I)I

    move-result v8

    iget-object v4, v4, LL1/c;->u:Landroid/view/View;

    check-cast v4, Landroid/widget/TextView;

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    iget v2, v0, Lz1/h;->b:F

    new-instance v4, Ljava/lang/Float;

    invoke-direct {v4, v2}, Ljava/lang/Float;-><init>(F)V

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v7, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    iget v0, v0, Lz1/h;->d:F

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Voice matched! Jarvis will accept commands. (Distance: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object p1, p1, LL1/c;->t:Landroid/view/View;

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0

    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_3
    iget-object v4, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v4, :cond_6

    iget v9, v0, Lz1/h;->c:I

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "REJECTED: UNKNOWN VOICE ("

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    iget-object v4, v4, LL1/c;->u:Landroid/view/View;

    check-cast v4, Landroid/widget/TextView;

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v4, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v4, :cond_5

    const v8, 0x7f060327

    invoke-virtual {p1, v8}, Landroid/content/Context;->getColor(I)I

    move-result v8

    iget-object v4, v4, LL1/c;->u:Landroid/view/View;

    check-cast v4, Landroid/widget/TextView;

    invoke-virtual {v4, v8}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p1, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz p1, :cond_4

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    iget v2, v0, Lz1/h;->b:F

    new-instance v4, Ljava/lang/Float;

    invoke-direct {v4, v2}, Ljava/lang/Float;-><init>(F)V

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v7, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    iget v0, v0, Lz1/h;->d:F

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Non-owner voice detected! Jarvis will ignore. (Distance: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object p1, p1, LL1/c;->t:Landroid/view/View;

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1
.end method
