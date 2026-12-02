.class public final LB1/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LB1/n;

.field public static volatile b:LB1/e;

.field public static final c:Lw2/v;

.field public static final d:Ll0/d;

.field public static final e:Lw2/v;

.field public static final f:Lw2/v;

.field public static volatile g:Z

.field public static final h:LB2/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LB1/n;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LB1/n;->a:LB1/n;

    const/4 v0, 0x0

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, LB1/n;->c:Lw2/v;

    new-instance v1, Ll0/d;

    const/16 v2, 0xb

    invoke-direct {v1, v2, v0}, Ll0/d;-><init>(ILjava/lang/Object;)V

    sput-object v1, LB1/n;->d:Ll0/d;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, LB1/n;->e:Lw2/v;

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v0}, Lw2/r;->b(Ljava/lang/Object;)Lw2/v;

    move-result-object v0

    sput-object v0, LB1/n;->f:Lw2/v;

    invoke-static {}, LB2/e;->a()LB2/d;

    move-result-object v0

    sput-object v0, LB1/n;->h:LB2/d;

    return-void
.end method

.method public static synthetic c(Ljava/lang/String;)V
    .locals 2

    sget-object v0, LB1/n;->a:LB1/n;

    const-string v1, "accessibility"

    invoke-virtual {v0, p0, v1}, LB1/n;->b(Ljava/lang/String;Ljava/lang/String;)LB1/e;

    return-void
.end method

