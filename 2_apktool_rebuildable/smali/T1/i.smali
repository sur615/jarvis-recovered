.class public final synthetic LT1/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/settings/PersonaActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/settings/PersonaActivity;I)V
    .locals 0

    iput p2, p0, LT1/i;->b:I

    iput-object p1, p0, LT1/i;->c:Lcom/jarvis/assistant/ui/settings/PersonaActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    const-string p1, "Jarvis Pro"

    const-string v0, "Boyfriend Mode"

    const-string v1, "jarvisxali Mode"

    const-string v2, "Girlfriend Mode"

    const/4 v3, 0x1

    iget-object v4, p0, LT1/i;->c:Lcom/jarvis/assistant/ui/settings/PersonaActivity;

    iget v5, p0, LT1/i;->b:I

    packed-switch v5, :pswitch_data_0

    iget-object v5, v4, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    const/4 v6, 0x0

    if-eqz v5, :cond_9

    iget-object v5, v5, LL1/f;->h:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v5}, Ln/u;->getText()Landroid/text/Editable;

    move-result-object v5

    if-eqz v5, :cond_0

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_0

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    :cond_0
    if-eqz v6, :cond_2

    invoke-static {v6}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->v()LJ1/b;

    move-result-object v5

    invoke-virtual {v5, v6}, LJ1/b;->u(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {v4}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->v()LJ1/b;

    move-result-object v5

    const-string v6, "jarvisxali"

    invoke-virtual {v5, v6}, LJ1/b;->u(Ljava/lang/String;)V

    :goto_1
    invoke-virtual {v4}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->w()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->v()LJ1/b;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v6, v6, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v6}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    const-string v7, "key_voice"

    invoke-interface {v6, v7, v5}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    invoke-interface {v6}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-virtual {v4}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->v()LJ1/b;

    move-result-object v6

    iget-object v7, v4, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->D:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v8, "value"

    invoke-static {v8, v7}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v6, v6, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v6}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    const-string v8, "key_personality"

    invoke-interface {v6, v8, v7}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    invoke-interface {v6}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object v6, v4, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->D:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    move-result v7

    const v8, -0x67d58327

    if-eq v7, v8, :cond_6

    const v0, 0xd9090f6

    if-eq v7, v0, :cond_4

    const v0, 0x545259c9

    if-eq v7, v0, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    const-string p1, "Pari (Girlfriend Mode)"

    goto :goto_2

    :cond_4
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_2

    :cond_5
    const-string p1, "jarvisxali Neural Core"

    goto :goto_2

    :cond_6
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_2

    :cond_7
    const-string p1, "Kabir (Boyfriend Mode)"

    :cond_8
    :goto_2
    const-string v0, "Activated: "

    const-string v1, " with "

    const-string v2, " Voice"

    invoke-static {v0, p1, v1, v5, v2}, LC1/a;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v4, p1, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    invoke-virtual {v4}, Landroid/app/Activity;->finish()V

    return-void

    :cond_9
    const-string p1, "binding"

    invoke-static {p1}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v6

    :pswitch_0
    sget p1, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->E:I

    invoke-virtual {v4, v1, v3}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->x(Ljava/lang/String;Z)V

    return-void

    :pswitch_1
    sget p1, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->E:I

    invoke-virtual {v4, v0, v3}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->x(Ljava/lang/String;Z)V

    return-void

    :pswitch_2
    sget p1, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->E:I

    invoke-virtual {v4, v2, v3}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->x(Ljava/lang/String;Z)V

    return-void

    :pswitch_3
    sget v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->E:I

    invoke-virtual {v4, p1, v3}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->x(Ljava/lang/String;Z)V

    return-void

    :pswitch_4
    sget p1, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->E:I

    invoke-virtual {v4}, Landroid/app/Activity;->finish()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
