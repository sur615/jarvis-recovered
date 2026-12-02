.class public final LQ1/v;
.super Ld0/t;
.source "SourceFile"


# instance fields
.field public V:LL1/i;

.field public final W:LX1/g;

.field public X:Z

.field public Y:Ljava/lang/String;

.field public Z:Ljava/lang/String;

.field public a0:Ljava/lang/String;

.field public b0:J

.field public c0:Landroid/widget/LinearLayout;

.field public d0:Landroid/widget/TextView;

.field public final e0:Ld0/n;


# direct methods
.method public constructor <init>()V
    .locals 8

    invoke-direct {p0}, Ld0/t;-><init>()V

    new-instance v0, LG1/b;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    iput-object v1, p0, LQ1/v;->W:LX1/g;

    new-instance v6, Ld0/E;

    const/4 v0, 0x1

    invoke-direct {v6, v0}, Ld0/E;-><init>(I)V

    new-instance v7, LQ1/b;

    const/4 v0, 0x0

    invoke-direct {v7, v0, p0}, LQ1/b;-><init>(ILjava/lang/Object;)V

    new-instance v4, LB/a;

    const/16 v0, 0x17

    invoke-direct {v4, v0, p0}, LB/a;-><init>(ILjava/lang/Object;)V

    iget v0, p0, Ld0/t;->b:I

    const/4 v1, 0x1

    if-gt v0, v1, :cond_1

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    new-instance v1, Ld0/q;

    move-object v2, v1

    move-object v3, p0

    move-object v5, v0

    invoke-direct/range {v2 .. v7}, Ld0/q;-><init>(LQ1/v;LB/a;Ljava/util/concurrent/atomic/AtomicReference;Ld0/E;LQ1/b;)V

    iget v2, p0, Ld0/t;->b:I

    if-ltz v2, :cond_0

    invoke-virtual {v1}, Ld0/q;->a()V

    goto :goto_0

    :cond_0
    iget-object v2, p0, Ld0/t;->S:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_0
    new-instance v1, Ld0/n;

    invoke-direct {v1, v0}, Ld0/n;-><init>(Ljava/util/concurrent/atomic/AtomicReference;)V

    iput-object v1, p0, LQ1/v;->e0:Ld0/n;

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Fragment "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final A(Z)V
    .locals 1

    if-nez p1, :cond_0

    iget-object v0, p0, LQ1/v;->V:LL1/i;

    if-eqz v0, :cond_0

    iget-object p1, v0, LL1/i;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {p1}, Landroid/webkit/WebView;->onResume()V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {p1}, Landroid/webkit/WebView;->resumeTimers()V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v0, "getRoot(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    invoke-virtual {p0}, LQ1/v;->S()LJ1/b;

    move-result-object p1

    invoke-virtual {p1}, LJ1/b;->c()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, LQ1/v;->S()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, LQ1/v;->X(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, LQ1/v;->Y()V

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    if-eqz p1, :cond_1

    iget-object p1, p1, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {p1}, Landroid/webkit/WebView;->onPause()V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {p1}, Landroid/webkit/WebView;->pauseTimers()V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->n:Landroid/webkit/WebView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final B()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    iget-object v0, p0, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->onPause()V

    iget-object v0, p0, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->pauseTimers()V

    return-void
.end method

.method public final C()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    iget-object v0, p0, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v1, "getRoot(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, LS2/a;->c(Landroid/view/View;)V

    iget-object v0, p0, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->onResume()V

    iget-object v0, p0, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->resumeTimers()V

    sget-object v0, LB1/n;->d:Ll0/d;

    iget-object v0, v0, Ll0/d;->c:Ljava/lang/Object;

    check-cast v0, Lw2/n;

    check-cast v0, Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LB1/o;

    invoke-virtual {p0, v0}, LQ1/v;->V(LB1/o;)V

    invoke-virtual {p0}, LQ1/v;->S()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, LQ1/v;->S()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, LQ1/v;->X(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, LQ1/v;->Y()V

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v0

    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v0, v1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {v0, v1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p0}, LQ1/v;->R()V

    :cond_1
    return-void
.end method

.method public final G(Landroid/view/View;)V
    .locals 12

    const-string v0, "view"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    const-string v0, "getRoot(...)"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LS2/a;->c(Landroid/view/View;)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const/4 v0, 0x0

    iget-object p1, p1, LL1/i;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, -0x1

    const/4 v4, 0x1

    if-nez p1, :cond_1

    goto/16 :goto_1

    :cond_1
    new-instance v5, Landroid/widget/LinearLayout;

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v5, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v5, v4}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v6, 0xe

    invoke-virtual {p0, v6}, LQ1/v;->Q(I)I

    move-result v7

    const/16 v8, 0xa

    invoke-virtual {p0, v8}, LQ1/v;->Q(I)I

    move-result v9

    invoke-virtual {p0, v6}, LQ1/v;->Q(I)I

    move-result v6

    invoke-virtual {p0, v8}, LQ1/v;->Q(I)I

    move-result v8

    invoke-virtual {v5, v7, v9, v6, v8}, Landroid/view/View;->setPadding(IIII)V

    new-instance v6, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v6}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/16 v7, 0xc

    const/16 v8, 0x14

    const/16 v9, 0x23

    invoke-static {v7, v8, v9}, Landroid/graphics/Color;->rgb(III)I

    move-result v7

    invoke-virtual {v6, v7}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/16 v7, 0x10

    invoke-virtual {p0, v7}, LQ1/v;->Q(I)I

    move-result v8

    int-to-float v8, v8

    invoke-virtual {v6, v8}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    invoke-virtual {p0, v4}, LQ1/v;->Q(I)I

    move-result v8

    const/16 v9, 0x22

    const/16 v10, 0xd3

    const/16 v11, 0xee

    invoke-static {v9, v10, v11}, Landroid/graphics/Color;->rgb(III)I

    move-result v9

    invoke-virtual {v6, v8, v9}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    invoke-virtual {v5, v6}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/16 v6, 0x8

    invoke-virtual {p0, v6}, LQ1/v;->Q(I)I

    move-result v8

    int-to-float v8, v8

    invoke-virtual {v5, v8}, Landroid/view/View;->setElevation(F)V

    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    new-instance v6, Landroid/widget/TextView;

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v8

    invoke-direct {v6, v8}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const-string v8, "JARVIS AGENT PROGRESS"

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v8, 0x41300000    # 11.0f

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTextSize(F)V

    sget-object v8, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const/16 v8, 0x67

    const/16 v9, 0xe8

    const/16 v10, 0xf9

    invoke-static {v8, v9, v10}, Landroid/graphics/Color;->rgb(III)I

    move-result v8

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v6, Landroid/widget/TextView;

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v8

    invoke-direct {v6, v8}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/high16 v8, 0x41400000    # 12.0f

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTextSize(F)V

    invoke-virtual {v6, v3}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 v8, 0x4

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setMaxLines(I)V

    const/4 v8, 0x5

    invoke-virtual {p0, v8}, LQ1/v;->Q(I)I

    move-result v8

    invoke-virtual {p0, v2}, LQ1/v;->Q(I)I

    move-result v9

    invoke-virtual {v6, v1, v8, v1, v9}, Landroid/widget/TextView;->setPadding(IIII)V

    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v8, Landroid/widget/Button;

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v9

    invoke-direct {v8, v9}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v9, "Enable floating overlay"

    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v8, v1}, Landroid/widget/TextView;->setAllCaps(Z)V

    new-instance v9, LQ1/f;

    const/4 v10, 0x0

    invoke-direct {v9, p0, v10}, LQ1/f;-><init>(LQ1/v;I)V

    invoke-virtual {v8, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v10, 0x2c

    invoke-virtual {p0, v10}, LQ1/v;->Q(I)I

    move-result v10

    const/4 v11, -0x2

    invoke-direct {v9, v11, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v8, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v8, Lz/e;

    invoke-direct {v8, v1}, Lz/e;-><init>(I)V

    iput v1, v8, Lz/e;->t:I

    iput v1, v8, Lz/e;->v:I

    iput v1, v8, Lz/e;->i:I

    const/16 v9, 0x46

    invoke-virtual {p0, v9}, LQ1/v;->Q(I)I

    move-result v9

    iput v9, v8, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    invoke-virtual {p0, v7}, LQ1/v;->Q(I)I

    move-result v9

    invoke-virtual {v8, v9}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    invoke-virtual {p0, v7}, LQ1/v;->Q(I)I

    move-result v7

    invoke-virtual {v8, v7}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    invoke-virtual {p1, v5, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iput-object v5, p0, LQ1/v;->c0:Landroid/widget/LinearLayout;

    iput-object v6, p0, LQ1/v;->d0:Landroid/widget/TextView;

    :goto_1
    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v5, LQ1/f;

    const/4 v6, 0x1

    invoke-direct {v5, p0, v6}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->g:Landroid/widget/ImageButton;

    invoke-virtual {p1, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v5, LQ1/f;

    const/4 v6, 0x2

    invoke-direct {v5, p0, v6}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->h:Landroid/widget/ImageButton;

    invoke-virtual {p1, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v5, LQ1/f;

    const/4 v6, 0x3

    invoke-direct {v5, p0, v6}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->c:Landroid/widget/ImageButton;

    invoke-virtual {p1, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object p1, p1, LL1/i;->n:Landroid/webkit/WebView;

    invoke-virtual {p1, v1}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    invoke-virtual {p1, v2, v0}, Landroid/webkit/WebView;->setLayerType(ILandroid/graphics/Paint;)V

    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    invoke-virtual {v1, v4}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    invoke-virtual {v1, v4}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    invoke-virtual {v1, v4}, Landroid/webkit/WebSettings;->setAllowContentAccess(Z)V

    invoke-virtual {v1, v4}, Landroid/webkit/WebSettings;->setAllowFileAccessFromFileURLs(Z)V

    invoke-virtual {v1, v4}, Landroid/webkit/WebSettings;->setAllowUniversalAccessFromFileURLs(Z)V

    invoke-virtual {v1, v3}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    new-instance v1, LQ1/t;

    invoke-direct {v1, p0}, LQ1/t;-><init>(LQ1/v;)V

    invoke-virtual {p1, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    new-instance v1, Landroid/view/GestureDetector;

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v2

    new-instance v3, LQ1/u;

    invoke-direct {v3, p0}, LQ1/u;-><init>(LQ1/v;)V

    invoke-direct {v1, v2, v3}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    new-instance v2, LQ1/c;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v1}, LQ1/c;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p1, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    const-string v1, "file:///android_asset/orb.html?embedded=1"

    invoke-virtual {p1, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v1, LQ1/f;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->f:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v1, LQ1/f;

    const/4 v2, 0x5

    invoke-direct {v1, p0, v2}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->e:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v1, LQ1/f;

    const/4 v2, 0x6

    invoke-direct {v1, p0, v2}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->b:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object p1, p0, LQ1/v;->V:LL1/i;

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v1, LQ1/f;

    const/4 v2, 0x7

    invoke-direct {v1, p0, v2}, LQ1/f;-><init>(LQ1/v;I)V

    iget-object p1, p1, LL1/i;->j:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, LQ1/v;->Y()V

    invoke-virtual {p0}, Ld0/t;->m()Ld0/Q;

    move-result-object p1

    invoke-static {p1}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object p1

    new-instance v1, LQ1/r;

    invoke-direct {v1, p0, v0}, LQ1/r;-><init>(LQ1/v;Lb2/d;)V

    const/4 v2, 0x3

    invoke-static {p1, v0, v0, v1, v2}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object p1

    const-string v0, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {p1, v0}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_3

    const-string v1, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {p1, v1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LQ1/v;->e0:Ld0/n;

    invoke-virtual {v0, p1}, Ld0/n;->a(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    :goto_2
    invoke-virtual {p0}, LQ1/v;->R()V

    :goto_3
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

.method public final R()V
    .locals 4

    iget-object v0, p0, LQ1/v;->V:LL1/i;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LL1/i;->w:Landroid/widget/TextView;

    const-string v1, "Locating \u2022 Fetching weather..."

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Ld0/t;->m()Ld0/Q;

    move-result-object v0

    invoke-static {v0}, Landroidx/lifecycle/Y;->e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;

    move-result-object v0

    new-instance v1, LQ1/g;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LQ1/g;-><init>(LQ1/v;Lb2/d;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    return-void
.end method

.method public final S()LJ1/b;
    .locals 1

    iget-object v0, p0, LQ1/v;->W:LX1/g;

    invoke-virtual {v0}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ1/b;

    return-object v0
.end method

.method public final T()LQ1/V;
    .locals 1

    invoke-virtual {p0}, Ld0/t;->J()Lh/i;

    move-result-object v0

    check-cast v0, Lcom/jarvis/assistant/ui/home/MainActivity;

    invoke-virtual {v0}, Lcom/jarvis/assistant/ui/home/MainActivity;->w()LQ1/V;

    move-result-object v0

    return-object v0
.end method

.method public final U(Lk2/a;)V
    .locals 4

    iget-object v0, p0, LQ1/v;->V:LL1/i;

    if-nez v0, :cond_1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lk2/a;->invoke()Ljava/lang/Object;

    :cond_0
    return-void

    :cond_1
    iget-object v0, v0, LL1/i;->i:Landroid/widget/LinearLayout;

    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    move-result v1

    if-eqz v1, :cond_3

    if-eqz p1, :cond_2

    invoke-interface {p1}, Lk2/a;->invoke()Ljava/lang/Object;

    :cond_2
    return-void

    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const v2, 0x3f59999a    # 0.85f

    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    const-wide/16 v2, 0xb4

    invoke-virtual {v1, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v1

    new-instance v2, LQ1/a;

    invoke-direct {v2, p0, v0, p1}, LQ1/a;-><init>(LQ1/v;Landroid/widget/LinearLayout;Lk2/a;)V

    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->withEndAction(Ljava/lang/Runnable;)Landroid/view/ViewPropertyAnimator;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    return-void
.end method

.method public final V(LB1/o;)V
    .locals 10

    iget-object v0, p0, LQ1/v;->c0:Landroid/widget/LinearLayout;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v2

    if-nez v2, :cond_1

    const/4 v2, 0x1

    goto :goto_0

    :cond_1
    move v2, v1

    :goto_0
    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    const/16 v1, 0x8

    :goto_1
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    if-eqz v2, :cond_8

    if-nez p1, :cond_3

    goto/16 :goto_3

    :cond_3
    iget-object v0, p1, LB1/o;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LB1/u;

    iget-object v3, v3, LB1/u;->a:Ljava/lang/String;

    iget-object v4, p1, LB1/o;->e:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    goto :goto_2

    :cond_5
    const/4 v2, 0x0

    :goto_2
    check-cast v2, LB1/u;

    iget-object v1, p1, LB1/o;->m:Ljava/lang/String;

    if-eqz v2, :cond_6

    iget-object v2, v2, LB1/u;->b:Ljava/lang/String;

    if-nez v2, :cond_7

    :cond_6
    move-object v2, v1

    :cond_7
    const/4 v3, 0x4

    invoke-static {v0, v3}, LY1/i;->A0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v4

    new-instance v8, LB1/a;

    const/4 v0, 0x7

    invoke-direct {v8, v0}, LB1/a;-><init>(I)V

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v5, "\n"

    const/16 v9, 0x1e

    invoke-static/range {v4 .. v9}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v0

    iget-object v3, p0, LQ1/v;->d0:Landroid/widget/TextView;

    if-eqz v3, :cond_8

    const/16 v4, 0x5f

    const/16 v5, 0x20

    invoke-static {v1, v4, v5}, Ls2/r;->B0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p1, LB1/o;->b:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\n"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p1, LB1/o;->n:I

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "% \u00b7 "

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\nCurrent: "

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_8
    :goto_3
    return-void
.end method

.method public final W(Ljava/lang/String;)V
    .locals 3

    iput-object p1, p0, LQ1/v;->Y:Ljava/lang/String;

    iget-boolean v0, p0, LQ1/v;->X:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Ld0/t;->g()Lh/i;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, LF/n;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2, p1}, LF/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_1
    return-void
.end method

.method public final X(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    iput-object p1, p0, LQ1/v;->Z:Ljava/lang/String;

    iput-object p2, p0, LQ1/v;->a0:Ljava/lang/String;

    iget-boolean v0, p0, LQ1/v;->X:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Ld0/t;->g()Lh/i;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, LQ1/a;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p2, p0, v2}, LQ1/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_1
    return-void
.end method

.method public final Y()V
    .locals 4

    iget-object v0, p0, LQ1/v;->V:LL1/i;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LQ1/v;->S()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->n()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v0, "jarvisxali"

    :cond_1
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v1

    const/16 v2, 0xb

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    move-result v1

    const/4 v2, 0x4

    const/16 v3, 0xc

    if-gt v2, v1, :cond_2

    if-ge v1, v3, :cond_2

    const-string v1, "Good morning"

    goto :goto_0

    :cond_2
    const/16 v2, 0x11

    if-gt v3, v1, :cond_3

    if-ge v1, v2, :cond_3

    const-string v1, "Good afternoon"

    goto :goto_0

    :cond_3
    if-gt v2, v1, :cond_4

    const/16 v2, 0x16

    if-ge v1, v2, :cond_4

    const-string v1, "Good evening"

    goto :goto_0

    :cond_4
    const-string v1, "Welcome back"

    :goto_0
    iget-object v2, p0, LQ1/v;->V:LL1/i;

    invoke-static {v2}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v2, LL1/i;->o:Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, LQ1/v;->S()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->g()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    const-string v2, "Auto"

    if-eqz v1, :cond_5

    move-object v0, v2

    :cond_5
    iget-object v1, p0, LQ1/v;->V:LL1/i;

    invoke-static {v1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const/4 v3, 0x1

    invoke-static {v0, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-eqz v3, :cond_6

    goto :goto_1

    :cond_6
    move-object v2, v0

    :goto_1
    iget-object v0, v1, LL1/i;->t:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final w(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 28

    move-object/from16 v0, p1

    const-string v1, "inflater"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, 0x7f0c0038

    const/4 v2, 0x0

    move-object/from16 v3, p2

    invoke-virtual {v0, v1, v3, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    const v1, 0x7f090074

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Landroid/widget/LinearLayout;

    if-eqz v5, :cond_0

    const v1, 0x7f090076

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Landroid/widget/ImageButton;

    if-eqz v6, :cond_0

    const v1, 0x7f090078

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Landroid/widget/Button;

    if-eqz v7, :cond_0

    const v1, 0x7f09008c

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Landroid/widget/LinearLayout;

    if-eqz v8, :cond_0

    const v1, 0x7f09008d

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Landroid/widget/LinearLayout;

    if-eqz v9, :cond_0

    const v1, 0x7f090095

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Landroid/widget/ImageButton;

    if-eqz v10, :cond_0

    const v1, 0x7f090096

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Landroid/widget/ImageButton;

    if-eqz v11, :cond_0

    const v1, 0x7f0900a0

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Landroid/widget/LinearLayout;

    if-eqz v12, :cond_0

    const v1, 0x7f0900af

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Landroid/widget/LinearLayout;

    if-eqz v13, :cond_0

    const v1, 0x7f0900f2

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v14

    if-eqz v14, :cond_0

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

    const v1, 0x7f09014b

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageView;

    if-eqz v2, :cond_0

    const v1, 0x7f09014c

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Landroid/widget/ImageView;

    if-eqz v15, :cond_0

    const v1, 0x7f090153

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v16, v2

    check-cast v16, Landroid/widget/ImageView;

    if-eqz v16, :cond_0

    const v1, 0x7f090158

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/LinearLayout;

    if-eqz v2, :cond_0

    const v1, 0x7f09015e

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/LinearLayout;

    if-eqz v2, :cond_0

    const v1, 0x7f090160

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/LinearLayout;

    if-eqz v2, :cond_0

    const v1, 0x7f0901ca

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/FrameLayout;

    if-eqz v2, :cond_0

    const v1, 0x7f0901cb

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_0

    const v1, 0x7f0901cc

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, Landroid/webkit/WebView;

    if-eqz v17, :cond_0

    const v1, 0x7f0902a9

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v18, v2

    check-cast v18, Landroid/widget/TextView;

    if-eqz v18, :cond_0

    const v1, 0x7f0902ab

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Landroid/widget/TextView;

    if-eqz v19, :cond_0

    const v1, 0x7f0902ad

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Landroid/widget/TextView;

    if-eqz v20, :cond_0

    const v1, 0x7f0902ae

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v21, v2

    check-cast v21, Landroid/widget/TextView;

    if-eqz v21, :cond_0

    const v1, 0x7f0902af

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v22, v2

    check-cast v22, Landroid/widget/TextView;

    if-eqz v22, :cond_0

    const v1, 0x7f0902c1

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v23, v2

    check-cast v23, Landroid/widget/TextView;

    if-eqz v23, :cond_0

    const v1, 0x7f0902c2

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v24, v2

    check-cast v24, Landroid/widget/TextView;

    if-eqz v24, :cond_0

    const v1, 0x7f0902d4

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v25, v2

    check-cast v25, Landroid/widget/TextView;

    if-eqz v25, :cond_0

    const v1, 0x7f0902da

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v26, v2

    check-cast v26, Landroid/widget/TextView;

    if-eqz v26, :cond_0

    const v1, 0x7f0902db

    invoke-static {v0, v1}, Lu1/a;->c(Landroid/view/View;I)Landroid/view/View;

    move-result-object v2

    move-object/from16 v27, v2

    check-cast v27, Landroid/widget/TextView;

    if-eqz v27, :cond_0

    new-instance v1, LL1/i;

    move-object v3, v1

    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    move-object v4, v0

    invoke-direct/range {v3 .. v27}, LL1/i;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/LinearLayout;Landroid/widget/ImageButton;Landroid/widget/Button;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/ImageButton;Landroid/widget/ImageButton;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/webkit/WebView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    move-object/from16 v2, p0

    iput-object v1, v2, LQ1/v;->V:LL1/i;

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

    iput-object v0, p0, LQ1/v;->V:LL1/i;

    return-void
.end method
