.class public final LO1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public final b:Landroid/view/WindowManager;

.field public final c:LC2/m;

.field public final d:Landroid/widget/FrameLayout;

.field public final e:Landroid/widget/LinearLayout;

.field public final f:Landroid/widget/TextView;

.field public final g:Landroid/widget/TextView;

.field public final h:Landroid/widget/LinearLayout;

.field public final i:Landroid/widget/ProgressBar;

.field public final j:Landroid/webkit/WebView;

.field public final k:Landroid/view/WindowManager$LayoutParams;

.field public l:Z

.field public m:Z

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/String;

.field public p:F

.field public q:F

.field public r:I

.field public s:I

.field public t:Ljava/lang/String;

.field public u:Z

.field public v:J

.field public final w:I


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;)V
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LO1/c;->a:Lcom/jarvis/assistant/background/JarvisConversationService;

    const-string v2, "window"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Landroid/view/WindowManager;

    iput-object v2, v0, LO1/c;->b:Landroid/view/WindowManager;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Lx0/d;

    invoke-direct {v3, v1}, Lx0/d;-><init>(Landroid/content/ContextWrapper;)V

    new-instance v4, LO/b;

    const-string v5, "/assets/"

    invoke-direct {v4, v5, v3}, LO/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LO/b;

    iget-object v5, v4, LO/b;->a:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v4, v4, LO/b;->b:Ljava/lang/Object;

    check-cast v4, Lx0/d;

    new-instance v6, Lx0/e;

    invoke-direct {v6, v5, v4}, Lx0/e;-><init>(Ljava/lang/String;Lx0/d;)V

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance v2, LC2/m;

    invoke-direct {v2, v3}, LC2/m;-><init>(Ljava/util/ArrayList;)V

    iput-object v2, v0, LO1/c;->c:LC2/m;

    new-instance v2, Landroid/widget/FrameLayout;

    invoke-direct {v2, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundColor(I)V

    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    iput-object v2, v0, LO1/c;->d:Landroid/widget/FrameLayout;

    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v6, 0xa

    invoke-virtual {v0, v6}, LO1/c;->c(I)I

    move-result v7

    const/4 v8, 0x7

    invoke-virtual {v0, v8}, LO1/c;->c(I)I

    move-result v9

    invoke-virtual {v0, v6}, LO1/c;->c(I)I

    move-result v6

    invoke-virtual {v0, v8}, LO1/c;->c(I)I

    move-result v8

    invoke-virtual {v4, v7, v9, v6, v8}, Landroid/view/View;->setPadding(IIII)V

    new-instance v6, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v6}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v7, 0x92

    const/16 v8, 0x8

    const/16 v9, 0x9

    const/16 v10, 0xc

    invoke-static {v7, v8, v9, v10}, Landroid/graphics/Color;->argb(IIII)I

    move-result v7

    invoke-virtual {v6, v7}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/16 v7, 0xd

    invoke-virtual {v0, v7}, LO1/c;->c(I)I

    move-result v7

    int-to-float v7, v7

    invoke-virtual {v6, v7}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    invoke-virtual {v0, v5}, LO1/c;->c(I)I

    move-result v7

    const/16 v11, 0x41

    const/16 v12, 0xe1

    const/16 v13, 0xe6

    const/16 v14, 0xee

    invoke-static {v11, v12, v13, v14}, Landroid/graphics/Color;->argb(IIII)I

    move-result v11

    invoke-virtual {v6, v7, v11}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    invoke-virtual {v4, v6}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0, v10}, LO1/c;->c(I)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v4, v6}, Landroid/view/View;->setElevation(F)V

    iput-object v4, v0, LO1/c;->e:Landroid/widget/LinearLayout;

    new-instance v6, Landroid/widget/TextView;

    invoke-direct {v6, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v7, "JARVIS  \u22ee\u22ee"

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/16 v7, 0xe4

    const/16 v11, 0xd7

    const/16 v12, 0xdc

    invoke-static {v11, v12, v7}, Landroid/graphics/Color;->rgb(III)I

    move-result v7

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 v7, 0x41200000    # 10.0f

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextSize(F)V

    sget-object v7, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const/4 v7, 0x5

    invoke-virtual {v0, v7}, LO1/c;->c(I)I

    move-result v7

    invoke-virtual {v6, v3, v3, v3, v7}, Landroid/widget/TextView;->setPadding(IIII)V

    const-string v7, "Drag JARVIS task overlay anywhere on screen"

    invoke-virtual {v6, v7}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    const/high16 v7, 0x41300000    # 11.0f

    invoke-virtual {v0, v7, v5}, LO1/c;->e(FZ)Landroid/widget/TextView;

    move-result-object v11

    invoke-virtual {v11, v5}, Landroid/widget/TextView;->setMaxLines(I)V

    iput-object v11, v0, LO1/c;->f:Landroid/widget/TextView;

    invoke-virtual {v0, v7, v5}, LO1/c;->e(FZ)Landroid/widget/TextView;

    move-result-object v7

    const/16 v12, 0xce

    const/16 v14, 0xbe

    const/16 v15, 0xc4

    invoke-static {v14, v15, v12}, Landroid/graphics/Color;->rgb(III)I

    move-result v12

    invoke-virtual {v7, v12}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 v12, 0x41100000    # 9.0f

    invoke-virtual {v7, v12}, Landroid/widget/TextView;->setTextSize(F)V

    const/4 v12, 0x2

    invoke-virtual {v0, v12}, LO1/c;->c(I)I

    move-result v12

    invoke-virtual {v7, v3, v12, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    iput-object v7, v0, LO1/c;->g:Landroid/widget/TextView;

    new-instance v12, Landroid/widget/LinearLayout;

    invoke-direct {v12, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v12, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    iput-object v12, v0, LO1/c;->h:Landroid/widget/LinearLayout;

    new-instance v14, Landroid/widget/ProgressBar;

    const/4 v15, 0x0

    const v5, 0x1010078

    invoke-direct {v14, v1, v15, v5}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/16 v5, 0x64

    invoke-virtual {v14, v5}, Landroid/widget/ProgressBar;->setMax(I)V

    invoke-static {v8, v9, v10}, Landroid/graphics/Color;->rgb(III)I

    move-result v5

    invoke-static {v5}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    invoke-virtual {v14, v5}, Landroid/widget/ProgressBar;->setProgressTintList(Landroid/content/res/ColorStateList;)V

    const/16 v5, 0xf0

    const/16 v9, 0x37

    const/16 v10, 0xea

    invoke-static {v9, v13, v10, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v5

    invoke-static {v5}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v5

    invoke-virtual {v14, v5}, Landroid/widget/ProgressBar;->setProgressBackgroundTintList(Landroid/content/res/ColorStateList;)V

    iput-object v14, v0, LO1/c;->i:Landroid/widget/ProgressBar;

    new-instance v5, Landroid/webkit/WebView;

    invoke-direct {v5, v1}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    invoke-virtual {v5, v3}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    invoke-virtual {v5}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v9

    const/4 v10, 0x1

    invoke-virtual {v9, v10}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    invoke-virtual {v9, v10}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    const/4 v10, -0x1

    invoke-virtual {v9, v10}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    invoke-virtual {v9, v3}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    new-instance v9, LO1/b;

    const/4 v13, 0x0

    invoke-direct {v9, v13, v0}, LO1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v5, v9}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    iput-object v5, v0, LO1/c;->j:Landroid/webkit/WebView;

    sput-object v5, Lcom/jarvis/assistant/BuddyBridge;->wv:Landroid/webkit/WebView;

    new-instance v9, Landroid/view/WindowManager$LayoutParams;

    const/16 v13, 0xec

    invoke-virtual {v0, v13}, LO1/c;->c(I)I

    move-result v13

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v15

    invoke-virtual {v15}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v15

    iget v15, v15, Landroid/util/DisplayMetrics;->widthPixels:I

    const/16 v10, 0x10

    invoke-virtual {v0, v10}, LO1/c;->c(I)I

    move-result v10

    sub-int/2addr v15, v10

    invoke-static {v13, v15}, Ljava/lang/Math;->min(II)I

    move-result v17

    const/16 v18, -0x2

    const/16 v19, 0x7f6

    const/16 v20, 0x108

    const/16 v21, -0x3

    move-object/from16 v16, v9

    invoke-direct/range {v16 .. v21}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    const/16 v10, 0x15

    iput v10, v9, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-virtual {v0, v8}, LO1/c;->c(I)I

    move-result v10

    iput v10, v9, Landroid/view/WindowManager$LayoutParams;->x:I

    const/16 v10, 0x5a

    invoke-virtual {v0, v10}, LO1/c;->c(I)I

    move-result v10

    iput v10, v9, Landroid/view/WindowManager$LayoutParams;->y:I

    iput-object v9, v0, LO1/c;->k:Landroid/view/WindowManager$LayoutParams;

    const/4 v9, 0x1

    iput-boolean v9, v0, LO1/c;->m:Z

    const-string v9, ""

    iput-object v9, v0, LO1/c;->n:Ljava/lang/String;

    iput-object v9, v0, LO1/c;->t:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v1

    iput v1, v0, LO1/c;->w:I

    invoke-virtual {v4, v8}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {v4, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/4 v6, -0x1

    invoke-direct {v1, v6, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v4, v11, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v6, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v4, v12, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v8, 0x3

    invoke-virtual {v0, v8}, LO1/c;->c(I)I

    move-result v8

    invoke-direct {v1, v6, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 v8, 0x4

    invoke-virtual {v0, v8}, LO1/c;->c(I)I

    move-result v8

    iput v8, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    const/4 v8, 0x1

    invoke-virtual {v0, v8}, LO1/c;->c(I)I

    move-result v9

    iput v9, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    invoke-virtual {v4, v14, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v6, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v4, v7, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v1, v6, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v3, 0x96

    invoke-virtual {v0, v3}, LO1/c;->c(I)I

    move-result v6

    invoke-virtual {v0, v3}, LO1/c;->c(I)I

    move-result v3

    const/16 v7, 0x11

    invoke-direct {v1, v6, v3, v7}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v2, v5, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v1, 0x1

    invoke-virtual {v4, v1}, Landroid/view/View;->setClickable(Z)V

    new-instance v1, LO1/a;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LO1/a;-><init>(LO1/c;I)V

    invoke-virtual {v4, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    new-instance v1, LO1/a;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LO1/a;-><init>(LO1/c;I)V

    invoke-virtual {v5, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    iget-object v0, p0, LO1/c;->e:Landroid/widget/LinearLayout;

    iget-boolean v1, p0, LO1/c;->m:Z

    const/4 v2, 0x0

    const/16 v3, 0x8

    if-eqz v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LO1/c;->j:Landroid/webkit/WebView;

    iget-boolean v1, p0, LO1/c;->m:Z

    if-eqz v1, :cond_1

    move v3, v2

    :cond_1
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, LO1/c;->k:Landroid/view/WindowManager$LayoutParams;

    iget-boolean v1, p0, LO1/c;->m:Z

    const/16 v3, 0x96

    if-eqz v1, :cond_2

    invoke-virtual {p0, v3}, LO1/c;->c(I)I

    move-result v1

    goto :goto_1

    :cond_2
    const/16 v1, 0xec

    invoke-virtual {p0, v1}, LO1/c;->c(I)I

    move-result v1

    iget-object v4, p0, LO1/c;->a:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v4

    iget v4, v4, Landroid/util/DisplayMetrics;->widthPixels:I

    const/16 v5, 0x10

    invoke-virtual {p0, v5}, LO1/c;->c(I)I

    move-result v5

    sub-int/2addr v4, v5

    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    move-result v1

    :goto_1
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    iget-boolean v1, p0, LO1/c;->m:Z

    if-eqz v1, :cond_3

    invoke-virtual {p0, v3}, LO1/c;->c(I)I

    move-result v1

    goto :goto_2

    :cond_3
    const/4 v1, -0x2

    :goto_2
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    sget-object v1, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v1

    invoke-virtual {v1}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v1

    const-string v3, "key_task_overlay_free_position"

    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {p0}, LO1/c;->b()V

    :cond_4
    :try_start_0
    iget-object v1, p0, LO1/c;->b:Landroid/view/WindowManager;

    iget-object v2, p0, LO1/c;->d:Landroid/widget/FrameLayout;

    invoke-interface {v1, v2, v0}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public final b()V
    .locals 7

    iget-object v0, p0, LO1/c;->a:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget-object v1, p0, LO1/c;->d:Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/4 v4, 0x0

    if-lez v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v3, v4

    :goto_0
    iget-object v2, p0, LO1/c;->k:Landroid/view/WindowManager$LayoutParams;

    const/16 v5, 0x96

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_2

    :cond_1
    iget v3, v2, Landroid/view/WindowManager$LayoutParams;->width:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    if-lez v3, :cond_2

    goto :goto_1

    :cond_2
    move-object v6, v4

    :goto_1
    if-eqz v6, :cond_3

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_2

    :cond_3
    invoke-virtual {p0, v5}, LO1/c;->c(I)I

    move-result v3

    :goto_2
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    if-lez v1, :cond_4

    goto :goto_3

    :cond_4
    move-object v6, v4

    :goto_3
    if-eqz v6, :cond_5

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_4

    :cond_5
    iget v1, v2, Landroid/view/WindowManager$LayoutParams;->height:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    if-lez v1, :cond_6

    move-object v4, v6

    :cond_6
    if-eqz v4, :cond_7

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_4

    :cond_7
    invoke-virtual {p0, v5}, LO1/c;->c(I)I

    move-result v1

    :goto_4
    const/16 v4, 0x33

    iput v4, v2, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iget v4, v2, Landroid/view/WindowManager$LayoutParams;->x:I

    iget v5, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    sub-int/2addr v5, v3

    const/4 v3, 0x0

    if-gez v5, :cond_8

    move v5, v3

    :cond_8
    invoke-static {v4, v3, v5}, La/a;->m(III)I

    move-result v3

    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->x:I

    iget v3, v2, Landroid/view/WindowManager$LayoutParams;->y:I

    const/16 v4, 0x18

    invoke-virtual {p0, v4}, LO1/c;->c(I)I

    move-result v5

    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    sub-int/2addr v0, v1

    invoke-virtual {p0, v4}, LO1/c;->c(I)I

    move-result v1

    if-ge v0, v1, :cond_9

    move v0, v1

    :cond_9
    invoke-static {v3, v5, v0}, La/a;->m(III)I

    move-result v0

    iput v0, v2, Landroid/view/WindowManager$LayoutParams;->y:I

    return-void
.end method

.method public final c(I)I
    .locals 1

    int-to-float p1, p1

    iget-object v0, p0, LO1/c;->a:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    float-to-int p1, p1

    return p1
.end method

.method public final d(Landroid/view/MotionEvent;)Z
    .locals 9

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    iget-object v1, p0, LO1/c;->d:Landroid/widget/FrameLayout;

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v0, :cond_9

    iget-object v5, p0, LO1/c;->k:Landroid/view/WindowManager$LayoutParams;

    if-eq v0, v3, :cond_4

    if-eq v0, v2, :cond_1

    const/4 p1, 0x3

    if-eq v0, p1, :cond_0

    return v4

    :cond_0
    iput-boolean v4, p0, LO1/c;->u:Z

    return v4

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    iget v2, p0, LO1/c;->p:F

    sub-float/2addr v0, v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    iget v2, p0, LO1/c;->q:F

    sub-float/2addr p1, v2

    iget-boolean v2, p0, LO1/c;->u:Z

    if-nez v2, :cond_3

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v2

    iget v6, p0, LO1/c;->w:I

    int-to-float v6, v6

    cmpl-float v2, v2, v6

    if-gtz v2, :cond_3

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpl-float v2, v2, v6

    if-lez v2, :cond_2

    goto :goto_0

    :cond_2
    return v4

    :cond_3
    :goto_0
    iput-boolean v3, p0, LO1/c;->u:Z

    const/16 v2, 0x33

    iput v2, v5, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iget v2, p0, LO1/c;->r:I

    float-to-int v0, v0

    add-int/2addr v2, v0

    iput v2, v5, Landroid/view/WindowManager$LayoutParams;->x:I

    iget v0, p0, LO1/c;->s:I

    float-to-int p1, p1

    add-int/2addr v0, p1

    iput v0, v5, Landroid/view/WindowManager$LayoutParams;->y:I

    invoke-virtual {p0}, LO1/c;->b()V

    :try_start_0
    iget-object p1, p0, LO1/c;->b:Landroid/view/WindowManager;

    invoke-interface {p1, v1, v5}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return v3

    :cond_4
    iget-boolean p1, p0, LO1/c;->u:Z

    if-eqz p1, :cond_7

    iput-boolean v4, p0, LO1/c;->u:Z

    invoke-virtual {p0}, LO1/c;->b()V

    sget-object p1, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object p1

    invoke-virtual {p1}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object p1

    iget-object p1, p1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "key_task_overlay_free_position"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget v0, v5, Landroid/view/WindowManager$LayoutParams;->x:I

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    if-gez v0, :cond_5

    move v0, v4

    :cond_5
    const-string v2, "key_task_overlay_x"

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget v0, v5, Landroid/view/WindowManager$LayoutParams;->y:I

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    if-gez v0, :cond_6

    goto :goto_1

    :cond_6
    move v4, v0

    :goto_1
    const-string v0, "key_task_overlay_y"

    invoke-interface {p1, v0, v4}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return v3

    :cond_7
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iget-wide v5, p0, LO1/c;->v:J

    sub-long v5, v0, v5

    const-wide/16 v7, 0x168

    cmp-long p1, v5, v7

    if-gtz p1, :cond_8

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LO1/c;->v:J

    iget-boolean p1, p0, LO1/c;->m:Z

    xor-int/2addr p1, v3

    iput-boolean p1, p0, LO1/c;->m:Z

    invoke-virtual {p0}, LO1/c;->a()V

    return v3

    :cond_8
    iput-wide v0, p0, LO1/c;->v:J

    return v4

    :cond_9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    iput v0, p0, LO1/c;->p:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    iput p1, p0, LO1/c;->q:F

    new-array p1, v2, [I

    invoke-virtual {v1, p1}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v0, p1, v4

    iput v0, p0, LO1/c;->r:I

    aget p1, p1, v3

    iput p1, p0, LO1/c;->s:I

    iput-boolean v4, p0, LO1/c;->u:Z

    return v3
.end method

.method public final e(FZ)Landroid/widget/TextView;
    .locals 4

    new-instance v0, Landroid/widget/TextView;

    iget-object v1, p0, LO1/c;->a:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/16 v1, 0xf0

    const/16 v2, 0xe2

    const/16 v3, 0xe8

    invoke-static {v2, v3, v1}, Landroid/graphics/Color;->rgb(III)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    if-eqz p2, :cond_0

    sget-object p1, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_0
    return-object v0
.end method

.method public final f()V
    .locals 2

    iget-boolean v0, p0, LO1/c;->l:Z

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v0, p0, LO1/c;->b:Landroid/view/WindowManager;

    iget-object v1, p0, LO1/c;->d:Landroid/widget/FrameLayout;

    invoke-interface {v0, v1}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LO1/c;->l:Z

    :cond_0
    return-void
.end method

.method public final g(LB1/o;Z)Z
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x1

    const-string v3, "key_task_overlay_y"

    const-string v4, "key_task_overlay_x"

    iget-object v5, v0, LO1/c;->a:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v5}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v6

    const/4 v7, 0x0

    if-nez v6, :cond_0

    invoke-virtual/range {p0 .. p0}, LO1/c;->f()V

    return v7

    :cond_0
    sget-object v6, Lcom/jarvis/assistant/JarvisApp;->n:Lw2/v;

    invoke-static {}, Lt0/x;->a()Lcom/jarvis/assistant/JarvisApp;

    move-result-object v6

    invoke-virtual {v6}, Lcom/jarvis/assistant/JarvisApp;->d()LJ1/b;

    move-result-object v6

    iget-object v8, v6, LJ1/b;->a:Landroid/content/SharedPreferences;

    const/4 v9, 0x0

    if-nez v1, :cond_1

    if-nez p2, :cond_1

    invoke-virtual {v6}, LJ1/b;->m()Ljava/lang/String;

    move-result-object v10

    const-string v11, "always"

    invoke-virtual {v10, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1

    invoke-virtual/range {p0 .. p0}, LO1/c;->f()V

    iput-object v9, v0, LO1/c;->o:Ljava/lang/String;

    return v2

    :cond_1
    invoke-virtual {v6}, LJ1/b;->r()Z

    move-result v10

    if-nez v10, :cond_2

    invoke-virtual/range {p0 .. p0}, LO1/c;->f()V

    return v2

    :cond_2
    invoke-virtual {v6}, LJ1/b;->k()Ljava/lang/String;

    move-result-object v10

    iget-object v11, v0, LO1/c;->n:Ljava/lang/String;

    invoke-virtual {v10, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_3

    iput-object v10, v0, LO1/c;->n:Ljava/lang/String;

    iget-object v11, v0, LO1/c;->j:Landroid/webkit/WebView;

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "https://appassets.androidplatform.net/assets/overlay-toys/"

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v10, ".html"

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v11, v10}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    :cond_3
    if-eqz v1, :cond_4

    iget-object v10, v1, LB1/o;->a:Ljava/lang/String;

    goto :goto_0

    :cond_4
    move-object v10, v9

    :goto_0
    iget-object v11, v0, LO1/c;->o:Ljava/lang/String;

    invoke-static {v11, v10}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_5

    iput-object v10, v0, LO1/c;->o:Ljava/lang/String;

    iput-boolean v2, v0, LO1/c;->m:Z

    :cond_5
    iget-boolean v10, v0, LO1/c;->l:Z

    iget-object v11, v0, LO1/c;->d:Landroid/widget/FrameLayout;

    iget-object v12, v0, LO1/c;->k:Landroid/view/WindowManager$LayoutParams;

    const/4 v13, -0x1

    iget-object v14, v0, LO1/c;->b:Landroid/view/WindowManager;

    if-nez v10, :cond_7

    :try_start_0
    const-string v10, "key_task_overlay_free_position"

    invoke-interface {v8, v10, v7}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v10

    if-eqz v10, :cond_6

    invoke-interface {v8, v4, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v10

    if-ltz v10, :cond_6

    invoke-interface {v8, v3, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v10

    if-ltz v10, :cond_6

    const/16 v10, 0x33

    iput v10, v12, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-interface {v8, v4, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    iput v4, v12, Landroid/view/WindowManager$LayoutParams;->x:I

    invoke-interface {v8, v3, v13}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    iput v3, v12, Landroid/view/WindowManager$LayoutParams;->y:I

    invoke-virtual/range {p0 .. p0}, LO1/c;->b()V

    invoke-virtual {v6}, LJ1/b;->l()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v0, LO1/c;->t:Ljava/lang/String;

    :cond_6
    invoke-interface {v14, v11, v12}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iput-boolean v2, v0, LO1/c;->l:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    iput-boolean v7, v0, LO1/c;->l:Z

    return v7

    :cond_7
    :goto_1
    iget-object v3, v0, LO1/c;->t:Ljava/lang/String;

    invoke-virtual {v6}, LJ1/b;->l()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/16 v4, 0x8

    if-nez v3, :cond_e

    invoke-virtual {v6}, LJ1/b;->l()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v0, LO1/c;->t:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v6

    const v8, -0x527265d5

    const/16 v10, 0x5a

    if-eq v6, v8, :cond_c

    const v8, 0x1c155

    if-eq v6, v8, :cond_a

    const v8, 0x32a007

    if-eq v6, v8, :cond_8

    goto :goto_2

    :cond_8
    const-string v6, "left"

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_2

    :cond_9
    const/16 v3, 0x13

    iput v3, v12, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-virtual {v0, v4}, LO1/c;->c(I)I

    move-result v3

    iput v3, v12, Landroid/view/WindowManager$LayoutParams;->x:I

    iput v7, v12, Landroid/view/WindowManager$LayoutParams;->y:I

    goto :goto_3

    :cond_a
    const-string v6, "top"

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    goto :goto_2

    :cond_b
    const/16 v3, 0x31

    iput v3, v12, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iput v7, v12, Landroid/view/WindowManager$LayoutParams;->x:I

    invoke-virtual {v0, v10}, LO1/c;->c(I)I

    move-result v3

    iput v3, v12, Landroid/view/WindowManager$LayoutParams;->y:I

    goto :goto_3

    :cond_c
    const-string v6, "bottom"

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_d

    :goto_2
    const/16 v3, 0x15

    iput v3, v12, Landroid/view/WindowManager$LayoutParams;->gravity:I

    invoke-virtual {v0, v4}, LO1/c;->c(I)I

    move-result v3

    iput v3, v12, Landroid/view/WindowManager$LayoutParams;->x:I

    iput v7, v12, Landroid/view/WindowManager$LayoutParams;->y:I

    goto :goto_3

    :cond_d
    const/16 v3, 0x51

    iput v3, v12, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iput v7, v12, Landroid/view/WindowManager$LayoutParams;->x:I

    invoke-virtual {v0, v10}, LO1/c;->c(I)I

    move-result v3

    iput v3, v12, Landroid/view/WindowManager$LayoutParams;->y:I

    :goto_3
    :try_start_1
    iget-boolean v3, v0, LO1/c;->l:Z

    if-eqz v3, :cond_e

    invoke-interface {v14, v11, v12}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_e
    iget-object v3, v0, LO1/c;->g:Landroid/widget/TextView;

    iget-object v6, v0, LO1/c;->i:Landroid/widget/ProgressBar;

    iget-object v8, v0, LO1/c;->h:Landroid/widget/LinearLayout;

    iget-object v10, v0, LO1/c;->f:Landroid/widget/TextView;

    const/high16 v15, 0x41100000    # 9.0f

    if-nez v1, :cond_f

    const-string v1, "JARVIS"

    invoke-virtual {v10, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v8}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-virtual {v0, v15, v7}, LO1/c;->e(FZ)Landroid/widget/TextView;

    move-result-object v1

    const-string v5, "Ready \u00b7 Double-tap for task status"

    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, -0x2

    invoke-direct {v5, v13, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v1, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {v6, v4}, Landroid/view/View;->setVisibility(I)V

    const-string v1, "Double-tap for status"

    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :try_start_2
    invoke-interface {v14, v11, v12}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto/16 :goto_d

    :cond_f
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    iget-object v4, v1, LB1/o;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/16 v4, 0x64

    iget v10, v1, LB1/o;->n:I

    invoke-static {v10, v7, v4}, La/a;->m(III)I

    move-result v4

    invoke-virtual {v6, v4}, Landroid/widget/ProgressBar;->setProgress(I)V

    iget-object v4, v1, LB1/o;->f:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_10

    move v6, v7

    goto :goto_5

    :cond_10
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    move/from16 v16, v7

    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_13

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v13, v17

    check-cast v13, LB1/u;

    iget-object v13, v13, LB1/u;->d:LB1/v;

    sget-object v15, LB1/v;->g:LB1/v;

    if-ne v13, v15, :cond_11

    add-int/lit8 v16, v16, 0x1

    if-ltz v16, :cond_12

    :cond_11
    const/4 v13, -0x1

    const/high16 v15, 0x41100000    # 9.0f

    goto :goto_4

    :cond_12
    invoke-static {}, LY1/j;->i0()V

    throw v9

    :cond_13
    move/from16 v6, v16

    :goto_5
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v13

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "/"

    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, " done  \u00b7  "

    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "%"

    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v8}, Landroid/view/ViewGroup;->removeAllViews()V

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move v6, v7

    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_15

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LB1/u;

    iget-object v10, v10, LB1/u;->a:Ljava/lang/String;

    iget-object v13, v1, LB1/o;->e:Ljava/lang/String;

    invoke-static {v10, v13}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_14

    goto :goto_7

    :cond_14
    add-int/2addr v6, v2

    goto :goto_6

    :cond_15
    const/4 v6, -0x1

    :goto_7
    if-gez v6, :cond_16

    move v6, v7

    :cond_16
    add-int/lit8 v6, v6, -0x2

    if-gez v6, :cond_17

    move v6, v7

    :cond_17
    invoke-static {v4, v6}, LY1/i;->o0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v1

    const/4 v3, 0x4

    invoke-static {v1, v3}, LY1/i;->A0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LB1/u;

    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v5}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v4, v7}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v6, 0x10

    invoke-virtual {v4, v6}, Landroid/widget/LinearLayout;->setGravity(I)V

    sget-object v6, LB1/v;->d:LB1/v;

    sget-object v10, LB1/v;->f:LB1/v;

    sget-object v13, LB1/v;->e:LB1/v;

    sget-object v15, LB1/v;->h:LB1/v;

    filled-new-array {v6, v10, v13, v15}, [LB1/v;

    move-result-object v6

    invoke-static {v6}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v6

    iget-object v10, v3, LB1/u;->d:LB1/v;

    invoke-interface {v6, v10}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    const/16 v10, 0xd2

    iget-object v13, v3, LB1/u;->d:LB1/v;

    if-eqz v6, :cond_18

    new-instance v15, Landroid/widget/ProgressBar;

    const v7, 0x1010079

    invoke-direct {v15, v5, v9, v7}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-virtual {v15, v2}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    const/16 v7, 0xcd

    const/16 v9, 0xda

    invoke-static {v7, v10, v9}, Landroid/graphics/Color;->rgb(III)I

    move-result v7

    invoke-static {v7}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v7

    invoke-virtual {v15, v7}, Landroid/widget/ProgressBar;->setIndeterminateTintList(Landroid/content/res/ColorStateList;)V

    goto :goto_b

    :cond_18
    new-instance v15, Landroid/widget/TextView;

    invoke-direct {v15, v5}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    sget-object v7, LB1/v;->g:LB1/v;

    if-ne v13, v7, :cond_19

    const-string v9, "\u2713"

    goto :goto_9

    :cond_19
    sget-object v9, LB1/v;->j:LB1/v;

    sget-object v2, LB1/v;->i:LB1/v;

    filled-new-array {v9, v2}, [LB1/v;

    move-result-object v2

    invoke-static {v2}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1a

    const-string v9, "!"

    goto :goto_9

    :cond_1a
    const-string v9, "\u00b7"

    :goto_9
    invoke-virtual {v15, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-ne v13, v7, :cond_1b

    const/16 v2, 0xaf

    const/16 v7, 0xbc

    invoke-static {v2, v10, v7}, Landroid/graphics/Color;->rgb(III)I

    move-result v2

    goto :goto_a

    :cond_1b
    const/16 v2, 0xa5

    const/16 v7, 0xab

    const/16 v9, 0xb5

    invoke-static {v2, v7, v9}, Landroid/graphics/Color;->rgb(III)I

    move-result v2

    :goto_a
    invoke-virtual {v15, v2}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 v2, 0x41200000    # 10.0f

    invoke-virtual {v15, v2}, Landroid/widget/TextView;->setTextSize(F)V

    const/16 v2, 0x11

    invoke-virtual {v15, v2}, Landroid/widget/TextView;->setGravity(I)V

    :goto_b
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v7, 0xc

    invoke-virtual {v0, v7}, LO1/c;->c(I)I

    move-result v9

    invoke-virtual {v0, v7}, LO1/c;->c(I)I

    move-result v7

    invoke-direct {v2, v9, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v4, v15, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const/high16 v2, 0x41100000    # 9.0f

    invoke-virtual {v0, v2, v6}, LO1/c;->e(FZ)Landroid/widget/TextView;

    move-result-object v6

    iget-object v3, v3, LB1/u;->b:Ljava/lang/String;

    invoke-virtual {v6, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v3, 0x1

    invoke-virtual {v6, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    sget-object v3, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v6, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    sget-object v3, LB1/v;->g:LB1/v;

    const/high16 v7, 0x3f800000    # 1.0f

    if-ne v13, v3, :cond_1c

    const v3, 0x3f3851ec    # 0.72f

    goto :goto_c

    :cond_1c
    move v3, v7

    :goto_c
    invoke-virtual {v6, v3}, Landroid/view/View;->setAlpha(F)V

    const/4 v3, 0x5

    invoke-virtual {v0, v3}, LO1/c;->c(I)I

    move-result v3

    const/4 v9, 0x0

    invoke-virtual {v6, v3, v9, v9, v9}, Landroid/widget/TextView;->setPadding(IIII)V

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v10, 0xe

    invoke-virtual {v0, v10}, LO1/c;->c(I)I

    move-result v10

    invoke-direct {v3, v9, v10, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v4, v6, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v6, 0xf

    invoke-virtual {v0, v6}, LO1/c;->c(I)I

    move-result v6

    const/4 v7, -0x1

    invoke-direct {v3, v7, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v4, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    move v7, v9

    const/4 v2, 0x1

    const/4 v9, 0x0

    goto/16 :goto_8

    :cond_1d
    :try_start_3
    invoke-interface {v14, v11, v12}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    :goto_d
    invoke-virtual/range {p0 .. p0}, LO1/c;->a()V

    const/4 v1, 0x1

    return v1
.end method
