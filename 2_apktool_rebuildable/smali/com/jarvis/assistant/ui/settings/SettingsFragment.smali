.class public final Lcom/jarvis/assistant/ui/settings/SettingsFragment;
.super Ld0/t;
.source "SourceFile"


# instance fields
.field public V:LL1/j;

.field public final W:LX1/g;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ld0/t;-><init>()V

    new-instance v0, LG1/b;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->W:LX1/g;

    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 1

    if-nez p1, :cond_0

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    iget-object v0, v0, LL1/j;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/j;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v0, "getRoot(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->R()V

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    if-eqz p1, :cond_1

    const/16 v0, 0x8

    iget-object p1, p1, LL1/j;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final C()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    if-eqz v0, :cond_0

    iget-object v0, v0, LL1/j;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v1, "getRoot(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, LS2/a;->c(Landroid/view/View;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->R()V

    :cond_0
    return-void
.end method

.method public final G(Landroid/view/View;)V
    .locals 2

    const-string v0, "view"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/j;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v0, "getRoot(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->R()V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->e:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->f:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->o:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->l:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->q:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LJ0/a;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p0}, LJ0/a;-><init>(ILjava/lang/Object;)V

    iget-object p1, p1, LL1/j;->s:Lcom/google/android/material/materialswitch/MaterialSwitch;

    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->h:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->m:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/4 v1, 0x6

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->p:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/4 v1, 0x7

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->n:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->k:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->j:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/16 v1, 0xb

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->r:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/16 v1, 0xc

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->i:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->c:Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/16 v1, 0xe

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->b:Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/16 v1, 0xf

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->d:Landroid/widget/ImageButton;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v0, LT1/k;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, LT1/k;-><init>(Lcom/jarvis/assistant/ui/settings/SettingsFragment;I)V

    iget-object p1, p1, LL1/j;->x:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public final Q()LJ1/b;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->W:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ1/b;

    return-object v0
.end method

