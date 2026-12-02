.class public final Lcom/jarvis/assistant/ui/settings/PersonaActivity;
.super Lh/i;
.source "SourceFile"


# static fields
.field public static final synthetic E:I


# instance fields
.field public B:LL1/f;

.field public final C:LX1/g;

.field public D:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lh/i;-><init>()V

    new-instance v0, LG1/b;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->C:LX1/g;

    const-string v0, "Jarvis Pro"

    iput-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->D:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 27

    move-object/from16 v0, p0

    invoke-static/range {p0 .. p0}, LS2/a;->d(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p1}, Lh/i;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0022

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    const v2, 0x7f090067

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object v8, v5

    check-cast v8, Lcom/google/android/material/button/MaterialButton;

    if-eqz v8, :cond_11

    const v2, 0x7f09006d

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object v9, v5

    check-cast v9, Landroid/widget/ImageButton;

    if-eqz v9, :cond_11

    const v2, 0x7f0900a5

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object v10, v5

    check-cast v10, Landroid/widget/LinearLayout;

    if-eqz v10, :cond_11

    const v2, 0x7f0900a6

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object v11, v5

    check-cast v11, Landroid/widget/LinearLayout;

    if-eqz v11, :cond_11

    const v2, 0x7f0900a7

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object v12, v5

    check-cast v12, Landroid/widget/LinearLayout;

    if-eqz v12, :cond_11

    const v2, 0x7f0900a8

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object v13, v5

    check-cast v13, Landroid/widget/LinearLayout;

    if-eqz v13, :cond_11

    const v2, 0x7f09010f

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object v14, v5

    check-cast v14, Lcom/google/android/material/textfield/TextInputEditText;

    if-eqz v14, :cond_11

    const v2, 0x7f09015a

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/LinearLayout;

    if-eqz v5, :cond_11

    const v2, 0x7f0901f2

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object v15, v5

    check-cast v15, Landroid/widget/RadioButton;

    if-eqz v15, :cond_11

    const v2, 0x7f0901f3

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v16, v5

    check-cast v16, Landroid/widget/RadioButton;

    if-eqz v16, :cond_11

    const v2, 0x7f0901f4

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v17, v5

    check-cast v17, Landroid/widget/RadioButton;

    if-eqz v17, :cond_11

    const v2, 0x7f0901f5

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v18, v5

    check-cast v18, Landroid/widget/RadioButton;

    if-eqz v18, :cond_11

    const v2, 0x7f0901f7

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v19, v5

    check-cast v19, Landroid/widget/RadioButton;

    if-eqz v19, :cond_11

    const v2, 0x7f0901f8

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v20, v5

    check-cast v20, Landroid/widget/RadioButton;

    if-eqz v20, :cond_11

    const v2, 0x7f0901f9

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v21, v5

    check-cast v21, Landroid/widget/RadioButton;

    if-eqz v21, :cond_11

    const v2, 0x7f0901fa

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v22, v5

    check-cast v22, Landroid/widget/RadioButton;

    if-eqz v22, :cond_11

    const v2, 0x7f0901fb

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v23, v5

    check-cast v23, Landroid/widget/RadioButton;

    if-eqz v23, :cond_11

    const v2, 0x7f090201

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/RadioGroup;

    if-eqz v5, :cond_11

    const v2, 0x7f090220

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v24, v5

    check-cast v24, Landroid/widget/ScrollView;

    if-eqz v24, :cond_11

    const v2, 0x7f09028d

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/LinearLayout;

    if-eqz v5, :cond_11

    const v2, 0x7f0902b8

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v25, v5

    check-cast v25, Landroid/widget/TextView;

    if-eqz v25, :cond_11

    const v2, 0x7f0902b9

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v5

    move-object/from16 v26, v5

    check-cast v26, Landroid/widget/TextView;

    if-eqz v26, :cond_11

    new-instance v2, LL1/f;

    move-object v6, v2

    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    move-object v7, v1

    invoke-direct/range {v6 .. v26}, LL1/f;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/google/android/material/button/MaterialButton;Landroid/widget/ImageButton;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lcom/google/android/material/textfield/TextInputEditText;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/ScrollView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    iput-object v2, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    invoke-virtual {v0, v1}, Lh/i;->setContentView(Landroid/view/View;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    const-string v2, "binding"

    if-eqz v1, :cond_10

    iget-object v1, v1, LL1/f;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v5, "getRoot(...)"

    invoke-static {v5, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1}, LS2/a;->c(Landroid/view/View;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_f

    new-instance v5, LT1/i;

    const/4 v6, 0x0

    invoke-direct {v5, v0, v6}, LT1/i;-><init>(Lcom/jarvis/assistant/ui/settings/PersonaActivity;I)V

    iget-object v1, v1, LL1/f;->c:Landroid/widget/ImageButton;

    invoke-virtual {v1, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->v()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->i()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v5

    const v6, -0x67d58327

    if-eq v5, v6, :cond_2

    const v6, 0xd9090f6

    if-eq v5, v6, :cond_1

    const v6, 0x545259c9

    if-eq v5, v6, :cond_0

    goto :goto_0

    :cond_0
    const-string v5, "Girlfriend Mode"

    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_1

    :cond_1
    const-string v5, "jarvisxali Mode"

    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :cond_2
    const-string v5, "Boyfriend Mode"

    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    :cond_3
    :goto_0
    const-string v5, "Jarvis Pro"

    :cond_4
    :goto_1
    invoke-virtual {v0, v5, v4}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->x(Ljava/lang/String;Z)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_e

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->v()LJ1/b;

    move-result-object v4

    invoke-virtual {v4}, LJ1/b;->n()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_5

    const-string v4, "jarvisxali"

    :cond_5
    iget-object v1, v1, LL1/f;->h:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->v()LJ1/b;

    move-result-object v1

    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    const-string v4, "key_voice"

    const-string v5, "Puck"

    invoke-interface {v1, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_6

    goto :goto_2

    :cond_6
    move-object v5, v1

    :goto_2
    invoke-virtual {v0, v5}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->y(Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->z()V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_d

    new-instance v4, LD/a;

    const/4 v5, 0x5

    invoke-direct {v4, v5, v0}, LD/a;-><init>(ILjava/lang/Object;)V

    iget-object v1, v1, LL1/f;->r:Landroid/widget/ScrollView;

    invoke-virtual {v1, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_c

    new-instance v4, LR1/h;

    const/4 v5, 0x1

    invoke-direct {v4, v0, v5}, LR1/h;-><init>(Lh/i;I)V

    iget-object v1, v1, LL1/f;->h:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_b

    new-instance v4, LT1/i;

    const/4 v5, 0x1

    invoke-direct {v4, v0, v5}, LT1/i;-><init>(Lcom/jarvis/assistant/ui/settings/PersonaActivity;I)V

    iget-object v1, v1, LL1/f;->f:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_a

    new-instance v4, LT1/i;

    const/4 v5, 0x2

    invoke-direct {v4, v0, v5}, LT1/i;-><init>(Lcom/jarvis/assistant/ui/settings/PersonaActivity;I)V

    iget-object v1, v1, LL1/f;->e:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_9

    new-instance v4, LT1/i;

    const/4 v5, 0x3

    invoke-direct {v4, v0, v5}, LT1/i;-><init>(Lcom/jarvis/assistant/ui/settings/PersonaActivity;I)V

    iget-object v1, v1, LL1/f;->d:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_8

    new-instance v4, LT1/i;

    const/4 v5, 0x4

    invoke-direct {v4, v0, v5}, LT1/i;-><init>(Lcom/jarvis/assistant/ui/settings/PersonaActivity;I)V

    iget-object v1, v1, LL1/f;->g:Landroid/widget/LinearLayout;

    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_7

    new-instance v2, LT1/i;

    const/4 v3, 0x5

    invoke-direct {v2, v0, v3}, LT1/i;-><init>(Lcom/jarvis/assistant/ui/settings/PersonaActivity;I)V

    iget-object v1, v1, LL1/f;->b:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void

    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_9
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_a
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_b
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_c
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_d
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_e
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_f
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_10
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_11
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

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->C:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ1/b;

    return-object v0
.end method

.method public final w()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-eqz v0, :cond_7

    iget-object v0, v0, LL1/f;->m:Landroid/widget/RadioButton;

    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "Aoede"

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v0, :cond_6

    iget-object v0, v0, LL1/f;->p:Landroid/widget/RadioButton;

    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "Kore"

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v0, :cond_5

    iget-object v0, v0, LL1/f;->o:Landroid/widget/RadioButton;

    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v0, "Fenrir"

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v0, :cond_4

    iget-object v0, v0, LL1/f;->n:Landroid/widget/RadioButton;

    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "Charon"

    goto :goto_0

    :cond_3
    const-string v0, "Puck"

    :goto_0
    return-object v0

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
.end method

.method public final x(Ljava/lang/String;Z)V
    .locals 6

    iput-object p1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->D:Ljava/lang/String;

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    const/4 v1, 0x0

    const-string v2, "binding"

    if-eqz v0, :cond_b

    const-string v3, "Jarvis Pro"

    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    iget-object v0, v0, LL1/f;->k:Landroid/widget/RadioButton;

    invoke-virtual {v0, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v0, :cond_a

    iget-object v0, v0, LL1/f;->j:Landroid/widget/RadioButton;

    const-string v3, "Girlfriend Mode"

    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v0, v4}, Landroid/widget/CompoundButton;->setChecked(Z)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v0, :cond_9

    iget-object v0, v0, LL1/f;->i:Landroid/widget/RadioButton;

    const-string v4, "Boyfriend Mode"

    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v0, v5}, Landroid/widget/CompoundButton;->setChecked(Z)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v0, :cond_8

    iget-object v0, v0, LL1/f;->l:Landroid/widget/RadioButton;

    const-string v1, "jarvisxali Mode"

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    if-eqz p2, :cond_6

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result p2

    const v0, -0x67d58327

    if-eq p2, v0, :cond_3

    const v0, 0xd9090f6

    if-eq p2, v0, :cond_1

    const v0, 0x545259c9

    if-eq p2, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    const-string p1, "Aoede"

    invoke-virtual {p0, p1}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->y(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    const-string p1, "Puck"

    invoke-virtual {p0, p1}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->y(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    :cond_4
    :goto_0
    const-string p1, "Charon"

    invoke-virtual {p0, p1}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->y(Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    const-string p1, "Fenrir"

    invoke-virtual {p0, p1}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->y(Ljava/lang/String;)V

    :cond_6
    :goto_1
    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz p1, :cond_7

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->z()V

    :cond_7
    return-void

    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_9
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_a
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_b
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1
.end method

.method public final y(Ljava/lang/String;)V
    .locals 4

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toLowerCase(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    const-string v3, "binding"

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "aoede"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz p1, :cond_1

    iget-object p1, p1, LL1/f;->m:Landroid/widget/RadioButton;

    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    goto/16 :goto_1

    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :sswitch_1
    const-string v0, "puck"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz p1, :cond_3

    iget-object p1, p1, LL1/f;->q:Landroid/widget/RadioButton;

    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    goto :goto_1

    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :sswitch_2
    const-string v0, "kore"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_0

    :cond_4
    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz p1, :cond_5

    iget-object p1, p1, LL1/f;->p:Landroid/widget/RadioButton;

    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    goto :goto_1

    :cond_5
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :sswitch_3
    const-string v0, "fenrir"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_0

    :cond_6
    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz p1, :cond_7

    iget-object p1, p1, LL1/f;->o:Landroid/widget/RadioButton;

    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    goto :goto_1

    :cond_7
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :sswitch_4
    const-string v0, "charon"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    :goto_0
    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz p1, :cond_8

    iget-object p1, p1, LL1/f;->q:Landroid/widget/RadioButton;

    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    goto :goto_1

    :cond_8
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    :cond_9
    iget-object p1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz p1, :cond_a

    iget-object p1, p1, LL1/f;->n:Landroid/widget/RadioButton;

    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    :goto_1
    return-void

    :cond_a
    invoke-static {v3}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v1

    nop

    :sswitch_data_0
    .sparse-switch
        -0x5128dc4b -> :sswitch_4
        -0x4c2eb0d4 -> :sswitch_3
        0x325297 -> :sswitch_2
        0x34ad2d -> :sswitch_1
        0x58ae4b8 -> :sswitch_0
    .end sparse-switch
.end method

.method public final z()V
    .locals 7

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->D:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v2, -0x67d58327

    const-string v3, "jarvisxali"

    if-eq v1, v2, :cond_4

    const v2, 0xd9090f6

    if-eq v1, v2, :cond_2

    const v2, 0x545259c9

    if-eq v1, v2, :cond_1

    goto :goto_0

    :cond_1
    const-string v1, "Girlfriend Mode"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string v0, "Pari"

    goto :goto_1

    :cond_2
    const-string v1, "jarvisxali Mode"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    move-object v0, v3

    goto :goto_1

    :cond_4
    const-string v1, "Boyfriend Mode"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    :goto_0
    const-string v0, "Jarvis Pro"

    goto :goto_1

    :cond_6
    const-string v0, "Kabir"

    :goto_1
    iget-object v1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    const-string v2, "binding"

    const/4 v4, 0x0

    if-eqz v1, :cond_d

    iget-object v1, v1, LL1/f;->h:Lcom/google/android/material/textfield/TextInputEditText;

    invoke-virtual {v1}, Ln/u;->getText()Landroid/text/Editable;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_7
    move-object v1, v4

    :goto_2
    if-eqz v1, :cond_8

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_9

    :cond_8
    move-object v1, v4

    :cond_9
    if-nez v1, :cond_a

    goto :goto_3

    :cond_a
    move-object v3, v1

    :goto_3
    iget-object v1, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v1, :cond_c

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->w()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " \u00b7 "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v1, LL1/f;->t:Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/settings/PersonaActivity;->B:LL1/f;

    if-eqz v0, :cond_b

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Ready to help, "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, LL1/f;->s:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    :cond_b
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_c
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_d
    invoke-static {v2}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4
.end method
