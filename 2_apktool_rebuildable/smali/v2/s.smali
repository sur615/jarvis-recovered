.class public abstract Lv2/s;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lv2/u;Lk2/a;Ld2/c;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p2, Lv2/r;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lv2/r;

    iget v1, v0, Lv2/r;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lv2/r;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Lv2/r;

    invoke-direct {v0, p2}, Ld2/c;-><init>(Lb2/d;)V

    :goto_0
    iget-object p2, v0, Lv2/r;->c:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lv2/r;->d:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lv2/r;->b:Lk2/a;

    :try_start_0
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, LS2/a;->P(Ljava/lang/Object;)V

    invoke-interface {v0}, Lb2/d;->getContext()Lb2/i;

    move-result-object p2

    sget-object v2, Lt2/s;->c:Lt2/s;

    invoke-interface {p2, v2}, Lb2/i;->get(Lb2/h;)Lb2/g;

    move-result-object p2

    if-ne p2, p0, :cond_4

    :try_start_1
    iput-object p1, v0, Lv2/r;->b:Lk2/a;

    iput v3, v0, Lv2/r;->d:I

    new-instance p2, Lt2/g;

    invoke-static {v0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v0

    invoke-direct {p2, v3, v0}, Lt2/g;-><init>(ILb2/d;)V

    invoke-virtual {p2}, Lt2/g;->r()V

    new-instance v0, LB2/g;

    const/4 v2, 0x3

    invoke-direct {v0, v2, p2}, LB2/g;-><init>(ILjava/lang/Object;)V

    check-cast p0, Lv2/t;

    invoke-virtual {p0, v0}, Lv2/t;->U(LB2/g;)V

    invoke-virtual {p2}, Lt2/g;->q()Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p0, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    invoke-interface {p1}, Lk2/a;->invoke()Ljava/lang/Object;

    sget-object p0, LX1/j;->a:LX1/j;

    return-object p0

    :goto_2
    invoke-interface {p1}, Lk2/a;->invoke()Ljava/lang/Object;

    throw p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "awaitClose() can only be invoked from the producer context"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static b()Ljava/lang/reflect/InvocationHandler;
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    const/4 v2, 0x0

    if-lt v0, v1, :cond_0

    invoke-static {}, Ly0/l;->b()Ljava/lang/ClassLoader;

    move-result-object v0

    goto :goto_0

    :cond_0
    :try_start_0
    const-class v0, Landroid/webkit/WebView;

    const-string v1, "getFactory"

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    :goto_0
    const-string v1, "org.chromium.support_lib_glue.SupportLibReflectionUtil"

    const/4 v3, 0x0

    invoke-static {v1, v3, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "createWebViewProviderFactory"

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/InvocationHandler;

    return-object v0

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    goto :goto_2

    :catch_2
    move-exception v0

    goto :goto_3

    :goto_1
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :goto_2
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :goto_3
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public static final c(Ly2/t;Ly2/t;Lk2/p;)Ljava/lang/Object;
    .locals 1

    :try_start_0
    instance-of v0, p2, Ld2/a;

    if-nez v0, :cond_0

    invoke-static {p2, p1, p0}, LK2/d;->t0(Lk2/p;Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    invoke-static {v0, p2}, Lkotlin/jvm/internal/w;->a(ILjava/lang/Object;)V

    invoke-interface {p2, p1, p0}, Lk2/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :goto_0
    new-instance p2, Lt2/m;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, Lt2/m;-><init>(Ljava/lang/Throwable;Z)V

    move-object p1, p2

    :goto_1
    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {p0, p1}, Lt2/g0;->H(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lt2/v;->e:LZ/p;

    if-ne p0, p1, :cond_2

    goto :goto_2

    :cond_2
    instance-of p1, p0, Lt2/m;

    if-nez p1, :cond_3

    invoke-static {p0}, Lt2/v;->w(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    :goto_2
    return-object p2

    :cond_3
    check-cast p0, Lt2/m;

    iget-object p0, p0, Lt2/m;->a:Ljava/lang/Throwable;

    throw p0
.end method
