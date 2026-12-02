.class public final LH1/v;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public final synthetic b:Lcom/jarvis/assistant/background/JarvisConversationService;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/Integer;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/v;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    iput-object p2, p0, LH1/v;->c:Ljava/lang/String;

    iput-object p3, p0, LH1/v;->d:Ljava/lang/Integer;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lb2/d;)Lb2/d;
    .locals 4

    new-instance v0, LH1/v;

    iget-object v1, p0, LH1/v;->c:Ljava/lang/String;

    iget-object v2, p0, LH1/v;->d:Ljava/lang/Integer;

    iget-object v3, p0, LH1/v;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-direct {v0, v3, v1, v2, p1}, LH1/v;-><init>(Lcom/jarvis/assistant/background/JarvisConversationService;Ljava/lang/String;Ljava/lang/Integer;Lb2/d;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lb2/d;

    invoke-virtual {p0, p1}, LH1/v;->create(Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/v;

    sget-object v0, LX1/j;->a:LX1/j;

    invoke-virtual {p1, v0}, LH1/v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p1, LV1/g;->a:Ljava/lang/Object;

    iget-object p1, p0, LH1/v;->c:Ljava/lang/String;

    iget-object v0, p0, LH1/v;->b:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {v0, p1}, LV1/g;->a(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_0

    new-instance v0, LV1/e;

    invoke-direct {v0, p1}, LV1/e;-><init>(Ljava/lang/String;)V

    goto/16 :goto_5

    :cond_0
    iget-object v2, p0, LH1/v;->d:Ljava/lang/Integer;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    sub-int/2addr v2, v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-nez v2, :cond_3

    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "toLowerCase(...)"

    invoke-static {v6, v5}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v6, "\\b(2|2nd|second|dual)\\b"

    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v6

    const-string v7, "compile(...)"

    invoke-static {v7, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/regex/Matcher;->find()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    :cond_2
    const-string v6, "\\b(1|1st|first)\\b"

    invoke-static {v6}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v6

    invoke-static {v7, v6}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v5

    invoke-virtual {v5}, Ljava/util/regex/Matcher;->find()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    :cond_3
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    sget-object v6, LV1/c;->a:LV1/c;

    const/4 v7, 0x2

    if-ge v5, v7, :cond_6

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/b;

    iget-object v5, v5, LV1/b;->b:Ljava/lang/String;

    invoke-static {v0, v5}, LV1/g;->b(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_4

    goto :goto_3

    :cond_4
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV1/b;

    invoke-static {v0, p1, v4}, LV1/g;->c(Landroid/content/Context;LV1/b;I)Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, LV1/f;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/b;

    invoke-direct {p1, v0}, LV1/f;-><init>(LV1/b;)V

    :goto_2
    move-object v0, p1

    goto/16 :goto_5

    :cond_5
    move-object v0, v6

    goto/16 :goto_5

    :cond_6
    :goto_3
    if-eqz v2, :cond_7

    invoke-static {v1}, LY1/j;->e0(Ljava/util/Collection;)Lp2/c;

    move-result-object v5

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v8

    invoke-virtual {v5, v8}, Lp2/c;->f(I)Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    add-int/2addr p1, v4

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/b;

    invoke-static {v0, v1, p1}, LV1/g;->c(Landroid/content/Context;LV1/b;I)Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, LV1/f;

    invoke-direct {p1, v1}, LV1/f;-><init>(LV1/b;)V

    goto :goto_2

    :cond_7
    if-eqz v2, :cond_8

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    if-ne v5, v4, :cond_8

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    add-int/2addr p1, v4

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/b;

    invoke-static {v0, v2, p1}, LV1/g;->c(Landroid/content/Context;LV1/b;I)Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, LV1/f;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/b;

    invoke-direct {p1, v0}, LV1/f;-><init>(LV1/b;)V

    goto :goto_2

    :cond_8
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    if-lt v0, v7, :cond_9

    goto :goto_4

    :cond_9
    new-array v0, v7, [LV1/b;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    aput-object v2, v0, v3

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/b;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/b;

    iget-object v1, v1, LV1/b;->a:Ljava/lang/String;

    const-string v5, " 2"

    invoke-static {v1, v5}, Lt/a;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v8, v2, LV1/b;->b:Ljava/lang/String;

    const-string v1, "label"

    invoke-static {v1, v7}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, LV1/b;

    iget-object v10, v2, LV1/b;->d:Landroid/content/ComponentName;

    const/4 v11, 0x1

    iget-object v9, v2, LV1/b;->c:Landroid/os/UserHandle;

    move-object v6, v1

    invoke-direct/range {v6 .. v11}, LV1/b;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/os/UserHandle;Landroid/content/ComponentName;Z)V

    aput-object v1, v0, v4

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    :goto_4
    new-instance v0, LV1/d;

    invoke-direct {v0, p1, v1}, LV1/d;-><init>(Ljava/lang/String;Ljava/util/List;)V

    :goto_5
    instance-of p1, v0, LV1/f;

    if-eqz p1, :cond_a

    :goto_6
    move v3, v4

    goto :goto_7

    :cond_a
    instance-of p1, v0, LV1/d;

    if-eqz p1, :cond_b

    goto :goto_6

    :cond_b
    :goto_7
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