.method public static f(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    const-string v0, "Open"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p0, "Expected app is confirmed in the foreground"

    goto :goto_0

    :cond_0
    const-string v0, "liked"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p0, "The liked-items list is identified"

    goto :goto_0

    :cond_1
    const-string v0, "process"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string p0, "Each processed item has a verified post-action state"

    goto :goto_0

    :cond_2
    const-string v0, "Scroll"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string p0, "Fresh content is observed or end evidence is established"

    goto :goto_0

    :cond_3
    const-string v0, "Search"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_4

    const-string p0, "The requested search query is visible in fresh results"

    goto :goto_0

    :cond_4
    const-string v0, "Select"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string p0, "One unambiguous requested track is selected"

    goto :goto_0

    :cond_5
    const-string v0, "playback"

    const/4 v2, 0x1

    invoke-static {p0, v0, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    const-string p0, "Requested track and active playback are visible"

    goto :goto_0

    :cond_6
    const-string v0, "Verify"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_7

    const-string p0, "The requested outcome has local evidence"

    goto :goto_0

    :cond_7
    const-string p0, "The expected result is visible in a fresh observation"

    :goto_0
    return-object p0
.end method

.method public static i()Z
    .locals 3

    sget-object v0, LB1/n;->b:LB1/e;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-boolean v0, v0, LB1/e;->J:Z

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    move v1, v2

    :cond_0
    return v1
.end method

.method public static j(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "goal"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toLowerCase(...)"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "\\s+"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v1, "compile(...)"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    const-string v0, " "

    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "replaceAll(...)"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public static l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "Verify playback"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto/16 :goto_0

    :cond_0
    const-string p0, "Confirm the requested track and active playback state are visible."

    goto/16 :goto_1

    :sswitch_1
    const-string v0, "Search for the requested track"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    const-string p0, "Search the exact requested title and inspect current results."

    goto :goto_1

    :sswitch_2
    const-string v0, "Understand goal"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_7

    const-string p0, "Classify the request and identify the requested outcome."

    goto :goto_1

    :sswitch_3
    const-string v0, "Open Instagram"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    const-string p0, "Bring Instagram to the foreground and confirm it is active."

    goto :goto_1

    :sswitch_4
    const-string v0, "Scroll and wait for more items"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    const-string p0, "Scroll only after visible matches are handled, then wait for fresh content."

    goto :goto_1

    :sswitch_5
    const-string v0, "Observe and process matching items"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto :goto_0

    :cond_4
    const-string p0, "Resolve each item from a fresh accessibility observation and verify each change."

    goto :goto_1

    :sswitch_6
    const-string v0, "Navigate to liked content"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto :goto_0

    :cond_5
    const-string p0, "Reach an identifiable liked-items list before changing items."

    goto :goto_1

    :sswitch_7
    const-string v0, "Select one unique match"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto :goto_0

    :cond_6
    const-string p0, "Select only a uniquely supported match; stop if results are ambiguous."

    goto :goto_1

    :sswitch_8
    const-string v0, "Open Spotify"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8

    :cond_7
    :goto_0
    const-string p0, "Execute and verify the user\'s request: "

    invoke-static {p0, p1}, Lt/a;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_1

    :cond_8
    const-string p0, "Bring Spotify to the foreground and confirm it is active."

    :goto_1
    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x7d82551c -> :sswitch_8
        -0x6bd3b54c -> :sswitch_7
        -0x47df0f30 -> :sswitch_6
        -0x3376ee45 -> :sswitch_5
        -0x26344f05 -> :sswitch_4
        0x1278695c -> :sswitch_3
        0x151aedd5 -> :sswitch_2
        0x33e9bc3b -> :sswitch_1
        0x6cd15dc2 -> :sswitch_0
    .end sparse-switch
.end method

.method public static m(Ljava/lang/String;)Ljava/util/List;
    .locals 8

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toLowerCase(...)"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "instagram"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "unlike"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "liked"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const-string v4, "Navigate to liked content"

    const-string v5, "Observe and process matching items"

    const-string v2, "Understand goal"

    const-string v3, "Open Instagram"

    const-string v6, "Scroll and wait for more items"

    const-string v7, "Verify list end and results"

    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    goto :goto_0

    :cond_1
    const-string v0, "spotify"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    const-string v2, "Understand goal"

    if-eqz v0, :cond_3

    const-string v0, "play"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "find"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "search"

    invoke-static {p0, v0, v1}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_3

    :cond_2
    const-string p0, "Open Spotify"

    const-string v0, "Search for the requested track"

    const-string v1, "Select one unique match"

    const-string v3, "Verify playback"

    filled-new-array {v2, p0, v0, v1, v3}, [Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    goto :goto_0

    :cond_3
    const-string p0, "Verify the resulting state"

    const-string v0, "Open or confirm the target app"

    const-string v1, "Perform the requested action"

    filled-new-array {v2, v0, v1, p0}, [Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    :goto_0
    return-object p0
.end method

.method public static n(LB1/e;)V
    .locals 26

    move-object/from16 v0, p0

    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v2

    goto :goto_1

    :cond_0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v3, v2

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->d:LB1/v;

    sget-object v5, LB1/v;->g:LB1/v;

    if-ne v4, v5, :cond_1

    add-int/lit8 v3, v3, 0x1

    if-ltz v3, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {}, LY1/j;->i0()V

    const/4 v0, 0x0

    throw v0

    :cond_3
    :goto_1
    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    :goto_2
    move/from16 v17, v2

    goto :goto_3

    :cond_4
    mul-int/lit8 v3, v3, 0x64

    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    div-int v2, v3, v1

    goto :goto_2

    :goto_3
    sget-object v1, LB1/n;->c:Lw2/v;

    iget-object v4, v0, LB1/e;->a:Ljava/lang/String;

    iget-object v5, v0, LB1/e;->b:Ljava/lang/String;

    iget-object v6, v0, LB1/e;->c:Ljava/lang/String;

    iget-object v7, v0, LB1/e;->i:Ljava/util/List;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-string v8, " \u2192 "

    const/4 v9, 0x0

    const/16 v12, 0x3e

    invoke-static/range {v7 .. v12}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v7

    iget-object v8, v0, LB1/e;->n:Ljava/lang/String;

    iget-object v2, v0, LB1/e;->m:Ljava/util/List;

    invoke-static {v2}, LY1/i;->E0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    iget-object v2, v0, LB1/e;->m:Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_5
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, LB1/u;

    iget-object v11, v11, LB1/u;->d:LB1/v;

    sget-object v12, LB1/v;->g:LB1/v;

    if-ne v11, v12, :cond_5

    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_6
    new-instance v10, Ljava/util/ArrayList;

    invoke-static {v3}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v10, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LB1/u;

    iget-object v3, v3, LB1/u;->b:Ljava/lang/String;

    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_7
    iget-object v2, v0, LB1/e;->m:Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_8
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, LB1/u;

    iget-object v12, v12, LB1/u;->d:LB1/v;

    sget-object v13, LB1/v;->g:LB1/v;

    if-eq v12, v13, :cond_8

    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_9
    new-instance v11, Ljava/util/ArrayList;

    invoke-static {v3}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v11, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LB1/u;

    iget-object v3, v3, LB1/u;->b:Ljava/lang/String;

    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_a
    iget-object v2, v0, LB1/e;->q:Ljava/util/Set;

    invoke-static {v2}, LY1/i;->G0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v12

    iget-object v13, v0, LB1/e;->v:Ljava/lang/String;

    iget-object v14, v0, LB1/e;->s:Ljava/lang/String;

    iget-object v15, v0, LB1/e;->t:Ljava/lang/String;

    iget-object v2, v0, LB1/e;->F:LB1/g;

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v16

    iget v2, v0, LB1/e;->y:I

    iget v3, v0, LB1/e;->o:I

    move-object/from16 v25, v1

    move/from16 v18, v2

    iget-wide v1, v0, LB1/e;->E:J

    move-wide/from16 v20, v1

    iget-boolean v1, v0, LB1/e;->J:Z

    iget-object v2, v0, LB1/e;->p:Ljava/lang/String;

    iget-object v0, v0, LB1/e;->G:Ljava/lang/String;

    move-object/from16 v24, v0

    new-instance v0, LB1/o;

    move/from16 v19, v3

    move-object v3, v0

    move/from16 v22, v1

    move-object/from16 v23, v2

    invoke-direct/range {v3 .. v24}, LB1/o;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIJZLjava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, v25

    invoke-virtual {v1, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    return-void
.end method

.method public static s(LB1/e;LB1/u;)V
    .locals 4

    iget-object v0, p0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LB1/u;

    iget-object v2, v2, LB1/u;->a:Ljava/lang/String;

    iget-object v3, p1, LB1/u;->a:Ljava/lang/String;

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, -0x1

    :goto_1
    if-ltz v1, :cond_2

    iget-object p0, p0, LB1/e;->m:Ljava/util/List;

    invoke-interface {p0, v1, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-void
.end method

.method public static t()V
    .locals 12

    sget-object v0, LB1/n;->b:LB1/e;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, v0, LB1/e;->J:Z

    sget-object v1, LB1/g;->o:LB1/g;

    iput-object v1, v0, LB1/e;->F:LB1/g;

    sget-object v1, LB1/n;->e:Lw2/v;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v1, LB1/n;->f:Lw2/v;

    invoke-virtual {v1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    const-wide/16 v4, 0x1

    add-long/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v2}, Lw2/v;->g(Ljava/lang/Object;)V

    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    invoke-static {v1}, LY1/j;->e0(Ljava/util/Collection;)Lp2/c;

    move-result-object v1

    invoke-virtual {v1}, Lp2/a;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    move-object v2, v1

    check-cast v2, Lp2/b;

    iget-boolean v2, v2, Lp2/b;->d:Z

    if-eqz v2, :cond_2

    move-object v2, v1

    check-cast v2, Lp2/b;

    invoke-virtual {v2}, Lp2/b;->a()I

    move-result v2

    iget-object v3, v0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LB1/u;

    sget-object v3, LB1/v;->g:LB1/v;

    sget-object v5, LB1/v;->j:LB1/v;

    filled-new-array {v3, v5}, [LB1/v;

    move-result-object v3

    invoke-static {v3}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v3

    iget-object v5, v4, LB1/u;->d:LB1/v;

    invoke-interface {v3, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    iget-object v3, v0, LB1/e;->m:Ljava/util/List;

    sget-object v5, LB1/v;->k:LB1/v;

    const/4 v9, 0x0

    const-string v10, "Task cancelled"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v11, 0x3f7

    invoke-static/range {v4 .. v11}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object v4

    invoke-interface {v3, v2, v4}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    sget-object v1, LB1/s;->a:LB2/d;

    invoke-static {}, LB1/s;->a()V

    invoke-static {v0}, LB1/n;->n(LB1/e;)V

    iget-object v0, v0, LB1/e;->a:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Task "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " cancellation requested"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "AgentTaskEngine"

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public static y(LB1/e;)V
    .locals 11

    iget-object v0, p0, LB1/e;->n:Ljava/lang/String;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->d:LB1/v;

    sget-object v5, LB1/v;->g:LB1/v;

    if-ne v4, v5, :cond_1

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v0}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LB1/u;

    iget-object v3, v3, LB1/u;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-static {v2}, LY1/i;->G0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LB1/u;

    sget-object v4, LB1/v;->b:LB1/v;

    sget-object v5, LB1/v;->c:LB1/v;

    filled-new-array {v4, v5}, [LB1/v;

    move-result-object v4

    invoke-static {v4}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v4

    iget-object v5, v3, LB1/u;->d:LB1/v;

    invoke-interface {v4, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    iget-object v3, v3, LB1/u;->e:Ljava/util/List;

    if-eqz v3, :cond_5

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_3

    :cond_5
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_2

    :cond_7
    const/4 v2, 0x0

    :cond_8
    :goto_3
    move-object v3, v2

    check-cast v3, LB1/u;

    if-nez v3, :cond_9

    return-void

    :cond_9
    sget-object v4, LB1/v;->d:LB1/v;

    iget-object v0, v3, LB1/u;->i:Ljava/lang/Long;

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    goto :goto_4

    :cond_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    :goto_4
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v10, 0x6f7

    invoke-static/range {v3 .. v10}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object v0

    invoke-static {p0, v0}, LB1/n;->s(LB1/e;LB1/u;)V

    iget-object v1, v0, LB1/u;->a:Ljava/lang/String;

    iput-object v1, p0, LB1/e;->n:Ljava/lang/String;

    iget-object v0, v0, LB1/u;->b:Ljava/lang/String;

    iput-object v0, p0, LB1/e;->j:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ld2/c;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, LB1/i;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LB1/i;

    iget v1, v0, LB1/i;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LB1/i;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, LB1/i;

    invoke-direct {v0, p0, p1}, LB1/i;-><init>(LB1/n;Ld2/c;)V

    :goto_0
    iget-object p1, v0, LB1/i;->c:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, LB1/i;->e:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v2, v0, LB1/i;->b:LB1/n;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object v2, p0

    :cond_3
    :goto_1
    sget-object p1, LB1/n;->e:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LB1/n;->i()Z

    move-result p1

    if-nez p1, :cond_4

    sget-object p1, LB1/n;->f:Lw2/v;

    invoke-virtual {p1}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    move-result-wide v4

    new-instance v6, LB1/j;

    const/4 v7, 0x0

    invoke-direct {v6, v4, v5, v7}, LB1/j;-><init>(JLb2/d;)V

    iput-object v2, v0, LB1/i;->b:LB1/n;

    iput v3, v0, LB1/i;->e:I

    invoke-static {p1, v6, v0}, Lw2/r;->e(Lw2/t;Lk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_4
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LB1/n;->i()Z

    move-result p1

    xor-int/2addr p1, v3

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final declared-synchronized b(Ljava/lang/String;Ljava/lang/String;)LB1/e;
    .locals 22

    move-object/from16 v0, p1

    const/4 v9, 0x1

    monitor-enter p0

    :try_start_0
    const-string v1, "goal"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v1, "scope"

    move-object/from16 v6, p2

    invoke-static {v1, v6}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v1, LB1/n;->b:LB1/e;

    if-eqz v1, :cond_1

    sget-object v2, LB1/g;->m:LB1/g;

    sget-object v3, LB1/g;->n:LB1/g;

    sget-object v4, LB1/g;->o:LB1/g;

    filled-new-array {v2, v3, v4}, [LB1/g;

    move-result-object v2

    invoke-static {v2}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    iget-object v3, v1, LB1/e;->F:LB1/g;

    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-static/range {p1 .. p1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, v1, LB1/e;->c:Ljava/lang/String;

    invoke-static/range {p1 .. p1}, LB1/n;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_b

    :cond_0
    :goto_0
    monitor-exit p0

    return-object v1

    :cond_1
    :try_start_1
    sget-object v1, LB1/s;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v10, 0x0

    invoke-virtual {v1, v10}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    sget-object v1, LB1/s;->c:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    move-result-wide v7

    invoke-static/range {p1 .. p1}, LB1/n;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    sget-object v1, LB1/t;->f:Ljava/util/List;

    invoke-static/range {p1 .. p1}, LK2/l;->a0(Ljava/lang/String;)LB1/t;

    move-result-object v1

    iget-boolean v1, v1, LB1/t;->b:Z

    if-eqz v1, :cond_2

    sget-object v1, LB1/h;->c:LB1/h;

    :goto_1
    move-object v5, v1

    goto :goto_3

    :cond_2
    const-string v11, "search"

    const-string v12, "find"

    const-string v13, "look for"

    const-string v14, "find me"

    const-string v15, "dhoondh"

    const-string v16, "dhundo"

    const-string v17, "talaash"

    filled-new-array/range {v11 .. v17}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_2

    :cond_3
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v4, v2, v10}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_4

    sget-object v1, LB1/h;->d:LB1/h;

    goto :goto_1

    :cond_5
    :goto_2
    sget-object v1, LB1/h;->b:LB1/h;

    goto :goto_1

    :goto_3
    new-instance v11, LB1/e;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v1, "toString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v1, v11

    move-object/from16 v3, p1

    move-object/from16 v6, p2

    invoke-direct/range {v1 .. v8}, LB1/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LB1/h;Ljava/lang/String;J)V

    invoke-static/range {p1 .. p1}, LB1/n;->m(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    iget-object v2, v11, LB1/e;->i:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v3, v10

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v5, v3, 0x1

    const/4 v6, 0x0

    if-ltz v3, :cond_b

    move-object v13, v4

    check-cast v13, Ljava/lang/String;

    iget-object v4, v11, LB1/e;->m:Ljava/util/List;

    new-instance v7, LB1/u;

    invoke-static {v13, v0}, LB1/n;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    if-nez v3, :cond_6

    sget-object v8, LB1/v;->g:LB1/v;

    :goto_5
    move-object v15, v8

    goto :goto_6

    :cond_6
    sget-object v8, LB1/v;->b:LB1/v;

    goto :goto_5

    :goto_6
    if-nez v3, :cond_7

    sget-object v8, LY1/r;->b:LY1/r;

    :goto_7
    move-object/from16 v16, v8

    goto :goto_8

    :cond_7
    iget-object v8, v11, LB1/e;->m:Ljava/util/List;

    add-int/lit8 v12, v3, -0x1

    invoke-interface {v8, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LB1/u;

    iget-object v8, v8, LB1/u;->a:Ljava/lang/String;

    invoke-static {v8}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    goto :goto_7

    :goto_8
    invoke-static {v13}, LB1/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    if-nez v3, :cond_8

    const-string v8, "Goal parsed and task scope classified"

    move-object/from16 v18, v8

    goto :goto_9

    :cond_8
    move-object/from16 v18, v6

    :goto_9
    if-nez v3, :cond_9

    iget-wide v9, v11, LB1/e;->D:J

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    move-object/from16 v19, v9

    goto :goto_a

    :cond_9
    move-object/from16 v19, v6

    :goto_a
    if-nez v3, :cond_a

    iget-wide v9, v11, LB1/e;->D:J

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    :cond_a
    move-object/from16 v20, v6

    const/16 v21, 0x481

    move-object v12, v7

    invoke-direct/range {v12 .. v21}, LB1/u;-><init>(Ljava/lang/String;Ljava/lang/String;LB1/v;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;I)V

    invoke-interface {v4, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move v3, v5

    const/4 v9, 0x1

    const/4 v10, 0x0

    goto :goto_4

    :cond_b
    invoke-static {}, LY1/j;->j0()V

    throw v6

    :cond_c
    iget-object v0, v11, LB1/e;->k:Ljava/util/List;

    invoke-static {v1}, LY1/i;->q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_d

    const-string v2, ""

    :cond_d
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    iget-object v0, v11, LB1/e;->l:Ljava/util/List;

    const/4 v2, 0x1

    invoke-static {v1, v2}, LY1/i;->o0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    sput-object v11, LB1/n;->b:LB1/e;

    sget-object v0, LB1/n;->e:Lw2/v;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    const/4 v0, 0x0

    sput-boolean v0, LB1/n;->g:Z

    invoke-static {v11}, LB1/n;->y(LB1/e;)V

    invoke-static {v11}, LB1/n;->n(LB1/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v11

    :goto_b
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final declared-synchronized d(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 12

    monitor-enter p0

    :try_start_0
    const-string v0, "result"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, LB1/n;->b:LB1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->b:Ljava/lang/String;

    invoke-static {v4, p1}, Ls2/r;->z0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_2
    move-object v2, v3

    :goto_0
    move-object p1, v2

    check-cast p1, LB1/u;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez p1, :cond_3

    monitor-exit p0

    return-void

    :cond_3
    if-nez p3, :cond_4

    :try_start_2
    sget-object v5, LB1/v;->h:LB1/v;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v11, 0x3b7

    const/4 v7, 0x0

    move-object v4, p1

    move-object v6, p2

    move-object v10, p2

    invoke-static/range {v4 .. v11}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object p1

    invoke-static {v0, p1}, LB1/n;->s(LB1/e;LB1/u;)V

    iget p1, v0, LB1/e;->o:I

    add-int/lit8 p1, p1, 0x1

    iput p1, v0, LB1/e;->o:I

    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :cond_4
    :try_start_3
    iget-object p3, v0, LB1/e;->m:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_5
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->d:LB1/v;

    sget-object v5, LB1/v;->g:LB1/v;

    if-ne v4, v5, :cond_5

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    new-instance p3, Ljava/util/ArrayList;

    invoke-static {v1}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {p3, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LB1/u;

    iget-object v2, v2, LB1/u;->a:Ljava/lang/String;

    invoke-virtual {p3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    invoke-static {p3}, LY1/i;->G0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p3

    iget-object v1, p1, LB1/u;->e:Ljava/util/List;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_8

    goto :goto_3

    :cond_8
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {p3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-nez v2, :cond_9

    monitor-exit p0

    return-void

    :cond_a
    :goto_3
    :try_start_4
    sget-object v5, LB1/v;->g:LB1/v;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/16 v11, 0x1b7

    const/4 v7, 0x0

    move-object v4, p1

    move-object v6, p2

    invoke-static/range {v4 .. v11}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object p2

    invoke-static {v0, p2}, LB1/n;->s(LB1/e;LB1/u;)V

    iget-object p2, v0, LB1/e;->k:Ljava/util/List;

    iget-object p3, p1, LB1/u;->b:Ljava/lang/String;

    invoke-interface {p2, p3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_b

    iget-object p2, v0, LB1/e;->k:Ljava/util/List;

    iget-object p3, p1, LB1/u;->b:Ljava/lang/String;

    invoke-interface {p2, p3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_b
    iget-object p2, v0, LB1/e;->l:Ljava/util/List;

    iget-object p3, p1, LB1/u;->b:Ljava/lang/String;

    invoke-interface {p2, p3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    iget-object p2, v0, LB1/e;->n:Ljava/lang/String;

    iget-object p1, p1, LB1/u;->a:Ljava/lang/String;

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_c

    iput-object v3, v0, LB1/e;->n:Ljava/lang/String;

    :cond_c
    invoke-static {v0}, LB1/n;->y(LB1/e;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, v0, LB1/e;->E:J

    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit p0

    return-void

    :goto_4
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public final e(Ljava/lang/String;Lk2/l;Ld2/c;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p3, LB1/k;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LB1/k;

    iget v1, v0, LB1/k;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LB1/k;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LB1/k;

    invoke-direct {v0, p0, p3}, LB1/k;-><init>(LB1/n;Ld2/c;)V

    :goto_0
    iget-object p3, v0, LB1/k;->f:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, LB1/k;->h:I

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LB1/k;->d:Ljava/lang/Object;

    check-cast p1, LB1/e;

    iget-object p2, v0, LB1/k;->c:Ljava/lang/String;

    iget-object v0, v0, LB1/k;->b:LB1/n;

    invoke-static {p3}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LB1/k;->e:LB1/e;

    iget-object p2, v0, LB1/k;->d:Ljava/lang/Object;

    check-cast p2, Lk2/l;

    iget-object v2, v0, LB1/k;->c:Ljava/lang/String;

    iget-object v7, v0, LB1/k;->b:LB1/n;

    invoke-static {p3}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {p3}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p3, LB1/n;->b:LB1/e;

    if-eqz p3, :cond_4

    iget-boolean v2, p3, LB1/e;->J:Z

    if-ne v2, v5, :cond_4

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_4
    if-eqz p3, :cond_5

    iget-object v2, p3, LB1/e;->F:LB1/g;

    goto :goto_1

    :cond_5
    move-object v2, v6

    :goto_1
    sget-object v7, LB1/g;->l:LB1/g;

    if-ne v2, v7, :cond_6

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_6
    iput-object p0, v0, LB1/k;->b:LB1/n;

    iput-object p1, v0, LB1/k;->c:Ljava/lang/String;

    iput-object p2, v0, LB1/k;->d:Ljava/lang/Object;

    iput-object p3, v0, LB1/k;->e:LB1/e;

    iput v5, v0, LB1/k;->h:I

    invoke-virtual {p0, v0}, LB1/n;->a(Ld2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_7

    return-object v1

    :cond_7
    move-object v7, p0

    move-object v11, v2

    move-object v2, p1

    move-object p1, p3

    move-object p3, v11

    :goto_2
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-nez p3, :cond_8

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_8
    if-eqz p1, :cond_c

    sget-boolean p3, LB1/n;->g:Z

    if-eqz p3, :cond_c

    iget-object p3, p1, LB1/e;->w:LB1/p;

    sget-object v8, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    sget-object v8, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->y:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    if-eqz v8, :cond_9

    invoke-virtual {v8}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v8

    goto :goto_3

    :cond_9
    move-object v8, v6

    :goto_3
    if-nez v8, :cond_a

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_a
    invoke-static {v8}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v9

    invoke-virtual {v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v8

    if-eqz v8, :cond_b

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    goto :goto_4

    :cond_b
    move-object v8, v6

    :goto_4
    const-string v10, "Fresh accessibility observation after resume"

    invoke-virtual {v7, v9, v8, v10}, LB1/n;->k(LB1/p;Ljava/lang/String;Ljava/lang/String;)V

    sput-boolean v4, LB1/n;->g:Z

    if-eqz p3, :cond_c

    invoke-virtual {v9, p3}, LB1/p;->c(LB1/p;)Z

    move-result p3

    if-nez p3, :cond_c

    iput-object v2, p1, LB1/e;->s:Ljava/lang/String;

    const-string p2, "Action rejected because the UI changed while paused; target must be resolved again from the fresh screen"

    iput-object p2, p1, LB1/e;->t:Ljava/lang/String;

    iput-boolean v4, p1, LB1/e;->u:Z

    sget-object p2, LB1/g;->i:LB1/g;

    iput-object p2, p1, LB1/e;->F:LB1/g;

    iget p2, p1, LB1/e;->o:I

    add-int/2addr p2, v5

    iput p2, p1, LB1/e;->o:I

    invoke-static {p1}, LB1/n;->n(LB1/e;)V

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_c
    if-eqz p1, :cond_d

    sget-object p3, LB1/g;->m:LB1/g;

    sget-object v8, LB1/g;->n:LB1/g;

    sget-object v9, LB1/g;->o:LB1/g;

    filled-new-array {p3, v8, v9}, [LB1/g;

    move-result-object p3

    invoke-static {p3}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p3

    iget-object v8, p1, LB1/e;->F:LB1/g;

    invoke-interface {p3, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_d

    sget-object p3, LB1/g;->f:LB1/g;

    iput-object p3, p1, LB1/e;->F:LB1/g;

    :cond_d
    sget-object p3, LB1/s;->a:LB2/d;

    if-eqz p1, :cond_e

    iget-wide v8, p1, LB1/e;->f:J

    new-instance p3, Ljava/lang/Long;

    invoke-direct {p3, v8, v9}, Ljava/lang/Long;-><init>(J)V

    goto :goto_5

    :cond_e
    move-object p3, v6

    :goto_5
    new-instance v8, LB1/l;

    invoke-direct {v8, p2, v6}, LB1/l;-><init>(Lk2/l;Lb2/d;)V

    iput-object v7, v0, LB1/k;->b:LB1/n;

    iput-object v2, v0, LB1/k;->c:Ljava/lang/String;

    iput-object p1, v0, LB1/k;->d:Ljava/lang/Object;

    iput-object v6, v0, LB1/k;->e:LB1/e;

    iput v3, v0, LB1/k;->h:I

    invoke-static {v2, p3, v8, v0}, LB1/s;->b(Ljava/lang/String;Ljava/lang/Long;Lk2/l;Ld2/c;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_f

    return-object v1

    :cond_f
    move-object p2, v2

    move-object v0, v7

    :goto_6
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p3, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_12

    if-eqz p1, :cond_12

    iget-boolean v1, p1, LB1/e;->J:Z

    if-nez v1, :cond_12

    monitor-enter v0

    :try_start_0
    sget-object v1, LB1/n;->b:LB1/e;

    if-eqz v1, :cond_11

    iget-object v2, v1, LB1/e;->a:Ljava/lang/String;

    iget-object v3, p1, LB1/e;->a:Ljava/lang/String;

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    goto :goto_7

    :cond_10
    move-object v1, v6

    :goto_7
    if-eqz v1, :cond_11

    iget v2, v1, LB1/e;->C:I

    add-int/2addr v2, v5

    iput v2, v1, LB1/e;->C:I

    iput-object p2, v1, LB1/e;->s:Ljava/lang/String;

    const-string p2, "UI mutation was rejected, cancelled, or failed before verification"

    iput-object p2, v1, LB1/e;->t:Ljava/lang/String;

    iput-boolean v4, v1, LB1/e;->u:Z

    sget-object p2, LB1/g;->j:LB1/g;

    iput-object p2, v1, LB1/e;->F:LB1/g;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_8

    :catchall_0
    move-exception p1

    goto :goto_9

    :cond_11
    :goto_8
    monitor-exit v0

    goto :goto_a

    :goto_9
    monitor-exit v0

    throw p1

    :cond_12
    :goto_a
    monitor-enter v0

    if-eqz p1, :cond_14

    :try_start_1
    sget-object p2, LB1/n;->b:LB1/e;

    if-eqz p2, :cond_13

    iget-object v6, p2, LB1/e;->a:Ljava/lang/String;

    :cond_13
    iget-object p2, p1, LB1/e;->a:Ljava/lang/String;

    invoke-static {v6, p2}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_14

    invoke-static {p1}, LB1/n;->n(LB1/e;)V

    goto :goto_b

    :catchall_1
    move-exception p1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw p1

    :cond_14
    :goto_b
    monitor-exit v0

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final declared-synchronized g(Ljava/lang/String;Z)V
    .locals 11

    monitor-enter p0

    :try_start_0
    const-string v0, "reason"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, LB1/n;->b:LB1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LB1/u;

    iget-object v3, v3, LB1/u;->a:Ljava/lang/String;

    iget-object v4, v0, LB1/e;->n:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_2
    const/4 v2, 0x0

    :goto_0
    move-object v3, v2

    check-cast v3, LB1/u;

    if-eqz v3, :cond_4

    iget-object v1, v3, LB1/u;->d:LB1/v;

    sget-object v2, LB1/v;->g:LB1/v;

    if-eq v1, v2, :cond_4

    if-eqz p2, :cond_3

    sget-object v1, LB1/v;->i:LB1/v;

    :goto_1
    move-object v4, v1

    goto :goto_2

    :cond_3
    sget-object v1, LB1/v;->h:LB1/v;

    goto :goto_1

    :goto_2
    iget v1, v3, LB1/u;->h:I

    add-int/lit8 v6, v1, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v10, 0x377

    const/4 v5, 0x0

    move-object v9, p1

    invoke-static/range {v3 .. v10}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object v1

    invoke-static {v0, v1}, LB1/n;->s(LB1/e;LB1/u;)V

    :cond_4
    iget v1, v0, LB1/e;->y:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, LB1/e;->y:I

    iget v1, v0, LB1/e;->o:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, LB1/e;->o:I

    iput-object p1, v0, LB1/e;->G:Ljava/lang/String;

    if-eqz p2, :cond_5

    sget-object p1, LB1/g;->l:LB1/g;

    goto :goto_3

    :cond_5
    sget-object p1, LB1/g;->j:LB1/g;

    :goto_3
    iput-object p1, v0, LB1/e;->F:LB1/g;

    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :goto_4
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final declared-synchronized h(LB1/g;Ljava/lang/String;)Z
    .locals 15

    move-object/from16 v0, p1

    const-string v1, "Completion rejected: local goal evidence is "

    monitor-enter p0

    :try_start_0
    sget-object v2, LB1/n;->b:LB1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v3, 0x0

    if-nez v2, :cond_0

    monitor-exit p0

    return v3

    :cond_0
    :try_start_1
    iget-object v4, v2, LB1/e;->d:LB1/h;

    sget-object v5, LB1/h;->c:LB1/h;

    const/4 v6, 0x1

    if-ne v4, v5, :cond_1

    iget-object v4, v2, LB1/e;->H:LB1/d;

    sget-object v5, LB1/d;->e:LB1/d;

    if-ne v4, v5, :cond_1

    iget-object v4, v2, LB1/e;->r:Ljava/util/Set;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_1

    move v4, v6

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_5

    :cond_1
    move v4, v3

    :goto_0
    sget-object v5, LB1/g;->m:LB1/g;

    if-ne v0, v5, :cond_2

    iget-object v7, v2, LB1/e;->H:LB1/d;

    sget-object v8, LB1/d;->c:LB1/d;

    if-eq v7, v8, :cond_2

    if-nez v4, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v2, LB1/e;->G:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return v3

    :cond_2
    :try_start_2
    iput-object v0, v2, LB1/e;->F:LB1/g;

    move-object/from16 v1, p2

    iput-object v1, v2, LB1/e;->G:Ljava/lang/String;

    if-ne v0, v5, :cond_5

    iget-object v0, v2, LB1/e;->I:Ljava/lang/String;

    iput-object v0, v2, LB1/e;->p:Ljava/lang/String;

    iget-object v0, v2, LB1/e;->m:Ljava/util/List;

    invoke-static {v0}, LY1/j;->e0(Ljava/util/Collection;)Lp2/c;

    move-result-object v0

    invoke-virtual {v0}, Lp2/a;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_1
    move-object v1, v0

    check-cast v1, Lp2/b;

    iget-boolean v1, v1, Lp2/b;->d:Z

    if-eqz v1, :cond_a

    move-object v1, v0

    check-cast v1, Lp2/b;

    invoke-virtual {v1}, Lp2/b;->a()I

    move-result v1

    iget-object v3, v2, LB1/e;->m:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LB1/u;

    iget-object v4, v3, LB1/u;->d:LB1/v;

    sget-object v5, LB1/v;->d:LB1/v;

    if-eq v4, v5, :cond_4

    sget-object v5, LB1/v;->f:LB1/v;

    if-ne v4, v5, :cond_3

    :cond_4
    iget-object v4, v2, LB1/e;->m:Ljava/util/List;

    sget-object v8, LB1/v;->g:LB1/v;

    iget-object v9, v2, LB1/e;->I:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/16 v14, 0x5b7

    const/4 v10, 0x0

    move-object v7, v3

    invoke-static/range {v7 .. v14}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object v5

    invoke-interface {v4, v1, v5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v2, LB1/e;->k:Ljava/util/List;

    iget-object v4, v3, LB1/u;->b:Ljava/lang/String;

    invoke-interface {v1, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, v2, LB1/e;->k:Ljava/util/List;

    iget-object v3, v3, LB1/u;->b:Ljava/lang/String;

    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    sget-object v3, LB1/g;->n:LB1/g;

    if-eq v0, v3, :cond_6

    sget-object v3, LB1/g;->l:LB1/g;

    if-ne v0, v3, :cond_a

    :cond_6
    iget-object v3, v2, LB1/e;->m:Ljava/util/List;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LB1/u;

    sget-object v7, LB1/v;->g:LB1/v;

    sget-object v8, LB1/v;->k:LB1/v;

    filled-new-array {v7, v8}, [LB1/v;

    move-result-object v7

    invoke-static {v7}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v7

    iget-object v5, v5, LB1/u;->d:LB1/v;

    invoke-interface {v7, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    goto :goto_2

    :cond_8
    const/4 v4, 0x0

    :goto_2
    move-object v7, v4

    check-cast v7, LB1/u;

    if-eqz v7, :cond_a

    sget-object v3, LB1/g;->l:LB1/g;

    if-ne v0, v3, :cond_9

    sget-object v0, LB1/v;->i:LB1/v;

    :goto_3
    move-object v8, v0

    goto :goto_4

    :cond_9
    sget-object v0, LB1/v;->j:LB1/v;

    goto :goto_3

    :goto_4
    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v14, 0x3f7

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object/from16 v13, p2

    invoke-static/range {v7 .. v14}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object v0

    invoke-static {v2, v0}, LB1/n;->s(LB1/e;LB1/u;)V

    :cond_a
    invoke-static {v2}, LB1/n;->n(LB1/e;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return v6

    :goto_5
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method public final declared-synchronized k(LB1/p;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    sget-object v0, LB1/n;->b:LB1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v1, v0, LB1/e;->w:LB1/p;

    iput-object v1, v0, LB1/e;->x:LB1/p;

    iput-object p1, v0, LB1/e;->w:LB1/p;

    iput-object p2, v0, LB1/e;->g:Ljava/lang/String;

    iput-object p3, v0, LB1/e;->v:Ljava/lang/String;

    if-eqz p1, :cond_1

    if-eqz v1, :cond_1

    invoke-virtual {v1, p1}, LB1/p;->c(LB1/p;)Z

    move-result p1

    if-nez p1, :cond_1

    const/4 p1, 0x0

    iput p1, v0, LB1/e;->B:I

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, v0, LB1/e;->E:J

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final declared-synchronized o(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "action"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "result"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, LB1/n;->b:LB1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iput-object p1, v0, LB1/e;->s:Ljava/lang/String;

    iput-object p2, v0, LB1/e;->t:Ljava/lang/String;

    iput-boolean p3, v0, LB1/e;->u:Z

    if-eqz p3, :cond_1

    const/4 p1, 0x0

    iput p1, v0, LB1/e;->C:I

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, v0, LB1/e;->E:J

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    iget p1, v0, LB1/e;->C:I

    add-int/lit8 p1, p1, 0x1

    iput p1, v0, LB1/e;->C:I

    :goto_0
    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final declared-synchronized p(LB1/d;Ljava/lang/String;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    const-string v0, "detail"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, LB1/n;->b:LB1/e;

    if-eqz v0, :cond_2

    iput-object p1, v0, LB1/e;->H:LB1/d;

    iput-object p2, v0, LB1/e;->I:Ljava/lang/String;

    sget-object v1, LB1/d;->c:LB1/d;

    if-eq p1, v1, :cond_1

    sget-object v1, LB1/d;->e:LB1/d;

    if-ne p1, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    iput-object p2, v0, LB1/e;->p:Ljava/lang/String;

    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized q(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 14

    move-object v0, p1

    move/from16 v1, p3

    monitor-enter p0

    :try_start_0
    const-string v2, "action"

    invoke-static {v2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v2, LB1/n;->b:LB1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iput-object v0, v2, LB1/e;->s:Ljava/lang/String;

    move-object/from16 v9, p2

    iput-object v9, v2, LB1/e;->t:Ljava/lang/String;

    iput-boolean v1, v2, LB1/e;->u:Z

    iget-object v3, v2, LB1/e;->m:Ljava/util/List;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v11, 0x0

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LB1/u;

    iget-object v5, v5, LB1/u;->a:Ljava/lang/String;

    iget-object v6, v2, LB1/e;->n:Ljava/lang/String;

    invoke-static {v5, v6}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_2
    move-object v4, v11

    :goto_0
    move-object v12, v4

    check-cast v12, LB1/u;

    if-nez v12, :cond_3

    invoke-static {v2}, LB1/n;->n(LB1/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :cond_3
    :try_start_2
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v4, "toLowerCase(...)"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v4, v12, LB1/u;->b:Ljava/lang/String;

    invoke-virtual {v4, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "toLowerCase(...)"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "open_app"

    const/4 v5, 0x0

    invoke-static {v0, v4, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    const/4 v13, 0x1

    if-eqz v4, :cond_5

    const-string v0, "open"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "foreground"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_4
    :goto_1
    move v5, v13

    goto/16 :goto_3

    :cond_5
    const-string v4, "search"

    invoke-static {v0, v4, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-nez v4, :cond_9

    const-string v4, "type_text"

    invoke-static {v0, v4, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_2

    :cond_6
    const-string v4, "scroll"

    invoke-static {v0, v4, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_7

    const-string v0, "scroll"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "load"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_1

    :cond_7
    const-string v4, "click"

    invoke-static {v0, v4, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_8

    const-string v0, "navigate"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "select"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "perform"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "unlike"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_1

    :cond_8
    const-string v4, "task_completed"

    invoke-static {v0, v4, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    const-string v0, "verify"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "finish"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_1

    :cond_9
    :goto_2
    const-string v0, "search"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "find"

    invoke-static {v3, v0, v5}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_1

    :cond_a
    :goto_3
    if-eqz v5, :cond_c

    if-eqz v1, :cond_c

    sget-object v4, LB1/v;->g:LB1/v;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    const/4 v7, 0x0

    const/4 v0, 0x0

    const/16 v10, 0x1b7

    const/4 v6, 0x0

    move-object v3, v12

    move-object/from16 v5, p2

    move-object v9, v0

    invoke-static/range {v3 .. v10}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object v0

    invoke-static {v2, v0}, LB1/n;->s(LB1/e;LB1/u;)V

    iget-object v0, v2, LB1/e;->k:Ljava/util/List;

    iget-object v1, v12, LB1/u;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    iget-object v0, v2, LB1/e;->k:Ljava/util/List;

    iget-object v1, v12, LB1/u;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_b
    iget-object v0, v2, LB1/e;->l:Ljava/util/List;

    iget-object v1, v12, LB1/u;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    iput-object v11, v2, LB1/e;->n:Ljava/lang/String;

    invoke-static {v2}, LB1/n;->y(LB1/e;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, v2, LB1/e;->E:J

    goto :goto_6

    :cond_c
    if-eqz v5, :cond_f

    if-nez v1, :cond_f

    iget v0, v12, LB1/u;->h:I

    add-int/2addr v0, v13

    const/4 v1, 0x3

    if-lt v0, v1, :cond_d

    sget-object v3, LB1/v;->i:LB1/v;

    :goto_4
    move-object v4, v3

    goto :goto_5

    :cond_d
    sget-object v3, LB1/v;->h:LB1/v;

    goto :goto_4

    :goto_5
    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v10, 0x377

    const/4 v5, 0x0

    move-object v3, v12

    move v6, v0

    move-object/from16 v9, p2

    invoke-static/range {v3 .. v10}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object v3

    invoke-static {v2, v3}, LB1/n;->s(LB1/e;LB1/u;)V

    iget v3, v2, LB1/e;->y:I

    add-int/2addr v3, v13

    iput v3, v2, LB1/e;->y:I

    if-lt v0, v1, :cond_e

    sget-object v0, LB1/g;->l:LB1/g;

    iput-object v0, v2, LB1/e;->F:LB1/g;

    goto :goto_6

    :cond_e
    iget v0, v2, LB1/e;->o:I

    add-int/2addr v0, v13

    iput v0, v2, LB1/e;->o:I

    :cond_f
    :goto_6
    invoke-static {v2}, LB1/n;->n(LB1/e;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :goto_7
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method public final declared-synchronized r(Ljava/util/List;)V
    .locals 18

    monitor-enter p0

    :try_start_0
    sget-object v0, LB1/n;->b:LB1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->d:LB1/v;

    sget-object v5, LB1/v;->g:LB1/v;

    if-ne v4, v5, :cond_1

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_d

    :cond_2
    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v2}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->b:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-static {v1}, LY1/i;->G0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v2}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LB1/u;

    iget-object v5, v5, LB1/u;->b:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_5
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Ljava/lang/String;

    invoke-interface {v1, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_5

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_6
    invoke-static {v3, v4}, LY1/i;->w0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1}, LY1/i;->n0(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v1

    iget-object v3, v0, LB1/e;->i:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->clear()V

    iget-object v3, v0, LB1/e;->i:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object v3, v0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->clear()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v3, 0x0

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v6, v3, 0x1

    if-ltz v3, :cond_e

    move-object v8, v4

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, LB1/u;

    iget-object v9, v9, LB1/u;->b:Ljava/lang/String;

    invoke-static {v9, v8}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    goto :goto_5

    :cond_8
    move-object v7, v5

    :goto_5
    check-cast v7, LB1/u;

    iget-object v4, v0, LB1/e;->m:Ljava/util/List;

    const-string v9, "<this>"

    invoke-static {v9, v4}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_9

    move-object v4, v5

    goto :goto_6

    :cond_9
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v9

    add-int/lit8 v9, v9, -0x1

    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    :goto_6
    check-cast v4, LB1/u;

    if-eqz v4, :cond_a

    iget-object v5, v4, LB1/u;->a:Ljava/lang/String;

    :cond_a
    iget-object v4, v0, LB1/e;->m:Ljava/util/List;

    if-nez v7, :cond_d

    new-instance v17, LB1/u;

    iget-object v7, v0, LB1/e;->b:Ljava/lang/String;

    invoke-static {v8, v7}, LB1/n;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v3, :cond_c

    if-nez v5, :cond_b

    goto :goto_8

    :cond_b
    invoke-static {v5}, La/a;->C(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    :goto_7
    move-object v11, v3

    goto :goto_9

    :cond_c
    :goto_8
    sget-object v3, LY1/r;->b:LY1/r;

    goto :goto_7

    :goto_9
    invoke-static {v8}, LB1/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x7c9

    const/4 v10, 0x0

    const/4 v13, 0x0

    move-object/from16 v7, v17

    invoke-direct/range {v7 .. v16}, LB1/u;-><init>(Ljava/lang/String;Ljava/lang/String;LB1/v;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;I)V

    move-object/from16 v7, v17

    :cond_d
    invoke-interface {v4, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move v3, v6

    goto :goto_4

    :cond_e
    invoke-static {}, LY1/j;->j0()V

    throw v5

    :cond_f
    iget-object v1, v0, LB1/e;->k:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    iget-object v1, v0, LB1/e;->k:Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v2}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->b:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_10
    invoke-interface {v1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object v1, v0, LB1/e;->l:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    iget-object v1, v0, LB1/e;->l:Ljava/util/List;

    iget-object v2, v0, LB1/e;->m:Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_11
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_12

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LB1/u;

    iget-object v6, v6, LB1/u;->d:LB1/v;

    sget-object v7, LB1/v;->g:LB1/v;

    if-eq v6, v7, :cond_11

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_12
    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v3}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_13

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->b:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_13
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iput-object v5, v0, LB1/e;->n:Ljava/lang/String;

    invoke-static {v0}, LB1/n;->y(LB1/e;)V

    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :goto_d
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final declared-synchronized u()V
    .locals 5

    monitor-enter p0

    :try_start_0
    sget-object v0, LB1/n;->b:LB1/e;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, v0, LB1/e;->J:Z

    :cond_0
    sget-object v0, LB1/s;->a:LB2/d;

    invoke-static {}, LB1/s;->a()V

    const/4 v0, 0x0

    sput-object v0, LB1/n;->b:LB1/e;

    sget-object v1, LB1/n;->c:Lw2/v;

    invoke-virtual {v1, v0}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object v0, LB1/n;->e:Lw2/v;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V

    const/4 v0, 0x0

    sput-boolean v0, LB1/n;->g:Z

    sget-object v0, LB1/n;->f:Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    const-wide/16 v3, 0x1

    add-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Lw2/v;->g(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final declared-synchronized v()V
    .locals 12

    monitor-enter p0

    :try_start_0
    sget-object v0, LB1/n;->b:LB1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-boolean v1, v0, LB1/e;->J:Z

    if-nez v1, :cond_5

    sget-object v1, LB1/g;->m:LB1/g;

    sget-object v2, LB1/g;->n:LB1/g;

    sget-object v3, LB1/g;->o:LB1/g;

    filled-new-array {v1, v2, v3}, [LB1/g;

    move-result-object v1

    invoke-static {v1}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    iget-object v2, v0, LB1/e;->F:LB1/g;

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->a:Ljava/lang/String;

    iget-object v5, v0, LB1/e;->n:Ljava/lang/String;

    invoke-static {v4, v5}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_3
    move-object v2, v3

    :goto_0
    move-object v4, v2

    check-cast v4, LB1/u;

    if-eqz v4, :cond_4

    sget-object v1, LB1/v;->i:LB1/v;

    sget-object v2, LB1/v;->h:LB1/v;

    sget-object v5, LB1/v;->e:LB1/v;

    filled-new-array {v1, v2, v5}, [LB1/v;

    move-result-object v1

    invoke-static {v1}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    iget-object v2, v4, LB1/u;->d:LB1/v;

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    sget-object v5, LB1/v;->d:LB1/v;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v11, 0x3f7

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v4 .. v11}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object v1

    invoke-static {v0, v1}, LB1/n;->s(LB1/e;LB1/u;)V

    :cond_4
    iput-object v3, v0, LB1/e;->G:Ljava/lang/String;

    sget-object v1, LB1/g;->d:LB1/g;

    iput-object v1, v0, LB1/e;->F:LB1/g;

    const-string v1, "User input received; fresh screen observation required before resuming"

    iput-object v1, v0, LB1/e;->v:Ljava/lang/String;

    const/4 v1, 0x1

    sput-boolean v1, LB1/n;->g:Z

    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :cond_5
    :goto_1
    monitor-exit p0

    return-void

    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final w(ILk2/q;Ld2/c;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p3

    instance-of v1, v0, LB1/m;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LB1/m;

    iget v2, v1, LB1/m;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LB1/m;->i:I

    move-object/from16 v2, p0

    goto :goto_0

    :cond_0
    new-instance v1, LB1/m;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, LB1/m;-><init>(LB1/n;Ld2/c;)V

    :goto_0
    iget-object v0, v1, LB1/m;->g:Ljava/lang/Object;

    sget-object v3, Lc2/a;->b:Lc2/a;

    iget v4, v1, LB1/m;->i:I

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x0

    const-string v8, "Task was replaced"

    const/4 v9, 0x2

    if-eqz v4, :cond_4

    if-eq v4, v6, :cond_3

    if-ne v4, v9, :cond_2

    iget v4, v1, LB1/m;->f:I

    iget v10, v1, LB1/m;->e:I

    iget-object v11, v1, LB1/m;->d:Ljava/lang/String;

    iget-object v12, v1, LB1/m;->c:Lk2/q;

    iget-object v13, v1, LB1/m;->b:LB1/n;

    :try_start_0
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    move-object/from16 v16, v11

    move-object v11, v1

    move-object v1, v12

    move-object/from16 v12, v16

    goto/16 :goto_5

    :catchall_0
    move-exception v0

    goto/16 :goto_f

    :catch_0
    move-exception v0

    goto/16 :goto_c

    :catch_1
    move-exception v0

    goto/16 :goto_e

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    iget v4, v1, LB1/m;->f:I

    iget v10, v1, LB1/m;->e:I

    iget-object v11, v1, LB1/m;->d:Ljava/lang/String;

    iget-object v12, v1, LB1/m;->c:Lk2/q;

    iget-object v13, v1, LB1/m;->b:LB1/n;

    :try_start_1
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :cond_4
    invoke-static {v0}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object v0, LB1/n;->h:LB2/d;

    invoke-virtual {v0, v7}, LB2/d;->d(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    new-instance v0, LB1/f;

    const-string v1, "Another task loop already owns execution"

    invoke-direct {v0, v5, v5, v5, v1}, LB1/f;-><init>(IZZLjava/lang/String;)V

    return-object v0

    :cond_5
    sget-object v4, LB1/n;->b:LB1/e;

    if-eqz v4, :cond_18

    iget-object v4, v4, LB1/e;->a:Ljava/lang/String;

    if-nez v4, :cond_6

    goto/16 :goto_10

    :cond_6
    move/from16 v0, p1

    move-object v13, v2

    move-object v11, v4

    move v10, v5

    move-object v4, v1

    move-object/from16 v1, p2

    :goto_1
    if-ge v0, v6, :cond_7

    move v12, v6

    goto :goto_2

    :cond_7
    move v12, v0

    :goto_2
    if-ge v10, v12, :cond_14

    :try_start_2
    iput-object v13, v4, LB1/m;->b:LB1/n;

    iput-object v1, v4, LB1/m;->c:Lk2/q;

    iput-object v11, v4, LB1/m;->d:Ljava/lang/String;

    iput v0, v4, LB1/m;->e:I

    iput v10, v4, LB1/m;->f:I

    iput v6, v4, LB1/m;->i:I

    invoke-virtual {v13, v4}, LB1/n;->a(Ld2/c;)Ljava/lang/Object;

    move-result-object v12
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne v12, v3, :cond_8

    return-object v3

    :cond_8
    move/from16 v16, v10

    move v10, v0

    move-object v0, v12

    move-object v12, v1

    move-object v1, v4

    move/from16 v4, v16

    :goto_3
    :try_start_3
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_9

    new-instance v0, LB1/f;

    invoke-direct {v0, v4, v6}, LB1/f;-><init>(IZ)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    sget-object v1, LB1/n;->h:LB2/d;

    invoke-virtual {v1, v7}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v0

    :cond_9
    :try_start_4
    sget-object v0, LB1/n;->b:LB1/e;

    if-eqz v0, :cond_13

    iget-object v14, v0, LB1/e;->a:Ljava/lang/String;

    invoke-static {v14, v11}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_a

    goto :goto_4

    :cond_a
    move-object v0, v7

    :goto_4
    if-nez v0, :cond_b

    goto/16 :goto_9

    :cond_b
    sget-object v14, LB1/g;->d:LB1/g;

    invoke-virtual {v13, v14}, LB1/n;->x(LB1/g;)V

    new-instance v14, Ljava/lang/Integer;

    invoke-direct {v14, v4}, Ljava/lang/Integer;-><init>(I)V

    iput-object v13, v1, LB1/m;->b:LB1/n;

    iput-object v12, v1, LB1/m;->c:Lk2/q;

    iput-object v11, v1, LB1/m;->d:Ljava/lang/String;

    iput v10, v1, LB1/m;->e:I

    iput v4, v1, LB1/m;->f:I

    iput v9, v1, LB1/m;->i:I

    invoke-interface {v12, v14, v0, v1}, Lk2/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_1

    return-object v3

    :goto_5
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LB1/n;->i()Z

    move-result v14

    if-eqz v14, :cond_c

    new-instance v0, LB1/f;

    invoke-direct {v0, v4, v6}, LB1/f;-><init>(IZ)V
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    sget-object v1, LB1/n;->h:LB2/d;

    invoke-virtual {v1, v7}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v0

    :cond_c
    if-nez v0, :cond_d

    :try_start_5
    new-instance v0, LB1/f;

    invoke-direct {v0, v4, v5}, LB1/f;-><init>(IZ)V
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    sget-object v1, LB1/n;->h:LB2/d;

    invoke-virtual {v1, v7}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v0

    :cond_d
    :try_start_6
    sget-object v0, LB1/n;->b:LB1/e;

    if-eqz v0, :cond_e

    iget-object v0, v0, LB1/e;->a:Ljava/lang/String;

    goto :goto_6

    :cond_e
    move-object v0, v7

    :goto_6
    invoke-static {v0, v12}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    new-instance v0, LB1/f;

    invoke-direct {v0, v4, v5, v6, v8}, LB1/f;-><init>(IZZLjava/lang/String;)V
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    sget-object v1, LB1/n;->h:LB2/d;

    invoke-virtual {v1, v7}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v0

    :cond_f
    :try_start_7
    sget-object v0, LB1/g;->m:LB1/g;

    sget-object v14, LB1/g;->n:LB1/g;

    sget-object v15, LB1/g;->o:LB1/g;

    sget-object v9, LB1/g;->l:LB1/g;

    filled-new-array {v0, v14, v15, v9}, [LB1/g;

    move-result-object v0

    invoke-static {v0}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sget-object v9, LB1/n;->b:LB1/e;

    if-eqz v9, :cond_10

    iget-object v9, v9, LB1/e;->F:LB1/g;

    goto :goto_7

    :cond_10
    move-object v9, v7

    :goto_7
    invoke-interface {v0, v9}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    new-instance v0, LB1/f;

    sget-object v1, LB1/n;->b:LB1/e;

    if-eqz v1, :cond_11

    iget-object v1, v1, LB1/e;->G:Ljava/lang/String;

    goto :goto_8

    :cond_11
    move-object v1, v7

    :goto_8
    invoke-direct {v0, v4, v5, v5, v1}, LB1/f;-><init>(IZZLjava/lang/String;)V
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_1
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    sget-object v1, LB1/n;->h:LB2/d;

    invoke-virtual {v1, v7}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v0

    :cond_12
    move v0, v10

    const/4 v9, 0x2

    move v10, v4

    move-object v4, v11

    move-object v11, v12

    goto/16 :goto_1

    :cond_13
    :goto_9
    :try_start_8
    new-instance v0, LB1/f;

    invoke-direct {v0, v4, v5, v6, v8}, LB1/f;-><init>(IZZLjava/lang/String;)V
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_1
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    sget-object v1, LB1/n;->h:LB2/d;

    invoke-virtual {v1, v7}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v0

    :goto_a
    move v4, v10

    goto :goto_c

    :goto_b
    move v4, v10

    goto :goto_e

    :catch_2
    move-exception v0

    goto :goto_a

    :catch_3
    move-exception v0

    goto :goto_b

    :cond_14
    :try_start_9
    sget-object v1, LB1/d;->h:LB1/d;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "App-controlled task loop reached its "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " iteration limit"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v13, v1, v0}, LB1/n;->p(LB1/d;Ljava/lang/String;)V

    sget-object v0, LB1/g;->l:LB1/g;

    const-string v1, "Task loop reached its safety limit; remaining steps were not marked complete"

    invoke-virtual {v13, v0, v1}, LB1/n;->h(LB1/g;Ljava/lang/String;)Z

    new-instance v0, LB1/f;

    const-string v1, "Task loop reached its safety limit"

    invoke-direct {v0, v10, v6, v5, v1}, LB1/f;-><init>(IZZLjava/lang/String;)V
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_3
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    sget-object v1, LB1/n;->h:LB2/d;

    invoke-virtual {v1, v7}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v0

    :goto_c
    :try_start_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    const-string v3, "Task-loop step failed"

    if-nez v1, :cond_15

    move-object v1, v3

    :cond_15
    :try_start_b
    invoke-virtual {v13, v1, v5}, LB1/n;->g(Ljava/lang/String;Z)V

    new-instance v1, LB1/f;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_16

    goto :goto_d

    :cond_16
    move-object v3, v0

    :goto_d
    invoke-direct {v1, v4, v5, v5, v3}, LB1/f;-><init>(IZZLjava/lang/String;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    sget-object v0, LB1/n;->h:LB2/d;

    invoke-virtual {v0, v7}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v1

    :goto_e
    :try_start_c
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LB1/n;->i()Z

    move-result v1

    if-eqz v1, :cond_17

    new-instance v0, LB1/f;

    invoke-direct {v0, v4, v6}, LB1/f;-><init>(IZ)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    sget-object v1, LB1/n;->h:LB2/d;

    invoke-virtual {v1, v7}, LB2/d;->e(Ljava/lang/Object;)V

    return-object v0

    :cond_17
    :try_start_d
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    :goto_f
    sget-object v1, LB1/n;->h:LB2/d;

    invoke-virtual {v1, v7}, LB2/d;->e(Ljava/lang/Object;)V

    throw v0

    :cond_18
    :goto_10
    invoke-virtual {v0, v7}, LB2/d;->e(Ljava/lang/Object;)V

    new-instance v0, LB1/f;

    const-string v1, "No active task"

    invoke-direct {v0, v5, v5, v5, v1}, LB1/f;-><init>(IZZLjava/lang/String;)V

    return-object v0
.end method

.method public final declared-synchronized x(LB1/g;)V
    .locals 12

    monitor-enter p0

    :try_start_0
    sget-object v0, LB1/n;->b:LB1/e;

    if-eqz v0, :cond_4

    iget-boolean v1, v0, LB1/e;->J:Z

    if-nez v1, :cond_4

    iput-object p1, v0, LB1/e;->F:LB1/g;

    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LB1/u;

    iget-object v4, v4, LB1/u;->a:Ljava/lang/String;

    iget-object v5, v0, LB1/e;->n:Ljava/lang/String;

    invoke-static {v4, v5}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_1
    move-object v2, v3

    :goto_0
    move-object v4, v2

    check-cast v4, LB1/u;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    :goto_1
    move-object v5, v3

    goto :goto_2

    :pswitch_0
    sget-object v3, LB1/v;->k:LB1/v;

    goto :goto_1

    :pswitch_1
    sget-object v3, LB1/v;->j:LB1/v;

    goto :goto_1

    :pswitch_2
    sget-object v3, LB1/v;->g:LB1/v;

    goto :goto_1

    :pswitch_3
    sget-object v3, LB1/v;->i:LB1/v;

    goto :goto_1

    :pswitch_4
    sget-object v3, LB1/v;->b:LB1/v;

    goto :goto_1

    :pswitch_5
    sget-object v3, LB1/v;->e:LB1/v;

    goto :goto_1

    :pswitch_6
    sget-object v3, LB1/v;->h:LB1/v;

    goto :goto_1

    :pswitch_7
    sget-object v3, LB1/v;->f:LB1/v;

    goto :goto_1

    :pswitch_8
    sget-object v3, LB1/v;->d:LB1/v;

    goto :goto_1

    :goto_2
    if-eqz v4, :cond_3

    if-eqz v5, :cond_3

    iget-object p1, v4, LB1/u;->d:LB1/v;

    sget-object v1, LB1/v;->g:LB1/v;

    if-eq p1, v1, :cond_3

    iget-object p1, v4, LB1/u;->i:Ljava/lang/Long;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    goto :goto_3

    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    :goto_3
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v11, 0x6f7

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v4 .. v11}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object p1

    invoke-static {v0, p1}, LB1/n;->s(LB1/e;LB1/u;)V

    :cond_3
    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    monitor-exit p0

    return-void

    :goto_4
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_8
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final declared-synchronized z(LB1/g;Ljava/lang/String;)V
    .locals 11

    monitor-enter p0

    :try_start_0
    const-string v0, "activity"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, LB1/n;->b:LB1/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iput-object p2, v0, LB1/e;->j:Ljava/lang/String;

    iput-object p2, v0, LB1/e;->v:Ljava/lang/String;

    iput-object p1, v0, LB1/e;->F:LB1/g;

    iget-object v1, v0, LB1/e;->m:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LB1/u;

    iget-object v3, v3, LB1/u;->a:Ljava/lang/String;

    iget-object v4, v0, LB1/e;->n:Ljava/lang/String;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    const/4 v2, 0x0

    :goto_0
    move-object v3, v2

    check-cast v3, LB1/u;

    if-eqz v3, :cond_5

    iget-object v1, v3, LB1/u;->d:LB1/v;

    sget-object v2, LB1/v;->g:LB1/v;

    if-eq v1, v2, :cond_5

    sget-object v2, LB1/g;->k:LB1/g;

    if-ne p1, v2, :cond_3

    sget-object p1, LB1/v;->e:LB1/v;

    :goto_1
    move-object v4, p1

    goto :goto_2

    :cond_3
    sget-object v2, LB1/g;->j:LB1/g;

    if-ne p1, v2, :cond_4

    sget-object p1, LB1/v;->h:LB1/v;

    goto :goto_1

    :cond_4
    move-object v4, v1

    :goto_2
    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x7b7

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v5, p2

    invoke-static/range {v3 .. v10}, LB1/u;->a(LB1/u;LB1/v;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;I)LB1/u;

    move-result-object p1

    invoke-static {v0, p1}, LB1/n;->s(LB1/e;LB1/u;)V

    :cond_5
    invoke-static {v0}, LB1/n;->n(LB1/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method
