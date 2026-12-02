.class public final LT1/c;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;Ljava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LT1/c;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    iput-object p2, p0, LT1/c;->d:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LT1/c;

    iget-object v0, p0, LT1/c;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    iget-object v1, p0, LT1/c;->d:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, LT1/c;-><init>(Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;Ljava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LT1/c;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LT1/c;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LT1/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LT1/c;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sget-object p1, Lt2/C;->b:LA2/d;

    new-instance v1, LT1/b;

    iget-object v4, p0, LT1/c;->d:Ljava/lang/String;

    iget-object v5, p0, LT1/c;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    const/4 v8, 0x0

    move-object v3, v1

    invoke-direct/range {v3 .. v8}, LT1/b;-><init>(Ljava/lang/String;Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;JLb2/d;)V

    iput v2, p0, LT1/c;->b:I

    invoke-static {p1, v1, p0}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, LX1/d;

    iget-object v0, p0, LT1/c;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    const/4 v3, 0x0

    const-string v4, "binding"

    if-eqz v1, :cond_d

    iget-object v1, v1, LL1/a;->f:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1, v2}, Landroid/view/View;->setEnabled(Z)V

    iget-object v1, p1, LX1/d;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v2, 0x0

    iget-object p1, p1, LX1/d;->c:Ljava/lang/Object;

    if-eqz v1, :cond_7

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_6

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Ping: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, "ms \u2022 Valid"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    iget-object v1, v1, LL1/a;->o:Landroid/widget/TextView;

    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_5

    iget-object v1, v1, LL1/a;->n:Landroid/widget/TextView;

    const-string v5, "CONNECTED \u2022 HANDSHAKE OK"

    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_4

    const-string v5, "#22C55E"

    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v5

    invoke-static {v5}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    iget-object v1, v1, LL1/a;->p:Landroid/view/View;

    invoke-virtual {v1, v5}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    iget-object v0, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v0, :cond_3

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Connection verified! Ping: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "ms"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, v0, LL1/a;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-static {v0, p1, v2}, LW0/j;->g(Landroid/view/View;Ljava/lang/String;I)LW0/j;

    move-result-object p1

    invoke-virtual {p1}, LW0/j;->h()V

    goto :goto_2

    :cond_3
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_4
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_5
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_6
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_7
    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_c

    new-instance v5, Ljava/lang/Integer;

    const/4 v6, -0x1

    invoke-direct {v5, v6}, Ljava/lang/Integer;-><init>(I)V

    invoke-static {p1, v5}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const-string p1, "Network Timeout"

    goto :goto_1

    :cond_8
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "HTTP "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " Error"

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_1
    iget-object v1, v1, LL1/a;->o:Landroid/widget/TextView;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz p1, :cond_b

    iget-object p1, p1, LL1/a;->n:Landroid/widget/TextView;

    const-string v1, "FAILED \u2022 INVALID KEY OR NETWORK"

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz p1, :cond_a

    const-string v1, "#EF4444"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    iget-object p1, p1, LL1/a;->p:Landroid/view/View;

    invoke-virtual {p1, v1}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    iget-object p1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz p1, :cond_9

    const-string v0, "Connection failed. Please verify API key."

    iget-object p1, p1, LL1/a;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-static {p1, v0, v2}, LW0/j;->g(Landroid/view/View;Ljava/lang/String;I)LW0/j;

    move-result-object p1

    invoke-virtual {p1}, LW0/j;->h()V

    :goto_2
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :cond_9
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_b
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_c
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_d
    invoke-static {v4}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3
.end method
