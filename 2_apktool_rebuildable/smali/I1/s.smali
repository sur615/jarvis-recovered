.class public final LI1/s;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lh1/o;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lh1/o;Ljava/lang/String;Ljava/lang/String;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LI1/s;->c:Lh1/o;

    iput-object p2, p0, LI1/s;->d:Ljava/lang/String;

    iput-object p3, p0, LI1/s;->e:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance p1, LI1/s;

    iget-object v0, p0, LI1/s;->d:Ljava/lang/String;

    iget-object v1, p0, LI1/s;->e:Ljava/lang/String;

    iget-object v2, p0, LI1/s;->c:Lh1/o;

    invoke-direct {p1, v2, v0, v1, p2}, LI1/s;-><init>(Lh1/o;Ljava/lang/String;Ljava/lang/String;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LI1/s;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LI1/s;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LI1/s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LI1/s;->b:I

    iget-object v8, p0, LI1/s;->d:Ljava/lang/String;

    const/4 v9, 0x3

    const/4 v10, 0x2

    iget-object v11, p0, LI1/s;->c:Lh1/o;

    const/4 v2, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v2, :cond_2

    if-eq v1, v10, :cond_1

    if-ne v1, v9, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast p1, LI1/t;

    const-string v1, "User played and likes the song "

    invoke-virtual {v1, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v1, "song_"

    invoke-virtual {v1, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput v2, p0, LI1/s;->b:I

    const-string v4, "Preferences"

    move-object v2, p1

    move-object v6, v8

    move-object v7, p0

    invoke-virtual/range {v2 .. v7}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_0
    iget-object p1, p0, LI1/s;->e:Ljava/lang/String;

    invoke-virtual {p1, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, v11, Lh1/o;->a:Ljava/lang/Object;

    check-cast p1, LI1/t;

    iput v10, p0, LI1/s;->b:I

    const-string v1, "favorite_song"

    invoke-virtual {p1, v1, p0}, LI1/t;->a(Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    iget-object p1, v11, Lh1/o;->a:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LI1/t;

    const-string p1, "User\'s favorite song is "

    invoke-virtual {p1, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput v9, p0, LI1/s;->b:I

    const-string v5, "favorite_song"

    const-string v4, "Preferences"

    move-object v6, v8

    move-object v7, p0

    invoke-virtual/range {v2 .. v7}, LI1/t;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    :goto_2
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
