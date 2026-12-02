.class public final Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;
.super Lh/i;
.source "SourceFile"


# static fields
.field public static final synthetic M:I


# instance fields
.field public B:LL1/c;

.field public final C:LX1/g;

.field public final D:Ljava/util/List;

.field public final E:Ljava/util/ArrayList;

.field public F:I

.field public G:Z

.field public H:Z

.field public I:Lt2/m0;

.field public J:Landroid/media/AudioRecord;

.field public final K:Ljava/io/ByteArrayOutputStream;

.field public final L:Ld/h;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lh/i;-><init>()V

    new-instance v0, LG1/b;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->C:LX1/g;

    const-string v0, "\"Jarvis, what is the weather today?\""

    const-string v1, "\"Hey Jarvis, wake up\""

    const-string v2, "\"Jarvis, turn on the flashlight\""

    filled-new-array {v1, v2, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->D:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->E:Ljava/util/ArrayList;

    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    iput-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->K:Ljava/io/ByteArrayOutputStream;

    new-instance v0, Ld0/E;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ld0/E;-><init>(I)V

    new-instance v1, LQ1/b;

    const/4 v2, 0x2

    invoke-direct {v1, v2, p0}, LQ1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p0, v0, v1}, Lb/o;->l(LK2/d;Ld/b;)Ld/h;

    move-result-object v0

    iput-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->L:Ld/h;

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 31

    move-object/from16 v0, p0

    const/4 v1, 0x1

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static/range {p0 .. p0}, LS2/a;->d(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p1}, Lh/i;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v4

    const v5, 0x7f0c0025

    const/4 v6, 0x0

    invoke-virtual {v4, v5, v6, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v4

    const v5, 0x7f09006d

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object v10, v7

    check-cast v10, Landroid/widget/ImageButton;

    if-eqz v10, :cond_8

    const v5, 0x7f090072

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object v11, v7

    check-cast v11, Lcom/google/android/material/button/MaterialButton;

    if-eqz v11, :cond_8

    const v5, 0x7f09008a

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object v12, v7

    check-cast v12, Lcom/google/android/material/button/MaterialButton;

    if-eqz v12, :cond_8

    const v5, 0x7f090093

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object v13, v7

    check-cast v13, Lcom/google/android/material/button/MaterialButton;

    if-eqz v13, :cond_8

    const v5, 0x7f09009e

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Lcom/google/android/material/card/MaterialCardView;

    if-eqz v7, :cond_8

    const v5, 0x7f09015f

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object v14, v7

    check-cast v14, Landroid/widget/LinearLayout;

    if-eqz v14, :cond_8

    const v5, 0x7f0901eb

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object v15, v7

    check-cast v15, Landroid/widget/RadioButton;

    if-eqz v15, :cond_8

    const v5, 0x7f0901f1

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v16, v7

    check-cast v16, Landroid/widget/RadioButton;

    if-eqz v16, :cond_8

    const v5, 0x7f0901f6

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v17, v7

    check-cast v17, Landroid/widget/RadioButton;

    if-eqz v17, :cond_8

    const v5, 0x7f090200

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v18, v7

    check-cast v18, Landroid/widget/RadioGroup;

    if-eqz v18, :cond_8

    const v5, 0x7f090260

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v19, v7

    check-cast v19, Lcom/google/android/material/materialswitch/MaterialSwitch;

    if-eqz v19, :cond_8

    const v5, 0x7f0902a6

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v20, v7

    check-cast v20, Landroid/widget/TextView;

    if-eqz v20, :cond_8

    const v5, 0x7f0902aa

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/TextView;

    if-eqz v7, :cond_8

    const v5, 0x7f0902bf

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/TextView;

    if-eqz v7, :cond_8

    const v5, 0x7f0902c0

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v21, v7

    check-cast v21, Landroid/widget/TextView;

    if-eqz v21, :cond_8

    const v5, 0x7f0902c3

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v22, v7

    check-cast v22, Landroid/widget/TextView;

    if-eqz v22, :cond_8

    const v5, 0x7f0902c6

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v23, v7

    check-cast v23, Landroid/widget/TextView;

    if-eqz v23, :cond_8

    const v5, 0x7f0902cb

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v24, v7

    check-cast v24, Landroid/widget/TextView;

    if-eqz v24, :cond_8

    const v5, 0x7f0902cc

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v25, v7

    check-cast v25, Landroid/widget/TextView;

    if-eqz v25, :cond_8

    const v5, 0x7f0902cd

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v26, v7

    check-cast v26, Landroid/widget/TextView;

    if-eqz v26, :cond_8

    const v5, 0x7f0902ce

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v27, v7

    check-cast v27, Landroid/widget/TextView;

    if-eqz v27, :cond_8

    const v5, 0x7f0902d5

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v28, v7

    check-cast v28, Landroid/widget/TextView;

    if-eqz v28, :cond_8

    const v5, 0x7f0902d6

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v7

    move-object/from16 v29, v7

    check-cast v29, Landroid/widget/TextView;

    if-eqz v29, :cond_8

    const v5, 0x7f0902e4

    invoke-static {v4, v5}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v30

    if-eqz v30, :cond_8

    new-instance v5, LL1/c;

    move-object v8, v5

    check-cast v4, Landroid/widget/LinearLayout;

    move-object v9, v4

    invoke-direct/range {v8 .. v30}, LL1/c;-><init>(Landroid/widget/LinearLayout;Landroid/widget/ImageButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Lcom/google/android/material/button/MaterialButton;Landroid/widget/LinearLayout;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioGroup;Lcom/google/android/material/materialswitch/MaterialSwitch;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;)V

    iput-object v5, v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    invoke-virtual {v0, v4}, Lh/i;->setContentView(Landroid/view/View;)V

    iget-object v4, v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    const-string v5, "binding"

    if-eqz v4, :cond_7

    iget-object v4, v4, LL1/c;->a:Landroid/widget/LinearLayout;

    const-string v7, "getRoot(...)"

    invoke-static {v7, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v4}, LS2/a;->c(Landroid/view/View;)V

    iget-object v4, v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v4, :cond_6

    new-instance v7, LU1/a;

    invoke-direct {v7, v0, v3}, LU1/a;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;I)V

    iget-object v3, v4, LL1/c;->h:Landroid/view/View;

    check-cast v3, Landroid/widget/ImageButton;

    invoke-virtual {v3, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object v3, Lz1/j;->a:Lw2/v;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    const-string v4, "getApplicationContext(...)"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v4

    invoke-static {v3, v4}, Lz1/j;->b(Landroid/content/Context;Lt2/t;)V

    invoke-virtual/range {p0 .. p0}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->w()V

    iget-object v3, v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v3, :cond_5

    new-instance v4, LJ0/a;

    invoke-direct {v4, v2, v0}, LJ0/a;-><init>(ILjava/lang/Object;)V

    iget-object v3, v3, LL1/c;->p:Landroid/view/View;

    check-cast v3, Lcom/google/android/material/materialswitch/MaterialSwitch;

    invoke-virtual {v3, v4}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    iget-object v3, v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v3, :cond_4

    new-instance v4, LU1/a;

    invoke-direct {v4, v0, v1}, LU1/a;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;I)V

    iget-object v3, v3, LL1/c;->j:Landroid/view/View;

    check-cast v3, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v3, v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v3, :cond_3

    new-instance v4, LU1/a;

    invoke-direct {v4, v0, v2}, LU1/a;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;I)V

    iget-object v2, v3, LL1/c;->k:Landroid/view/View;

    check-cast v2, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v2, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v2, v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v2, :cond_2

    new-instance v3, LT1/e;

    invoke-direct {v3, v0, v1}, LT1/e;-><init>(Lh/i;I)V

    iget-object v1, v2, LL1/c;->o:Landroid/view/View;

    check-cast v1, Landroid/widget/RadioGroup;

    invoke-virtual {v1, v3}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v1, :cond_1

    new-instance v2, LU1/a;

    const/4 v3, 0x3

    invoke-direct {v2, v0, v3}, LU1/a;-><init>(Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;I)V

    iget-object v1, v1, LL1/c;->i:Landroid/view/View;

    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const-string v1, "android.permission.RECORD_AUDIO"

    invoke-static {v0, v1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->L:Ld/h;

    invoke-virtual {v2, v1}, Ld/h;->a(Ljava/lang/Object;)V

    :cond_0
    return-void

    :cond_1
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v6

    :cond_2
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v6

    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v6

    :cond_4
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v6

    :cond_5
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v6

    :cond_6
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v6

    :cond_7
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v6

    :cond_8
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v5}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/NullPointerException;

    const-string v3, "Missing required view with ID: "

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public final onDestroy()V
    .locals 0

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->x()V

    invoke-super {p0}, Lh/i;->onDestroy()V

    return-void
