.class public final LW1/v;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/q;


# instance fields
.field public b:Landroid/view/accessibility/AccessibilityNodeInfo;

.field public c:Ljava/lang/Object;

.field public d:LB1/p;

.field public e:I

.field public synthetic f:I

.field public final synthetic g:Lkotlin/jvm/internal/t;

.field public final synthetic h:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

.field public final synthetic i:LW1/A;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lkotlin/jvm/internal/t;

.field public final synthetic l:Lkotlin/jvm/internal/t;

.field public final synthetic m:Lkotlin/jvm/internal/s;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/t;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/A;Ljava/lang/String;Lkotlin/jvm/internal/t;Lkotlin/jvm/internal/t;Lkotlin/jvm/internal/s;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LW1/v;->g:Lkotlin/jvm/internal/t;

    iput-object p2, p0, LW1/v;->h:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput-object p3, p0, LW1/v;->i:LW1/A;

    iput-object p4, p0, LW1/v;->j:Ljava/lang/String;

    iput-object p5, p0, LW1/v;->k:Lkotlin/jvm/internal/t;

    iput-object p6, p0, LW1/v;->l:Lkotlin/jvm/internal/t;

    iput-object p7, p0, LW1/v;->m:Lkotlin/jvm/internal/s;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p8}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, LB1/e;

    move-object v8, p3

    check-cast v8, Lb2/d;

    new-instance p2, LW1/v;

    iget-object v4, p0, LW1/v;->j:Ljava/lang/String;

    iget-object v5, p0, LW1/v;->k:Lkotlin/jvm/internal/t;

    iget-object v1, p0, LW1/v;->g:Lkotlin/jvm/internal/t;

    iget-object v2, p0, LW1/v;->h:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iget-object v3, p0, LW1/v;->i:LW1/A;

    iget-object v6, p0, LW1/v;->l:Lkotlin/jvm/internal/t;

    iget-object v7, p0, LW1/v;->m:Lkotlin/jvm/internal/s;

    move-object v0, p2

    invoke-direct/range {v0 .. v8}, LW1/v;-><init>(Lkotlin/jvm/internal/t;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;LW1/A;Ljava/lang/String;Lkotlin/jvm/internal/t;Lkotlin/jvm/internal/t;Lkotlin/jvm/internal/s;Lb2/d;)V

    iput p1, p2, LW1/v;->f:I

    sget-object p1, LX1/j;->a:LX1/j;

    invoke-virtual {p2, p1}, LW1/v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v6, p0

    sget-object v7, Lc2/a;->b:Lc2/a;

    iget v0, v6, LW1/v;->e:I

    iget-object v8, v6, LW1/v;->g:Lkotlin/jvm/internal/t;

    const/4 v1, 0x1

    iget-object v9, v6, LW1/v;->i:LW1/A;

    const/4 v3, 0x2

    if-eqz v0, :cond_2

    if-eq v0, v1, :cond_1

    if-ne v0, v3, :cond_0

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v0, p1

    goto/16 :goto_11

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v0, v6, LW1/v;->d:LB1/p;

    iget-object v1, v6, LW1/v;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v4, v6, LW1/v;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v2, v0

    move-object v10, v1

    move-object/from16 v1, p1

    goto/16 :goto_10

    :cond_2
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget v0, v6, LW1/v;->f:I

    sget-object v4, LB1/n;->a:LB1/n;

    invoke-static {}, LB1/n;->i()Z

    move-result v5

    if-eqz v5, :cond_3

    new-instance v0, LW1/e;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x0

    const-string v12, "Spotify search was cancelled."

    const/16 v16, 0xc

    move-object v10, v0

    move-object v15, v1

    invoke-direct/range {v10 .. v16}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v0, v8, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v1

    :cond_3
    iget-object v5, v6, LW1/v;->h:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-virtual {v5}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v5

    if-eqz v5, :cond_24

    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v10

    if-eqz v10, :cond_24

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_24

    const-string v11, "spotify"

    invoke-static {v10, v11, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v10

    if-ne v10, v1, :cond_24

    iget-object v4, v9, LW1/A;->a:LU0/e;

    invoke-virtual {v4, v5}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object v10

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v11, "ROOT"

    invoke-static {v11, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v12, v6, LW1/v;->j:Ljava/lang/String;

    invoke-virtual {v12, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v13

    const-string v14, "toLowerCase(...)"

    invoke-static {v14, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "[^\\p{L}\\p{N}]+"

    invoke-static {v4}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v4

    const-string v15, "compile(...)"

    invoke-static {v15, v4}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v15, 0x0

    invoke-static {v15}, Ls2/j;->Y0(I)V

    invoke-virtual {v4, v13}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/regex/Matcher;->find()Z

    move-result v16

    if-nez v16, :cond_4

    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto :goto_1

    :cond_4
    new-instance v2, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    move v1, v15

    :goto_0
    invoke-static {v4, v13, v1, v2}, LC1/a;->h(Ljava/util/regex/Matcher;Ljava/lang/String;ILjava/util/ArrayList;)I

    move-result v1

    invoke-virtual {v4}, Ljava/util/regex/Matcher;->find()Z

    move-result v18

    if-nez v18, :cond_23

    invoke-static {v13, v1, v2}, LC1/a;->A(Ljava/lang/String;ILjava/util/ArrayList;)V

    move-object v4, v2

    :goto_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_5
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v13, v4

    check-cast v13, Ljava/lang/String;

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v13

    if-lt v13, v3, :cond_5

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    invoke-static {v1}, LY1/i;->G0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v3, v13

    check-cast v3, LW1/f;

    invoke-virtual {v3}, LW1/f;->d()Z

    move-result v19

    if-eqz v19, :cond_7

    iget-boolean v15, v3, LW1/f;->j:Z

    if-nez v15, :cond_7

    iget-boolean v3, v3, LW1/f;->g:Z

    if-eqz v3, :cond_7

    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    const/4 v3, 0x2

    const/4 v15, 0x0

    goto :goto_3

    :cond_8
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v13, v4

    check-cast v13, LW1/f;

    invoke-virtual {v13}, LW1/f;->f()Ljava/lang/String;

    move-result-object v13

    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v15, v11, v13, v15, v14}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v15

    if-nez v15, :cond_d

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v15

    if-eqz v15, :cond_a

    :cond_9
    move-object/from16 v20, v1

    move-object/from16 v19, v2

    const/4 v2, 0x0

    goto :goto_6

    :cond_a
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_5
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_9

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v20, v1

    move-object/from16 v1, v19

    check-cast v1, Ljava/lang/CharSequence;

    move-object/from16 v19, v2

    const/4 v2, 0x0

    invoke-static {v13, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_b

    goto :goto_7

    :cond_b
    move-object/from16 v2, v19

    move-object/from16 v1, v20

    goto :goto_5

    :goto_6
    const-string v1, "search results"

    invoke-static {v13, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_c

    const-string v1, "see all"

    invoke-static {v13, v1, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_c

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_c
    :goto_7
    move-object/from16 v2, v19

    move-object/from16 v1, v20

    goto :goto_4

    :cond_d
    move-object/from16 v20, v1

    move-object/from16 v19, v2

    goto :goto_7

    :cond_e
    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v3}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_11

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LW1/f;

    invoke-virtual {v3}, LW1/f;->f()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    sget-object v13, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v13, v11, v4, v13, v14}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v12, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v15

    invoke-static {v14, v15}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v4, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_f

    const/4 v4, 0x3

    goto :goto_9

    :cond_f
    invoke-virtual {v12, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v13

    invoke-static {v14, v13}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v15, 0x0

    invoke-static {v4, v13, v15}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_10

    const/4 v4, 0x2

    goto :goto_9

    :cond_10
    const/4 v4, 0x1

    :goto_9
    new-instance v13, Ljava/lang/Integer;

    invoke-direct {v13, v4}, Ljava/lang/Integer;-><init>(I)V

    new-instance v4, LX1/d;

    invoke-direct {v4, v3, v13}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_11
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_12

    const/4 v4, 0x0

    goto :goto_b

    :cond_12
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LX1/d;

    iget-object v3, v3, LX1/d;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    new-instance v4, Ljava/lang/Integer;

    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V

    :cond_13
    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LX1/d;

    iget-object v3, v3, LX1/d;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    new-instance v13, Ljava/lang/Integer;

    invoke-direct {v13, v3}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {v4, v13}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v3

    if-gez v3, :cond_13

    move-object v4, v13

    goto :goto_a

    :cond_14
    :goto_b
    if-eqz v4, :cond_15

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_c

    :cond_15
    const/4 v2, 0x0

    :goto_c
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_16
    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_17

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v13, v4

    check-cast v13, LX1/d;

    iget-object v13, v13, LX1/d;->c:Ljava/lang/Object;

    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    move-result v13

    if-ne v13, v2, :cond_16

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_d

    :cond_17
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_19

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v15, v13

    check-cast v15, LX1/d;

    iget-object v15, v15, LX1/d;->b:Ljava/lang/Object;

    check-cast v15, LW1/f;

    invoke-virtual {v15}, LW1/f;->f()Ljava/lang/String;

    move-result-object v15

    move-object/from16 v19, v3

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v3, v11, v15, v3, v14}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_18

    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_18
    move-object/from16 v3, v19

    goto :goto_e

    :cond_19
    const/4 v3, 0x2

    if-lt v2, v3, :cond_1a

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1a

    invoke-static {v4}, LY1/i;->x0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LX1/d;

    iget-object v0, v0, LX1/d;->b:Ljava/lang/Object;

    iget-object v1, v6, LW1/v;->k:Lkotlin/jvm/internal/t;

    iput-object v0, v1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_1a
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v3, 0x1

    if-le v1, v3, :cond_1b

    const/4 v1, 0x2

    if-lt v2, v1, :cond_1b

    sget-object v0, LB1/n;->a:LB1/n;

    sget-object v1, LB1/g;->j:LB1/g;

    invoke-virtual {v0, v1}, LB1/n;->x(LB1/g;)V

    new-instance v0, LW1/e;

    const-string v1, "Spotify shows multiple similarly named matches for \'"

    const-string v2, "\'; stopped without selecting one."

    invoke-static {v1, v12, v2}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-static {v5, v10}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v16

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v14, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x8

    move-object v13, v0

    move-object/from16 v18, v1

    invoke-direct/range {v13 .. v19}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v0, v8, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v1

    :cond_1b
    const/4 v1, 0x6

    if-ne v0, v1, :cond_1c

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_1c
    invoke-static {v5}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v0

    iget-object v1, v6, LW1/v;->l:Lkotlin/jvm/internal/t;

    iget-object v2, v1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v2, LB1/p;

    invoke-virtual {v0, v2}, LB1/p;->c(LB1/p;)Z

    move-result v2

    iget-object v3, v6, LW1/v;->m:Lkotlin/jvm/internal/s;

    if-eqz v2, :cond_1d

    iget v2, v3, Lkotlin/jvm/internal/s;->b:I

    add-int/lit8 v4, v2, 0x1

    iput v4, v3, Lkotlin/jvm/internal/s;->b:I

    invoke-static {v2}, Ld2/f;->b(I)Ljava/lang/Integer;

    goto :goto_f

    :cond_1d
    const/4 v15, 0x0

    iput v15, v3, Lkotlin/jvm/internal/s;->b:I

    :goto_f
    iget v2, v3, Lkotlin/jvm/internal/s;->b:I

    const/4 v3, 0x2

    if-lt v2, v3, :cond_1e

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_1e
    iput-object v0, v1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    iput-object v5, v6, LW1/v;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    iput-object v10, v6, LW1/v;->c:Ljava/lang/Object;

    iput-object v0, v6, LW1/v;->d:LB1/p;

    const/4 v1, 0x1

    iput v1, v6, LW1/v;->e:I

    sget-object v1, Lt2/C;->b:LA2/d;

    new-instance v2, LW1/o;

    const-string v3, "down"

    const-string v4, "medium"

    const/4 v11, 0x0

    invoke-direct {v2, v9, v3, v4, v11}, LW1/o;-><init>(LW1/A;Ljava/lang/String;Ljava/lang/String;Lb2/d;)V

    invoke-static {v1, v2, v6}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v7, :cond_1f

    return-object v7

    :cond_1f
    move-object v2, v0

    move-object v4, v5

    :goto_10
    check-cast v1, LW1/e;

    iget-boolean v0, v1, LW1/e;->a:Z

    if-nez v0, :cond_20

    new-instance v0, LW1/e;

    iget-object v1, v9, LW1/A;->a:LU0/e;

    invoke-static {v4, v10}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v22

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v21, "Spotify results could not be scrolled safely."

    const/16 v23, 0x0

    const/16 v20, 0x0

    const/16 v25, 0x8

    move-object/from16 v19, v0

    move-object/from16 v24, v1

    invoke-direct/range {v19 .. v25}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v0, v8, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v1

    :cond_20
    const/4 v3, 0x0

    iput-object v3, v6, LW1/v;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    iput-object v3, v6, LW1/v;->c:Ljava/lang/Object;

    iput-object v3, v6, LW1/v;->d:LB1/p;

    const/4 v0, 0x2

    iput v0, v6, LW1/v;->e:I

    const-string v3, "spotify"

    const-wide/16 v4, 0x1770

    iget-object v0, v6, LW1/v;->i:LW1/A;

    move-object v1, v2

    move-object v2, v3

    move-wide v3, v4

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LW1/A;->w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_21

    return-object v7

    :cond_21
    :goto_11
    check-cast v0, LW1/g;

    iget-boolean v1, v0, LW1/g;->a:Z

    if-nez v1, :cond_22

    new-instance v1, LW1/e;

    iget-object v2, v9, LW1/A;->a:LU0/e;

    iget-object v2, v0, LW1/g;->c:Ljava/util/List;

    iget-object v0, v0, LW1/g;->b:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-static {v0, v2}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object v13

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v12, "Spotify results did not settle after scrolling."

    const/4 v14, 0x0

    const/4 v11, 0x0

    const/16 v16, 0x8

    move-object v10, v1

    move-object v15, v0

    invoke-direct/range {v10 .. v16}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v1, v8, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-object v0

    :cond_22
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :cond_23
    move/from16 v16, v3

    const/4 v3, 0x0

    move/from16 v3, v16

    goto/16 :goto_0

    :cond_24
    new-instance v0, LW1/e;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v19, 0x0

    const-string v20, "Spotify left the foreground during search; stopped without selecting a result."

    const/16 v24, 0xc

    move-object/from16 v18, v0

    move-object/from16 v23, v1

    invoke-direct/range {v18 .. v24}, LW1/e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;I)V

    iput-object v0, v8, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    const-string v0, "Spotify is no longer the foreground app."

    const/4 v2, 0x1

    invoke-virtual {v4, v0, v2}, LB1/n;->g(Ljava/lang/String;Z)V

    return-object v1
.end method
