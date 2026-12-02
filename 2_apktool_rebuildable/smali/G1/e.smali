.class public abstract LG1/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LX1/g;

.field public static final b:Ljava/util/concurrent/ExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LG1/b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    sput-object v1, LG1/e;->a:LX1/g;

    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, LG1/e;->b:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method public static a(Ljava/lang/String;)LG1/d;
    .locals 13

    const-string v0, "&"

    const-string v1, "YouTubeApiClient"

    const-string v2, "matcher(...)"

    const-string v3, "compile(...)"

    const-string v4, "Direct search matched top video: "

    const-string v5, "Direct web search failed: HTTP "

    const-string v6, "https://www.youtube.com/results?search_query="

    invoke-static {p0}, La/a;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_0

    return-object v8

    :cond_0
    :try_start_0
    const-string v7, "UTF-8"

    invoke-static {p0, v7}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "&gl=IN&hl=en"

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    new-instance v7, LB/j;

    const/4 v9, 0x3

    invoke-direct {v7, v9}, LB/j;-><init>(I)V

    invoke-virtual {v7, v6}, LB/j;->J(Ljava/lang/String;)V

    const-string v6, "User-Agent"

    const-string v9, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"

    invoke-virtual {v7, v6, v9}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string v6, "Accept-Language"

    const-string v9, "en-US,en;q=0.9,hi;q=0.8"

    invoke-virtual {v7, v6, v9}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string v6, "Cookie"

    const-string v9, "CONSENT=YES+1; PREF=tz=UTC"

    invoke-virtual {v7, v6, v9}, LB/j;->t(Ljava/lang/String;Ljava/lang/String;)V

    const-string v6, "GET"

    invoke-virtual {v7, v6, v8}, LB/j;->x(Ljava/lang/String;LK2/l;)V

    invoke-virtual {v7}, LB/j;->c()LI1/g;

    move-result-object v6

    sget-object v7, LG1/e;->a:LX1/g;

    invoke-virtual {v7}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LC2/t;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v9, LG2/j;

    const/4 v10, 0x0

    invoke-direct {v9, v7, v6, v10}, LG2/j;-><init>(LC2/t;LI1/g;Z)V

    invoke-virtual {v9}, LG2/j;->e()LC2/w;

    move-result-object v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {v6}, LC2/w;->b()Z

    move-result v7

    if-nez v7, :cond_1

    iget p0, v6, LC2/w;->e:I

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v6}, LC2/w;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object v8

    :catch_0
    move-exception p0

    goto/16 :goto_7

    :catchall_0
    move-exception p0

    goto/16 :goto_6

    :cond_1
    :try_start_3
    iget-object v5, v6, LC2/w;->h:LC2/x;

    if-eqz v5, :cond_e

    invoke-virtual {v5}, LC2/x;->f()Ljava/lang/String;

    move-result-object v5

    const-string v7, "\"videoRenderer\"\\s*:\\s*\\{[^}]*\"videoId\"\\s*:\\s*\"([a-zA-Z0-9_-]{11})\""

    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v3, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v7

    invoke-static {v2, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v10, v5}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v7

    const/4 v9, 0x1

    if-eqz v7, :cond_2

    invoke-virtual {v7}, Ls2/e;->a()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ls2/d;

    invoke-virtual {v7, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    goto :goto_0

    :cond_2
    move-object v7, v8

    :goto_0
    if-eqz v7, :cond_3

    invoke-static {v7}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_5

    :cond_3
    const-string v7, "\"videoId\"\\s*:\\s*\"([a-zA-Z0-9_-]{11})\""

    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v3, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v7

    invoke-static {v2, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v10, v5}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v7

    if-eqz v7, :cond_4

    invoke-virtual {v7}, Ls2/e;->a()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ls2/d;

    invoke-virtual {v7, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    goto :goto_1

    :cond_4
    move-object v7, v8

    :cond_5
    :goto_1
    if-eqz v7, :cond_6

    invoke-static {v7}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_8

    :cond_6
    const-string v7, "watch\\?v=([a-zA-Z0-9_-]{11})"

    invoke-static {v7}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v7

    invoke-static {v3, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v7, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v7

    invoke-static {v2, v7}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v10, v5}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v7

    if-eqz v7, :cond_7

    invoke-virtual {v7}, Ls2/e;->a()Ljava/util/List;

    move-result-object v7

    check-cast v7, Ls2/d;

    invoke-virtual {v7, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    goto :goto_2

    :cond_7
    move-object v7, v8

    :cond_8
    :goto_2
    if-eqz v7, :cond_d

    invoke-static {v7}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_9

    goto/16 :goto_5

    :cond_9
    const-string v11, "\"videoRenderer\"\\s*:\\s*\\{.*?\"title\"\\s*:\\s*\\{\\s*\"runs\"\\s*:\\s*\\[\\s*\\{\\s*\"text\"\\s*:\\s*\"([^\"]+)\""

    invoke-static {v11}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v11

    invoke-static {v3, v11}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "\"title\":\\{\"runs\":\\[\\{\"text\":\"([^\"]+)\"\\}"

    invoke-static {v12}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v12

    invoke-static {v3, v12}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v11, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3, v10, v5}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v3

    if-eqz v3, :cond_b

    invoke-virtual {v3}, Ls2/e;->a()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ls2/d;

    invoke-virtual {v3, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-nez v3, :cond_a

    goto :goto_3

    :cond_a
    move-object p0, v3

    goto :goto_4

    :cond_b
    :goto_3
    invoke-virtual {v12, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3, v10, v5}, La/a;->c(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Ls2/e;

    move-result-object v2

    if-eqz v2, :cond_c

    invoke-virtual {v2}, Ls2/e;->a()Ljava/util/List;

    move-result-object p0

    check-cast p0, Ls2/d;

    invoke-virtual {p0, v9}, Ls2/d;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    :cond_c
    :goto_4
    const-string v2, "\\u0026"

    invoke-static {p0, v2, v0}, Ls2/r;->C0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v2, "&amp;"

    invoke-static {p0, v2, v0}, Ls2/r;->C0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "&quot;"

    const-string v2, "\""

    invoke-static {p0, v0, v2}, Ls2/r;->C0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "&#39;"

    const-string v2, "\'"

    invoke-static {p0, v0, v2}, Ls2/r;->C0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " ("

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, LG1/d;

    const-string v2, ""

    invoke-direct {v0, v7, p0, v2}, LG1/d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-virtual {v6}, LC2/w;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    move-object v8, v0

    goto :goto_8

    :cond_d
    :goto_5
    :try_start_5
    const-string p0, "Could not extract videoId from YouTube search page"

    invoke-static {v1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    invoke-virtual {v6}, LC2/w;->close()V

    return-object v8

    :cond_e
    invoke-virtual {v6}, LC2/w;->close()V

    return-object v8

    :goto_6
    invoke-virtual {v6}, LC2/w;->close()V

    throw p0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    :goto_7
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Direct search failed: "

    invoke-static {v2, v0, v1, p0}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_8
    return-object v8
.end method

.method public static b(Ljava/lang/String;Ljava/lang/String;)LG1/d;
    .locals 8

    const-string v0, "API search failed (HTTP "

    const-string v1, "Found video via Data API: "

    invoke-static {p1}, La/a;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-static {p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    :cond_0
    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result p1

    const/4 v3, 0x0

    if-eqz p1, :cond_1

    return-object v3

    :cond_1
    invoke-static {p0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result p1

    const-string v4, "YouTubeApiClient"

    if-nez p1, :cond_c

    const-string p1, "UTF-8"

    invoke-static {v2, p1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "https://www.googleapis.com/youtube/v3/search?part=snippet&type=video&maxResults=1&q="

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "&regionCode=IN&key="

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, LB/j;

    const/4 v5, 0x3

    invoke-direct {p1, v5}, LB/j;-><init>(I)V

    invoke-virtual {p1, p0}, LB/j;->J(Ljava/lang/String;)V

    const-string p0, "GET"

    invoke-virtual {p1, p0, v3}, LB/j;->x(Ljava/lang/String;LK2/l;)V

    invoke-virtual {p1}, LB/j;->c()LI1/g;

    move-result-object p0

    :try_start_0
    sget-object p1, LG1/e;->a:LX1/g;

    invoke-virtual {p1}, LX1/g;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LC2/t;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LG2/j;

    const/4 v6, 0x0

    invoke-direct {v5, p1, p0, v6}, LG2/j;-><init>(LC2/t;LI1/g;Z)V

    invoke-virtual {v5}, LG2/j;->e()LC2/w;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {p0}, LC2/w;->b()Z

    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v5, p0, LC2/w;->h:LC2/x;

    if-eqz p1, :cond_9

    if-eqz v5, :cond_2

    :try_start_2
    invoke-virtual {v5}, LC2/x;->f()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_2
    move-object p1, v3

    :goto_0
    if-eqz p1, :cond_b

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "items"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v0

    if-lez v0, :cond_b

    invoke-virtual {p1, v6}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object p1

    const-string v0, "id"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v5, ""

    if-eqz v0, :cond_3

    :try_start_3
    const-string v6, "videoId"

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    :cond_3
    move-object v0, v5

    :cond_4
    const-string v6, "snippet"

    invoke-virtual {p1, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_5

    const-string v6, "title"

    invoke-virtual {p1, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_6

    :cond_5
    move-object v6, v2

    :cond_6
    if-eqz p1, :cond_8

    const-string v7, "channelTitle"

    invoke-virtual {p1, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_7

    goto :goto_1

    :cond_7
    move-object v5, p1

    :cond_8
    :goto_1
    invoke-static {v0}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_b

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " ("

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    new-instance p1, LG1/d;

    invoke-direct {p1, v0, v6, v5}, LG1/d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-virtual {p0}, LC2/w;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    return-object p1

    :catch_0
    move-exception p0

    goto :goto_4

    :cond_9
    if-eqz v5, :cond_a

    :try_start_5
    invoke-virtual {v5}, LC2/x;->f()Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_a
    const-string p1, "(no body)"

    :goto_2
    iget v1, p0, LC2/w;->e:I

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "), falling back to direct search. Error: "

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :cond_b
    :try_start_6
    invoke-virtual {p0}, LC2/w;->close()V

    goto :goto_5

    :goto_3
    invoke-virtual {p0}, LC2/w;->close()V

    throw p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    :goto_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "API request exception: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ", falling back to direct search"

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v4, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_c
    :goto_5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-static {p0, p1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_d

    :try_start_7
    sget-object p0, LG1/e;->b:Ljava/util/concurrent/ExecutorService;

    new-instance p1, LG1/a;

    invoke-direct {p1, v2}, LG1/a;-><init>(Ljava/lang/String;)V

    invoke-interface {p0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object p0

    sget-object p1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v0, 0x8

    invoke-interface {p0, v0, v1, p1}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LG1/d;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    move-object v3, p0

    goto :goto_6

    :catch_1
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    const-string p1, "Background worker searchTopVideoDirect failed: "

    invoke-static {p1, p0, v4}, Lt/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_6

    :cond_d
    invoke-static {v2}, LG1/e;->a(Ljava/lang/String;)LG1/d;

    move-result-object v3

    :goto_6
    return-object v3
.end method
