.class public final LV1/h;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LV1/h;->b:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LV1/h;

    iget-object v0, p0, LV1/h;->b:Ljava/lang/String;

    invoke-direct {p1, v0, p2}, LV1/h;-><init>(Ljava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LV1/h;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LV1/h;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LV1/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    const/4 v0, 0x3

    const-string v1, "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36"

    const-string v2, "User-Agent"

    const-string v3, "Could not extract direct answer snippets for \'"

    const-string v4, "https://www.google.com/search?q="

    const-string v5, "https://html.duckduckgo.com/html/?q="

    sget-object v6, Lc2/a;->b:Lc2/a;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v6, p0

    iget-object v7, v6, LV1/h;->b:Ljava/lang/String;

    invoke-static {v7}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_0

    const-string v0, "Empty search query provided."

    return-object v0

    :cond_0
    :try_start_0
    const-string v8, "UTF-8"

    invoke-static {v7, v8}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-instance v9, LB/j;

    invoke-direct {v9, v0}, LB/j;-><init>(I)V

    invoke-virtual {v9, v5}, LB/j;->J(Ljava/lang/String;)V

    invoke-virtual {v9, v2, v1}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string v5, "Accept-Language"

    const-string v10, "en-US,en;q=0.9"

    invoke-virtual {v9, v5, v10}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v9}, LB/j;->c()LI1/g;

    move-result-object v5

    sget-object v9, LV1/i;->a:LX1/g;

    invoke-virtual {v9}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LC2/t;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, LG2/j;

    const/4 v12, 0x0

    invoke-direct {v11, v10, v5, v12}, LG2/j;-><init>(LC2/t;LI1/g;Z)V

    invoke-virtual {v11}, LG2/j;->e()LC2/w;

    move-result-object v5

    iget-object v5, v5, LC2/w;->h:LC2/x;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v10, ""

    if-eqz v5, :cond_1

    :try_start_1
    invoke-virtual {v5}, LC2/x;->f()Ljava/lang/String;

    move-result-object v5

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_1

    :cond_1
    move-object v5, v10

    :goto_0
    invoke-static {v5}, LV1/i;->a(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v13

    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const-string v11, "\':\n\n"

    const-string v15, "Search Results for \'"

    if-nez v5, :cond_2

    :try_start_2
    const-string v14, "\n\n"

    const/16 v18, 0x3e

    const/4 v0, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object v5, v15

    move-object v15, v0

    invoke-static/range {v13 .. v18}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_2
    move-object v5, v15

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "&hl=en"

    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v8, LB/j;

    invoke-direct {v8, v0}, LB/j;-><init>(I)V

    invoke-virtual {v8, v4}, LB/j;->J(Ljava/lang/String;)V

    invoke-virtual {v8, v2, v1}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v8}, LB/j;->c()LI1/g;

    move-result-object v0

    invoke-virtual {v9}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LC2/t;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LG2/j;

    invoke-direct {v2, v1, v0, v12}, LG2/j;-><init>(LC2/t;LI1/g;Z)V

    invoke-virtual {v2}, LG2/j;->e()LC2/w;

    move-result-object v0

    iget-object v0, v0, LC2/w;->h:LC2/x;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, LC2/x;->f()Ljava/lang/String;

    move-result-object v10

    :cond_3
    invoke-static {v10}, LV1/i;->b(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v12

    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    const-string v13, "\n\n"

    const/16 v17, 0x3e

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v12 .. v17}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\'. Try asking with specific details."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object v0

    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Search failed for \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "BuiltInChromeEngine"

    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Web research failed: "

    invoke-static {v1, v0}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