.method public final R()V
    .locals 5

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->n()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v0, "jarvisxali"

    :cond_0
    iget-object v1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v1, v1, LL1/j;->A:Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->C:Landroid/widget/TextView;

    const-string v1, "JARVIS OPERATOR \u2022 PRIMARY USER"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->o()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->y:Landroid/widget/TextView;

    const-string v1, "ACTIVE"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->y:Landroid/widget/TextView;

    const-string v1, "#10B981"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->y:Landroid/widget/TextView;

    const v2, 0x7f080093

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundResource(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->z:Landroid/widget/TextView;

    const-string v3, "Voice Profile Active \u2022 Only you can speak"

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->D:Landroid/widget/TextView;

    const-string v3, "VOICE ENROLLED"

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->D:Landroid/widget/TextView;

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->f:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundResource(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->g:Landroid/widget/ImageView;

    const v2, 0x7f0800f7

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    iget-object v0, v0, LL1/j;->g:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    goto/16 :goto_0

    :cond_1
    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->y:Landroid/widget/TextView;

    const-string v1, "SETUP"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    const v2, 0x7f06001c

    invoke-static {v1, v2}, LE/b;->a(Landroid/content/Context;I)I

    move-result v1

    iget-object v0, v0, LL1/j;->y:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->y:Landroid/widget/TextView;

    const v1, 0x7f080092

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->z:Landroid/widget/TextView;

    const-string v3, "Not enrolled \u2022 Tap to record voice profile"

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->D:Landroid/widget/TextView;

    const-string v3, "ENROLL VOICE"

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v2}, LE/b;->a(Landroid/content/Context;I)I

    move-result v3

    iget-object v0, v0, LL1/j;->D:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->f:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/j;->g:Landroid/widget/ImageView;

    const v1, 0x7f0800e8

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v2}, LE/b;->a(Landroid/content/Context;I)I

    move-result v1

    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    iget-object v0, v0, LL1/j;->g:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    :goto_0
    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->g()Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, LL1/j;->t:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v1

    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    const-string v2, "key_voice"

    const-string v3, "Puck"

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    move-object v3, v1

    :goto_1
    iget-object v1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " \u2022 Voice: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v1, v1, LL1/j;->v:Landroid/widget/TextView;

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "toUpperCase(...)"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, v1, LL1/j;->B:Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->q()Z

    move-result v1

    iget-object v0, v0, LL1/j;->s:Lcom/google/android/material/materialswitch/MaterialSwitch;

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/SwitchCompat;->setChecked(Z)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->a()Ljava/lang/String;

    move-result-object v0

    const-string v1, "models/"

    invoke-static {v0, v1}, Ls2/j;->W0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const-string v2, " \u2022 Live WebSocket"

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v1, LL1/j;->u:Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_0

    goto :goto_2

    :sswitch_0
    const-string v2, "dark"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    const-string v1, "Dark Theme"

    goto :goto_3

    :sswitch_1
    const-string v2, "red"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    const-string v1, "Red Theme"

    goto :goto_3

    :sswitch_2
    const-string v2, "sunset"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_2

    :cond_4
    const-string v1, "Sunset Theme"

    goto :goto_3

    :sswitch_3
    const-string v2, "custom"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    :cond_5
    :goto_2
    const-string v1, "Light Theme"

    goto :goto_3

    :cond_6
    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->Q()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Custom ("

    const-string v3, ")"

    invoke-static {v2, v1, v3}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_3
    iget-object v0, v0, LL1/j;->w:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x5069748f -> :sswitch_3
        -0x351e356a -> :sswitch_2
        0x1b891 -> :sswitch_1
        0x2eef76 -> :sswitch_0
    .end sparse-switch
.end method

.method public final S(Ljava/lang/String;)V
    .locals 2

    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p0, v0}, Ld0/t;->P(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    const-string v0, "Unable to open link"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    :goto_0
    return-void
.end method

.method public final w(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 34

    move-object/from16 v0, p1

    const-string v1, "inflater"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, 0x7f0c0039

    const/4 v2, 0x0

    move-object/from16 v3, p2

    invoke-virtual {v0, v1, v3, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    const v1, 0x7f09008f

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Landroid/widget/ImageButton;

    if-eqz v5, :cond_0

    const v1, 0x7f090090

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Landroid/widget/ImageButton;

    if-eqz v6, :cond_0

    const v1, 0x7f090091

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Landroid/widget/ImageButton;

    if-eqz v7, :cond_0

    const v1, 0x7f0900a9

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Landroid/widget/LinearLayout;

    if-eqz v8, :cond_0

    const v1, 0x7f0900c3

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Landroid/widget/LinearLayout;

    if-eqz v9, :cond_0

    const v1, 0x7f090127

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_0

    const v1, 0x7f090128

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_0

    const v1, 0x7f090129

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_0

    const v1, 0x7f09014d

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Landroid/widget/ImageView;

    if-eqz v10, :cond_0

    const v1, 0x7f09015d

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/LinearLayout;

    if-eqz v2, :cond_0

    const v1, 0x7f090208

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Landroid/widget/LinearLayout;

    if-eqz v11, :cond_0

    const v1, 0x7f090209

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Landroid/widget/LinearLayout;

    if-eqz v12, :cond_0

    const v1, 0x7f09020a

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Landroid/widget/LinearLayout;

    if-eqz v13, :cond_0

    const v1, 0x7f09020b

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Landroid/widget/LinearLayout;

    if-eqz v14, :cond_0

    const v1, 0x7f09020c

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Landroid/widget/LinearLayout;

    if-eqz v15, :cond_0

    const v1, 0x7f09020d

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v16, v2

    check-cast v16, Landroid/widget/LinearLayout;

    if-eqz v16, :cond_0

    const v1, 0x7f09020e

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, Landroid/widget/LinearLayout;

    if-eqz v17, :cond_0

    const v1, 0x7f09020f

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v18, v2

    check-cast v18, Landroid/widget/LinearLayout;

    if-eqz v18, :cond_0

    const v1, 0x7f090210

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Landroid/widget/LinearLayout;

    if-eqz v19, :cond_0

    const v1, 0x7f090211

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Landroid/widget/LinearLayout;

    if-eqz v20, :cond_0

    const v1, 0x7f090212

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v21, v2

    check-cast v21, Landroid/widget/LinearLayout;

    if-eqz v21, :cond_0

    const v1, 0x7f090213

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/LinearLayout;

    if-eqz v2, :cond_0

    const v1, 0x7f090261

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v22, v2

    check-cast v22, Lcom/google/android/material/materialswitch/MaterialSwitch;

    if-eqz v22, :cond_0

    const v1, 0x7f09029f

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v23, v2

    check-cast v23, Landroid/widget/TextView;

    if-eqz v23, :cond_0

    const v1, 0x7f0902a0

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v24, v2

    check-cast v24, Landroid/widget/TextView;

    if-eqz v24, :cond_0

    const v1, 0x7f0902a1

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v25, v2

    check-cast v25, Landroid/widget/TextView;

    if-eqz v25, :cond_0

    const v1, 0x7f0902a2

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v26, v2

    check-cast v26, Landroid/widget/TextView;

    if-eqz v26, :cond_0

    const v1, 0x7f0902a7

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v27, v2

    check-cast v27, Landroid/widget/TextView;

    if-eqz v27, :cond_0

    const v1, 0x7f0902b6

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v28, v2

    check-cast v28, Landroid/widget/TextView;

    if-eqz v28, :cond_0

    const v1, 0x7f0902b7

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v29, v2

    check-cast v29, Landroid/widget/TextView;

    if-eqz v29, :cond_0

    const v1, 0x7f0902bb

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v30, v2

    check-cast v30, Landroid/widget/TextView;

    if-eqz v30, :cond_0

    const v1, 0x7f0902bc

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v31, v2

    check-cast v31, Landroid/widget/TextView;

    if-eqz v31, :cond_0

    const v1, 0x7f0902bd

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v32, v2

    check-cast v32, Landroid/widget/TextView;

    if-eqz v32, :cond_0

    const v1, 0x7f0902be

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v33, v2

    check-cast v33, Landroid/widget/TextView;

    if-eqz v33, :cond_0

    const v1, 0x7f0902c4

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    if-eqz v2, :cond_0

    new-instance v1, LL1/j;

    move-object v3, v1

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    move-object v4, v0

    invoke-direct/range {v3 .. v33}, LL1/j;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/ImageButton;Landroid/widget/ImageButton;Landroid/widget/ImageButton;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lcom/google/android/material/materialswitch/MaterialSwitch;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    move-object/from16 v2, p0

    iput-object v1, v2, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    const-string v1, "getRoot(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :cond_0
    move-object/from16 v2, p0

    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final x()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/jarvis/assistant/ui/settings/SettingsFragment;->V:LL1/j;

    return-void
.end method
