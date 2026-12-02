.class public final LQ1/X;
.super Ld0/t;
.source "SourceFile"


# instance fields
.field public V:LE2/c;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ld0/t;-><init>()V

    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 1

    if-nez p1, :cond_0

    iget-object v0, p0, LQ1/X;->V:LE2/c;

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    iget-object v0, v0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, LQ1/X;->V:LE2/c;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LE2/c;->c:Ljava/lang/Object;

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v0, "getRoot(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    iget-object p1, p0, LQ1/X;->V:LE2/c;

    if-eqz p1, :cond_1

    const/16 v0, 0x8

    iget-object p1, p1, LE2/c;->c:Ljava/lang/Object;

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final C()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    iget-object v0, p0, LQ1/X;->V:LE2/c;

    if-eqz v0, :cond_0

    iget-object v0, v0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v1, "getRoot(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, LS2/a;->c(Landroid/view/View;)V

    :cond_0
    return-void
.end method

.method public final G(Landroid/view/View;)V
    .locals 1

    const-string v0, "view"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LQ1/X;->V:LE2/c;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LE2/c;->c:Ljava/lang/Object;

    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v0, "getRoot(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    return-void
.end method

.method public final Q(I)I
    .locals 1

    int-to-float p1, p1

    invoke-virtual {p0}, Ld0/t;->l()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    float-to-int p1, p1

    return p1
.end method

.method public final R(I)I
    .locals 3

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget p1, v0, Landroid/util/TypedValue;->data:I

    return p1
.end method