.end method

.method public final v()LJ1/b;
    .locals 1

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->C:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ1/b;

    return-object v0
.end method

.method public final w()V
    .locals 6

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->v()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->o()Z

    move-result v0

    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->v()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->p()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v3, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    const/4 v4, 0x0

    const-string v5, "binding"

    if-eqz v3, :cond_11

    iget-object v3, v3, LL1/c;->p:Landroid/view/View;

    check-cast v3, Lcom/google/android/material/materialswitch/MaterialSwitch;

    invoke-virtual {v3, v1}, Landroidx/appcompat/widget/SwitchCompat;->setChecked(Z)V

    iget-object v3, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v3, :cond_10

    iget-object v3, v3, LL1/c;->p:Landroid/view/View;

    check-cast v3, Lcom/google/android/material/materialswitch/MaterialSwitch;

    invoke-virtual {v3, v0}, Landroid/view/View;->setEnabled(Z)V

    if-eqz v0, :cond_7

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_6

    if-eqz v1, :cond_1

    const-string v3, "OWNER VOICE: ACTIVE"

    goto :goto_1

    :cond_1
    const-string v3, "OWNER VOICE: PAUSED"

    :goto_1
    iget-object v0, v0, LL1/c;->c:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_5

    if-eqz v1, :cond_2

    const v1, 0x7f060315

    goto :goto_2

    :cond_2
    const v1, 0x7f060330

    :goto_2
    invoke-virtual {p0, v1}, Landroid/content/Context;->getColor(I)I

    move-result v1

    iget-object v0, v0, LL1/c;->c:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_4

    iget-object v0, v0, LL1/c;->f:Landroid/widget/TextView;

    const-string v1, "Jarvis is calibrated to your voice. Any speech or commands from other people are automatically blocked."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_3

    const v1, 0x7f0800b4

    iget-object v0, v0, LL1/c;->v:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    goto :goto_3

    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_4
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_5
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_6
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_7
    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_f

    iget-object v0, v0, LL1/c;->c:Landroid/widget/TextView;

    const-string v1, "OWNER VOICE: NOT ENROLLED"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_e

    const v1, 0x7f060325

    invoke-virtual {p0, v1}, Landroid/content/Context;->getColor(I)I

    move-result v1

    iget-object v0, v0, LL1/c;->c:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_d

    iget-object v0, v0, LL1/c;->f:Landroid/widget/TextView;

    const-string v1, "Enroll 3 voice samples below. Once saved, Jarvis will respond ONLY to you and ignore anyone else."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_3
    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->v()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->h()F

    move-result v0

    const v1, 0x3f23d70a    # 0.64f

    cmpg-float v1, v0, v1

    if-gtz v1, :cond_9

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_8

    iget-object v0, v0, LL1/c;->n:Landroid/view/View;

    check-cast v0, Landroid/widget/RadioButton;

    invoke-virtual {v0, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    goto :goto_4

    :cond_8
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_9
    const v1, 0x3f428f5c    # 0.76f

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_b

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_a

    iget-object v0, v0, LL1/c;->m:Landroid/view/View;

    check-cast v0, Landroid/widget/RadioButton;

    invoke-virtual {v0, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    goto :goto_4

    :cond_a
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_b
    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_c

    iget-object v0, v0, LL1/c;->l:Landroid/view/View;

    check-cast v0, Landroid/widget/RadioButton;

    invoke-virtual {v0, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    :goto_4
    invoke-virtual {p0}, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->y()V

    return-void

    :cond_c
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_d
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_e
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_f
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_10
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4

    :cond_11
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v4
.end method

.method public final x()V
    .locals 2

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->I:Lt2/m0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Lt2/g0;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->I:Lt2/m0;

    :try_start_0
    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/media/AudioRecord;->stop()V

    :cond_1
    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/media/AudioRecord;->release()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_2
    iput-object v1, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->J:Landroid/media/AudioRecord;

    return-void
.end method

.method public final y()V
    .locals 10

    iget v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    iget-object v1, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->D:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    const-string v5, "binding"

    if-ge v0, v2, :cond_4

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_3

    iget v2, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    add-int/2addr v2, v4

    const-string v6, "TRAIN STEP "

    const-string v7, " OF 3"

    invoke-static {v2, v6, v7}, LC1/a;->k(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-object v0, v0, LL1/c;->s:Landroid/view/View;

    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_2

    iget v2, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    iget-object v0, v0, LL1/c;->d:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_1

    iget-object v0, v0, LL1/c;->j:Landroid/view/View;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    const-string v1, "TAP & SPEAK PHRASE"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_0

    iget v1, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    add-int/2addr v1, v4

    const-string v2, "Tap to start recording sample "

    invoke-static {v1, v2}, LC1/a;->j(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, LL1/c;->e:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0

    :cond_0
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_1
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_2
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_4
    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_13

    iget-object v0, v0, LL1/c;->s:Landroid/view/View;

    check-cast v0, Landroid/widget/TextView;

    const-string v1, "ENROLLMENT COMPLETE"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_12

    iget-object v0, v0, LL1/c;->d:Landroid/widget/TextView;

    const-string v1, "All 3 samples registered!"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_11

    iget-object v0, v0, LL1/c;->j:Landroid/view/View;

    check-cast v0, Lcom/google/android/material/button/MaterialButton;

    const-string v1, "RE-RECORD SAMPLES"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v0, :cond_10

    iget-object v0, v0, LL1/c;->e:Landroid/widget/TextView;

    const-string v1, "Owner voice profile is active and secured."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_0
    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const v2, 0x7f04046e

    invoke-virtual {v1, v2, v0, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v0, v0, Landroid/util/TypedValue;->data:I

    if-eqz v0, :cond_5

    goto :goto_1

    :cond_5
    const v0, 0x7f060315

    invoke-static {p0, v0}, LE/b;->a(Landroid/content/Context;I)I

    move-result v0

    :goto_1
    new-instance v1, Landroid/util/TypedValue;

    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v2

    const v6, 0x7f040483

    invoke-virtual {v2, v6, v1, v4}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v1, v1, Landroid/util/TypedValue;->data:I

    if-eqz v1, :cond_6

    goto :goto_2

    :cond_6
    const v1, 0x7f06032e

    invoke-static {p0, v1}, LE/b;->a(Landroid/content/Context;I)I

    move-result v1

    :goto_2
    const v2, 0x7f060326

    invoke-static {p0, v2}, LE/b;->a(Landroid/content/Context;I)I

    move-result v2

    iget-object v6, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v6, :cond_f

    iget-object v7, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->E:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-lt v8, v4, :cond_7

    move v8, v2

    goto :goto_3

    :cond_7
    iget v8, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    if-nez v8, :cond_8

    move v8, v0

    goto :goto_3

    :cond_8
    move v8, v1

    :goto_3
    iget-object v6, v6, LL1/c;->g:Landroid/widget/TextView;

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v6, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v6, :cond_e

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v9, 0x2

    if-lt v8, v9, :cond_9

    move v4, v2

    goto :goto_4

    :cond_9
    iget v8, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    if-ne v8, v4, :cond_a

    move v4, v0

    goto :goto_4

    :cond_a
    move v4, v1

    :goto_4
    iget-object v6, v6, LL1/c;->q:Landroid/view/View;

    check-cast v6, Landroid/widget/TextView;

    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v4, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->B:LL1/c;

    if-eqz v4, :cond_d

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v5, 0x3

    if-lt v3, v5, :cond_b

    move v0, v2

    goto :goto_5

    :cond_b
    iget v2, p0, Lcom/jarvis/assistant/ui/voice/VoiceEnrollmentActivity;->F:I

    if-ne v2, v9, :cond_c

    goto :goto_5

    :cond_c
    move v0, v1

    :goto_5
    iget-object v1, v4, LL1/c;->r:Landroid/view/View;

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    return-void

    :cond_d
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_e
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_f
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_10
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_11
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_12
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3

    :cond_13
    invoke-static {v5}, Lkotlin/jvm/internal/i;->h(Ljava/lang/String;)V

    throw v3
.end method
