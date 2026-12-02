.class public final synthetic LT1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;I)V
    .locals 0

    iput p2, p0, LT1/a;->b:I

    iput-object p1, p0, LT1/a;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    const/4 p1, 0x0

    const-string v0, ""

    const-string v1, "binding"

    const/4 v2, 0x0

    iget v3, p0, LT1/a;->b:I

    packed-switch v3, :pswitch_data_0

    iget-object v3, p0, LT1/a;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    iget-object v4, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v4, :cond_e

    iget-object v4, v4, LL1/a;->g:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v4}, Ln/u;->getText()Landroid/text/Editable;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_1

    :cond_0
    move-object v4, v0

    :cond_1
    iget-object v5, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v5, :cond_d

    iget-object v5, v5, LL1/a;->h:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v5}, Ln/u;->getText()Landroid/text/Editable;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    move-object v0, v5

    :cond_3
    :goto_0
    iget-object v5, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v5, :cond_c

    iget-object v5, v5, LL1/a;->l:Landroid/widget/RadioGroup;

    invoke-virtual {v5}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    move-result v5

    iget-object v6, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v6, :cond_b

    iget-object v6, v6, LL1/a;->j:Landroid/widget/RadioButton;

    invoke-virtual {v6}, Landroid/view/View;->getId()I

    move-result v6

    const-string v7, "models/gemini-3.1-flash-live-preview"

    if-ne v5, v6, :cond_4

    const-string v5, "models/gemini-3.8-live"

    goto :goto_1

    :cond_4
    iget-object v6, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v6, :cond_a

    iget-object v6, v6, LL1/a;->i:Landroid/widget/RadioButton;

    invoke-virtual {v6}, Landroid/view/View;->getId()I

    move-result v6

    if-ne v5, v6, :cond_5

    const-string v5, "models/gemini-3.1-flash-agent"

    goto :goto_1

    :cond_5
    move-object v5, v7

    :goto_1
    :try_start_0
    invoke-virtual {v3}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v6

    invoke-virtual {v6, v4}, LJ1/b;->s(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v3}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lcom/jarvis/assistant/data/model/GeminiConstants;->INSTANCE:Lcom/jarvis/assistant/data/model/GeminiConstants;

    invoke-virtual {v4}, Lcom/jarvis/assistant/data/model/GeminiConstants;->getSUPPORTED_MODELS()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    move-object v7, v5

    :cond_6
    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v4, "key_model"

    invoke-interface {v1, v4, v7}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {v3}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "key_custom_endpoint"

    invoke-interface {v1, v4, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->H0:Lw2/v;

    invoke-virtual {v0, v2}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-eqz v0, :cond_7

    sget-object v1, Lcom/jarvis/assistant/background/JarvisConversationService;->D0:Lw2/v;

    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-virtual {v0}, Lcom/jarvis/assistant/background/JarvisConversationService;->g0()V

    invoke-virtual {v0, p1}, Lcom/jarvis/assistant/background/JarvisConversationService;->N(Z)V

    :cond_7
    const-string v0, "API & Connection settings saved!"

    invoke-static {v3, v0, p1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    invoke-virtual {v3}, Landroid/app/Activity;->finish()V

    goto :goto_2

    :catch_0
    move-exception v0

    iget-object v3, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v3, :cond_9

    iget-object v1, v3, LL1/a;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_8

    const-string v0, "Secure key storage is unavailable."

    :cond_8
    invoke-static {v1, v0, p1}, LW0/j;->g(Landroid/view/View;Ljava/lang/String;I)LW0/j;

    move-result-object p1

    invoke-virtual {p1}, LW0/j;->h()V

    :goto_2
    return-void

    :cond_9
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_a
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_b
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_c
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_d
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_e
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :pswitch_0
    iget-object v3, p0, LT1/a;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    iget-object v4, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v4, :cond_16

    iget-object v4, v4, LL1/a;->g:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v4}, Ln/u;->getText()Landroid/text/Editable;

    move-result-object v4

    if-eqz v4, :cond_10

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_10

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_f

    goto :goto_3

    :cond_f
    move-object v0, v4

    :cond_10
    :goto_3
    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_12

    iget-object v0, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v0, :cond_11

    const-string v1, "Please enter an API key first"

    iget-object v0, v0, LL1/a;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-static {v0, v1, p1}, LW0/j;->g(Landroid/view/View;Ljava/lang/String;I)LW0/j;

    move-result-object p1

    invoke-virtual {p1}, LW0/j;->h()V

    goto :goto_4

    :cond_11
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_12
    iget-object v4, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v4, :cond_15

    iget-object v4, v4, LL1/a;->f:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v4, p1}, Landroid/view/View;->setEnabled(Z)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz p1, :cond_14

    iget-object p1, p1, LL1/a;->o:Landroid/widget/TextView;

    const-string v4, "Testing ping..."

    invoke-virtual {p1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz p1, :cond_13

    const-string v1, "#3B82F6"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    iget-object p1, p1, LL1/a;->p:Landroid/view/View;

    invoke-virtual {p1, v1}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    invoke-static {v3}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object p1

    new-instance v1, LT1/c;

    invoke-direct {v1, v3, v0, v2}, LT1/c;-><init>(Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;Ljava/lang/String;Lb2/d;)V

    const/4 v0, 0x3

    invoke-static {p1, v2, v2, v1, v0}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    :goto_4
    return-void

    :cond_13
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_14
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_15
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_16
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :pswitch_1
    iget-object p1, p0, LT1/a;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    iget-object p1, p1, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz p1, :cond_17

    iget-object p1, p1, LL1/a;->g:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    :cond_17
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :pswitch_2
    sget v3, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->E:I

    const-string v3, "clipboard"

    iget-object v4, p0, LT1/a;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    invoke-virtual {v4, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    const-string v5, "null cannot be cast to non-null type android.content.ClipboardManager"

    invoke-static {v5, v3}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v3, Landroid/content/ClipboardManager;

    invoke-virtual {v3}, Landroid/content/ClipboardManager;->getPrimaryClip()Landroid/content/ClipData;

    move-result-object v3

    if-eqz v3, :cond_18

    invoke-virtual {v3, p1}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    move-result-object v3

    goto :goto_5

    :cond_18
    move-object v3, v2

    :goto_5
    if-eqz v3, :cond_1a

    invoke-virtual {v3}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    if-eqz v3, :cond_1a

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1a

    invoke-static {v3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_19

    goto :goto_6

    :cond_19
    move-object v0, v3

    :cond_1a
    :goto_6
    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_1c

    iget-object v3, v4, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v3, :cond_1b

    iget-object v1, v3, LL1/a;->g:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const-string v0, "API Key pasted from clipboard"

    invoke-static {v4, v0, p1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    goto :goto_7

    :cond_1b
    invoke-static {v1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v2

    :cond_1c
    const-string v0, "Clipboard is empty"

    invoke-static {v4, v0, p1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_7
    return-void

    :pswitch_3
    sget p1, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->E:I

    iget-object p1, p0, LT1/a;->c:Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