.method public final w(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "inflater"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v2, 0x7f0c003a

    const/4 v3, 0x0

    move-object/from16 v4, p2

    invoke-virtual {v1, v2, v4, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v1

    const v2, 0x7f090161

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/LinearLayout;

    if-eqz v4, :cond_2

    const v2, 0x7f0902e0

    invoke-static {v1, v2}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/LinearLayout;

    if-eqz v4, :cond_2

    new-instance v2, LE2/c;

    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    const/4 v5, 0x3

    invoke-direct {v2, v1, v5, v4}, LE2/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    iput-object v2, v0, LQ1/X;->V:LE2/c;

    new-instance v6, LQ1/W;

    const-string v1, "Agent tasks"

    const-string v2, "Verified actions and recovery"

    const-string v4, "JARVIS observes the current screen, checks action results, tracks progress, and stops safely when the UI is unclear."

    const-string v5, "FEATURE"

    invoke-direct {v6, v1, v2, v4, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v7, LQ1/W;

    const-string v1, "Floating avatar"

    const-string v2, "Always-on or working-only display"

    const-string v4, "Choose an avatar, double-tap for compact task progress, drag it anywhere on screen, and choose a dock edge in Settings."

    invoke-direct {v7, v1, v2, v4, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v8, LQ1/W;

    const-string v1, "Task progress"

    const-string v2, "Four-step compact status"

    const-string v4, "The task HUD shows the goal, recent steps, a running indicator, completed checks, and a subdued dark progress line."

    invoke-direct {v8, v1, v2, v4, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v9, LQ1/W;

    const-string v1, "Silent execution"

    const-string v2, "Quiet task automation"

    const-string v4, "When enabled, task narration is muted while ordinary conversation stays audible."

    invoke-direct {v9, v1, v2, v4, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v10, LQ1/W;

    const-string v1, "WhatsApp"

    const-string v2, "Saved contact lookup"

    const-string v4, "Contact aliases are supported. Grant Contacts permission first; JARVIS will report a missing permission separately from a name mismatch."

    invoke-direct {v10, v1, v2, v4, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v11, LQ1/W;

    const-string v1, "Phone calls"

    const-string v2, "Permission-aware calling"

    const-string v4, "Normal calls require Contacts and Phone permissions. WhatsApp calls use WhatsApp and do not place a cellular call."

    invoke-direct {v11, v1, v2, v4, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v12, LQ1/W;

    const-string v1, "Google Flow / AI Studio"

    const-string v2, "Browser input diagnostics"

    const-string v4, "The captured Flow run could not verify the prompt input in Chrome. Some editor fields are not exposed to Accessibility; screen sharing must be active and have a fresh frame for visual targeting. The captured logs did not show a Google AI Studio page, so that failure still needs a fresh log capture."

    const-string v15, "DIAGNOSTIC"

    invoke-direct {v12, v1, v2, v4, v15}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v13, LQ1/W;

    const-string v1, "Instagram"

    const-string v2, "Bulk action safety"

    const-string v4, "Bulk tasks track list progress and require end-of-list evidence. The captured run repeatedly reached the action limit and did not establish completion; avoid treating an unverified result as done."

    invoke-direct {v13, v1, v2, v4, v15}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v14, LQ1/W;

    const-string v1, "Spotify"

    const-string v2, "Song search and playback checks"

    const-string v4, "Searches can inspect results and verify playback before reporting success; physical-device behavior still depends on the Spotify screen and account."

    invoke-direct {v14, v1, v2, v4, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, LQ1/W;

    const-string v2, "Permissions"

    const-string v4, "Per-feature access status"

    const-string v3, "The System Authorizations page lists microphone, location, notifications, overlay, Accessibility, contacts, phone, camera, Bluetooth, battery, and brightness access."

    invoke-direct {v1, v2, v4, v3, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v2, LQ1/W;

    const-string v3, "AI persona"

    const-string v4, "Operator profile preview"

    move-object/from16 p1, v15

    const-string v15, "Preview your selected assistant voice and the name it will use before activating the persona."

    invoke-direct {v2, v3, v4, v15, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, LQ1/W;

    const-string v4, "Appearance"

    const-string v15, "Sunset theme by default"

    const-string v0, "Fresh installs start with the sunset theme; you can still select other themes in Settings."

    invoke-direct {v3, v4, v15, v0, v5}, LQ1/W;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v0, p1

    move-object v15, v1

    move-object/from16 v16, v2

    move-object/from16 v17, v3

    filled-new-array/range {v6 .. v17}, [LQ1/W;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    move-object/from16 v3, p0

    iget-object v2, v3, LQ1/X;->V:LE2/c;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v2, v2, LE2/c;->d:Ljava/lang/Object;

    check-cast v2, Landroid/widget/LinearLayout;

    invoke-virtual {v2}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LQ1/W;

    new-instance v5, Landroid/widget/LinearLayout;

    invoke-virtual/range {p0 .. p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v5, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setOrientation(I)V

    invoke-virtual/range {p0 .. p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v7

    const v8, 0x7f080085

    invoke-static {v7, v8}, LE/a;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v7, 0x12

    invoke-virtual {v3, v7}, LQ1/X;->Q(I)I

    move-result v8

    invoke-virtual {v3, v7}, LQ1/X;->Q(I)I

    move-result v9

    invoke-virtual {v3, v7}, LQ1/X;->Q(I)I

    move-result v10

    invoke-virtual {v3, v7}, LQ1/X;->Q(I)I

    move-result v7

    invoke-virtual {v5, v8, v9, v10, v7}, Landroid/view/View;->setPadding(IIII)V

    new-instance v7, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v8, -0x1

    const/4 v9, -0x2

    invoke-direct {v7, v8, v9}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v8, 0xe

    invoke-virtual {v3, v8}, LQ1/X;->Q(I)I

    move-result v8

    iput v8, v7, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    invoke-virtual {v5, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v7, Landroid/widget/TextView;

    invoke-virtual/range {p0 .. p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v8

    invoke-direct {v7, v8}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iget-object v8, v4, LQ1/W;->a:Ljava/lang/String;

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v8, v9}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "toUpperCase(...)"

    invoke-static {v9, v8}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v9, v4, LQ1/W;->d:Ljava/lang/String;

    invoke-static {v9, v0}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_0

    const-string v9, "  \u00b7  DIAGNOSTIC"

    goto :goto_1

    :cond_0
    const-string v9, ""

    :goto_1
    invoke-virtual {v8, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v8, 0x41400000    # 12.0f

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setTextSize(F)V

    invoke-virtual {v7}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v8

    invoke-virtual {v7, v8, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    const v8, 0x7f04046e

    invoke-virtual {v3, v8}, LQ1/X;->R(I)I

    move-result v8

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v5, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v7, Landroid/widget/TextView;

    invoke-virtual/range {p0 .. p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v8

    invoke-direct {v7, v8}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iget-object v8, v4, LQ1/W;->b:Ljava/lang/String;

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v8, 0x41700000    # 15.0f

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setTextSize(F)V

    invoke-virtual {v7}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    move-result-object v8

    invoke-virtual {v7, v8, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    const v6, 0x7f040484

    invoke-virtual {v3, v6}, LQ1/X;->R(I)I

    move-result v6

    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setTextColor(I)V

    const/16 v6, 0x8

    invoke-virtual {v3, v6}, LQ1/X;->Q(I)I

    move-result v6

    const/4 v8, 0x5

    invoke-virtual {v3, v8}, LQ1/X;->Q(I)I

    move-result v8

    const/4 v9, 0x0

    invoke-virtual {v7, v9, v6, v9, v8}, Landroid/widget/TextView;->setPadding(IIII)V

    invoke-virtual {v5, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v6, Landroid/widget/TextView;

    invoke-virtual/range {p0 .. p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v7

    invoke-direct {v6, v7}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iget-object v4, v4, LQ1/W;->c:Ljava/lang/String;

    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v4, 0x41500000    # 13.0f

    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setTextSize(F)V

    const v4, 0x7f040483

    invoke-virtual {v3, v4}, LQ1/X;->R(I)I

    move-result v4

    invoke-virtual {v6, v4}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 v4, 0x2

    invoke-virtual {v3, v4}, LQ1/X;->Q(I)I

    move-result v4

    int-to-float v4, v4

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-virtual {v6, v4, v7}, Landroid/widget/TextView;->setLineSpacing(FF)V

    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {v2, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto/16 :goto_0

    :cond_1
    iget-object v0, v3, LQ1/X;->V:LE2/c;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LE2/c;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v1, "getRoot(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :cond_2
    move-object v3, v0

    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/NullPointerException;

    const-string v2, "Missing required view with ID: "

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final x()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    const/4 v0, 0x0

    iput-object v0, p0, LQ1/X;->V:LE2/c;

    return-void
.end method
