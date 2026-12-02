.class public final Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;
.super Lh/i;
.source "SourceFile"


# static fields
.field public static final synthetic E:I


# instance fields
.field public B:LL1/a;

.field public final C:LX1/g;

.field public final D:LC2/t;


# direct methods
.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Lh/i;-><init>()V

    new-instance v0, LG1/b;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->C:LX1/g;

    new-instance v0, LC2/s;

    invoke-direct {v0}, LC2/s;-><init>()V

    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v2, 0x5

    invoke-virtual {v0, v2, v3, v1}, LC2/s;->a(JLjava/util/concurrent/TimeUnit;)V

    invoke-virtual {v0, v2, v3, v1}, LC2/s;->b(JLjava/util/concurrent/TimeUnit;)V

    new-instance v1, LC2/t;

    invoke-direct {v1, v0}, LC2/t;-><init>(LC2/s;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->D:LC2/t;

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 22

    move-object/from16 v0, p0

    invoke-static/range {p0 .. p0}, LS2/a;->d(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p1}, Lh/i;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c001c

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v4, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    const v2, 0x7f09006d

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v7, v3

    check-cast v7, Landroid/widget/ImageButton;

    if-eqz v7, :cond_1b

    const v2, 0x7f090071

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v8, v3

    check-cast v8, Lcom/google/android/material/button/MaterialButton;

    if-eqz v8, :cond_1b

    const v2, 0x7f090089

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v9, v3

    check-cast v9, Lcom/google/android/material/button/MaterialButton;

    if-eqz v9, :cond_1b

    const v2, 0x7f09008b

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v10, v3

    check-cast v10, Lcom/google/android/material/button/MaterialButton;

    if-eqz v10, :cond_1b

    const v2, 0x7f090092

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v11, v3

    check-cast v11, Lcom/google/android/material/button/MaterialButton;

    if-eqz v11, :cond_1b

    const v2, 0x7f09010a

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v12, v3

    check-cast v12, Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz v12, :cond_1b

    const v2, 0x7f09010b

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v13, v3

    check-cast v13, Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz v13, :cond_1b

    const v2, 0x7f09015a

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    if-eqz v3, :cond_1b

    const v2, 0x7f0901ec

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v14, v3

    check-cast v14, Landroid/widget/RadioButton;

    if-eqz v14, :cond_1b

    const v2, 0x7f0901ed

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object v15, v3

    check-cast v15, Landroid/widget/RadioButton;

    if-eqz v15, :cond_1b

    const v2, 0x7f0901ee

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v16, v3

    check-cast v16, Landroid/widget/RadioButton;

    if-eqz v16, :cond_1b

    const v2, 0x7f0901ff

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v17, v3

    check-cast v17, Landroid/widget/RadioGroup;

    if-eqz v17, :cond_1b

    const v2, 0x7f090285

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Lcom/google/android/material/textfield/TextInputLayout;

    if-eqz v3, :cond_1b

    const v2, 0x7f09028d

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    if-eqz v3, :cond_1b

    const v2, 0x7f0902a5

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v18, v3

    check-cast v18, Landroid/widget/TextView;

    if-eqz v18, :cond_1b

    const v2, 0x7f0902b0

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v19, v3

    check-cast v19, Landroid/widget/TextView;

    if-eqz v19, :cond_1b

    const v2, 0x7f0902ba

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v3

    move-object/from16 v20, v3

    check-cast v20, Landroid/widget/TextView;

    if-eqz v20, :cond_1b

    const v2, 0x7f0902e4

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v21

    if-eqz v21, :cond_1b

    new-instance v2, LL1/a;

    move-object v5, v2

    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    move-object v6, v1

    invoke-direct/range {v5 .. v21}, LL1/a;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/ImageButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioGroup;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;)V

    iput-object v2, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    invoke-virtual {v0, v1}, Lh/i;->setContentView(Landroid/view/View;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    const-string v2, "binding"

    if-eqz v1, :cond_1a

    iget-object v1, v1, LL1/a;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v3, "getRoot(...)"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, LS2/a;->c(Landroid/view/View;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_19

    new-instance v3, LT1/a;

    const/4 v5, 0x0

    invoke-direct {v3, v0, v5}, LT1/a;-><init>(Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;I)V

    iget-object v1, v1, LL1/a;->b:Landroid/widget/ImageButton;

    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_18

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v3

    invoke-virtual {v3}, LJ1/b;->b()Ljava/lang/String;

    move-result-object v3

    iget-object v1, v1, LL1/a;->g:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_17

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v3

    iget-object v3, v3, LJ1/b;->a:Landroid/content/SharedPreferences;

    const-string v5, "key_custom_endpoint"

    const-string v6, ""

    invoke-interface {v3, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_0

    move-object v3, v6

    :cond_0
    iget-object v1, v1, LL1/a;->h:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v1

    iget-object v1, v1, LJ1/b;->b:Ln0/b;

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_16

    iget-object v1, v1, LL1/a;->n:Landroid/widget/TextView;

    const-string v3, "SECURE STORAGE UNAVAILABLE \u2022 API KEY DISABLED"

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_15

    const-string v3, "#EF4444"

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    iget-object v1, v1, LL1/a;->p:Landroid/view/View;

    invoke-virtual {v1, v3}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->a()Ljava/lang/String;

    move-result-object v1

    const-string v3, "models/gemini-3.8-live"

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v7, 0x1

    if-eqz v3, :cond_3

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_2

    iget-object v1, v1, LL1/a;->j:Landroid/widget/RadioButton;

    invoke-virtual {v1, v7}, Landroid/widget/CompoundButton;->setChecked(Z)V

    goto :goto_1

    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_3
    const-string v3, "models/gemini-3.1-flash-agent"

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_4

    iget-object v1, v1, LL1/a;->i:Landroid/widget/RadioButton;

    invoke-virtual {v1, v7}, Landroid/widget/CompoundButton;->setChecked(Z)V

    goto :goto_1

    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_5
    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_14

    iget-object v1, v1, LL1/a;->k:Landroid/widget/RadioButton;

    invoke-virtual {v1, v7}, Landroid/widget/CompoundButton;->setChecked(Z)V

    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v1

    iget-object v1, v1, LJ1/b;->b:Ln0/b;

    if-eqz v1, :cond_b

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->b()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_8

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_7

    iget-object v1, v1, LL1/a;->n:Landroid/widget/TextView;

    const-string v3, "KEY CONFIGURED \u2022 READY"

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_6

    const-string v3, "#22C55E"

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    iget-object v1, v1, LL1/a;->p:Landroid/view/View;

    invoke-virtual {v1, v3}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_2

    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_8
    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_a

    iget-object v1, v1, LL1/a;->n:Landroid/widget/TextView;

    const-string v3, "NO API KEY \u2022 ENTER KEY BELOW"

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_9

    const-string v3, "#EAB308"

    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v3

    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v3

    iget-object v1, v1, LL1/a;->p:Landroid/view/View;

    invoke-virtual {v1, v3}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_2

    :cond_9
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_a
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_b
    :goto_2
    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v1

    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_c

    move-object v1, v6

    :cond_c
    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_f

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_e

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->v()LJ1/b;

    move-result-object v3

    iget-object v3, v3, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v3, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_d

    goto :goto_3

    :cond_d
    move-object v6, v3

    :goto_3
    const-string v3, "Active Endpoint: "

    invoke-virtual {v3, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v1, v1, LL1/a;->m:Landroid/widget/TextView;

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_4

    :cond_e
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_f
    :goto_4
    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_13

    new-instance v3, LT1/a;

    const/4 v5, 0x1

    invoke-direct {v3, v0, v5}, LT1/a;-><init>(Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;I)V

    iget-object v1, v1, LL1/a;->d:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_12

    new-instance v3, LT1/a;

    const/4 v5, 0x2

    invoke-direct {v3, v0, v5}, LT1/a;-><init>(Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;I)V

    iget-object v1, v1, LL1/a;->c:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_11

    new-instance v3, LT1/a;

    const/4 v5, 0x3

    invoke-direct {v3, v0, v5}, LT1/a;-><init>(Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;I)V

    iget-object v1, v1, LL1/a;->f:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->B:LL1/a;

    if-eqz v1, :cond_10

    new-instance v2, LT1/a;

    const/4 v3, 0x4

    invoke-direct {v2, v0, v3}, LT1/a;-><init>(Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;I)V

    iget-object v1, v1, LL1/a;->e:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void

    :cond_10
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_11
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_12
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_13
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_14
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_15
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_16
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_17
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_18
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_19
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_1a
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_1b
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public final v()LJ1/b;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/ApiConnectionActivity;->C:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ1/b;

    return-object v0
.end method
