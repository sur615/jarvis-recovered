.class public final LI1/q;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lh1/o;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lh1/o;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LI1/q;->e:Ljava/lang/String;

    iput-object p2, p0, LI1/q;->f:Lh1/o;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance p1, LI1/q;

    iget-object v0, p0, LI1/q;->e:Ljava/lang/String;

    iget-object v1, p0, LI1/q;->f:Lh1/o;

    invoke-direct {p1, v0, v1, p2}, LI1/q;-><init>(Ljava/lang/String;Lh1/o;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LI1/q;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LI1/q;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LI1/q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    move-object/from16 v6, p0

    sget-object v7, Lc2/a;->b:Lc2/a;

    iget v0, v6, LI1/q;->d:I

    iget-object v8, v6, LI1/q;->e:Ljava/lang/String;

    const-string v9, " is "

    const-string v10, "substring(...)"

    const-string v11, "toUpperCase(...)"

    const-string v12, "null cannot be cast to non-null type java.lang.String"

    const-string v14, "toLowerCase(...)"

    const-string v15, "ROOT"

    const-string v5, "MemoryManager"

    const-string v4, "matcher(...)"

    const-string v3, "compile(...)"

    iget-object v1, v6, LI1/q;->f:Lh1/o;

    const/4 v13, 0x0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-object v0, v6, LI1/q;->c:Ljava/lang/String;

    iget-object v1, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v9, v5

    goto/16 :goto_13

    :pswitch_1
    iget-object v0, v6, LI1/q;->c:Ljava/lang/String;

    iget-object v10, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v11, v1

    move-object v13, v4

    move-object/from16 v20, v9

    move-object v15, v10

    const/4 v12, 0x2

    move-object v10, v3

    move-object v9, v5

    goto/16 :goto_11

    :pswitch_2
    iget-object v0, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v13, v4

    move-object/from16 v20, v9

    move-object/from16 v28, v10

    move-object/from16 v29, v11

    move-object/from16 v16, v12

    const/4 v12, 0x2

    move-object v11, v1

    move-object v10, v3

    move-object v9, v5

    goto/16 :goto_10

    :pswitch_3
    iget-object v0, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v13, v4

    move-object/from16 v20, v9

    move-object/from16 v28, v10

    move-object/from16 v29, v11

    move-object/from16 v16, v12

    const/4 v12, 0x2

    move-object v11, v1

    move-object v10, v3

    move-object v9, v5

    goto/16 :goto_f

    :pswitch_4
    iget-object v0, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v13, v4

    move-object/from16 v20, v9

    move-object/from16 v28, v10

    move-object/from16 v29, v11

    move-object/from16 v16, v12

    const/4 v12, 0x2

    move-object v11, v1

    move-object v10, v3

    move-object v9, v5

    :cond_0
    move-object v5, v0

    goto/16 :goto_e

    :pswitch_5
    iget-object v0, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v13, v4

    move-object/from16 v20, v9

    move-object/from16 v28, v10

    move-object/from16 v29, v11

    move-object/from16 v16, v12

    const/4 v12, 0x2

    move-object v11, v1

    move-object v10, v3

    move-object v9, v5

    goto/16 :goto_d

    :pswitch_6
    iget-object v0, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v13, v4

    move-object/from16 v20, v9

    move-object/from16 v28, v10

    move-object/from16 v29, v11

    move-object/from16 v16, v12

    const/4 v12, 0x2

    move-object v11, v1

    move-object v10, v3

    move-object v9, v5

    goto/16 :goto_a

    :pswitch_7
    iget-object v0, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v13, v4

    move-object/from16 v20, v9

    move-object/from16 v17, v10

    move-object/from16 v18, v11

    move-object v11, v1

    move-object v10, v3

    move-object v9, v5

    goto/16 :goto_7

    :pswitch_8
    iget-object v0, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v13, v4

    move-object/from16 v20, v9

    move-object/from16 v17, v10

    move-object/from16 v18, v11

    move-object v11, v1

    move-object v10, v3

    move-object v9, v5

    :cond_1
    move-object v5, v0

    goto/16 :goto_6

    :pswitch_9
    iget-object v0, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v13, v4

    move-object/from16 v20, v9

    move-object/from16 v17, v10

    move-object/from16 v18, v11

    move-object v11, v1

    move-object v10, v3

    move-object v9, v5

    goto/16 :goto_4

    :pswitch_a
    iget-object v0, v6, LI1/q;->b:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v17, v1

    move-object v6, v3

    move-object v13, v4

    move-object/from16 v20, v9

    move-object v9, v5

    goto/16 :goto_0

    :pswitch_b
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v15, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v8, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v14, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "(?i).*(?:remember\\s+that|remember\\s+to|remember|yaad\\s+rakhna\\s+ki|yaad\\s+rakhna)\\s+(.+)$"

    invoke-static {v0, v3, v8, v4}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v0, v13, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v13, 0x3

    if-le v0, v13, :cond_3

    iget-object v0, v1, Lh1/o;->a:Ljava/lang/Object;

    check-cast v0, LI1/t;

    const/16 v13, 0x1e

    invoke-static {v13, v2}, Ls2/j;->g1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v13

    iput-object v2, v6, LI1/q;->b:Ljava/lang/String;

    move-object/from16 v19, v3

    const/4 v3, 0x1

    iput v3, v6, LI1/q;->d:I

    const-string v17, "Notes"

    move-object/from16 v20, v9

    move-object v9, v1

    move-object v1, v2

    move-object/from16 v18, v2

    move-object/from16 v2, v17

    move-object/from16 v17, v9

    move-object/from16 v6, v19

    move v9, v3

    move-object v3, v13

    move-object v13, v4

    move-object/from16 v4, v18

    move-object v9, v5

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_2

    return-object v7

    :cond_2
    move-object/from16 v0, v18

    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Learned explicit fact: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_3
    move-object/from16 v17, v1

    move-object v6, v3

    move-object v13, v4

    move-object/from16 v20, v9

    move-object v9, v5

    :goto_1
    const-string v0, "(?i).*\\b(?:my\\s+name\\s+is|call\\s+me|i\\s+am\\s+called|mera\\s+naam\\s+hai|mera\\s+naam)\\s+([a-zA-Z]+)(?:[.,!]|\\s+$|\\s+hai)?"

    invoke-static {v0, v6, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_4

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    int-to-char v2, v3

    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v2

    invoke-static {v12, v2}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v2, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v11, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_2
    move-object v5, v0

    goto :goto_3

    :cond_4
    const/4 v2, 0x1

    goto :goto_2

    :goto_3
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v0

    if-le v0, v2, :cond_6

    const-string v24, "boss"

    const-string v25, "you"

    const-string v22, "jarvis"

    const-string v23, "sir"

    const-string v26, "who"

    const-string v27, "not"

    filled-new-array/range {v22 .. v27}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v1, v15, v5, v1, v14}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    move-object/from16 v4, v17

    iget-object v0, v4, Lh1/o;->b:Ljava/lang/Object;

    check-cast v0, LJ1/b;

    invoke-virtual {v0, v5}, LJ1/b;->u(Ljava/lang/String;)V

    iget-object v0, v4, Lh1/o;->a:Ljava/lang/Object;

    check-cast v0, LI1/t;

    const-string v1, "User\'s preferred name is "

    invoke-virtual {v1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object v3, v6

    move-object/from16 v6, p0

    iput-object v5, v6, LI1/q;->b:Ljava/lang/String;

    const/4 v2, 0x2

    iput v2, v6, LI1/q;->d:I

    const-string v17, "Personal"

    const-string v18, "user_name"

    move-object/from16 v2, v17

    move-object/from16 v17, v10

    move-object v10, v3

    move-object/from16 v3, v18

    move-object/from16 v18, v11

    move-object v11, v4

    move-object v4, v5

    move-object/from16 v21, v5

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_5

    return-object v7

    :cond_5
    move-object/from16 v0, v21

    :goto_4
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Learned user name: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_5

    :cond_6
    move-object/from16 v18, v11

    move-object/from16 v11, v17

    move-object/from16 v17, v10

    move-object v10, v6

    move-object/from16 v6, p0

    :goto_5
    const-string v0, "(?i).*\\b(?:my\\s+birthday\\s+is|born\\s+on|my\\s+bday\\s+is)\\s+(?:on\\s+)?([a-zA-Z0-9\\s,]+?)(?:[.,!]|$|\\s+sir|\\s+jarvis)"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-nez v0, :cond_7

    const-string v0, "(?i).*\\b(?:mera\\s+)?(?:birthday|bday|janamdin)\\s+(?:hai\\s+)?([a-zA-Z0-9\\s]+?)(?:\\s+ko\\s+hai|\\s+ko|\\s+hai)?$"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-nez v0, :cond_7

    const-string v0, "(?i).*\\b([a-zA-Z0-9\\s]+?)\\s+(?:ko\\s+mera\\s+birthday\\s+hai|mera\\s+birthday\\s+hai).*"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    :cond_7
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "(?i)^(on|ko|hai)\\s+"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-static {v10, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "input"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    const-string v1, ""

    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "replaceAll(...)"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "(?i)\\s+(ko|hai|sir|jarvis|please)$"

    invoke-static {v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v3

    invoke-static {v10, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_9

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x3

    if-lt v1, v2, :cond_9

    const-string v1, "jarvis"

    const-string v2, "today"

    const-string v3, "sir"

    const-string v4, "tomorrow"

    const-string v5, "when"

    filled-new-array {v3, v1, v2, v4, v5}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v2, v15, v0, v2, v14}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    iget-object v1, v11, Lh1/o;->b:Ljava/lang/Object;

    check-cast v1, LJ1/b;

    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "key_user_birthday"

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v1, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast v1, LI1/t;

    iput-object v0, v6, LI1/q;->b:Ljava/lang/String;

    const/4 v2, 0x3

    iput v2, v6, LI1/q;->d:I

    const-string v2, "birthday"

    invoke-virtual {v1, v2, v6}, LI1/t;->a(Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v7, :cond_1

    return-object v7

    :goto_6
    iget-object v0, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast v0, LI1/t;

    const-string v1, "User\'s birthday is "

    invoke-static {v1, v5}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v5, v6, LI1/q;->b:Ljava/lang/String;

    const/4 v2, 0x4

    iput v2, v6, LI1/q;->d:I

    const-string v2, "Personal"

    const-string v3, "user_birthday"

    move-object v4, v5

    move-object/from16 v16, v5

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_8

    return-object v7

    :cond_8
    move-object/from16 v0, v16

    :goto_7
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Learned user\'s birthday: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_9
    const-string v0, "(?i).*\\b(?:i\\s+live\\s+in|i\\s+stay\\s+in|my\\s+hometown\\s+is|my\\s+city\\s+is|main\\s+rehta\\s+hoon|mera\\s+ghar\\s+hai)\\s+([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+me|\\s+mein)"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_a

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    int-to-char v2, v3

    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v2

    invoke-static {v12, v2}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v2, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v5, v18

    invoke-static {v5, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, v17

    invoke-static {v4, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_8
    move-object v3, v0

    goto :goto_9

    :cond_a
    move-object/from16 v4, v17

    move-object/from16 v5, v18

    goto :goto_8

    :goto_9
    invoke-static {v3}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v2, 0x2

    if-le v0, v2, :cond_d

    const-string v0, "here"

    const-string v1, "there"

    const-string v2, "home"

    move-object/from16 v17, v4

    const-string v4, "house"

    filled-new-array {v0, v1, v2, v4}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v1, v15, v3, v1, v14}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    iget-object v0, v11, Lh1/o;->b:Ljava/lang/Object;

    check-cast v0, LJ1/b;

    iget-object v0, v0, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-static {v3}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "key_user_location"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast v0, LI1/t;

    const-string v1, "User lives in "

    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v3, v6, LI1/q;->b:Ljava/lang/String;

    const/4 v2, 0x5

    iput v2, v6, LI1/q;->d:I

    const-string v2, "Personal"

    const-string v4, "user_location"

    move-object/from16 v16, v12

    const/4 v12, 0x2

    move-object/from16 v18, v3

    move-object v3, v4

    move-object/from16 v28, v17

    move-object/from16 v4, v18

    move-object/from16 v29, v5

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_b

    return-object v7

    :cond_b
    move-object/from16 v0, v18

    :goto_a
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Learned user location: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_c

    :cond_c
    move-object/from16 v29, v5

    move-object/from16 v16, v12

    move-object/from16 v28, v17

    :goto_b
    const/4 v12, 0x2

    goto :goto_c

    :cond_d
    move-object/from16 v28, v4

    move-object/from16 v29, v5

    move-object/from16 v16, v12

    move v12, v2

    goto :goto_c

    :cond_e
    move-object/from16 v28, v4

    move-object/from16 v29, v5

    move-object/from16 v16, v12

    goto :goto_b

    :cond_f
    move-object/from16 v16, v12

    move-object/from16 v28, v17

    move-object/from16 v29, v18

    goto :goto_b

    :goto_c
    const-string v0, "(?i).*\\b(?:i\\s+work\\s+as\\s+(?:a\\s+)?|i\\s+am\\s+a\\s+|my\\s+job\\s+is\\s+(?:a\\s+)?|mera\\s+kaam\\s+hai\\s+)([a-zA-Z\\s]+?)(?:[.,!]|$|\\s+engineer|\\s+developer|\\s+doctor)"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_11

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v0

    if-le v0, v12, :cond_11

    const-string v0, "person"

    const-string v1, "user"

    const-string v2, "human"

    const-string v3, "good"

    const-string v4, "bad"

    filled-new-array {v2, v0, v1, v3, v4}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v1, v15, v5, v1, v14}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    iget-object v0, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast v0, LI1/t;

    const-string v1, "User\'s profession/job is "

    invoke-virtual {v1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v5, v6, LI1/q;->b:Ljava/lang/String;

    const/4 v2, 0x6

    iput v2, v6, LI1/q;->d:I

    const-string v2, "Personal"

    const-string v3, "user_profession"

    move-object v4, v5

    move-object/from16 v17, v5

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_10

    return-object v7

    :cond_10
    move-object/from16 v0, v17

    :goto_d
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Learned user profession: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_11
    const-string v0, "(?i).*\\b(?:my\\s+favou?rite\\s+song\\s+is|i\\s+love\\s+the\\s+song|mera\\s+favou?rite\\s+gana\\s+hai|mera\\s+pasandida\\s+gana)\\s+([a-zA-Z0-9\\s]+?)(?:[.,!]|$|\\s+by|\\s+hai)"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_13

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-le v1, v12, :cond_13

    iget-object v1, v11, Lh1/o;->b:Ljava/lang/Object;

    check-cast v1, LJ1/b;

    iget-object v1, v1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "key_favorite_song"

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v1, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast v1, LI1/t;

    iput-object v0, v6, LI1/q;->b:Ljava/lang/String;

    const/4 v2, 0x7

    iput v2, v6, LI1/q;->d:I

    const-string v2, "favorite_song"

    invoke-virtual {v1, v2, v6}, LI1/t;->a(Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v7, :cond_0

    return-object v7

    :goto_e
    iget-object v0, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast v0, LI1/t;

    const-string v1, "User\'s favorite song is "

    invoke-static {v1, v5}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v5, v6, LI1/q;->b:Ljava/lang/String;

    const/16 v2, 0x8

    iput v2, v6, LI1/q;->d:I

    const-string v2, "Preferences"

    const-string v3, "favorite_song"

    move-object v4, v5

    move-object/from16 v17, v5

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_12

    return-object v7

    :cond_12
    move-object/from16 v0, v17

    :goto_f
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Learned user\'s favorite song: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_13
    const-string v0, "(?i).*\\b(?:my\\s+favou?rite\\s+app\\s+is|i\\s+use\\s+)([a-zA-Z0-9\\s]+?)(?:\\s+the\\s+most|\\s+app)?(?:[.,!]|$)?$"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_15

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_15

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v0

    if-le v0, v12, :cond_15

    const-string v0, "this"

    const-string v1, "phone"

    const-string v2, "internet"

    const-string v3, "device"

    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v1, v15, v5, v1, v14}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    iget-object v0, v11, Lh1/o;->b:Ljava/lang/Object;

    check-cast v0, LJ1/b;

    iget-object v0, v0, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-static {v5}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "key_favorite_app"

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast v0, LI1/t;

    const-string v1, "User\'s favorite app is "

    invoke-virtual {v1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v5, v6, LI1/q;->b:Ljava/lang/String;

    const/16 v2, 0x9

    iput v2, v6, LI1/q;->d:I

    const-string v2, "Preferences"

    const-string v3, "favorite_app"

    move-object v4, v5

    move-object/from16 v17, v5

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_14

    return-object v7

    :cond_14
    move-object/from16 v0, v17

    :goto_10
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Learned user\'s favorite app: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_15
    const-string v0, "(?i).*\\b([a-zA-Z0-9]+)\\s+is\\s+my\\s+(brother|sister|friend|best\\s+friend|mom|dad|father|mother|cousin|boss|wife|husband)[.,!]?$"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-nez v0, :cond_16

    const-string v0, "(?i).*\\b([a-zA-Z0-9]+)\\s+mera\\s+(bhai|dost|yaar|papa|mummy)[.,!]?$"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    :cond_16
    if-eqz v0, :cond_19

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ls2/d;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_17

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    int-to-char v3, v4

    invoke-static {v3}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v4, v16

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v3, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v4, v29

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v3, v28

    invoke-static {v3, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :cond_17
    move-object v5, v1

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    invoke-virtual {v0, v12}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v5}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_19

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x1

    if-le v0, v1, :cond_19

    const-string v23, "she"

    const-string v24, "this"

    const-string v21, "who"

    const-string v22, "he"

    const-string v25, "that"

    const-string v26, "it"

    filled-new-array/range {v21 .. v26}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v1, v15, v5, v1, v14}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    iget-object v0, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast v0, LI1/t;

    const-string v1, " is user\'s "

    invoke-static {v5, v1, v4}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "relation_"

    invoke-virtual {v2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v5, v6, LI1/q;->b:Ljava/lang/String;

    iput-object v4, v6, LI1/q;->c:Ljava/lang/String;

    const/16 v2, 0xa

    iput v2, v6, LI1/q;->d:I

    const-string v2, "Contacts"

    move-object v14, v4

    move-object v15, v5

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_18

    return-object v7

    :cond_18
    move-object v0, v14

    :goto_11
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Learned personal relationship: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v2, v20

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_12

    :cond_19
    move-object/from16 v2, v20

    :goto_12
    const-string v0, "(?i).*\\b(?:i\\s+love\\s+|i\\s+like\\s+|my\\s+favou?rite\\s+)([a-zA-Z0-9\\s]+?)\\s+(?:is|are)\\s+([a-zA-Z0-9\\s]+?)[.,!]?$"

    invoke-static {v0, v10, v8, v13}, LC1/a;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1, v8}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v0

    if-eqz v0, :cond_1b

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ls2/d;

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0}, Ls2/e;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ls2/d;

    invoke-virtual {v0, v12}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v8}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1b

    invoke-static {v10}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1b

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x19

    if-ge v0, v1, :cond_1b

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x28

    if-ge v0, v1, :cond_1b

    iget-object v0, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast v0, LI1/t;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "User\'s favorite "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x14

    invoke-static {v2, v8}, Ls2/j;->g1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "pref_"

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v8, v6, LI1/q;->b:Ljava/lang/String;

    iput-object v10, v6, LI1/q;->c:Ljava/lang/String;

    const/16 v2, 0xb

    iput v2, v6, LI1/q;->d:I

    const-string v2, "Preferences"

    move-object v4, v10

    move-object/from16 v5, p0

    invoke-virtual/range {v0 .. v5}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_1a

    return-object v7

    :cond_1a
    move-object v1, v8

    move-object v0, v10

    :goto_13
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Learned general preference: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " -> "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1b
    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
