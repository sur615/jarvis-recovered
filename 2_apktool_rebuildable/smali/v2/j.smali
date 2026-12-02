.class public abstract Lv2/j;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(IILv2/a;)Lv2/e;
    .locals 3

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p0, v1

    :cond_0
    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_1

    sget-object p2, Lv2/a;->b:Lv2/a;

    :cond_1
    const/4 p1, -0x2

    const/4 v0, 0x0

    const/4 v2, 0x1

    if-eq p0, p1, :cond_8

    const/4 p1, -0x1

    if-eq p0, p1, :cond_6

    if-eqz p0, :cond_4

    const p1, 0x7fffffff

    if-eq p0, p1, :cond_3

    sget-object p1, Lv2/a;->b:Lv2/a;

    if-ne p2, p1, :cond_2

    new-instance p1, Lv2/e;

    invoke-direct {p1, p0, v0}, Lv2/e;-><init>(ILk2/l;)V

    goto :goto_1

    :cond_2
    new-instance p1, Lv2/q;

    invoke-direct {p1, p0, p2, v0}, Lv2/q;-><init>(ILv2/a;Lk2/l;)V

    goto :goto_1

    :cond_3
    new-instance p0, Lv2/e;

    invoke-direct {p0, p1, v0}, Lv2/e;-><init>(ILk2/l;)V

    :goto_0
    move-object p1, p0

    goto :goto_1

    :cond_4
    sget-object p0, Lv2/a;->b:Lv2/a;

    if-ne p2, p0, :cond_5

    new-instance p0, Lv2/e;

    invoke-direct {p0, v1, v0}, Lv2/e;-><init>(ILk2/l;)V

    goto :goto_0

    :cond_5
    new-instance p0, Lv2/q;

    invoke-direct {p0, v2, p2, v0}, Lv2/q;-><init>(ILv2/a;Lk2/l;)V

    goto :goto_0

    :cond_6
    sget-object p0, Lv2/a;->b:Lv2/a;

    if-ne p2, p0, :cond_7

    new-instance p1, Lv2/q;

    sget-object p0, Lv2/a;->c:Lv2/a;

    invoke-direct {p1, v2, p0, v0}, Lv2/q;-><init>(ILv2/a;Lk2/l;)V

    goto :goto_1

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "CONFLATED capacity cannot be used with non-default onBufferOverflow"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    sget-object p0, Lv2/a;->b:Lv2/a;

    if-ne p2, p0, :cond_9

    new-instance p0, Lv2/e;

    sget-object p1, Lv2/i;->a:Lv2/h;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget p1, Lv2/h;->b:I

    invoke-direct {p0, p1, v0}, Lv2/e;-><init>(ILk2/l;)V

    goto :goto_0

    :cond_9
    new-instance p0, Lv2/q;

    invoke-direct {p0, v2, p2, v0}, Lv2/q;-><init>(ILv2/a;Lk2/l;)V

    goto :goto_0

    :goto_1
    return-object p1
.end method

.method public static b(Ljava/lang/String;)Z
    .locals 4

    sget-object v0, Ly0/r;->a:Ly0/b;

    sget-object v0, Ly0/c;->c:Ljava/util/HashSet;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ly0/m;

    move-object v3, v2

    check-cast v3, Ly0/c;

    iget-object v3, v3, Ly0/c;->a:Ljava/lang/String;

    invoke-virtual {v3, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly0/m;

    check-cast v0, Ly0/c;

    invoke-virtual {v0}, Ly0/c;->a()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {v0}, Ly0/c;->b()Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_3
    const/4 p0, 0x1

    goto :goto_1

    :cond_4
    const/4 p0, 0x0

    :goto_1
    return p0

    :cond_5
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Unknown feature "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static c(Lk2/p;Lt2/a;Lt2/a;)V
    .locals 1

    :try_start_0
    invoke-static {p1, p2, p0}, LK2/d;->p(Lb2/d;Lb2/d;Lk2/p;)Lb2/d;

    move-result-object p0

    invoke-static {p0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object p0

    sget-object p1, LX1/j;->a:LX1/j;

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Ly2/a;->h(Lb2/d;Ljava/lang/Object;Lk2/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    invoke-static {p0}, LS2/a;->s(Ljava/lang/Throwable;)LX1/e;

    move-result-object p1

    invoke-virtual {p2, p1}, Lt2/a;->resumeWith(Ljava/lang/Object;)V

    throw p0
.end method
