.class public final LV1/t;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Landroid/location/LocationManager;


# direct methods
.method public constructor <init>(Landroid/location/LocationManager;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LV1/t;->c:Landroid/location/LocationManager;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LV1/t;

    iget-object v0, p0, LV1/t;->c:Landroid/location/LocationManager;

    invoke-direct {p1, v0, p2}, LV1/t;-><init>(Landroid/location/LocationManager;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LV1/t;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LV1/t;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LV1/t;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    const-string v0, "gps"

    const-string v1, "network"

    sget-object v2, Lc2/a;->b:Lc2/a;

    iget v3, p0, LV1/t;->b:I

    const/4 v4, 0x1

    if-eqz v3, :cond_1

    if-ne v3, v4, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v3, p0, LV1/t;->c:Landroid/location/LocationManager;

    iput v4, p0, LV1/t;->b:I

    new-instance p1, Lb2/k;

    invoke-static {p0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v5

    invoke-direct {p1, v5}, Lb2/k;-><init>(Lb2/d;)V

    const/4 v10, 0x0

    :try_start_0
    const-string v5, "maxUpdates"

    const v6, 0x7fffffff

    invoke-static {v4, v4, v6, v5}, LO/e;->b(IIILjava/lang/String;)V

    new-instance v4, LJ/g;

    const-wide/16 v5, -0x1

    const-wide/16 v7, 0x3e8

    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v5

    invoke-direct {v4, v5, v6}, LJ/g;-><init>(J)V

    new-instance v9, LV1/s;

    invoke-direct {v9, v3, p1}, LV1/s;-><init>(Landroid/location/LocationManager;Lb2/k;)V

    invoke-virtual {v3, v1}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_2

    move-object v0, v1

    goto :goto_0

    :cond_2
    invoke-virtual {v3, v0}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_0

    :cond_3
    move-object v0, v10

    :goto_0
    if-eqz v0, :cond_6

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    sget-object v5, LJ/e;->a:Ljava/util/WeakHashMap;

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1f

    if-lt v5, v6, :cond_4

    invoke-static {v4}, LJ/f;->a(LJ/g;)Landroid/location/LocationRequest;

    move-result-object v4

    new-instance v5, Landroid/os/Handler;

    invoke-direct {v5, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, LL/e;

    invoke-direct {v1, v5}, LL/e;-><init>(Landroid/os/Handler;)V

    invoke-static {v3, v0, v4, v1, v9}, LJ/c;->c(Landroid/location/LocationManager;Ljava/lang/String;Landroid/location/LocationRequest;Ljava/util/concurrent/Executor;Landroid/location/LocationListener;)V

    goto :goto_1

    :cond_4
    invoke-static {v3, v0, v4, v9, v1}, LJ/b;->a(Landroid/location/LocationManager;Ljava/lang/String;LJ/g;LJ/a;Landroid/os/Looper;)Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_1

    :cond_5
    const/4 v11, 0x0

    move-object v4, v0

    move-wide v5, v7

    move v7, v11

    move-object v8, v9

    move-object v9, v1

    invoke-virtual/range {v3 .. v9}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;Landroid/os/Looper;)V

    goto :goto_1

    :cond_6
    invoke-virtual {p1, v10}, Lb2/k;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    invoke-virtual {p1, v10}, Lb2/k;->resumeWith(Ljava/lang/Object;)V

    :goto_1
    invoke-virtual {p1}, Lb2/k;->a()Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lc2/a;->b:Lc2/a;

    if-ne p1, v2, :cond_7

    return-object v2

    :cond_7
    :goto_2
    return-object p1
.end method
